package com.example.catalogodemelodias;

public class Melodia {

    private String nombre;
    private String compositor;
    private String genero;
    private String cantante;
    private int anioDeGrabacion;
    private float precio;
    private String formato;

    public Melodia() {
        this.nombre = "";
        this.compositor = "";
        this.genero = "";
        this.cantante = "";
        this.anioDeGrabacion = 0;
        this.precio = 0;
        this.formato = "";
    }


    public Melodia(String nombre, String compositor, String genero, String cantante,int anioDeGrabacion, float precio, String formato) {
        this.nombre = nombre;
        this.compositor = compositor;
        this.genero = genero;
        this.cantante = cantante;
        this.anioDeGrabacion = anioDeGrabacion;
        this.precio = precio;
        this.formato = formato;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCompositor() { return compositor; }
    public void setCompositor(String compositor) { this.compositor = compositor; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getCantante() { return cantante; }
    public void setCantante(String cantante) { this.cantante = cantante; }

    public int getAnioDeGrabacion() { return anioDeGrabacion; }
    public void setAnioDeGrabacion(int anioDeGrabacion) { this.anioDeGrabacion = anioDeGrabacion; }

    public float getPrecio() { return precio; }
    public void setPrecio(float precio) { this.precio = precio; }

    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }


    public String toString() {
        return "Nombre: " + nombre + ", Compositor: " + compositor +
                ", Genero: " + genero + ", Cantante: " + cantante +
                ", Año: " + anioDeGrabacion + ", Precio: " + precio +
                ", Formato: " + formato;
    }
}
