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
public class SumarNumeros {

    public static void ejecutar() {

        //Creamos una lista
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4);

        //Usamos programacion funcional para sumar todos los numeros
        int suma = numeros.stream()
                .reduce(0, (a, b) -> a + b);
        //reduce() combina los valores de la lista, empezando en 0
        // (a,b) -> a+b significa "Toma el acumulador a y sumale b"

        System.out.println("Ejemplo 3: Suma total= " + suma);

        //Linea vacia para separar resultados
        System.out.println();
    }
}
