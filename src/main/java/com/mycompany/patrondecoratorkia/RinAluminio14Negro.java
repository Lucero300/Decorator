
package com.mycompany.patrondecoratorkia;
class RinAluminio14Negro extends AccesorioDecorator {
    public RinAluminio14Negro(Vehiculo vehiculo) { super(vehiculo); }
 
    @Override
    public String getDescripcion() {
        return vehiculo.getDescripcion() + "\n  + Rin aluminio 14\" negro mecanizado (PICANTO-SOLUTO-SEPHIA)";
    }
    @Override
    public long getPrecio() {
        return vehiculo.getPrecio() + 500_000L;
    }
}
