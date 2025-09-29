package adapter;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

import activity.ExitStoreDataActivity;
import activity.R;
import project.MApplication;
import project.Object;


public class AdapterStoreData extends ArrayAdapter<Object.Store> {

    public static int p;

    public AdapterStoreData(ArrayList<Object.Store> array) {
        super(MApplication.context, R.layout.adapter_store_data, array);
        p = -1;
    }

    private static class ViewHolder {

        public ViewGroup layoutStoreData;
        public ViewGroup layoutOperationStoreData;
        public TextView txtSellerStoreData;
        public TextView txtTypeStoreData;
        public TextView txtWeightStoreData;
        public TextView txtNakhalesStoreData;
        public TextView txtNumberStoreData;
        public TextView txtOnsStoreData;
        public TextView txtdahanBastStoreData;
        public TextView txtNokhoduStoreData;
        public TextView txtKejooStoreData;
        public TextView txtAyarStoreData;
        public TextView txtEntryDateStoreData;
        public Button btnExitStoreData;

        public ViewHolder(View view) {
            layoutStoreData = view.findViewById(R.id.layoutStoreData);
            txtSellerStoreData = view.findViewById(R.id.txtSellerStoreData);
            txtTypeStoreData = view.findViewById(R.id.txtTypeStoreData);
            txtWeightStoreData = view.findViewById(R.id.txtWeightStoreData);
            txtNakhalesStoreData = view.findViewById(R.id.txtNakhalesStoreData);
            txtNumberStoreData = view.findViewById(R.id.txtNumberStoreData);
            txtOnsStoreData = view.findViewById(R.id.txtOnsStoreData);
            txtdahanBastStoreData = view.findViewById(R.id.txtdahanBastStoreData);
            txtNokhoduStoreData = view.findViewById(R.id.txtNokhoduStoreData);
            txtKejooStoreData = view.findViewById(R.id.txtKejooStoreData);
            txtAyarStoreData = view.findViewById(R.id.txtAyarStoreData);
            txtEntryDateStoreData = view.findViewById(R.id.txtEntryDateStoreData);
            layoutOperationStoreData = view.findViewById(R.id.layoutOperationStoreData);
            btnExitStoreData = view.findViewById(R.id.btnExitStoreData);
        }

        public void fill(final ArrayAdapter<Object.Store> adapter, final Object.Store item, final int position) {

            if (MApplication.OFFLINE_MODE_ENABLE) {
                btnExitStoreData.setBackgroundColor(Color.parseColor("#80D32F2F"));
                btnExitStoreData.setEnabled(false);
            }

            txtSellerStoreData.setText(item.seller_name);
            txtTypeStoreData.setText(item.type);
            txtNumberStoreData.setText(item.number + "");

            double decimalWeight = item.weight - (int) item.weight;
            if (decimalWeight == 0)
                txtWeightStoreData.setText((int) item.weight + " Kg ");
            else
                txtWeightStoreData.setText(item.weight + " Kg ");

            double decimalNakhales = item.nakhales - (int) item.nakhales;
            if (decimalNakhales == 0)
                txtNakhalesStoreData.setText((int) item.nakhales + " Kg ");
            else
                txtNakhalesStoreData.setText(item.nakhales + " Kg ");

            double decimalOns = item.ons - (int) item.ons;
            if (decimalOns == 0)
                txtOnsStoreData.setText((int) item.ons + "");
            else
                txtOnsStoreData.setText(item.ons + "");

            double decimalDahanBast = item.dahan_bast - (int) item.dahan_bast;
            if (decimalDahanBast == 0)
                txtdahanBastStoreData.setText((int) item.dahan_bast + " % ");
            else
                txtdahanBastStoreData.setText(item.dahan_bast + " % ");

            double decimalNokhodu = item.nokhodoo - (int) item.nokhodoo;
            if (decimalNokhodu == 0)
                txtNokhoduStoreData.setText((int) item.nokhodoo + " % ");
            else
                txtNokhoduStoreData.setText(item.nokhodoo + " % ");

            double decimalKejoo = item.kejoo - (int) item.kejoo;
            if (decimalKejoo == 0)
                txtKejooStoreData.setText((int) item.kejoo + " % ");
            else
                txtKejooStoreData.setText(item.kejoo + " % ");

            double decimalAyar = item.ayar - (int) item.ayar;
            if (decimalAyar == 0)
                txtAyarStoreData.setText((int) item.ayar + " g ");
            else
                txtAyarStoreData.setText(item.ayar + " g ");

            txtEntryDateStoreData.setText(item.entry_date);
            layoutStoreData.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (layoutOperationStoreData.getVisibility() == View.GONE) {
                        layoutOperationStoreData.setVisibility(View.VISIBLE);
                        p = position;
                    } else {
                        layoutOperationStoreData.setVisibility(View.GONE);
                        p = -1;
                    }
                }
            });

            txtOnsStoreData.setTextColor(Color.parseColor(item.onsTextColor));
            txtOnsStoreData.setBackgroundColor(Color.parseColor(item.onsBgColor));

            if (position == p) {
                layoutOperationStoreData.setVisibility(View.VISIBLE);
            } else {
                layoutOperationStoreData.setVisibility(View.GONE);
            }

            btnExitStoreData.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MApplication.currentActivity, ExitStoreDataActivity.class);
                    intent.putExtra("id", item.id);
                    MApplication.currentActivity.startActivity(intent);
                }
            });
        }
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;
        Object.Store item = getItem(position);
        if (convertView == null) {
            convertView = MApplication.inflater.inflate(R.layout.adapter_store_data, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.fill(this, item, position);
        return convertView;
    }
}
