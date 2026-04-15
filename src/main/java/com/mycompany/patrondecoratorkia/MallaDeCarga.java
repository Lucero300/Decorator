
package com.mycompany.patrondecoratorkia;
class MallaDeCarga extends AccesorioDecorator {
    public MallaDeCarga(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Malla de carga (Todos los modelos)";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 110_000L;
    }
}
