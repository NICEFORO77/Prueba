package com.vehiculos.main;

import com.vehiculos.modelos.Auto;
import com.vehiculos.modelos.Moto;
import com.vehiculos.modelos.Vehiculo;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=== PROGRAMA DE VEHÍCULOS (EJEMPLO POO) ===");

        // Creamos los objetos (Instanciación)
        Auto miAuto = new Auto("Nissan", "Skyline", 2024, 2);
        Moto miMoto = new Moto("Kawasaki", "Ninja", 2023, false);

        // Polimorfismo: metemos un Auto y una Moto en un arreglo de tipo Vehiculo
        Vehiculo[] garage = { miAuto, miMoto };

        // Recorremos el garaje para mostrar info y conducir
        for (Vehiculo v : garage) {
            v.mostrarInfo();

            // Aquí ocurre el polimorfismo: Java sabe si 'v' es auto o moto al correr el
            // programa
            v.conducir();

            System.out.println("-----------------------------"); // separador visual
        }

    }
}
