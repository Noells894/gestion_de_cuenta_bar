
package com.example.listview; // paquete de la aplicacion

import android.os.Bundle; // permite trabajar con la actividad
import android.widget.ArrayAdapter; // adaptador para la lista
import android.widget.ListView; // componente de lista
import android.widget.TextView; // componente de texto

import androidx.appcompat.app.AppCompatActivity; // actividad principal

public class MainActivity extends AppCompatActivity { // clase principal

    private ListView listaPaises; // lista de paises
    private TextView textoPais; // texto del pais seleccionado

    @Override
    protected void onCreate(Bundle savedInstanceState) { // inicio de la actividad
        super.onCreate(savedInstanceState); // ejecutamos el metodo padre
        setContentView(R.layout.activity_main); // cargamos el xml

        String[] paises = { // array con los diez paises
                "España", // pais 1
                "Francia", // pais 2
                "Alemania", // pais 3
                "Italia", // pais 4
                "Portugal", // pais 5
                "Belgica", // pais 6
                "Paises Bajos", // pais 7
                "Noruega", // pais 8
                "Suecia", // pais 9
                "wacanda" // pais 10
        };

        listaPaises = findViewById(R.id.listViewPaises); // recuperamos la lista
        textoPais = findViewById(R.id.textViewPais); // recuperamos el texto

        ArrayAdapter<String> adaptador = new ArrayAdapter<>( // creamos el adaptador
                this, // contexto de la actividad
                android.R.layout.simple_list_item_1, // diseño de cada fila
                paises // datos que mostrara la lista
        );

        listaPaises.setAdapter(adaptador); // asignamos el adaptador

        listaPaises.setOnItemClickListener((parent, view, position, id) -> { // detectamos el clic
            textoPais.setText(paises[position]); // mostramos el pais seleccionado
        });
    }
}
