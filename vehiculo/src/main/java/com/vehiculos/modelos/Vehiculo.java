package com.vehiculos.modelos; // Carpeta donde guardamos los modelos del proyecto

/**
 * Clase abstracta que representa un Vehículo genérico.
 * Una clase es abstracta cuando no se desea que sea instanciada directamente,
 * sino que sirva como una base/plantilla para otras clases que serán autos y
 * motos.
 */
public abstract class Vehiculo { // Clase abstracta: es como el "molde" padre, no se puede crear un Vehiculo
                                 // directo

    // 1. ENCAPSULAMIENTO: Los atributos son privados para proteger los datos.
    // Solo se pueden modificar o leer a través de métodos públicos (getters y
    // setters).
    private String marca; // Usamos private por el tema de Encapsulamiento
    private String modelo;
    private int anio;

    /**
     * Constructor de la clase Vehiculo.
     * Se encarga de inicializar los atributos comunes a todos los vehículos.
     */
    public Vehiculo(String marca, String modelo, int anio) { // El constructor para pasarle los datos básicos
        this.marca = marca; // 'this.marca' se refiere al atributo de la clase; 'marca' al parámetro
                            // recibido.
        this.modelo = modelo; // Asigna el modelo recibido al atributo de la clase.
        this.anio = anio; // Asigna el año recibido al atributo de la clase.
    }

    // MÉTODOS GETTER Y SETTER: Permiten acceso controlado a los atributos privados.

    public String getMarca() { // Para que desde fuera se pueda saber la marca (ya que la variable es privada)
        return marca;
    }

    public void setMarca(String marca) { // Por si necesitamos cambiar o corregir la marca después
        this.marca = marca;
    }

    public String getModelo() { // Para pedir el modelo del vehículo
        return modelo;
    }

    public void setModelo(String modelo) { // Para actualizar el modelo
        this.modelo = modelo;
    }

    public int getAnio() { // Para saber de qué año es
        return anio;
    }

    public void setAnio(int anio) { // Para cambiar el año si nos equivocamos
        this.anio = anio;
    }

    /**
     * 3. POLIMORFISMO (Método Abstracto):
     * Este método no tiene implementación aquí porque cada vehículo se conduce de
     * forma distinta.
     * Las clases hijas (Auto, Moto) están obligadas a darle una implementación
     * propia.
     */
    // Este es un método abstracto. Obliga a Auto y Moto a decir cómo se conducen.
    public abstract void conducir();

    /**
     * Método concreto que muestra la información general del vehículo.
     * Al ser concreto, todas las clases hijas heredan este comportamiento tal cual.
     */
    public void mostrarInfo() { // Método normal que heredan todos
        System.out.println("Vehículo: " + marca + " " + modelo + " (" + anio + ")");
    }

}
