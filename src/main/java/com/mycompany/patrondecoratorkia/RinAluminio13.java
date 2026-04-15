package com.mycompany.patrondecoratorkia;

class RinAluminio13 extends AccesorioDecorator {
    public RinAluminio13(Vehiculo vehiculo) { super(vehiculo); }

    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Rin aluminio 13\" PICANTO (Todos los modelos)";
    }

    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 350_000L;
    }
}