
package com.mycompany.patrondecoratorkia;
class SensorDeParqueo extends AccesorioDecorator {
    public SensorDeParqueo(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Sensor de parqueo";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 150_000L;
    }
}
