package com.example.catalogodemelodias;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

public class Catalogo {
    private ArrayList<Melodia> misMelodias;

    public Catalogo(){
        misMelodias = new ArrayList<>();
    }

    public void agregarMelodia(Melodia melodia){

        boolean existe = misMelodias.stream()
                .anyMatch(m -> m.getCantante().equalsIgnoreCase(melodia.getCantante()) && m.getAnioDeGrabacion() == melodia.getAnioDeGrabacion());

        if (existe) {
            System.out.println("Ya existe esa melodia.");
        } else {
            misMelodias.add(melodia);
            System.out.println("Agregada correctamente.");
        }
    }


    public void eliminarMelodia(String nombreMelodia) {
        for (int i = 0; i < misMelodias.size(); i++) {
            if (misMelodias.get(i).getNombre().equalsIgnoreCase(nombreMelodia)) {
                misMelodias.remove(i);
                break;
            }
        }
    }




    public String getListaMelodias(){
        String melodias= "";
        for(Melodia melodia : misMelodias){
            melodias+=melodia+"\n";
        }
        return melodias;
    }
    


    public double getPrecioMelodias() {
        return misMelodias.stream()
                .mapToDouble(m -> m.getPrecio())
                .sum();
    }

    public String getCunantosYcuales() {

        Map<String, Long> cancionesPorArtista = misMelodias.stream()
                .collect(Collectors.groupingBy(m -> m.getCantante(), Collectors.counting()));


        StringBuilder sb = new StringBuilder();
        cancionesPorArtista.forEach((artista, cantidad) -> {
            sb.append(artista).append(": ").append(cantidad).append(" cancion(es)\n");
        });

        return sb.toString();
    }

    public String getMelodiasPorCantante() {
        return misMelodias.stream().map(n -> n.getNombre() + "(" + n.getCantante()+")")
                .collect(Collectors.joining("\n"));
    }

    public String getGenerosAbarcanColeccion(){
        String Generos = misMelodias.stream().map(n -> n.getGenero()).distinct().collect(Collectors.joining("\n"));
        return Generos;
    }

    public void corregirMelodia(String nombreMelodia, String nuevoNombre, String nuevoCompositor, String nuevoCantante, String nuevoGenero, int nuevoAnio, float nuevoPrecio, String nuevoFormato) {
        for (Melodia m : misMelodias) {
            if (m.getNombre().equalsIgnoreCase(nombreMelodia)) {
                m.setNombre(nuevoNombre);
                m.setCompositor(nuevoCompositor);
                m.setCantante(nuevoCantante);
                m.setGenero(nuevoGenero);
                m.setAnioDeGrabacion(nuevoAnio);
                m.setPrecio(nuevoPrecio);
                m.setFormato(nuevoFormato);
                break;
            }
        }
    }









}
