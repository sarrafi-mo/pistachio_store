package activity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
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

public class NewEntryActivity extends AppCompatActivity {

    String defaultSpinner;

    Handler handler = new Handler();

    String day = "15";
    String month = "06";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_entry);

        NewEntryActivity.this.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        Spinner SpinnerTypeNewEntry = findViewById(R.id.spinnerTypeNewEntry);
        final ViewGroup layoutEtcNewEntry = findViewById(R.id.layoutEtcNewEntry);
        final ProgressBar newEntryLoader = findViewById(R.id.newEntryLoader);
        Button btnSaveNewEntry = findViewById(R.id.btnSaveNewEntry);
        final EditText edtSellerNameNewEntry = findViewById(R.id.edtSellerNameNewEntry);
        final EditText edtEtcNewEntry = findViewById(R.id.edtEtcNewEntry);
        final EditText edtWeightNewEntry = findViewById(R.id.edtWeightNewEntry);
        final EditText edtNakhalesNewEntry = findViewById(R.id.edtNakhalesNewEntry);
        final EditText edtNumberNewEntry = findViewById(R.id.edtNumberNewEntry);
        final EditText edtOnsNewEntry = findViewById(R.id.edtOnsNewEntry);
        final EditText edtDahanBastNewEntry = findViewById(R.id.edtDahanBastNewEntry);
        final EditText edtAyarNewEntry = findViewById(R.id.edtAyarNewEntry);
        final EditText edtNokhoduNewEntry = findViewById(R.id.edtNokhoduNewEntry);
        final EditText edtKejooNewEntry = findViewById(R.id.edtKejooNewEntry);
        final EditText edtDescNewEntry = findViewById(R.id.edtDescNewEntry);
        NumberPicker npDayNewEntry = findViewById(R.id.npDayNewEntry);
        NumberPicker npMonthNewEntry = findViewById(R.id.npMonthNewEntry);
        final EditText edtYearNewEntry = findViewById(R.id.edtYearNewEntry);
        Button btnCancelNewEntry = findViewById(R.id.btnCancelNewEntry);

        defaultSpinner = "احمد آقایی خندان";
        ArrayAdapter<String> adapter;
        adapter = new ArrayAdapter<>(NewEntryActivity.this, R.layout.spinner_type_item, Arrays.SpinnerTypeNewEntry);
        SpinnerTypeNewEntry.setAdapter(adapter);
        SpinnerTypeNewEntry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                defaultSpinner = parentView.getItemAtPosition(position).toString();
                if (defaultSpinner.equals("سایر")) {
                    layoutEtcNewEntry.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
            }
        });

        layoutEtcNewEntry.setVisibility(View.GONE);

        newEntryLoader.setVisibility(View.GONE);

        btnSaveNewEntry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                newEntryLoader.setVisibility(View.VISIBLE);

                final String sellerName = edtSellerNameNewEntry.getText().toString();
                final String type;
                if (defaultSpinner.equals("سایر"))
                    type = edtEtcNewEntry.getText().toString();
                else
                    type = defaultSpinner;
                final String weight = edtWeightNewEntry.getText().toString();
                final String nakhales = edtNakhalesNewEntry.getText().toString();
                final String number = edtNumberNewEntry.getText().toString();
                final String ons = edtOnsNewEntry.getText().toString();
                final String dahanBast = edtDahanBastNewEntry.getText().toString();
                final String ayar = edtAyarNewEntry.getText().toString();
                final String nokhodu = edtNokhoduNewEntry.getText().toString();
                final String kejoo = edtKejooNewEntry.getText().toString();
                final String desc = edtDescNewEntry.getText().toString();
                final String date = edtYearNewEntry.getText().toString() + "/" + month + "/" + day;

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        ArrayList<NameValuePair> params = new ArrayList<>();
                        params.add(new BasicNameValuePair("code", MApplication.CODE));
                        //params.add(new BasicNameValuePair("year", MApplication.YEAR));
                        params.add(new BasicNameValuePair("seller_name", sellerName));
                        params.add(new BasicNameValuePair("type", type));
                        params.add(new BasicNameValuePair("weight", weight));
                        params.add(new BasicNameValuePair("nakhales", nakhales));
                        params.add(new BasicNameValuePair("number", number));
                        params.add(new BasicNameValuePair("ons", ons));
                        params.add(new BasicNameValuePair("dahan_bast", dahanBast));
                        params.add(new BasicNameValuePair("nokhodoo", nokhodu));
                        params.add(new BasicNameValuePair("kejoo", kejoo));
                        params.add(new BasicNameValuePair("ayar", ayar));
                        params.add(new BasicNameValuePair("entry_date", date));
                        params.add(new BasicNameValuePair("description", desc));

                        final String result = Commands.newEntry(params);

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                if (result.equals("true")) {
                                    StyleableToast.makeText(NewEntryActivity.this, "با موفقیت انجام شد", Toast.LENGTH_SHORT, R.style.success).show();
                                    MainActivity.aloowToRefresh = true;
                                    newEntryLoader.setVisibility(View.GONE);
                                    finish();
                                } else {
                                    StyleableToast.makeText(NewEntryActivity.this, "خطا در انجام عملیات", Toast.LENGTH_SHORT, R.style.error).show();
                                    newEntryLoader.setVisibility(View.GONE);
                                }
                            }
                        });
                    }
                });
                thread.start();
            }
        });

        btnCancelNewEntry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        String[] dayData = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11"
                , "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24"
                , "25", "26", "27", "28", "29", "30", "31"};
        npDayNewEntry.setMinValue(1);
        npDayNewEntry.setMaxValue(dayData.length);
        npDayNewEntry.setDisplayedValues(dayData);
        npDayNewEntry.setValue(15);

        String[] monthData = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        npMonthNewEntry.setMinValue(1);
        npMonthNewEntry.setMaxValue(monthData.length);
        npMonthNewEntry.setDisplayedValues(monthData);
        npMonthNewEntry.setValue(6);

        npDayNewEntry.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                if (newVal < 10)
                    day = "0" + newVal;
                else
                    day = newVal + "";
            }
        });

        npMonthNewEntry.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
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
