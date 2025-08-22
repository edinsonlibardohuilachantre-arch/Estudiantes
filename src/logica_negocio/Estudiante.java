/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica_negocio;

/**
 *
 * @author ASUS
 */
public class Estudiante {
    public String nombre;    
public String apellido;
public Materia objmateria;

    public Estudiante() {
    }
    
    

    public Estudiante(String nombre, String apellido, Materia objmateria) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.objmateria = objmateria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public Materia getObjmateria() {
        return objmateria;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setObjmateria(Materia objmateria) {
        this.objmateria = objmateria;
    }

}
