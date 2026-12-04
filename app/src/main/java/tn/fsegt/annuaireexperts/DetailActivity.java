package tn.fsegt.annuaireexperts;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private final String PRE = "EA_";
    private Expert expert;
    private int rang, total;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_detail);

        Intent src = getIntent();
        expert = new Expert(
                src.getStringExtra(PRE + "EXPERT_NOM"),
                src.getStringExtra(PRE + "EXPERT_SPECIALITE"),
                src.getDoubleExtra(PRE + "EXPERT_TARIF", 0),
                src.getStringExtra(PRE + "EXPERT_TEL"),
                src.getStringExtra(PRE + "EXPERT_EMAIL"),
                src.getDoubleExtra(PRE + "EXPERT_LAT", 0),
                src.getDoubleExtra(PRE + "EXPERT_LON", 0),
                src.getBooleanExtra(PRE + "EXPERT_DISPO", false),
                src.getIntExtra(PRE + "EXPERT_ICONE", 0)
        );
        rang  = src.getIntExtra(PRE + "EXPERT_RANG", 1);
        total = src.getIntExtra(PRE + "EXPERT_TOTAL", 12);

        ((ImageView) findViewById(R.id.detailIcone)).setImageResource(expert.getIconeResId());
        ((TextView) findViewById(R.id.detailRang)).setText("Intervenant n°" + rang + " sur " + total);
        ((TextView) findViewById(R.id.detailNom)).setText(expert.getNom());
        ((TextView) findViewById(R.id.detailSpec)).setText("Spécialité : " + expert.getSpecialite());
        ((TextView) findViewById(R.id.detailTarif)).setText("Tarif : " + expert.getTarifHoraire() + " DT/h");
        ((TextView) findViewById(R.id.detailTel)).setText("Tél : " + expert.getTelephone());
        ((TextView) findViewById(R.id.detailEmail)).setText("Email : " + expert.getEmail());
        ((TextView) findViewById(R.id.detailDispo)).setText(expert.isEstDisponible()
                ? " Disponible" : "Indisponible");

        Button btnAppeler   = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis     = findViewById(R.id.btnDevis);

        // naaamlu appel lil mouselistner  li tel
        btnAppeler.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_DIAL);
            i.setData(Uri.parse("tel:" + expert.getTelephone()));
            if (i.resolveActivity(getPackageManager()) != null) startActivity(i);
            else Toast.makeText(this, "Aucune application téléphone disponible", Toast.LENGTH_SHORT).show();
        });

        // wehed e5r lil localisation
        btnLocaliser.setOnClickListener(v -> {
            Uri gmm = Uri.parse("geo:" + expert.getLatitude() + "," + expert.getLongitude() +
                    "?q=" + expert.getLatitude() + "," + expert.getLongitude() +
                    "(" + Uri.encode(expert.getNom()) + ")");
            Intent i = new Intent(Intent.ACTION_VIEW, gmm);
            if (i.resolveActivity(getPackageManager()) != null) startActivity(i);
            else Toast.makeText(this, "Aucune application de cartographie disponible", Toast.LENGTH_SHORT).show();
        });

        // email ou sms avec condition
        btnDevis.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + expert.getEmail()));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + expert.getSpecialite());
            emailIntent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + expert.getNom() + ",\n\n" +
                            "Je souhaite obtenir un devis pour une intervention de type : " + expert.getSpecialite() + ".\n\n" +
                            "Cordialement,\nEmna & Adem");

            Intent smsIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + expert.getTelephone()));
            smsIntent.putExtra("sms_body",
                    "Bonjour " + expert.getNom() + ", besoin d'un devis pour " + expert.getSpecialite() +
                            ".\n- Emna & Adem");

            Intent chooser = Intent.createChooser(emailIntent, "Envoyer la demande");
            
            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(chooser);
            } else if (smsIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(Intent.createChooser(smsIntent, "Envoyer la demande"));
            } else {
                Toast.makeText(this, "Aucune application email/SMS disponible", Toast.LENGTH_SHORT).show();
            }
        });
    }
}