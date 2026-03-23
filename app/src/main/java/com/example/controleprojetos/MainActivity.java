package com.example.controleprojetos;

import com.example.controleprojetos.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
import android.content.res.Configuration;
import android.content.res.Resources;

public class MainActivity extends AppCompatActivity {
    // Declarando os componentes (Igual ao seu exemplo)
    EditText editTextNomeProjeto;
    SeekBar seekBarProgresso;
    TextView textViewProgressoLabel;
    NumberPicker numberPickerEtapas;
    RadioGroup radioGroupCategoria;
    CheckBox checkBoxConcluido;
    Switch switchLembrete;
    DatePicker datePickerInicio;
    TimePicker timePickerTrabalho;

    DatePicker datePickerInicio, datePickerPrazo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        datePickerInicio = findViewById(R.id.datePickerInicio);
        datePickerPrazo = findViewById(R.id.datePickerPrazo);
        // colocando os meses em portugues
        Locale locale = new Locale("pt", "BR");
        Locale.setDefault(locale);
        Resources resources = getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializando os componentes pelo ID do XML
        editTextNomeProjeto = findViewById(R.id.editTextNomeProjeto);
        seekBarProgresso = findViewById(R.id.seekBarProgresso);
        textViewProgressoLabel = findViewById(R.id.textViewProgressoLabel);
        numberPickerEtapas = findViewById(R.id.numberPickerEtapas);
        radioGroupCategoria = findViewById(R.id.radioGroupCategoria);
        checkBoxConcluido = findViewById(R.id.checkBoxConcluido);
        switchLembrete = findViewById(R.id.switchLembrete);
        datePickerInicio = findViewById(R.id.datePickerInicio);
        timePickerTrabalho = findViewById(R.id.timePickerTrabalho);

        // Configuração do NumberPicker (Essencial para não travar)
        numberPickerEtapas.setMinValue(1);
        numberPickerEtapas.setMaxValue(20);

        // Lógica para a barra de progresso atualizar o texto em tempo real
        seekBarProgresso.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Atualiza o TextView conforme você arrasta a barra
                textViewProgressoLabel.setText("Progresso: " + progress + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    // Ação do Botão Salvar (configurado no android:onClick do XML)
    public void salvarProjetoAction(View view) {
        String nome = editTextNomeProjeto.getText().toString();
        int progresso = seekBarProgresso.getProgress();

        // Pegando a categoria selecionada
        String categoria = "Pessoal";
        if (radioGroupCategoria.getCheckedRadioButtonId() == R.id.radioProfissional) {
            categoria = "Profissional";
        }

        // Armazenando em SharedPreferences conforme pedido
        SharedPreferences pref = getSharedPreferences("ControleProjetos", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.putString("nome_projeto", nome);
        editor.putInt("progresso_projeto", progresso);
        editor.putString("categoria_projeto", categoria);
        editor.apply();

        // Toast de confirmação solicitado
        Toast.makeText(this, "Projeto " + nome + " salvo com sucesso!", Toast.LENGTH_SHORT).show();
        // Data Início
        String inicio = datePickerInicio.getDayOfMonth() + "/" + (datePickerInicio.getMonth() + 1) + "/" + datePickerInicio.getYear();

// Data Prazo
        String prazo = datePickerPrazo.getDayOfMonth() + "/" + (datePickerPrazo.getMonth() + 1) + "/" + datePickerPrazo.getYear();

// Salve ambas no SharedPreferences
        editor.putString("data_inicio", inicio);
        editor.putString("data_prazo", prazo);
        editor.apply();
    }
}