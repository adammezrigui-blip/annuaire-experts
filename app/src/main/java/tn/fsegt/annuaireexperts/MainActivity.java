package tn.fsegt.annuaireexperts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private final String PRE = "EA_";   // ← initiales
    private ArrayList<Expert> tous;
    private ArrayList<Expert> affiches;
    private ExpertAdapter adapter;
    private ListView listView;
    private CheckBox checkDispo;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        listView   = findViewById(R.id.listExperts);
        checkDispo = findViewById(R.id.checkDispo);

        tous = DonneesExperts.getExperts();
        affiches = new ArrayList<>(tous);

        // Onjibou ladapter une seule foie
        adapter = new ExpertAdapter(this, affiches);
        listView.setAdapter(adapter);

        // ken ladapter mawjoud me n3mlouch instance jdida
        checkDispo.setOnCheckedChangeListener((v, checked) -> {
            affiches.clear();
            if (checked) {
                for (Expert e : tous) if (e.isEstDisponible()) affiches.add(e);
            } else {
                affiches.addAll(tous);
            }
            adapter.notifyDataSetChanged();
        });

        listView.setOnItemClickListener((parent, view, pos, id) -> {
            Expert e = affiches.get(pos);
            Intent i = new Intent(MainActivity.this, DetailActivity.class);
            i.putExtra(PRE + "EXPERT_NOM", e.getNom());
            i.putExtra(PRE + "EXPERT_SPECIALITE", e.getSpecialite());
            i.putExtra(PRE + "EXPERT_TARIF", e.getTarifHoraire());
            i.putExtra(PRE + "EXPERT_TEL", e.getTelephone());
            i.putExtra(PRE + "EXPERT_EMAIL", e.getEmail());
            i.putExtra(PRE + "EXPERT_LAT", e.getLatitude());
            i.putExtra(PRE + "EXPERT_LON", e.getLongitude());
            i.putExtra(PRE + "EXPERT_DISPO", e.isEstDisponible());
            i.putExtra(PRE + "EXPERT_ICONE", e.getIconeResId());
            i.putExtra(PRE + "EXPERT_RANG", pos + 1);
            i.putExtra(PRE + "EXPERT_TOTAL", affiches.size());
            startActivity(i);
        });
    }
}