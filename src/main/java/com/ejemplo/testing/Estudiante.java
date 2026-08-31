package com.ejemplo.testing;

public class Estudiante {
    private int carnet;
    private String nombre;
    private String apellidos;

    public Estudiante(int carnet, String nombre, String apellidos) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public int getCarnet() { return carnet; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return "Estudiante{carnet=" + carnet + ", nombre='" + nombre + "', apellidos='" + apellidos + "'}";
    }
}
