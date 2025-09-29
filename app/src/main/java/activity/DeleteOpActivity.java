package activity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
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

public class DeleteOpActivity extends AppCompatActivity {

    Handler handler = new Handler();

    Object.Operation operation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_op);

        Bundle bundle = getIntent().getExtras();
        int id = bundle.getInt("id");

        for (Object.Operation op : Arrays.operationsData) {
            if (op.id == id)
                operation = op;
        }

        TextView txtDeleteSeller = findViewById(R.id.txtDeleteSeller);
        TextView txtDeleteType = findViewById(R.id.txtDeleteType);
        TextView txtDeleteNumber = findViewById(R.id.txtDeleteNumber);
        TextView txtDeleteWeight = findViewById(R.id.txtDeleteWeight);
        TextView txtDeleteNakhales = findViewById(R.id.txtDeleteNakhales);
        TextView txtDeleteOns = findViewById(R.id.txtDeleteOns);
        Button btnDeleteYes = findViewById(R.id.btnDeleteYes);
        Button btnDeleteNo = findViewById(R.id.btnDeleteNo);

        txtDeleteSeller.setText(operation.seller_name);
        txtDeleteType.setText(operation.type);
        txtDeleteNumber.setText(operation.number + "");

        double decimalWeight = operation.weight - (int) operation.weight;
        if (decimalWeight == 0)
            txtDeleteWeight.setText((int) operation.weight + " Kg ");
        else
            txtDeleteWeight.setText(operation.weight + " Kg ");

        double decimalNakhales = operation.nakhales - (int) operation.nakhales;
        if (decimalNakhales == 0)
            txtDeleteNakhales.setText((int) operation.nakhales + " Kg ");
        else
            txtDeleteNakhales.setText(operation.nakhales + " Kg ");

        double decimalOns = operation.ons - (int) operation.ons;
        if (decimalOns == 0)
            txtDeleteOns.setText((int) operation.ons + "");
        else
            txtDeleteOns.setText(operation.ons + "");

        btnDeleteNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnDeleteYes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {

                        ArrayList<NameValuePair> params = new ArrayList<>();
                        params.add(new BasicNameValuePair("code", MApplication.CODE));
                        //params.add(new BasicNameValuePair("year", MApplication.YEAR));
                        params.add(new BasicNameValuePair("id", operation.id + ""));
                        params.add(new BasicNameValuePair("store_data_id", operation.store_data_id + ""));
                        params.add(new BasicNameValuePair("seller_name", operation.seller_name));
                        params.add(new BasicNameValuePair("type", operation.type));
                        params.add(new BasicNameValuePair("entry_exit", operation.entry_exit));
                        params.add(new BasicNameValuePair("weight", operation.weight + ""));
                        params.add(new BasicNameValuePair("nakhales", operation.nakhales + ""));
                        params.add(new BasicNameValuePair("number", operation.number + ""));

                        final String result = Commands.deleteOpData(params);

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
