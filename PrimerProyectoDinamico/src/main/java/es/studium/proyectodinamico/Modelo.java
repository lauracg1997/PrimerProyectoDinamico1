package es.studium.proyectodinamico;

import java.util.ArrayList;

public class Modelo // al ser public otras clases pueden usarla como servlet
{
    public static ArrayList<String> desglosar(int cantidad)  // de nuevo al ser public pueden llamarlo las otras clases, no creo un objeto modelo porque llamo directamente a desglosar
    {
        ArrayList<String> resultado = new ArrayList<String>(); // en la variable resultado guardo los valores de mi array que es de tipo string  y me crea la lista vacia

        int[] valores = {500, 200, 100, 50, 20, 10, 5, 2, 1}; // los valores seran enteros y la variable la llamare valores sin utilizar centimos, ordenados d may a menor para usar los grandes primero

        int resto = cantidad; // Creo una variable resto de tipo entero que al principio(=) va a valer lo mismo que Q.

        for (int valor : valores) // bucle recorrer todos los valores, en cada vuelta del bucle valor toma el VALOR de cada uno de los elementos del array
        {
            int num = resto / valor; // calcula cuantas monedas de ese tipo en concreto caben si el numero es 145/ valor y me da un resultado entero
            if (num > 0) // sies mayor a 0 entonces entro en el bucle y muestro
            {
                String texto = num + " x " + valor + " €"; // voy a guardar frases(string ) en la variable texto y voy a sacar por pantalla num x valor+€
                resultado.add(texto); // donde guardo todas las lineas ( texto)
                resto = resto % valor;  // me da lo que sobra al hacer una division entera, lo que aun no se ha cubierto cn billete o monedas
            }
        }

        if (resultado.isEmpty()) // si no pues no hay nada que cmabiar amiga
        {
            resultado.add("No hay billetes ni monedas (cantidad 0)."); // si al final de todo la lista resultado esta vacia entonces saco mensaje
        }

        return resultado; // cuando el metodo termina entrego la "hoja " a quien me la pidio que en este caso es al servlet y la guarda en su variable desglose para enseñarla
    }
}
