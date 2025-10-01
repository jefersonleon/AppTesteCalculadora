package br.ulbra.appteste;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
   EditText edtv1,edtv2;
   Button btsomar, btsubtrair, btmultiplicar, btdividir;
   TextView resposta;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edtv1 = findViewById(R.id.txtV1);
        edtv2 = findViewById(R.id.txtV2);
        resposta = findViewById(R.id.txtResposta);
        btsomar = findViewById(R.id.btnSomar);
        btsubtrair = findViewById(R.id.btnSubtrair);
        btmultiplicar = findViewById(R.id.btnMultiplicar);
        btdividir = findViewById(R.id.btnDividir);
        btsomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("+");
            }
        });
        btsubtrair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("-");
            }
        });
        btmultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("*");
            }
        });
        btdividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("/");
            }
        });
    }
    private void calcular(String operacao) {
        try {
            // Pega os valores digitados
            double valor1=0, valor2=0, resultado=0;
             valor1 = Double.parseDouble(edtv1.getText().toString());
             valor2 = Double.parseDouble(edtv2.getText().toString());
            switch (operacao){
                case "+" :
                    resultado = valor1 + valor2;
                    break;
                case "-" :
                    resultado = valor1 - valor2;
                    break;
                case "*" :
                    resultado = valor1 * valor2;
                    break;
                case "/" :
                    if (valor2 != 0) {
                        resultado = valor1 / valor2;
                    } else {
                        resposta.setText("Erro: divisão por zero!");
                        return;
                    }
                    break;
            }

            resposta.setText("Resultado:"+resultado);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Digite valores válidos!", Toast.LENGTH_SHORT).show();
        }
    }
}
