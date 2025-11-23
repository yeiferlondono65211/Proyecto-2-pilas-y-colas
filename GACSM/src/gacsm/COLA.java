/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gacsm;


public class COLA {
    private Nodo tope,atras;
    Nodo P = tope;
    public COLA(){
        tope = null;
        atras= null;
    }
        public Nodo gettope() {
        return tope;
    }

    public void settope(Nodo tope) {
        this.tope = tope;
    }
    
    
    
    
    public void BorrarTodo(){
        tope = null;
    }
    public void Encolar(String dato,int CC,String trami){
       Nodo x = new Nodo(dato,CC,trami);
       if (tope!=null){
        atras.setEnlace(x);
        atras = x;
  
        
        
        }else{
        tope=x;   
        atras = x; 
       }
    }   
    
        public void Desencolar(Atendidos atendidos){
        
        Nodo P = tope;
        if (tope != null){
            
            System.out.println("Persona atendida:\n");
            System.out.println("********************************");
            System.out.println("       Nombre: " + P.getDato()+"\n       Tramite: "+P.gettrami());
            System.out.println("********************************\n");
            atendidos.Apilar(P.getDato(),P.getCC(),P.gettrami());
            P = P.getEnlace();
            tope=P;
           
        }else{
            System.out.println("\nNo hay clientes para atender.\n ");
        
        }}    
    public void MostrarCola(){
    
        Nodo P = tope;
           if (tope==null){
               System.out.println("La cola esta vacía. \n");

           }
           else
           {   System.out.println("Personas en cola:\n");
                int C = 1;
               while (P != null){
                   
                   System.out.println("Turno # "+C + "\nNombre:" + P.getDato()+ " \nTramite: "+P.gettrami());
                   P=P.getEnlace();
                   C++;
               }
               System.out.println("\n");

           }
    }
}
