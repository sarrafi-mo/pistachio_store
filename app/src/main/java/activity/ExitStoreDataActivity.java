package activity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.muddzdev.styleabletoast.StyleableToast;
import com.shawnlin.numberpicker.NumberPicker;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;

import project.Arrays;
import project.Commands;
import project.MApplication;
import project.Object;

public class ExitStoreDataActivity extends AppCompatActivity {

    Handler handler = new Handler();

    Object.Store store;

    String day = "15";
    String month = "6";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exit_store_data);

        ExitStoreDataActivity.this.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        Bundle bundle = getIntent().getExtras();
        int id = bundle.getInt("id");

        for (Object.Store s : Arrays.storeData) {
            if (s.id == id)
                store = s;
        }

        TextView txtSellerExitData = findViewById(R.id.txtSellerExitData);
        TextView txtTypeExitData = findViewById(R.id.txtTypeExitData);
        TextView txtWeightExitData = findViewById(R.id.txtWeightExitData);
        TextView txtNakhalesExitData = findViewById(R.id.txtNakhalesExitData);
        TextView txtNumberExitData = findViewById(R.id.txtNumberExitData);
        TextView txtOnsExitData = findViewById(R.id.txtOnsExitData);
        TextView txtdahanBastExitData = findViewById(R.id.txtdahanBastExitData);
        TextView txtNokhoduExitData = findViewById(R.id.txtNokhoduExitData);
        TextView txtKejooExitData = findViewById(R.id.txtKejooExitData);
        TextView txtAyarExitData = findViewById(R.id.txtAyarExitData);
        TextView txtEntryDateExitData = findViewById(R.id.txtEntryDateExitData);

        Button btnExitDataDo = findViewById(R.id.btnExitDataDo);

        final CheckBox checkboxExitDataNotComplete = findViewById(R.id.checkboxExitDataNotComplete);
        final EditText edtDescExitData = findViewById(R.id.edtDescExitData);
        final EditText edtExitDataWeight = findViewById(R.id.edtExitDataWeight);
        final EditText edtExitDataNakhales = findViewById(R.id.edtExitDataNakhales);
        final EditText edtExitDataNumber = findViewById(R.id.edtExitDataNumber);

        final ViewGroup layoutWNExitData = findViewById(R.id.layoutWNExitData);
        NumberPicker npDayExitData = findViewById(R.id.npDayExitData);
        NumberPicker npMonthExitData = findViewById(R.id.npMonthExitData);
        final EditText edtYearExitData = findViewById(R.id.edtYearExitData);

        txtSellerExitData.setText(store.seller_name);
        txtTypeExitData.setText(store.type);
        txtNumberExitData.setText(store.number + "");

        double decimalWeight = store.weight - (int) store.weight;
        if (decimalWeight == 0)
            txtWeightExitData.setText((int) store.weight + " Kg ");
        else
            txtWeightExitData.setText(store.weight + " Kg ");

        double decimalNakhales = store.nakhales - (int) store.nakhales;
        if (decimalNakhales == 0)
            txtNakhalesExitData.setText((int) store.nakhales + " Kg ");
        else
            txtNakhalesExitData.setText(store.nakhales + " Kg ");

        double decimalOns = store.ons - (int) store.ons;
        if (decimalOns == 0)
            txtOnsExitData.setText((int) store.ons + "");
        else
            txtOnsExitData.setText(store.ons + "");

        double decimalDahanBast = store.dahan_bast - (int) store.dahan_bast;
        if (decimalDahanBast == 0)
            txtdahanBastExitData.setText((int) store.dahan_bast + " % ");
        else
            txtdahanBastExitData.setText(store.dahan_bast + " % ");

        double decimalNokhodu = store.nokhodoo - (int) store.nokhodoo;
        if (decimalNokhodu == 0)
            txtNokhoduExitData.setText((int) store.nokhodoo + " % ");
        else
            txtNokhoduExitData.setText(store.nokhodoo + " % ");

        double decimalKejoo = store.kejoo - (int) store.kejoo;
        if (decimalKejoo == 0)
            txtKejooExitData.setText((int) store.kejoo + " % ");
        else
            txtKejooExitData.setText(store.kejoo + " % ");

        double decimalAyar = store.ayar - (int) store.ayar;
        if (decimalAyar == 0)
            txtAyarExitData.setText((int) store.ayar + " g ");
        else
            txtAyarExitData.setText(store.ayar + " g ");

        txtEntryDateExitData.setText(store.entry_date);

        layoutWNExitData.setVisibility(View.GONE);

        if (store.nakhales == 0) {
            edtExitDataNakhales.setEnabled(false);
            edtExitDataNakhales.setText("0");
        }

        checkboxExitDataNotComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkboxExitDataNotComplete.isChecked())
                    layoutWNExitData.setVisibility(View.VISIBLE);
                else
                    layoutWNExitData.setVisibility(View.GONE);
            }
        });

        btnExitDataDo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {

                        String date = edtYearExitData.getText().toString() + "/" + month + "/" + day;

                        String desc = edtDescExitData.getText().toString();

                        ArrayList<NameValuePair> params = new ArrayList<>();
                        params.add(new BasicNameValuePair("code", MApplication.CODE));
                        //params.add(new BasicNameValuePair("year", MApplication.YEAR));
                        params.add(new BasicNameValuePair("id", store.id + ""));
                        params.add(new BasicNameValuePair("seller_name", store.seller_name));
                        params.add(new BasicNameValuePair("type", store.type));
                        params.add(new BasicNameValuePair("weight", store.weight + ""));
                        params.add(new BasicNameValuePair("nakhales", store.nakhales + ""));
                        params.add(new BasicNameValuePair("number", store.number + ""));
                        params.add(new BasicNameValuePair("ons", store.ons + ""));
                        params.add(new BasicNameValuePair("dahan_bast", store.dahan_bast + ""));
                        params.add(new BasicNameValuePair("nokhodoo", store.nokhodoo + ""));
                        params.add(new BasicNameValuePair("kejoo", store.kejoo + ""));
                        params.add(new BasicNameValuePair("ayar", store.ayar + ""));
                        params.add(new BasicNameValuePair("entry_date", store.entry_date));
                        params.add(new BasicNameValuePair("op_date", date));
                        params.add(new BasicNameValuePair("description", desc));

                        final String result;

                        if (checkboxExitDataNotComplete.isChecked()) {
                            String newWeight = edtExitDataWeight.getText().toString();
                            String newNakhales = edtExitDataNakhales.getText().toString();
                            String newNumber = edtExitDataNumber.getText().toString();
                            params.add(new BasicNameValuePair("new_weight", newWeight));
                            params.add(new BasicNameValuePair("new_nakhales", newNakhales));
                            params.add(new BasicNameValuePair("new_number", newNumber));
                            result = Commands.exitDataNotComplete(params);
                        } else {
                            result = Commands.exitDataComplete(params);
                        }

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                if (result.equals("true")) {
                                    StyleableToast.makeText(MApplication.context, "با موفقیت انجام شد", Toast.LENGTH_SHORT, R.style.success).show();
                                    MainActivity.aloowToRefresh = true;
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

        String[] dayData = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11"
                , "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24"
                , "25", "26", "27", "28", "29", "30", "31"};
        npDayExitData.setMinValue(1);
        npDayExitData.setMaxValue(dayData.length);
        npDayExitData.setDisplayedValues(dayData);
        npDayExitData.setValue(15);

        String[] monthData = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        npMonthExitData.setMinValue(1);
        npMonthExitData.setMaxValue(monthData.length);
        npMonthExitData.setDisplayedValues(monthData);
        npMonthExitData.setValue(6);

        npDayExitData.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                if (newVal < 10)
                    day = "0" + newVal;
                else
                    day = newVal + "";
            }
        });

        npMonthExitData.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                if (newVal < 10)
                month = "0" + newVal;
                else
                month = newVal + "";
            }
        });

    }
}
