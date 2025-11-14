package com.display.smartech_app;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ChamadoAdapter adapter;
    private List<Chamado> chamados;
    private EditText etProblema;
    private Spinner spinnerPrioridade;
    private Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_principal_home);

        etProblema = findViewById(R.id.etProblema);
        spinnerPrioridade = findViewById(R.id.spinnerPrioridade);
        btnEnviar = findViewById(R.id.btnEnviarChamado);
        recyclerView = findViewById(R.id.recyclerViewChamados);

        String[] prioridades = {"Baixa", "Média", "Alta"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                R.layout.spinner_item_selected,
                prioridades
        );
        spinnerAdapter.setDropDownViewResource(R.layout.spinner_item_dropdown);
        spinnerPrioridade.setAdapter(spinnerAdapter);

        chamados = new ArrayList<>();
        chamados.add(new Chamado("Problema na rede", "Prioridade Alta"));
        chamados.add(new Chamado("Computador lento", "Prioridade Média"));
        chamados.add(new Chamado("Erro no sistema", "Prioridade Alta"));

        adapter = new ChamadoAdapter(chamados);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnEnviar.setOnClickListener(v -> {
            String problema = etProblema.getText().toString();
            String prioridade = "Prioridade " + spinnerPrioridade.getSelectedItem().toString();

            if (!problema.isEmpty()) {
                chamados.add(0, new Chamado(problema, prioridade));
                adapter.notifyItemInserted(0);
                recyclerView.scrollToPosition(0);
                etProblema.setText("");
            }
        });
    }
}
