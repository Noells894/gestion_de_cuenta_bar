package com.example.trabajandoconadaptadores;

public class Adaptador extends  arrayAdapter<Datos> {
    private Datos datos;
    public Adaptador(Context context, Datos[] datos){
        super(context,R.layout.elemento, datos);
        this.datos=datos;
    }

}
