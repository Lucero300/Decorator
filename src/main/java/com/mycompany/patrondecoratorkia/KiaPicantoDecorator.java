package com.mycompany.patrondecoratorkia;
public class KiaPicantoDecorator {
 
    static String formatearPrecio(long precio) {
        return String.format("$%,d COP", precio).replace(",", ".");
    }
 
    static void mostrarResumen(Vehiculo v) {
        System.out.println("┌─────────────────────────────────────────────────┐");
        System.out.println("  VEHÍCULO CONFIGURADO");
        System.out.println("├─────────────────────────────────────────────────┤");
        System.out.println(v.getDescripcion());
        System.out.println("├─────────────────────────────────────────────────┤");
        System.out.println("  TOTAL: " + formatearPrecio(v.getPrecio()));
        System.out.println("└─────────────────────────────────────────────────┘\n");
    }
 
    public static void main(String[] args) {
 
        System.out.println("╔═════════════════════════════════════════════════╗");
        System.out.println("║     KIA PICANTO - CONFIGURADOR DE ACCESORIOS    ║");
        System.out.println("║           Patrón de Diseño: Decorator           ║");
        System.out.println("╚═════════════════════════════════════════════════╝\n");
 
        // ── Ejemplo 1: Vibrant MT con accesorios básicos ──────
        System.out.println("=== EJEMPLO 1: Vibrant MT + accesorios básicos ===\n");
        Vehiculo carro1 = new PicantoVibrantMT();
        carro1 = new MallaDeCarga(carro1);
        carro1 = new TapeteAlfombra(carro1);
        carro1 = new SensorDeParqueo(carro1);
        mostrarResumen(carro1);
 
        // ── Ejemplo 2: Zenith AT full equipado ────────────────
        System.out.println("=== EJEMPLO 2: Zenith AT con paquete deportivo ===\n");
        Vehiculo carro2 = new PicantoZenithAT();
        carro2 = new RinAluminio14Negro(carro2);
        carro2 = new KitBotonAlarma(carro2);
        carro2 = new SensorDeParqueo(carro2);
        carro2 = new PernosStarlock(carro2);
        mostrarResumen(carro2);
 
        // ── Ejemplo 3: GT Line AT con todo ────────────────────
        System.out.println("=== EJEMPLO 3: GT Line AT configuración completa ===\n");
        Vehiculo carro3 = new PicantoGTLineAT();
        carro3 = new KitBotonAlarma(carro3);
        carro3 = new AlarmaMatrix(carro3);
        carro3 = new RinAluminio14Negro(carro3);
        carro3 = new PortabicicletasX2(carro3);
        carro3 = new TiroDeArrastre(carro3);
        carro3 = new SensorDeParqueo(carro3);
        carro3 = new MallaDeCarga(carro3);
        carro3 = new PernosStarlock(carro3);
        mostrarResumen(carro3);
    }
}
