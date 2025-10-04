package mx.edu.tesoem.isc.tsdmh252_csaap1p5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Confirma extends AppCompatActivity {

    Button btn1p2, btn2p2;

    TextView txtnumero, txtcorreo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirma);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btn1p2 = findViewById(R.id.btn1p2);
        btn2p2 = findViewById(R.id.btn2p2);
        txtnumero = findViewById(R.id.txtnumero);
        txtcorreo = findViewById(R.id.txtcorreo);


        Bundle datos = getIntent().getExtras();
        String cadena = datos.getString("nombre");
        Intent intent = new Intent();
        intent.putExtra("saludo",cadena);

        Bundle datos2 = getIntent().getExtras();
        String cadena2 = datos2.getString("edad");
        Intent intent2 = new Intent();
        intent.putExtra("saludo2",cadena2);

        Bundle datos3 = getIntent().getExtras();
        String cadena3 = datos3.getString("nume");
        intent.putExtra("saludo3",cadena3);

        Bundle datos4 = getIntent().getExtras();
        String cadena4 = datos4.getString("corre");
        intent.putExtra("saludo4",cadena4);






        btn1p2.setOnClickListener(v -> {
            setResult(RESULT_OK, intent);

            Intent intent3 = new Intent(this, MainActivity.class);
            intent.putExtra("nume", txtnumero.getText().toString());
            Intent intent4 = new Intent(this, MainActivity.class);
            intent.putExtra("corre", txtcorreo.getText().toString());
            finish();
        });
        btn2p2.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });



    }
}