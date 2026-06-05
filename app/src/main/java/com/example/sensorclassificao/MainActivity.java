package com.example.sensorclassificao;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Chaves dos extras — devem ser iguais às do App A
    private static final String EXTRA_PROXIMIDADE = "proximidade";
    private static final String EXTRA_LUMINOSIDADE = "luminosidade";
    private static final String EXTRA_RESULT_LANTERNA = "result_lanterna";
    private static final String EXTRA_RESULT_MOTOR = "result_motor";

    // Limiares de classificação definidos no roteiro
    private static final float LIMIAR_LUMINOSIDADE = 20.0f; // lx
    private static final float LIMIAR_PROXIMIDADE = 3.0f;   // cm

    private float valorProximidade;
    private float valorLuminosidade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Recupera os valores enviados pelo App A via Intent
        Intent intentRecebida = getIntent();
        valorProximidade = intentRecebida.getFloatExtra(EXTRA_PROXIMIDADE, 0f);
        valorLuminosidade = intentRecebida.getFloatExtra(EXTRA_LUMINOSIDADE, 0f);

        Button btnDevolver = findViewById(R.id.btnDevolverClassificacoes);
        btnDevolver.setOnClickListener(v -> devolverClassificacoes());
    }

    private void devolverClassificacoes() {
        // Classifica luminosidade: < 20 lx → ligar lanterna
        boolean ligarLanterna = valorLuminosidade < LIMIAR_LUMINOSIDADE;

        // Classifica proximidade: > 3 cm → ligar motor
        boolean ligarMotor = valorProximidade > LIMIAR_PROXIMIDADE;

        // Monta o resultado e devolve para o App A
        Intent resultado = new Intent();
        resultado.putExtra(EXTRA_RESULT_LANTERNA, ligarLanterna);
        resultado.putExtra(EXTRA_RESULT_MOTOR, ligarMotor);
        setResult(RESULT_OK, resultado);
        finish(); // fecha o App B e volta para o App A
    }
}