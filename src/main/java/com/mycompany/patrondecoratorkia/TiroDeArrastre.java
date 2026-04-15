
package com.mycompany.patrondecoratorkia;
class TiroDeArrastre extends AccesorioDecorator {
    public TiroDeArrastre(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Tiro de arrastre (Todos los modelos)";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 810_000L;
    }
}
