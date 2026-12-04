package tn.fsegt.annuaireexperts;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final Context ctx;
    private final ArrayList<Expert> items;

    public ExpertAdapter(Context c, ArrayList<Expert> data) {
        super(c, R.layout.item_expert, data);
        this.ctx = c;
        this.items = data;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(ctx)
                    .inflate(R.layout.item_expert, parent, false);
        }
        Expert e = items.get(position);
        ImageView icone = convertView.findViewById(R.id.imgIcone);
        TextView nom = convertView.findViewById(R.id.txtNom);
        TextView spec = convertView.findViewById(R.id.txtSpecialite);
        TextView tarif = convertView.findViewById(R.id.txtTarif);
        View pastille = convertView.findViewById(R.id.pastille);

        icone.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        spec.setText(e.getSpecialite());
        tarif.setText(String.format("%.0f DT/h", e.getTarifHoraire()));
        pastille.setBackgroundColor(e.isEstDisponible() ?
                Color.parseColor("#4CAF50") : Color.parseColor("#F44336"));

        // n3awed el style default
        convertView.setBackgroundColor(Color.TRANSPARENT);
        tarif.setTextColor(Color.parseColor("#2E7D32"));
        tarif.setPaintFlags(tarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));

        // conditions
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return convertView;
    }
}