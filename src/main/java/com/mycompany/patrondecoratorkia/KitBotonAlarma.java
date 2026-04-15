
package com.mycompany.patrondecoratorkia;
class KitBotonAlarma extends AccesorioDecorator {
    public KitBotonAlarma(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Kit botón encendido + alarma x2 controles tipo disparador";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 1_500_000L;
    }
}
