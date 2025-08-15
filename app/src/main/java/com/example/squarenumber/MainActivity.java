package com.example.squarenumber;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private TextView editNum;
    private Button btnCalcular;
    private TextView txtResultado;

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

        editNum = findViewById(R.id.editNum);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = editNum.getText().toString();

                    if (texto.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Ingresa un valor", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!texto.matches("-?\\d+")) {
                    Toast.makeText(getApplicationContext(), "Ingresa solo números", Toast.LENGTH_SHORT).show();
                    return;
                }

                double num = Double.parseDouble(texto);
                if (num < 0) {
                    Toast.makeText(getApplicationContext(), "Ingresa un valor positivo", Toast.LENGTH_SHORT).show();
                } else {
                    double resultado = Math.sqrt(num);
                    String redondeo = String.format(Locale.US,"%.2f", resultado);
                    txtResultado.setText(redondeo);
                }
            }
        });
    }
}