
package com.mycompany.patrondecoratorkia;

class PernosStarlock extends AccesorioDecorator {
    public PernosStarlock(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Pernos de seguridad STARLOCK";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 156_100L;
    }
}