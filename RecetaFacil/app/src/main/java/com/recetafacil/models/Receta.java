package com.recetafacil.models;

public class Receta {

    private String id;
    private String nombre;
    private String descripcion;
    private String imageUrl;
    private String tiempo;
    private String dificultad;

    public Receta() {}

    public Receta(String nombre, String descripcion, String imageUrl,
                  String tiempo, String dificultad) {
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.imageUrl    = imageUrl;
        this.tiempo      = tiempo;
        this.dificultad  = dificultad;
    }

    public String getId()          { return id; }
    public String getNombre()      { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getImageUrl()    { return imageUrl; }
    public String getTiempo()      { return tiempo; }
    public String getDificultad()  { return dificultad; }

    public void setId(String id)               { this.id = id; }
    public void setNombre(String nombre)       { this.nombre = nombre; }
    public void setDescripcion(String d)       { this.descripcion = d; }
    public void setImageUrl(String imageUrl)   { this.imageUrl = imageUrl; }
    public void setTiempo(String tiempo)       { this.tiempo = tiempo; }
    public void setDificultad(String d)        { this.dificultad = d; }
}
