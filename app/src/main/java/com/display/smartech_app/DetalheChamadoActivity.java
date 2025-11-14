package com.display.smartech_app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetalheChamadoActivity extends AppCompatActivity {

    private TextView tvProblema, tvPrioridade, tvStatus;
    private Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhe_chamado);

        tvProblema = findViewById(R.id.tvProblemaDetalhe);
        tvPrioridade = findViewById(R.id.tvPrioridadeDetalhe);
        tvStatus = findViewById(R.id.tvStatusDetalhe);
        btnVoltar = findViewById(R.id.btnVoltar);

        String problema = getIntent().getStringExtra("PROBLEMA");
        String prioridade = getIntent().getStringExtra("PRIORIDADE");

        tvProblema.setText(problema);
        tvPrioridade.setText(prioridade);
        tvStatus.setText("Em Análise");

        btnVoltar.setOnClickListener(v -> finish());
    }
}
