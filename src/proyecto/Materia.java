/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Materia {
    private int NRC;
    private String nombre;
    private int horas;
    private String carrera;
    Scanner sc = new Scanner(System.in);
    private ArrayList<Estudiante>estudiantes=new ArrayList<>();
    
    public int getNRC() {
        return NRC;
    }

    public void setNRC(int NRC) {
        this.NRC = NRC;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
    
    //MÉTODOS
    public void registrarMateria(){
        System.out.print("Ingrese la NRC: ");
        NRC = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese las horas: ");
        horas = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese la carrera: ");
        carrera = sc.nextLine();
    }
    public void mostrarMateria(){
        System.out.println("---------- MATERIA -------------");
        System.out.println("NRC: "+NRC);
        System.out.println("Nombre: "+nombre);
        System.out.println("Horas: "+horas);
        System.out.println("Carrera: "+carrera);
    }
    public void agregarEstudiante(Estudiante estudiante){
        estudiantes.add(estudiante);
        System.out.println("Estudiante agregado a la materia :) ");
    }
    public void NotaEstado(Estudiante estudiante){
        System.out.println("Ingrese las notas del estudiante");
        System.out.println("No olvide subir las notas en el orden que se indica.");
        System.out.print("Ingrese nota de tareas: ");
        double n1 = sc.nextDouble();
        System.out.print("Ingrese nota de talleres: ");
        double n2 = sc.nextDouble();
        System.out.print("Ingrese nota de lecciones: ");
        double n3 = sc.nextDouble();
        System.out.print("Ingrese nota de pruebas: ");
        double n4 = sc.nextDouble();
        estudiante.calcularPromedioEstado(n1, n2, n3, n4);
    }
}
