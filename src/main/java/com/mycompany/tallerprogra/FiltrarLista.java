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
public class FiltrarLista {

    public static void ejecutar() {

        //Crea una lista de numeros enteros usando Arrays.asList
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

        //Imprime un titulo antes de mostrar los resultados
        System.out.println("Ejemplo 1: Números pares");

        //Convierte la lista a un flujo de datos(stream)
        numeros.stream()//Es importante para poder usar los metodos funcionales de abajo

                //Filtra solo los numeros pares usando una expresion lambdas 
                .filter(n -> n % 2 == 0)
                //Recorre e imprime cada numero filtrado
                .forEach(n -> System.out.println(n));

        //Imprime el resultado final
        System.out.println();
    }
}
