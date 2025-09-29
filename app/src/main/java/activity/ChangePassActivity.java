package activity;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.style.Circle;
import com.muddzdev.styleabletoast.StyleableToast;

import project.Helper;
import project.MApplication;

public class ChangePassActivity extends AppCompatActivity {

    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_pass);

        ChangePassActivity.this.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        Button btnCancelChange = findViewById(R.id.btnCancelChange);
        Button btnSaveChange = findViewById(R.id.btnSaveChange);
        final ProgressBar changePassLoader = findViewById(R.id.changePassLoader);
        final EditText edtUserNameChange = findViewById(R.id.edtUserNameChange);
        final EditText edtPasswordChange = findViewById(R.id.edtPasswordChange);

        changePassLoader.setVisibility(View.GONE);
        Sprite circle = new Circle();
        changePassLoader.setIndeterminateDrawable(circle);


        btnSaveChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                View view = ChangePassActivity.this.getCurrentFocus();
                if (view != null) {
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
                if (edtUserNameChange.getText().toString().matches("")) {
                    StyleableToast.makeText(ChangePassActivity.this, "نام کاربری نمی تواند خالی باشد", Toast.LENGTH_SHORT, R.style.warning).show();
                } else if (edtPasswordChange.getText().toString().matches("")) {
                    StyleableToast.makeText(ChangePassActivity.this, "رمز عبور نمی تواند خالی باشد", Toast.LENGTH_SHORT, R.style.warning).show();
                } else {
                    changePassLoader.setVisibility(View.VISIBLE);
                    String newUsername = edtUserNameChange.getText().toString();
                    String newPassword = edtPasswordChange.getText().toString();

                    String encryptUsername = Helper.encrypt(newUsername, MApplication.CODE);
                    String encryptPassword = Helper.encrypt(newPassword, MApplication.CODE);

                    MApplication.preferencesEdit.putString("USERNAME", encryptUsername);
                    MApplication.preferencesEdit.putString("PASSWORD", encryptPassword);
                    MApplication.preferencesEdit.apply();

                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            changePassLoader.setVisibility(View.GONE);
                            StyleableToast.makeText(ChangePassActivity.this, "اطلاعات با موفقیت تفییر کرد", Toast.LENGTH_SHORT, R.style.success).show();
                            onBackPressed();
                            finish();
                        }
                    }, 2000);
                }
            }
        });

        btnCancelChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }
}
