/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package logica_cliente;

import java.util.Scanner;
import logica_negocio.Estudiante;
import logica_negocio.Materia;

/**
 *
 * @author ASUS
 */
public class Prueba {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         String nombre;
     String apellido;
     String nombre_materia;
     double notaFinal;
     
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite el nombre del estudiante");
        nombre=scan.nextLine();
        
        System.out.println("Digite el apellido del estudiante");
        apellido=scan .nextLine();
        
          System.out.println("¿Que materia cursa el estudiante?");

        nombre_materia=scan.nextLine();
        
        System.out.println("¿Cuál es la nota final?");
         notaFinal = scan.nextDouble();   
         
         
        Materia objMateria=new Materia(nombre, notaFinal);
         Estudiante objEstudiante = new Estudiante(nombre,apellido, objMateria);
        
        System.out.println("El nombre del estudiante es:"+"\t"+objEstudiante.getNombre());
        System.out.println("El apellido  del estudiante es:"+"\t"+objEstudiante.getApellido());
        System.out.println("la materia que cursa es:"+"\t"+objEstudiante.getObjmateria().getNombre());
        System.out.println("La nota final es :"+"\t"+objEstudiante.getObjmateria().getNotaFinal());
    }
    }
        // TODO code application logic here
    
    

