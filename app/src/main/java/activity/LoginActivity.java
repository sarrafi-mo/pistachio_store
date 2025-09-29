package activity;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.style.Circle;
import com.muddzdev.styleabletoast.StyleableToast;

import java.io.File;

import project.Arrays;
import project.Helper;
import project.MApplication;

public class LoginActivity extends AppCompatActivity {

    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        LoginActivity.this.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        Button btnLogin = findViewById(R.id.btnLogin);
        final ProgressBar loader = findViewById(R.id.loginLoader);
        final EditText edtUsername = findViewById(R.id.edtUserName);
        final EditText edtPassword = findViewById(R.id.edtPassword);
        ViewGroup layoutOfflineMode = findViewById(R.id.layoutOfflineMode);
        final CheckBox checkBoxOfflineMode = findViewById(R.id.checkBoxOfflineMode);
        final Spinner spinnerYear = findViewById(R.id.spinnerYear);

        layoutOfflineMode.setVisibility(View.GONE);
        loader.setVisibility(View.GONE);
        Sprite circle = new Circle();
        loader.setIndeterminateDrawable(circle);

        ArrayAdapter<String> adapter;
        adapter = new ArrayAdapter<>(LoginActivity.this, R.layout.spinner_search_item, Arrays.spinnerYears);
        spinnerYear.setAdapter(adapter);
        spinnerYear.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                //MApplication.YEAR = parentView.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
            }
        });

        int permission1 = ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int permission2 = ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE);

        if (permission1 == PackageManager.PERMISSION_DENIED || permission2 == PackageManager.PERMISSION_DENIED) {
            String[] permissions = {
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                    , Manifest.permission.READ_EXTERNAL_STORAGE
            };
            askUserForPermission(permissions);
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                MApplication.OFFLINE_MODE_ENABLE = checkBoxOfflineMode.isChecked();

                View view = LoginActivity.this.getCurrentFocus();
                if (view != null) {
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
                if (edtUsername.getText().toString().matches("")) {
                    StyleableToast.makeText(LoginActivity.this, "نام کاربری نمی تواند خالی باشد", Toast.LENGTH_SHORT, R.style.warning).show();
                } else if (edtPassword.getText().toString().matches("")) {
                    StyleableToast.makeText(LoginActivity.this, "رمز عبور نمی تواند خالی باشد", Toast.LENGTH_SHORT, R.style.warning).show();
                } else {
                    loader.setVisibility(View.VISIBLE);
                    Thread thread = new Thread(new Runnable() {
                        @Override
                        public void run() {
                            handler.postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    String user = edtUsername.getText().toString();
                                    String pass = edtPassword.getText().toString();
                                    if (user.equals(Helper.decrypt(MApplication.preferences.getString("USERNAME", MApplication.defUsername), MApplication.CODE))
                                            && pass.equals(Helper.decrypt(MApplication.preferences.getString("PASSWORD", MApplication.defPassword), MApplication.CODE))) {
                                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                        LoginActivity.this.startActivity(intent);
                                        finish();
                                    } else {
                                        loader.setVisibility(View.GONE);
                                        StyleableToast.makeText(LoginActivity.this, "نام کاربری یا رمز عبور اشتباه است", Toast.LENGTH_SHORT, R.style.error).show();
                                    }
                                }
                            }, 2000);
                        }
                    });
                    thread.start();
                }
            }
        });

        if (new File(MApplication.DIR_APP + "/backup1.pistachio").exists()) {
            layoutOfflineMode.setVisibility(View.VISIBLE);
        }
    }

    private void askUserForPermission(String[] permissions) {
        ActivityCompat.requestPermissions(this, permissions, 1);
    }
}
