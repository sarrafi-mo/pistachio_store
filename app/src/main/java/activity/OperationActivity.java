package activity;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.muddzdev.styleabletoast.StyleableToast;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import adapter.AdapterOperationData;
import project.Arrays;
import project.Commands;
import project.MApplication;
import project.Object;

public class OperationActivity extends AppCompatActivity {

    String defaultSpinner;

    public static AdapterOperationData adapterOperationData;
    ListView lstOperation;

    Handler handler = new Handler();

    public static boolean aloowToRefresh = false;

    ImageView imgBackupOp;

    @Override
    protected void onResume() {
        super.onResume();
        if (aloowToRefresh) {
            readOpData();
            aloowToRefresh = false;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_operation);

        OperationActivity.this.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        MApplication.currentActivity = this;

        final ArrayList<Object.Operation> searchArray = new ArrayList();

        Spinner spinnerSearchOp = findViewById(R.id.spinnerSearchOp);
        final EditText edtSearchOp = findViewById(R.id.edtSearchOp);
        final SwipeRefreshLayout swipeToRefreshOp = findViewById(R.id.swipeToRefreshOp);
        lstOperation = findViewById(R.id.lstOperation);
        ImageView imgBackOp = findViewById(R.id.imgBackOp);
        imgBackupOp = findViewById(R.id.imgBackupOp);
        final ViewGroup layoutLoaderOp = findViewById(R.id.layoutLoaderOp);
        ViewGroup layoutMsgOfflineOp = findViewById(R.id.layoutMsgOfflineOp);

        layoutLoaderOp.setVisibility(View.GONE);

        defaultSpinner = "نام فروشنده";
        ArrayAdapter<String> adapter;
        adapter = new ArrayAdapter<>(OperationActivity.this, R.layout.spinner_search_item, Arrays.spinnerSearchOp);
        spinnerSearchOp.setAdapter(adapter);
        spinnerSearchOp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                defaultSpinner = parentView.getItemAtPosition(position).toString();
                edtSearchOp.setText("");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
            }
        });

        edtSearchOp.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                searchArray.clear();

                for (int i = 0; i < Arrays.operationsData.size(); i++) {

                    Arrays.operationsData.get(i).onsBgColor = "#00000000";
                    Arrays.operationsData.get(i).onsTextColor = "#B4000000";

                    if (defaultSpinner.equals("نام فروشنده")) {
                        if (Arrays.operationsData.get(i).seller_name.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("نوع پسته")) {
                        if (Arrays.operationsData.get(i).type.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("وزن ناخالص")) {
                        String nakhales = Arrays.operationsData.get(i).nakhales + "";
                        if (nakhales.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("وزن خالص")) {
                        String weight = Arrays.operationsData.get(i).weight + "";
                        if (weight.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("تعداد")) {
                        String number = Arrays.operationsData.get(i).number + "";
                        if (number.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("انس")) {
                        String ons = Arrays.operationsData.get(i).ons + "";
                        if (ons.contains(s.toString())) {
                            Arrays.operationsData.get(i).onsBgColor = "#FF00796B";
                            Arrays.operationsData.get(i).onsTextColor = "#FFFFFFFF";
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("درصد دهن بست")) {
                        String dahan_bast = Arrays.operationsData.get(i).dahan_bast + "";
                        if (dahan_bast.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("درصد نخودو")) {
                        String nokhodoo = Arrays.operationsData.get(i).nokhodoo + "";
                        if (nokhodoo.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("درصد کجو")) {
                        String kejoo = Arrays.operationsData.get(i).kejoo + "";
                        if (kejoo.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("عیار")) {
                        String ayar = Arrays.operationsData.get(i).ayar + "";
                        if (ayar.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("تاریخ")) {
                        if (Arrays.operationsData.get(i).op_date.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    } else if (defaultSpinner.equals("توضیحات")) {
                        if (Arrays.operationsData.get(i).description.contains(s.toString())) {
                            searchArray.add(Arrays.operationsData.get(i));
                        }
                    }
                }

                AdapterOperationData adapterOperationData = new AdapterOperationData(searchArray);
                lstOperation.setAdapter(adapterOperationData);
                adapterOperationData.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        adapterOperationData = new AdapterOperationData(Arrays.operationsData);

        if (MApplication.OFFLINE_MODE_ENABLE) {
            swipeToRefreshOp.setEnabled(false);
            imgBackupOp.setVisibility(View.GONE);
            layoutMsgOfflineOp.setVisibility(View.VISIBLE);
            readOpDataFromHard();
        } else {
            readOpData();
        }

        swipeToRefreshOp.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                readOpData();
                swipeToRefreshOp.setRefreshing(false);
            }
        });

        imgBackOp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        imgBackupOp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!new File(MApplication.DIR_APP).exists())
                    new File(MApplication.DIR_APP).mkdirs();

                imgBackupOp.setVisibility(View.GONE);
                layoutLoaderOp.setVisibility(View.VISIBLE);

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        saveData();
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                layoutLoaderOp.setVisibility(View.GONE);
                                imgBackupOp.setVisibility(View.VISIBLE);
                                StyleableToast.makeText(OperationActivity.this, "با موفقیت انجام شد", Toast.LENGTH_SHORT, R.style.success).show();
                            }
                        }, 2000);
                    }
                });
                thread.start();
            }
        });
    }

    private void readOpDataFromHard() {
        ObjectInputStream inputStream = null;
        try {
            String fileName = MApplication.DIR_APP + "/backup2.pistachio";
            inputStream = new ObjectInputStream(new FileInputStream(fileName));

            int count = inputStream.readInt();

            Arrays.operationsData.clear();

            for (int i = 0; i < count; i++) {
                Object.Operation operation = new Object.Operation();
                operation.id = inputStream.readInt();
                operation.store_data_id = inputStream.readInt();
                operation.seller_name = inputStream.readUTF();
                operation.type = inputStream.readUTF();
                operation.weight = inputStream.readDouble();
                operation.nakhales = inputStream.readDouble();
                operation.number = inputStream.readInt();
                operation.ons = inputStream.readDouble();
                operation.onsBgColor = inputStream.readUTF();
                operation.onsTextColor = inputStream.readUTF();
                operation.dahan_bast = inputStream.readDouble();
                operation.nokhodoo = inputStream.readDouble();
                operation.kejoo = inputStream.readDouble();
                operation.ayar = inputStream.readDouble();
                operation.entry_exit = inputStream.readUTF();
                operation.op_date = inputStream.readUTF();
                operation.description = inputStream.readUTF();

                Arrays.operationsData.add(operation);
            }

            lstOperation.setAdapter(adapterOperationData);
            adapterOperationData.notifyDataSetChanged();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void saveData() {
        ObjectOutputStream outputStream = null;
        try {
            if (new File(MApplication.DIR_APP + "/backup2.pistachio").exists()) {
                new File(MApplication.DIR_APP + "/backup2.pistachio").delete();
            }
            String fileName = MApplication.DIR_APP + "/backup2.pistachio";
            outputStream = new ObjectOutputStream(new FileOutputStream(fileName));

            outputStream.writeInt(Arrays.operationsData.size());

            for (Object.Operation operation : Arrays.operationsData) {
                outputStream.writeInt(operation.id);
                outputStream.writeInt(operation.store_data_id);
                outputStream.writeUTF(operation.seller_name);
                outputStream.writeUTF(operation.type);
                outputStream.writeDouble(operation.weight);
                outputStream.writeDouble(operation.nakhales);
                outputStream.writeInt(operation.number);
                outputStream.writeDouble(operation.ons);
                outputStream.writeUTF(operation.onsBgColor);
                outputStream.writeUTF(operation.onsTextColor);
                outputStream.writeDouble(operation.dahan_bast);
                outputStream.writeDouble(operation.nokhodoo);
                outputStream.writeDouble(operation.kejoo);
                outputStream.writeDouble(operation.ayar);
                outputStream.writeUTF(operation.entry_exit);
                outputStream.writeUTF(operation.op_date);
                outputStream.writeUTF(operation.description);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                outputStream.flush();
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void readOpData() {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                ArrayList<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("code", MApplication.CODE));
                //params.add(new BasicNameValuePair("year", MApplication.YEAR));
                Commands.readOperationData(params);
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lstOperation.setAdapter(adapterOperationData);
                        adapterOperationData.notifyDataSetChanged();
                        if (Arrays.operationsData.size() == 0)
                            imgBackupOp.setVisibility(View.GONE);
                        else
                            imgBackupOp.setVisibility(View.VISIBLE);
                    }
                });
            }
        });
        thread.start();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        MainActivity.aloowToRefresh = true;
    }
}
