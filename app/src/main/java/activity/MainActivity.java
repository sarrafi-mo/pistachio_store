package activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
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

import adapter.AdapterStoreData;
import project.Arrays;
import project.Commands;
import project.MApplication;
import project.Object;

public class MainActivity extends AppCompatActivity {

    String defaultSpinner;

    public static AdapterStoreData adapterStoreData;
    ListView lstStoreData;

    Handler handler = new Handler();

    public static boolean aloowToRefresh = false;

    ImageView imgBackup;

    @Override
    protected void onResume() {
        super.onResume();
        if (!MApplication.OFFLINE_MODE_ENABLE && aloowToRefresh) {
            readStoreData();
            aloowToRefresh = false;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MainActivity.this.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        MApplication.currentActivity = this;

        final ArrayList<Object.Store> searchArray = new ArrayList();

        final Spinner spinnerSearchData = findViewById(R.id.spinnerSearchData);
        final EditText edtSearchData = findViewById(R.id.edtSearchData);
        lstStoreData = findViewById(R.id.lstStoreData);
        final SwipeRefreshLayout swipeToRefreshData = findViewById(R.id.swipeToRefreshData);
        Button btnNewEntry = findViewById(R.id.btnNewEntry);
        Button btnOperationHistory = findViewById(R.id.btnOperationHistory);
        imgBackup = findViewById(R.id.imgBackup);
        final ViewGroup layoutLoaderStore = findViewById(R.id.layoutLoaderStore);
        ViewGroup layoutMsgOfflineStore = findViewById(R.id.layoutMsgOfflineStore);
        ImageView imgSetting = findViewById(R.id.imgSetting);

        layoutLoaderStore.setVisibility(View.GONE);

        defaultSpinner = "نام فروشنده";
        ArrayAdapter<String> adapter;
        adapter = new ArrayAdapter<>(MainActivity.this, R.layout.spinner_search_item, Arrays.spinnerSearchDataItems);
        spinnerSearchData.setAdapter(adapter);
        spinnerSearchData.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                defaultSpinner = parentView.getItemAtPosition(position).toString();
                edtSearchData.setText("");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
            }
        });

        edtSearchData.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                searchArray.clear();

                for (int i = 0; i < Arrays.storeData.size(); i++) {

                    Arrays.storeData.get(i).onsBgColor = "#00000000";
                    Arrays.storeData.get(i).onsTextColor = "#B4000000";

                    if (defaultSpinner.equals("نام فروشنده")) {
                        if (Arrays.storeData.get(i).seller_name.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("نوع پسته")) {
                        if (Arrays.storeData.get(i).type.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("وزن ناخالص")) {
                        String nakhales = Arrays.storeData.get(i).nakhales + "";
                        if (nakhales.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("وزن خالص")) {
                        String weight = Arrays.storeData.get(i).weight + "";
                        if (weight.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("تعداد")) {
                        String number = Arrays.storeData.get(i).number + "";
                        if (number.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("انس")) {
                        String ons = Arrays.storeData.get(i).ons + "";
                        if (ons.contains(s.toString())) {
                            Arrays.storeData.get(i).onsBgColor = "#FF00796B";
                            Arrays.storeData.get(i).onsTextColor = "#FFFFFFFF";
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("درصد دهن بست")) {
                        String dahan_bast = Arrays.storeData.get(i).dahan_bast + "";
                        if (dahan_bast.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("درصد نخودو")) {
                        String nokhodoo = Arrays.storeData.get(i).nokhodoo + "";
                        if (nokhodoo.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("درصد کجو")) {
                        String kejoo = Arrays.storeData.get(i).kejoo + "";
                        if (kejoo.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("عیار")) {
                        String ayar = Arrays.storeData.get(i).ayar + "";
                        if (ayar.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    } else if (defaultSpinner.equals("تاریخ ورود")) {
                        if (Arrays.storeData.get(i).entry_date.contains(s.toString())) {
                            searchArray.add(Arrays.storeData.get(i));
                        }
                    }
                }

                AdapterStoreData adapterStoreData = new AdapterStoreData(searchArray);
                lstStoreData.setAdapter(adapterStoreData);
                adapterStoreData.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        adapterStoreData = new AdapterStoreData(Arrays.storeData);

        if (MApplication.OFFLINE_MODE_ENABLE) {
            swipeToRefreshData.setEnabled(false);
            imgBackup.setVisibility(View.GONE);
            btnNewEntry.setEnabled(false);
            layoutMsgOfflineStore.setVisibility(View.VISIBLE);
            readStoreDataFromHard();
            if (!new File(MApplication.DIR_APP + "/backup2.pistachio").exists()) {
                btnOperationHistory.setEnabled(false);
                btnOperationHistory.setText("نسخه پشتیبانی وجود ندارد");
                btnOperationHistory.setTextSize(10);
            }
        } else {
            readStoreData();
        }

        swipeToRefreshData.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                readStoreData();
                edtSearchData.setText("");
                swipeToRefreshData.setRefreshing(false);
            }
        });

        btnNewEntry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, NewEntryActivity.class);
                MainActivity.this.startActivity(intent);
            }
        });

        btnOperationHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, OperationActivity.class);
                MainActivity.this.startActivity(intent);
            }
        });

        imgBackup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!new File(MApplication.DIR_APP).exists())
                    new File(MApplication.DIR_APP).mkdirs();

                imgBackup.setVisibility(View.GONE);
                layoutLoaderStore.setVisibility(View.VISIBLE);

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        saveData();
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                layoutLoaderStore.setVisibility(View.GONE);
                                imgBackup.setVisibility(View.VISIBLE);
                                StyleableToast.makeText(MainActivity.this, "با موفقیت انجام شد", Toast.LENGTH_SHORT, R.style.success).show();
                            }
                        }, 2000);
                    }
                });
                thread.start();
            }
        });

        imgSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ChangePassActivity.class);
                MainActivity.this.startActivity(intent);
            }
        });
    }

    private void readStoreDataFromHard() {
        ObjectInputStream inputStream = null;
        try {
            String fileName = MApplication.DIR_APP + "/backup1.pistachio";
            inputStream = new ObjectInputStream(new FileInputStream(fileName));

            int count = inputStream.readInt();

            Arrays.storeData.clear();

            for (int i = 0; i < count; i++) {
                Object.Store store = new Object.Store();
                store.id = inputStream.readInt();
                store.seller_name = inputStream.readUTF(); //Helper.decryption(inputStream.readUTF());
                store.type = inputStream.readUTF();//Helper.decryption(inputStream.readUTF());
                store.weight = inputStream.readDouble();
                store.nakhales = inputStream.readDouble();
                store.number = inputStream.readInt();
                store.ons = inputStream.readDouble();
                store.onsBgColor = inputStream.readUTF();
                store.onsTextColor = inputStream.readUTF();
                store.dahan_bast = inputStream.readDouble();
                store.nokhodoo = inputStream.readDouble();
                store.kejoo = inputStream.readDouble();
                store.ayar = inputStream.readDouble();
                store.entry_date = inputStream.readUTF();

                Arrays.storeData.add(store);
            }

            lstStoreData.setAdapter(adapterStoreData);
            adapterStoreData.notifyDataSetChanged();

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
            if (new File(MApplication.DIR_APP + "/backup1.pistachio").exists()) {
                new File(MApplication.DIR_APP + "/backup1.pistachio").delete();
            }
            String fileName = MApplication.DIR_APP + "/backup1.pistachio";
            outputStream = new ObjectOutputStream(new FileOutputStream(fileName));

            outputStream.writeInt(Arrays.storeData.size());

            for (Object.Store store : Arrays.storeData) {
                outputStream.writeInt(store.id);
                outputStream.writeUTF(store.seller_name);//(Helper.encryption(store.seller_name));
                outputStream.writeUTF(store.type);//(Helper.encryption(store.type));
                outputStream.writeDouble(store.weight);
                outputStream.writeDouble(store.nakhales);
                outputStream.writeInt(store.number);
                outputStream.writeDouble(store.ons);
                outputStream.writeUTF(store.onsBgColor);
                outputStream.writeUTF(store.onsTextColor);
                outputStream.writeDouble(store.dahan_bast);
                outputStream.writeDouble(store.nokhodoo);
                outputStream.writeDouble(store.kejoo);
                outputStream.writeDouble(store.ayar);
                outputStream.writeUTF(store.entry_date);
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

    private void readStoreData() {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                ArrayList<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("code", MApplication.CODE));
                //params.add(new BasicNameValuePair("year", MApplication.YEAR));
                Commands.readStoreData(params);
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lstStoreData.setAdapter(adapterStoreData);
                        adapterStoreData.notifyDataSetChanged();
                        if (Arrays.storeData.size() == 0)
                            imgBackup.setVisibility(View.GONE);
                        else
                            imgBackup.setVisibility(View.VISIBLE);
                    }
                });
            }
        });
        thread.start();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(MainActivity.this)
                .setTitle("خروج")
                .setMessage("آیا مایل به بستن برنامه هستید؟")
                .setPositiveButton("بله", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        MainActivity.super.onBackPressed();
                    }
                })
                .setNegativeButton("خیر", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .setIcon(R.drawable.ic_warning_black_24dp)
                .show();
    }
}