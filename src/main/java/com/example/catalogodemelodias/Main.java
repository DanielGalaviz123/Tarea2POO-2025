package com.example.catalogodemelodias;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int op=0;
        Comprobacion comp=new Comprobacion();

        comp.precargarMelodias();



        Scanner sc= new Scanner(System.in);
        do{
            System.out.println("\n");
            System.out.println("1. Capturar melodia");
            System.out.println("2. Mostrar todas las melodias");
            System.out.println("3. Valor monetario de coleccion");
            System.out.println("4. Cuantos y cuales artistas tienen melodia ");
            System.out.println("5. Que melodias perteneces a cada artista");
            System.out.println("6. Los generos musicales que abarca la coleccion");
            System.out.println("7. Corregir melodia");
            System.out.println("8. Eliminar melodia");
            System.out.println("9. Salir");
            System.out.println("\n");

            op = sc.nextInt();
            switch (op){
                case 1: comp.capturarMelodias();break;
                case 2: comp.mostrarMelodia();break;
                case 3: comp.mostrarPrecio();break;
                case 4: comp.mostrarArtistaYcancion();break;
                case 5: comp.motrarMelodiasC();break;
                case 6: comp.mostrarGenerosCollecion();break;
                case 7: comp.corregirMelodia();break;
                case 8: comp.borrarMelodia();break;



            }
        }while(op!=9);
    }

}
