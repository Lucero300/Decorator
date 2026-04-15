
package com.mycompany.patrondecoratorkia;
class PortabicicletasX2 extends AccesorioDecorator {
    public PortabicicletasX2(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Portabicicletas X2 Puestos (Todos los modelos)";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 810_000L;
    }
}
