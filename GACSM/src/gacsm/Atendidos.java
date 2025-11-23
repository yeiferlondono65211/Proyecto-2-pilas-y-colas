
package gacsm;


public class Atendidos {
    private Nodo frente;
    Nodo P = frente;
    public Atendidos(){
        frente = null;
    }
    public Nodo gettope() {
        return frente;
    }

    public void settope(Nodo tope) {
        this.frente = tope;
    }
    
    public void BorrarTodo(){
        frente = null;
    }
    public void Apilar(String dato,int CC,String trami){
       Nodo x = new Nodo(dato,CC,trami);
       if (frente!=null){
        x.setEnlace(frente);
        
        }
        
        frente = x;   
    }   
        public void Desapilar(){
        
        Nodo P = frente;
        if (frente != null){
            P = P.getEnlace();
            frente=P;
            System.out.println("Dato inicial desapilado\n");
        }else{
            //System.out.println("La lista esta vacía. ");
        
        }}    
    public void MostrarPila(){
    
        Nodo P = frente;
           if (frente==null){
               System.out.println("\nNo hay usuarios atendidos.\n");

           }
           else
           {   System.out.println("Usuarios Atendidos:\n");
               while (P != null){
                   System.out.println("\nNombre:" + P.getDato()+ " \nTramite: "+P.gettrami());
                   P=P.getEnlace();
               }
               

           }
    }
    
    public void BuscarCC(int buscar){
    
        Nodo P = frente;
        int c = 1;
           if (frente==null){
               System.out.println("\nNo hay usuarios atendidos.\n");

           }
           else
           {   
               while (P != null && P.getCC() != buscar){
                 
                   P=P.getEnlace();
                   c++;
                }   
                if (P == null){
                    System.out.println("\nNo se tiene registro del usuario.\n");
                }
                else{
                    System.out.println("\nEl cliente: "+P.getDato()+" Fue atendido hace "+c+" Turno(s).\n");
                    
                   }
                
               
         
           }
    }
    
    
}
