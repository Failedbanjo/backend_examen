package org.examen.backend_examen.modelo;
/**
 * autor: Jair Patiño
 * fecha: 07/12/2025
 * descripción: Modelo de datos que representa al estudiante
 (JavaBean).
 * Incluye validación de cédula y atributos privados.
 */
public class Estudiante {
    private int id;
    private String cedula;
    private String nombre;
    private String correo;
    private int edad;
    private boolean activo;
    public Estudiante() {}
    public Estudiante(int id, String cedula, String nombre,
                      String correo, int edad, boolean activo) {
        this.id = id;
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        this.activo = activo;
    }
    // --- Getters y Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula;
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre;
    }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo;
    }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo =
            activo; }
}
