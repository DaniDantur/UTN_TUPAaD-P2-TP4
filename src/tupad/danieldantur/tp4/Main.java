/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tupad.danieldantur.tp4;

/**
 *
 * @author Daniel Dantur
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Instanciar varios objetos usando ambos constructores
        Empleado empleado1 = new Empleado(1, "Juan Perez", "Desarrollador", 60000.0);
        Empleado empleado2 = new Empleado("Maria Lopez", "Diseñadora");
        Empleado empleado3 = new Empleado(3, "Carlos Garcia", "Gerente", 90000.0);
        Empleado empleado4 = new Empleado("Ana Fernandez", "Analista");

        // Aplicar los métodos actualizarSalario() sobre distintos empleados
        empleado1.actualizarSalario(10.0); // Aumento del 10%
        empleado2.actualizarSalario(5000); // Aumento fijo de 5000
        empleado3.actualizarSalario(5.5); // Aumento del 5,5%
        empleado4.actualizarSalario(2500); // Aumento fijo de 2000


        // Imprimir la información de cada empleado con toString()
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(empleado3.toString());
        System.out.println(empleado4.toString());

        // Mostrar el total de empleados creados con mostrarTotalEmpleados()
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());

    }
    
}
