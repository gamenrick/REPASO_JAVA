import java.util.*;

public class foreach3 {
    public static void main(String[] args) {
        
        Map<String, Double> productos = new HashMap<>();
        productos.put("Laptop", 15000.0);
        productos.put("Mouse", 350.0);
        productos.put("Teclado", 700.0);
        productos.put("Monitor", 4200.0);

        double valorInv = 0;
        

        for(Map.Entry<String , Double > e : productos.entrySet()){
            if(e.getValue() > 1000){
                System.out.println("Producto: " + e.getKey() + " Precio: "+ e.getValue());
                double descuento = ((double)e.getValue()) * 0.9;
                System.out.println("El articulo cuenta con un descuento de 10% quedando en: " + descuento);

            }
            valorInv += (double)(e.getValue());
        }
        System.out.println("cuenta con un valor total en inventario de: " + valorInv);

    }
    
}
