package adapter;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

import activity.DeleteOpActivity;
import activity.EditOpActivity;
import activity.R;
import project.MApplication;
import project.Object;


public class AdapterOperationData extends ArrayAdapter<Object.Operation> {

    public static int p;

    public AdapterOperationData(ArrayList<Object.Operation> array) {
        super(MApplication.context, R.layout.adapter_op_info, array);
        p = -1;
    }

    private static class ViewHolder {

        public ImageView imgEnterExitOp;
        public TextView txtDateOp;
        public ViewGroup layoutOp;
        public TextView txtSellerOp;
        public TextView txtTypeOp;
        public TextView txtWeightOp;
        public TextView txtNakhalesOp;
        public TextView txtNumberOp;
        public TextView txtOnsOp;
        public TextView txtdahanBastOp;
        public TextView txtNokhoduOp;
        public TextView txtKejooOp;
        public TextView txtAyarOp;
        public TextView txtDescOp;
        public ViewGroup layoutButtonsOp;
        public Button btnEditOp;
        public Button btnDeleteOp;

        public ViewHolder(View view) {
            imgEnterExitOp = view.findViewById(R.id.imgEnterExitOp);
            layoutOp = view.findViewById(R.id.layoutOp);
            layoutButtonsOp = view.findViewById(R.id.layoutButtonsOp);
            txtSellerOp = view.findViewById(R.id.txtSellerOp);
            txtTypeOp = view.findViewById(R.id.txtTypeOp);
            txtWeightOp = view.findViewById(R.id.txtWeightOp);
            txtNakhalesOp = view.findViewById(R.id.txtNakhalesOp);
            txtNumberOp = view.findViewById(R.id.txtNumberOp);
            txtOnsOp = view.findViewById(R.id.txtOnsOp);
            txtdahanBastOp = view.findViewById(R.id.txtdahanBastOp);
            txtNokhoduOp = view.findViewById(R.id.txtNokhoduOp);
            txtKejooOp = view.findViewById(R.id.txtKejooOp);
            txtAyarOp = view.findViewById(R.id.txtAyarOp);
            txtDateOp = view.findViewById(R.id.txtDateOp);
            txtDescOp = view.findViewById(R.id.txtDescOp);
            btnEditOp = view.findViewById(R.id.btnEditOp);
            btnDeleteOp = view.findViewById(R.id.btnDeleteOp);
        }

        public void fill(final ArrayAdapter<Object.Operation> adapter, final Object.Operation item, final int position) {

            if (MApplication.OFFLINE_MODE_ENABLE) {
                btnEditOp.setEnabled(false);
                btnDeleteOp.setEnabled(false);
                btnEditOp.setBackgroundColor(Color.parseColor("#B9FFECB3"));
                btnDeleteOp.setBackgroundColor(Color.parseColor("#B9FFECB3"));
                btnEditOp.setTextColor(Color.parseColor("#44000000"));
                btnDeleteOp.setTextColor(Color.parseColor("#44000000"));
            }

            txtSellerOp.setText(item.seller_name);
            txtTypeOp.setText(item.type);
            txtNumberOp.setText(item.number + "");

            double decimalWeight = item.weight - (int) item.weight;
            if (decimalWeight == 0)
                txtWeightOp.setText((int) item.weight + " Kg ");
            else
                txtWeightOp.setText(item.weight + " Kg ");

            double decimalNakhales = item.nakhales - (int) item.nakhales;
            if (decimalNakhales == 0)
                txtNakhalesOp.setText((int) item.nakhales + " Kg ");
            else
                txtNakhalesOp.setText(item.nakhales + " Kg ");

            double decimalOns = item.ons - (int) item.ons;
            if (decimalOns == 0)
                txtOnsOp.setText((int) item.ons + "");
            else
                txtOnsOp.setText(item.ons + "");

            double decimalDahanBast = item.dahan_bast - (int) item.dahan_bast;
            if (decimalDahanBast == 0)
                txtdahanBastOp.setText((int) item.dahan_bast + " % ");
            else
                txtdahanBastOp.setText(item.dahan_bast + " % ");

            double decimalNokhodu = item.nokhodoo - (int) item.nokhodoo;
            if (decimalNokhodu == 0)
                txtNokhoduOp.setText((int) item.nokhodoo + " % ");
            else
                txtNokhoduOp.setText(item.nokhodoo + " % ");

            double decimalKejoo = item.kejoo - (int) item.kejoo;
            if (decimalKejoo == 0)
                txtKejooOp.setText((int) item.kejoo + " % ");
            else
                txtKejooOp.setText(item.kejoo + " % ");

            double decimalAyar = item.ayar - (int) item.ayar;
            if (decimalAyar == 0)
                txtAyarOp.setText((int) item.ayar + " g ");
            else
                txtAyarOp.setText(item.ayar + " g ");

            txtDateOp.setText(item.op_date);
            txtDescOp.setText(item.description);
            layoutOp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (layoutButtonsOp.getVisibility() == View.GONE) {
                        layoutButtonsOp.setVisibility(View.VISIBLE);
                        p = position;
                    } else {
                        layoutButtonsOp.setVisibility(View.GONE);
                        p = -1;
                    }
                }
            });

            txtOnsOp.setTextColor(Color.parseColor(item.onsTextColor));
            txtOnsOp.setBackgroundColor(Color.parseColor(item.onsBgColor));

            if (position == p) {
                layoutButtonsOp.setVisibility(View.VISIBLE);
            } else {
                layoutButtonsOp.setVisibility(View.GONE);
            }

            String mode = item.entry_exit;
            if (mode.equals("entery")) {
                layoutOp.setBackground(ContextCompat.getDrawable(MApplication.context, R.drawable.op_entry_data));
                imgEnterExitOp.setImageResource(R.mipmap.enter);
                txtDateOp.setBackground(ContextCompat.getDrawable(MApplication.context, R.drawable.date_entry_bg));
                btnEditOp.setVisibility(View.VISIBLE);

            } else if (mode.equals("exit")) {
                layoutOp.setBackground(ContextCompat.getDrawable(MApplication.context, R.drawable.op_exit_data));
                imgEnterExitOp.setImageResource(R.mipmap.exit);
                txtDateOp.setBackground(ContextCompat.getDrawable(MApplication.context, R.drawable.date_exit_bg));
                btnEditOp.setVisibility(View.GONE);
            }

            btnDeleteOp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MApplication.currentActivity, DeleteOpActivity.class);
                    intent.putExtra("id", item.id);
                    MApplication.currentActivity.startActivity(intent);
                }
            });

            btnEditOp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MApplication.currentActivity, EditOpActivity.class);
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
        Object.Operation item = getItem(position);
        if (convertView == null) {
            convertView = MApplication.inflater.inflate(R.layout.adapter_op_info, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.fill(this, item, position);
        return convertView;
    }
}
