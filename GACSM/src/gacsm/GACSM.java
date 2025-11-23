/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gacsm;

import java.util.Scanner;

public class GACSM {

    public static void main(String[] args) {
       Scanner  sc = new Scanner(System.in);
       COLA cola1 = new COLA();
       Atendidos atendidos = new Atendidos();
       String nombre,trami;
       int CC,opccola, opcdatos, opcborrado,buscar;
       
        
       
       do{
            System.out.println("=========     Menu    =========");
            System.out.println("| 1. Registrar clientes.      |");
            System.out.println("| 2. Atender                  |");
            System.out.println("| 3. Mostrar atendidos.       |");
            System.out.println("| 4. Ver lista de espera.     |");
            System.out.println("| 5. Buscar por documento.    |");
            System.out.println("| 6. Vaciar Listado.          |");
            System.out.println("| 7. Salir.                   |");
            System.out.println("_______________________________");
            System.out.println("Escriba la opcion:");

            opccola = sc.nextInt();
       switch(opccola){
           case 1:
               do{
                    System.out.println("========= Menu =========");
                    System.out.println("| 1. Ingresar datos     |");
                    System.out.println("| 2. Salir              |");
                    System.out.println("_________________________");
                    opcdatos = sc.nextInt();
                switch(opcdatos){
                    case 1:
                    System.out.println("Ingrese su nombre completo:");
                    nombre = sc.next();
                    System.out.println("Ingrese numero de su documento de identidad:");
                    sc.nextLine();
                    CC = sc.nextInt();
                    System.out.println("Ingrese tipo de trámite:");
                    sc.nextLine();
                    trami = sc.next();
                    cola1.Encolar(nombre, CC, trami);
                    break;
                }  

                }while(opcdatos != 2);
               break;
            case 2:
                cola1.Desencolar(atendidos);
                break;

                
            case 3:
                atendidos.MostrarPila();
                break;
            case 4:
                cola1.MostrarCola();
                break;
            case 5:    
                System.out.println("\nIngrese documento de cliente a buscar:");
                buscar = sc.nextInt();
                atendidos.BuscarCC(buscar);
                break;
                
            case 6:
                do{
                    System.out.println("===========     Menu     ==========");
                    System.out.println("| 1. Borrar clientes en cola.     |");
                    System.out.println("| 2. Borrar historial de atención.|");
                    System.out.println("| 3. Salir.                       |");
                    System.out.println("___________________________________");
                    opcborrado = sc.nextInt();
                switch(opcborrado){
                    case 1: 
                        cola1.BorrarTodo();
                        System.out.println("\nCola de atención borrada.\n");
                        break;
                    case 2: 
                        atendidos.BorrarTodo();
                        System.out.println("\nHistorial de atención borrado.\n");
                        break;
                }
                }while(opcborrado != 3);
                break;
   
     
                   
               

       
       
       }
       
       
       
       }while(opccola != 7);
       
       
    }
    
}
