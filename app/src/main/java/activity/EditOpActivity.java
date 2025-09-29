package activity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.muddzdev.styleabletoast.StyleableToast;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;

import project.Arrays;
import project.Commands;
import project.MApplication;
import project.Object;

public class EditOpActivity extends AppCompatActivity {

    Handler handler = new Handler();

    Object.Operation operation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_op);

        Bundle bundle = getIntent().getExtras();
        int id = bundle.getInt("id");

        for (Object.Operation op : Arrays.operationsData) {
            if (op.id == id)
                operation = op;
        }

        final EditText edtEditSeller = findViewById(R.id.edtEditSeller);
        final EditText edtEditType = findViewById(R.id.edtEditType);
        final EditText edtEditOns = findViewById(R.id.edtEditOns);
        final EditText edtEditDahanbast = findViewById(R.id.edtEditDahanbast);
        final EditText edtEditAyar = findViewById(R.id.edtEditAyar);
        final EditText edtEditNokhodoo = findViewById(R.id.edtEditNokhodoo);
        final EditText edtEditKejoo = findViewById(R.id.edtEditKejoo);
        final EditText edtEditDate = findViewById(R.id.edtEditDate);
        final EditText edtEditDesc = findViewById(R.id.edtEditDesc);
        Button btnEditNo = findViewById(R.id.btnEditNo);
        Button btnEditYes = findViewById(R.id.btnEditYes);

        edtEditSeller.setText(operation.seller_name);
        edtEditType.setText(operation.type);

        double decimalOns = operation.ons - (int) operation.ons;
        if (decimalOns == 0)
            edtEditOns.setText((int) operation.ons + "");
        else
            edtEditOns.setText(operation.ons + "");

        double decimalDahanBast = operation.dahan_bast - (int) operation.dahan_bast;
        if (decimalDahanBast == 0)
            edtEditDahanbast.setText((int) operation.dahan_bast + "");
        else
            edtEditDahanbast.setText(operation.dahan_bast + "");

        double decimalAyar = operation.ayar - (int) operation.ayar;
        if (decimalAyar == 0)
            edtEditAyar.setText((int) operation.ayar + "");
        else
            edtEditAyar.setText(operation.ayar + "");

        double decimalNokhodu = operation.nokhodoo - (int) operation.nokhodoo;
        if (decimalNokhodu == 0)
            edtEditNokhodoo.setText((int) operation.nokhodoo + "");
        else
            edtEditNokhodoo.setText(operation.nokhodoo + "");

        double decimalKejoo = operation.kejoo - (int) operation.kejoo;
        if (decimalKejoo == 0)
            edtEditKejoo.setText((int) operation.kejoo + "");
        else
            edtEditKejoo.setText(operation.kejoo + "");

        edtEditDate.setText(operation.op_date);
        edtEditDesc.setText(operation.description);

        btnEditNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnEditYes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {

                        String seller = edtEditSeller.getText().toString();
                        String type = edtEditType.getText().toString();
                        String ons = edtEditOns.getText().toString();
                        String dahan = edtEditDahanbast.getText().toString();
                        String ayar = edtEditAyar.getText().toString();
                        String nokhodoo = edtEditNokhodoo.getText().toString();
                        String kejoo = edtEditKejoo.getText().toString();
                        String op_date = edtEditDate.getText().toString();
                        String description = edtEditDesc.getText().toString();

                        ArrayList<NameValuePair> params = new ArrayList<>();
                        params.add(new BasicNameValuePair("code", MApplication.CODE));
                        //params.add(new BasicNameValuePair("year", MApplication.YEAR));
                        params.add(new BasicNameValuePair("id", operation.id + ""));
                        params.add(new BasicNameValuePair("store_data_id", operation.store_data_id + ""));
                        params.add(new BasicNameValuePair("seller_name", seller));
                        params.add(new BasicNameValuePair("type", type));
                        params.add(new BasicNameValuePair("ons", ons));
                        params.add(new BasicNameValuePair("dahan_bast", dahan));
                        params.add(new BasicNameValuePair("ayar", ayar));
                        params.add(new BasicNameValuePair("nokhodoo", nokhodoo));
                        params.add(new BasicNameValuePair("kejoo", kejoo));
                        params.add(new BasicNameValuePair("op_date", op_date));
                        params.add(new BasicNameValuePair("description", description));

                        final String result = Commands.editOpData(params);

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                if (result.equals("true")) {
                                    StyleableToast.makeText(MApplication.context, "با موفقیت انجام شد", Toast.LENGTH_SHORT, R.style.success).show();
                                    OperationActivity.aloowToRefresh = true;
                                    finish();
                                } else
                                    StyleableToast.makeText(MApplication.context, "خطا در انجام عملیات", Toast.LENGTH_SHORT, R.style.error).show();
                            }
                        });
                    }
                });
                thread.start();
            }
        });
    }
}
