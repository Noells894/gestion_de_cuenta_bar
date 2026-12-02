package com.example.gestiondecuentabar;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextCuenta;
    AutoCompleteTextView autoCompleteCamarero;
    CheckBox checkBoxPropina;
    TextView textViewPorcentaje;
    SeekBar seekBarPropina;
    RadioGroup radioGroupPago;
    RadioButton radioEfectivo, radioTarjeta;
    RatingBar ratingBarServicio;
    Button buttonCalcular;
    TextView textViewResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Enlazar vistas
        editTextCuenta = findViewById(R.id.editTextCuenta);
        autoCompleteCamarero = findViewById(R.id.autoCompleteCamarero);
        checkBoxPropina = findViewById(R.id.checkBoxPropina);
        textViewPorcentaje = findViewById(R.id.textViewPorcentaje);
        seekBarPropina = findViewById(R.id.seekBarPropina);
        radioGroupPago = findViewById(R.id.radioGroupPago);
        radioEfectivo = findViewById(R.id.radioEfectivo);
        radioTarjeta = findViewById(R.id.radioTarjeta);
        ratingBarServicio = findViewById(R.id.ratingBarServicio);
        buttonCalcular = findViewById(R.id.buttonCalcular);
        textViewResultado = findViewById(R.id.textViewResultado);

        // Configurar AutoCompleteTextView con lista de camareros (mejora)
        String[] camareros = {"Carlos", "Carolina", "Carmen", "Alberto", "Alejandro", "Lucía", "Luis", "Marta", "Marcos"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, camareros);
        autoCompleteCamarero.setAdapter(adapter);
        autoCompleteCamarero.setThreshold(3); // Sugerencia a partir de 3 caracteres

        // Inicializar texto del porcentaje al 10%
        textViewPorcentaje.setText(getString(R.string.porcentaje_propina, seekBarPropina.getProgress()));

        // Actualizar el TextView cuando el usuario mueve el SeekBar
        seekBarPropina.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textViewPorcentaje.setText(getString(R.string.porcentaje_propina, progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Acción del botón Calcular
        buttonCalcular.setOnClickListener(e -> calcularCuenta());
    }

    private void calcularCuenta() {
        String textoCuenta = editTextCuenta.getText().toString().trim();

        // 1. Control de valor nulo / vacío
        if (textoCuenta.isEmpty()) {
            mostrarError(getString(R.string.error_vacio));
            return;
        }

        // 2. Control de formato numérico
        double cuenta;
        try {
            cuenta = Double.parseDouble(textoCuenta);
        } catch (NumberFormatException ex) {
            mostrarError(getString(R.string.error_formato));
            return;
        }

        // 3. Control de valor mínimo (0 o negativo)
        if (cuenta <= 0) {
            mostrarError(getString(R.string.error_minimo));
            return;
        }

        // 4. Comprobar método de pago seleccionado
        int selectedId = radioGroupPago.getCheckedRadioButtonId();
        if (selectedId == -1) {
            mostrarError(getString(R.string.error_metodo_pago));
            return;
        }
        String metodoPago = (selectedId == R.id.radioEfectivo)
                ? getString(R.string.pago_efectivo)
                : getString(R.string.pago_tarjeta);

        // 5. Calcular propina si el CheckBox está marcado
        if (checkBoxPropina.isChecked()) {
            int porcentaje = seekBarPropina.getProgress();
            double propina = cuenta * porcentaje / 100.0;
            cuenta += propina;
        }

        // 6. Obtener calificación y camarero
        float estrellas = ratingBarServicio.getRating();
        String camarero = autoCompleteCamarero.getText().toString().trim();
        if (camarero.isEmpty()) {
            camarero = getString(R.string.sin_especificar);
        }

        // 7. Mostrar resultado final en color negro
        textViewResultado.setTextColor(Color.BLACK);
        String resultado = getString(R.string.resultado_final, cuenta, metodoPago, estrellas, camarero);
        textViewResultado.setText(resultado);
    }

    private void mostrarError(String mensaje) {
        textViewResultado.setTextColor(Color.RED);
        textViewResultado.setText(mensaje);
    }
}
