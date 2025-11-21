/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Proyecto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Profesor profesor = new Profesor();
        Materia materia= new Materia();
        Estudiante estudiante = new Estudiante();
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        int op;
        do{
            System.out.println("----------- MENU DE OPCIONES -----------");
            System.out.println("1. Registrar profesor");
            System.out.println("2. Registrar materia");           
            System.out.println("3. Agregar materia");
            System.out.println("4. Mostrar profesor");
            System.out.println("5. Registrar estudiante");
            System.out.println("6. Asignar Estudiante a materia");
            System.out.println("7. agregar notas del Estudiante");
            System.out.println("8. Mostrar Estudiante");
            System.out.println("-----------------------------------------");
            System.out.print("Ingrese una opcion: ");
            op=sc.nextInt();
            switch(op){
                case 1:profesor.registrarProfesor();
                break;
                case 2:materia.registrarMateria();
                break;
                case 3:
                    if(profesor.getNombre()!=null&&materia.getNombre()!=null){
                        profesor.agregarMateria(materia);
                        System.out.println("Se ha asignado materia a profesor");
                    }else{
                        System.out.println("No existe profesor o materia");
                    }break;
                case 4:
                    if(profesor.getNombre()!=null){
                        profesor.mostrarProfesor();
                    }else{
                        System.out.println("Ningun profesor registrado");
                    }break;
                case 5: 
                    if(materia.getNombre()!=null){
                        estudiante.registrarEstudiante();
                    }else{
                        System.out.println("No existe materia");
                    }break;
                case 6: 
                    if(estudiante.getNombre()!=null){
                        materia.agregarEstudiante(estudiante);
                }else{
                    System.out.println("No existe estudiante");
                }break;
                case 7: if(estudiante.getNombre()!=null){
                    materia.NotaEstado(estudiante);
                }else{
                    System.out.println("No existe estudiante");
                }break;            
                case 8:if(estudiante.getNombre()!=null){
                    estudiante.mostrarEstudiante();
                }else{
                    System.out.println("No existe estudiante");
                }break;
                default: 
                    continuar = false;break;
            }
        }while(continuar);
    }  
}
