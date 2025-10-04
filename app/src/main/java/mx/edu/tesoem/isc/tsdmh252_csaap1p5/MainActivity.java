package mx.edu.tesoem.isc.tsdmh252_csaap1p5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btn1p1;
    TextView txtnombre, txtedad, nom, eda, nume, corre;




    ActivityResultLauncher<Intent> ActividadResultado = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == RESULT_OK) {
            String cadena = result.getData().getStringExtra("saludo");
            nom.setText(cadena);
            String cadena2 = result.getData().getStringExtra("saludo2");
            eda.setText(cadena2);
            String cadena3 = result.getData().getStringExtra("saludo3");
            nume.setText(cadena3);
            String cadena4 = result.getData().getStringExtra("saludo4");
            corre.setText(cadena4);

        }else{
            Toast.makeText(this, "Se cancelo por el usuario", Toast.LENGTH_SHORT).show();
        }
    });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtnombre = findViewById(R.id.txtnombre);
        txtedad = findViewById(R.id.txtedad);
        btn1p1 = findViewById(R.id.btn1p1);
        nom = findViewById(R.id.nom);
        eda = findViewById(R.id.eda);
        nume = findViewById(R.id.nume);
        corre = findViewById(R.id.corre);





        btn1p1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, Confirma.class);
                intent.putExtra("nombre", txtnombre.getText().toString());
                intent.putExtra("edad", txtedad.getText().toString());
                intent.putExtra("numero", nume.getText().toString());
                intent.putExtra("correo", corre.getText().toString());
                ActividadResultado.launch(intent);


            }
        });
    }

}