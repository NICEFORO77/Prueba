package com.vehiculos.modelos;

/**
 * 2. HERENCIA: La clase Auto hereda de Vehiculo usando la palabra clave
 * 'extends'.
 * Esto significa que Auto obtiene todos los atributos y métodos de Vehiculo.
 */
public class Auto extends Vehiculo { // Auto hereda de Vehiculo usando 'extends'
                                     // capacidades.

    private int puertas; // variable que se agrega para inidicar cant de puertas

    // puertas.

    /**
     * Constructor de Auto.
     * Usa 'super' para llamar al constructor de la clase padre (Vehiculo)
     * y pasarle los datos comunes (marca, modelo, anio).
     */
    public Auto(String marca, String modelo, int anio, int puertas) {
        super(marca, modelo, anio); // Llamamos al constructor del padre
        this.puertas = puertas;
    }

    /**
     * 3. POLIMORFISMO (Sobrescritura de métodos):
     * Aquí implementamos el método abstracto 'conducir' definido en Vehiculo.
     * La anotación @Override indica que estamos reemplazando un método del padre.
     */
    @Override // Sobrescritura de métodos de la clase padre (vehiculo) 
    public void conducir() {
        System.out.println("Conduciendo el auto " + getMarca() + " con sus " + puertas + " puertas cerradas.");
    }

}
