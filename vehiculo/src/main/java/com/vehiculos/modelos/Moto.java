package com.vehiculos.modelos;

/**
 * 2. HERENCIA: La clase Moto también extiende de Vehiculo.
 * Al igual que Auto, reutiliza el código de la clase base.
 */
public class Moto extends Vehiculo { // Moto también hereda de Vehiculo

    private boolean tieneSidecar; // una variable booleana que creamos aparte

    /**
     * Constructor de Moto.
     * Al igual que en Auto, inicializa la parte del 'padre' con super().
     */
    public Moto(String marca, String modelo, int anio, boolean tieneSidecar) {
        super(marca, modelo, anio); // Manda marca, modelo y año al padre
        this.tieneSidecar = tieneSidecar;
    }

    /**
     * 3. POLIMORFISMO: Implementación específica de 'conducir' para una moto.
     */
    @Override // Implementamos el método abstracto conducir
    public void conducir() {
        // Un ternario rápido para ver si tiene sidecar
        String estado = tieneSidecar ? "con sidecar" : "sin sidecar";
        System.out.println("Manejando la moto " + getMarca() + " de forma ágil " + estado + ".");
    }

}
