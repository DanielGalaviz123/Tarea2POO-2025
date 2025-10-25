package com.example.catalogodemelodias;

import java.util.Scanner;

public class Comprobacion {
    public static String[] generos = {"romantica","infantil","ranchera",
            "pop","disco","clasica","rock","cumbia","regional",
            "metal","reggeton","rap","electronica","corrido"};



    Scanner leerCadenas = new Scanner(System.in);
    Scanner leerNumeros = new Scanner(System.in);
    Scanner leerMelodia = new Scanner(System.in);
    Catalogo catalogo = new Catalogo();



    public void capturarMelodias() {
        Melodia melodia;

        System.out.println("Ingrese melodia");
        String nombre = leerCadenas.nextLine();
        System.out.println("Ingrese compositor");
        String compositor = leerCadenas.nextLine();
        System.out.println("Selecciona el genero");
        for (int i = 0; i < Comprobacion.generos.length; i++) {
            System.out.println((i + 1) + ". " + generos[i]);
        }
        int indice = leerNumeros.nextInt();
        leerNumeros.nextLine();
        System.out.println("Ingrese el cantante: ");
        String cantante = leerCadenas.nextLine();
        System.out.println("Ingrese el año de grabacion: ");
        int anioDeGrabacion = leerNumeros.nextInt();
        System.out.println("Ingrese el precio: ");
        float precio = leerNumeros.nextFloat();
        leerNumeros.nextLine();
        System.out.println("Ingrese el formato: ");
        String formato = leerCadenas.nextLine();



        Melodia nueva = new Melodia(nombre, compositor, Comprobacion.generos[indice - 1],
                cantante, anioDeGrabacion, precio, formato);


        catalogo.agregarMelodia(nueva);

    }

    public void borrarMelodia() {
        System.out.println("Ingrese la Melodia que desea eliminar:");
        String nombreMelodia = leerMelodia.nextLine();
        catalogo.eliminarMelodia(nombreMelodia);
    }

    public void corregirMelodia() {
        System.out.println("Ingrese el nombre de la melodía que desea corregir:");
        String nombre = leerMelodia.nextLine();

        System.out.println("Ingrese el nuevo nombre:");
        String nuevoNombre = leerMelodia.nextLine();
        System.out.println("Ingrese el nuevo compositor:");
        String nuevoCompositor = leerMelodia.nextLine();
        System.out.println("Ingrese el nuevo cantante:");
        String nuevoCantante = leerMelodia.nextLine();
        System.out.println("Ingrese el nuevo genero:");
        String nuevoGenero = leerMelodia.nextLine();
        System.out.println("Ingrese el nuevo año de grabacion:");
        int nuevoAnio = leerNumeros.nextInt();
        System.out.println("Ingrese el nuevo precio:");
        float nuevoPrecio = leerNumeros.nextFloat();
        leerNumeros.nextLine();
        System.out.println("Ingrese el nuevo formato:");
        String nuevoFormato = leerMelodia.nextLine();

        catalogo.corregirMelodia(nombre, nuevoNombre, nuevoCompositor, nuevoCantante,
                nuevoGenero, nuevoAnio, nuevoPrecio, nuevoFormato);

        System.out.println("Melodía corregida correctamente.");
    }







    public void mostrarMelodia() {
        System.out.println("Todo el catalogo de melodias");
        System.out.println(catalogo.getListaMelodias());
    }

    public void mostrarPrecio(){
        System.out.println("El precio es: ");
        System.out.println(catalogo.getPrecioMelodias());
    }

    public void mostrarArtistaYcancion(){
        System.out.println("El artista es: ");
        System.out.println(catalogo.getCunantosYcuales());
    }
    public void motrarMelodiasC(){
        System.out.println("Estan son las melodias por genero");
        System.out.println(catalogo.getMelodiasPorCantante());
    }

    public void mostrarGenerosCollecion(){
        System.out.println("Los generos que abarcan la collection actualmente son: ");
        System.out.println(catalogo.getGenerosAbarcanColeccion());
    }



    public void precargarMelodias() {

        catalogo.agregarMelodia(new Melodia("It Was a Good Day", "Ice Cube", "rap", "Ice Cube", 1992, 28f, "MP3"));
        catalogo.agregarMelodia(new Melodia("Check Yo Self", "Ice Cube", "rap", "Ice Cube", 1993, 27f, "MP3"));
        catalogo.agregarMelodia(new Melodia("No Vaseline", "Ice Cube", "rap", "Ice Cube", 1991, 29f, "MP3"));

        catalogo.agregarMelodia(new Melodia("El malo de culiacan", "Alfredo Olivas", "corrido", "Alfredo Olivas", 2015, 29f, "MP3"));
        catalogo.agregarMelodia(new Melodia("Mi Porfavor", "Alfredo Olivas", "regional", "Alfredo Olivas", 2016, 26f, "MP3"));
        catalogo.agregarMelodia(new Melodia("Te Sigo Amando", "Alfredo Olivas", "romantica", "Alfredo Olivas", 2017, 30f, "MP3"));

        catalogo.agregarMelodia(new Melodia("Fin de Semana", "Junior H", "regional", "Junior H", 2019, 30f, "MP3"));
        catalogo.agregarMelodia(new Melodia("Mi Vida En Un Cigarro", "Junior H", "regional", "Junior H", 2021, 31f, "MP3"));
        catalogo.agregarMelodia(new Melodia("Azul", "Junior H", "corrido", "Junior H", 2020, 28f, "MP3"));
        catalogo.agregarMelodia(new Melodia("Safaera", "Bad Bunny", "reggueton", "Baad Bunny", 2022, 32f, "MP3"));

        catalogo.agregarMelodia(new Melodia("Entra en Mi Vida", "Junior H", "regional", "Junior H", 2022, 32f, "MP3"));
    }


}
