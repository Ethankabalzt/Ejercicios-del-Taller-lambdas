/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tallerprogra;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class ConvertirMayuscula {

    public static void ejecutar() {

        //Crear una lista con nombres
        List<String> nombres = Arrays.asList("Josmy", "Jaret", "Ethan");

        //Mostrar un titulo en consola
        System.out.println("Ejemplo 2: Nombres en mayusculas");

        //Convertimos la lista a un flujo stream
        nombres.stream()
                .map(nombre -> nombre.toUpperCase())
                .forEach(nombre -> System.out.println(nombre));

        System.out.println();
    }
}
