/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Estudiante {
    private String nombre;
    private String estado;
    private String id;
    private double nota;
    Scanner sc = new Scanner(System.in);
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    
    //Métodos
    public void registrarEstudiante(){
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese el id del estudiante: ");
        id = sc.nextLine();
        nota = 0;
        estado ="No asignado";
        System.out.println("ETUDIANTE REGISTRADO CON EXITO ");
    }
    public void mostrarEstudiante(){
        System.out.println("----- Datos Estudiante ------");
        System.out.println("Nombre: "+nombre);
        System.out.println("Id: "+id);
        System.out.println("Nota: "+nota);
        System.out.println("Estado: "+estado);
    }
    public void calcularPromedioEstado(double n1,double n2,double n3, double n4){              
        double promedio = (n1*0.2)+(n2*0.15)+(n3*0.30)+(n4*0.35);
        nota = promedio;
        System.out.println("El promedio del estudiante "+nombre+" es "+nota);
        if(promedio>=14){
            estado="Aprobado";
        }else{
            estado="Reprobado";
        }
    }
}
