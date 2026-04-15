
package com.mycompany.patrondecoratorkia;
class TapeteAlfombra extends AccesorioDecorator {
    public TapeteAlfombra(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Tapete tres piezas alfombra PICANTO (2018-2023)";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 92_000L;
    }
}
