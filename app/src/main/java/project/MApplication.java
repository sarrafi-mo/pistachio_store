package project;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.view.LayoutInflater;

@SuppressLint({"Registered", "StaticFieldLeak"})
public class MApplication extends Application {

    public static Context context;
    public static Activity currentActivity;
    public static LayoutInflater inflater;
    public static final String CODE = "SDA7KQ2LEN6LMJ0ZGOHM4UYK8ER1QFX";
    //public static String YEAR = "1399";

    public static boolean OFFLINE_MODE_ENABLE;

    public static final String DIR_SDCARD = Environment.getExternalStorageDirectory().getAbsolutePath();
    public static final String DIR_APP = DIR_SDCARD + "/SanjiStore";

    public static SharedPreferences preferences;
    public static SharedPreferences.Editor preferencesEdit;

    public static String defUsername;
    public static String defPassword;

    @SuppressLint("CommitPrefEdits")
    @Override
    public void onCreate() {
        super.onCreate();

        context = getApplicationContext();
        inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        preferences = getSharedPreferences("Info", MODE_PRIVATE);
        preferencesEdit = getSharedPreferences("Info", MODE_PRIVATE).edit();

        defUsername = Helper.encrypt("admin", MApplication.CODE);
        defPassword = Helper.encrypt("1400", MApplication.CODE);
    }
}