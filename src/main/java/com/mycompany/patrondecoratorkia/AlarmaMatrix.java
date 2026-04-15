
package com.mycompany.patrondecoratorkia;
class AlarmaMatrix extends AccesorioDecorator {
    public AlarmaMatrix(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Alarma Matrix General 2 Controles";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 205_000L;
    }
}
