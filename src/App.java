import java.util.Stack;

public class App {
    public static void main(String[] args) throws Exception {
          Stack<Accion> acciones = new Stack<>();
      
        acciones.push(new Accion(1, "Escribir titulo"));
        acciones.push(new Accion(2, "Escribir parrafo"));
        acciones.push(new Accion(3, "Borrar parrafo"));
        System.out.println("Acciones en la pila:");
        for (Accion a : acciones) {
            System.out.println(a);
        }
        Accion deshecha = acciones.pop();
        System.out.println("ultima accion desecha: " + deshecha);
        Accion siguienteDeshacer = acciones.peek();
        System.out.println("siguiente accion a deshacer: " + siguienteDeshacer);
        
        System.out.println("Acciones restantes:");
        for (Accion a : acciones) {
            System.out.println(a);
 
 
    }
}
}