
package com.mycompany.patrondecoratorkia;
abstract class AccesorioDecorator implements Vehiculo {
    protected Vehiculo vehiculo;
 
    public AccesorioDecorator(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion();
    }
 
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio();
    }
}