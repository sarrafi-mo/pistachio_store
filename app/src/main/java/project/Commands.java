package project;

import org.apache.http.NameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Commands {

    //private static String ip = "http://192.168.1.166/store/";
    private static String ip = "http://pistachio-store.ir/store/";

    private static String showStoreData = ip + "show_store_data.php";
    private static String newEntry = ip + "new_entry.php";
    private static String showOpData = ip + "show_op_data.php";

    private static String exitDataComplete = ip + "exit_data_complete.php";
    private static String exitDataNotComplete = ip + "exit_data_not_complete.php";

    private static String deleteOpData = ip + "delete_op_data.php";
    private static String editOpData = ip + "edit_op_data.php";


    public static void readStoreData(ArrayList<NameValuePair> params) {
        String storeData = Webservice.readUrl(showStoreData, params);
        if (storeData != null) {
            try {
                Arrays.storeData.clear();
                JSONArray jsonArray = new JSONArray(storeData);
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject object = jsonArray.getJSONObject(i);
                    Object.Store store = new Object.Store();
                    store.id = object.getInt("id");
                    store.seller_name = object.getString("seller_name");
                    store.type = object.getString("type");
                    store.weight = object.getDouble("weight");
                    store.nakhales = object.getDouble("nakhales");
                    store.number = object.getInt("number");
                    store.ons = object.getDouble("ons");
                    store.onsBgColor = "#00000000";
                    store.onsTextColor = "#B4000000";
                    store.dahan_bast = object.getDouble("dahan_bast");
                    store.nokhodoo = object.getDouble("nokhodoo");
                    store.kejoo = object.getDouble("kejoo");
                    store.ayar = object.getDouble("ayar");
                    store.entry_date = object.getString("entry_date");

                    Arrays.storeData.add(store);
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }


    public static String newEntry(ArrayList<NameValuePair> params) {
        String result = Webservice.readUrl(newEntry, params);
        String value = "false";
        if (result != null) {
            try {
                JSONObject jsonObject = new JSONObject(result);
                value = jsonObject.getString("result_operation");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return value;
    }


    public static void readOperationData(ArrayList<NameValuePair> params) {
        String opData = Webservice.readUrl(showOpData, params);
        if (opData != null) {
            try {
                Arrays.operationsData.clear();
                JSONArray jsonArray = new JSONArray(opData);
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject object = jsonArray.getJSONObject(i);
                    Object.Operation operation = new Object.Operation();
                    operation.id = object.getInt("id");
                    operation.store_data_id = object.getInt("store_data_id");
                    operation.seller_name = object.getString("seller_name");
                    operation.type = object.getString("type");
                    operation.weight = object.getDouble("weight");
                    operation.nakhales = object.getDouble("nakhales");
                    operation.number = object.getInt("number");
                    operation.ons = object.getDouble("ons");
                    operation.onsBgColor = "#00000000";
                    operation.onsTextColor = "#B4000000";
                    operation.dahan_bast = object.getDouble("dahan_bast");
                    operation.nokhodoo = object.getDouble("nokhodoo");
                    operation.kejoo = object.getDouble("kejoo");
                    operation.ayar = object.getDouble("ayar");
                    operation.entry_exit = object.getString("entry_exit");
                    operation.op_date = object.getString("op_date");
                    operation.description = object.getString("description");

                    Arrays.operationsData.add(operation);
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }


    public static String exitDataComplete(ArrayList<NameValuePair> params) {
        String result = Webservice.readUrl(exitDataComplete, params);
        String value = "false";
        if (result != null) {
            try {
                JSONObject jsonObject = new JSONObject(result);
                value = jsonObject.getString("result_operation");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return value;
    }


    public static String exitDataNotComplete(ArrayList<NameValuePair> params) {
        String result = Webservice.readUrl(exitDataNotComplete, params);
        String value = "false";
        if (result != null) {
            try {
                JSONObject jsonObject = new JSONObject(result);
                value = jsonObject.getString("result_operation");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return value;
    }


    public static String deleteOpData(ArrayList<NameValuePair> params) {
        String result = Webservice.readUrl(deleteOpData, params);
        String value = "false";
        if (result != null) {
            try {
                JSONObject jsonObject = new JSONObject(result);
                value = jsonObject.getString("result_operation");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return value;
    }


    public static String editOpData(ArrayList<NameValuePair> params) {
        String result = Webservice.readUrl(editOpData, params);
        String value = "false";
        if (result != null) {
            try {
                JSONObject jsonObject = new JSONObject(result);
                value = jsonObject.getString("result_store");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return value;
    }


}
