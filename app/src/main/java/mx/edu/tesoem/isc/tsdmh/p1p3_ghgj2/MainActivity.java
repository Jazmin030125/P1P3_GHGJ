package mx.edu.tesoem.isc.tsdmh.p1p3_ghgj2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtn1,txtn2;
    TextView lblr;
    Button btncalcula;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        txtn1=findViewById(R.id.txtn1);
        txtn2=findViewById(R.id.txtn2);
        lblr=findViewById(R.id.lblr);
        btncalcula=findViewById(R.id.btncalcula);

    }
    public void calcular(View v){
        int v1=Integer.parseInt(txtn1.getText().toString());
        int v2=Integer.parseInt(txtn2.getText().toString());
        lblr.setText("El resultado es: "+String.valueOf(v1+v2));

    }
}