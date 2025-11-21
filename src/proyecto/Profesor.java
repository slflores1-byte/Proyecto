/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class Profesor {
    private int id;
    private String nombre;
    private String apellido;
    private String departamento;
    private ArrayList<Materia>materias = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public ArrayList<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(ArrayList<Materia> materias) {
        this.materias = materias;
    }
    
    //Métodos
    public void registrarProfesor(){
        System.out.println("Ingreso de datos profesor/a------------------- ");
        System.out.print("Ingrese su ID: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese su nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese su apellido: ");
        apellido = sc.nextLine();
        System.out.print("Ingrese el departamento al que pertenece: ");
        departamento = sc.nextLine();
        System.out.println("REGISTRO EXITOSO :)");
    }
    public void mostrarProfesor(){
        System.out.println("----------- DATOS DOCENTE --------------");
        System.out.println("Nombre: "+nombre);
        System.out.println("Apellido: "+apellido);
        System.out.println("Departamento: "+departamento);
        if(materias!=null){
            System.out.println("Materia registrada");
            for(Materia mater:  materias){
                mater.mostrarMateria();
            }
        }else{
            System.out.println(" El docente no tiene materias");
        }
    }
    public void agregarMateria(Materia materia){
        materias.add(materia);
    }       
}
