import java.util.*;

public class foreach4 {
    public static void main(String[] args) {
        //reporte de ventas por sucursal y producto
        /*
        Instrucciones:
        Generar un reporte completo recorriendo la estructura con foreach anidados.
        
        Mostrar cada sucursal y todas sus ventas diarias

        Calcular el total de ventas por sucursal

        Calcular el promedio de ventas por sucursal

        Determinar qué sucursal tuvo la venta diaria más alta

        Calcular el total general de todas las ventas
         */

        Map<String, List<Integer>> ventas = new HashMap<>();

        ventas.put("Sucursal Centro", Arrays.asList(120, 90, 150, 80));
        ventas.put("Sucursal Norte", Arrays.asList(200, 180, 160));
        ventas.put("Sucursal Sur", Arrays.asList(75, 60, 95, 110, 130));

        String sucursalVentaMasAlta = "";
        int venta_mas_alta_general = 0;
        float total_General = 0;

        for (Map.Entry<String, List<Integer>> e : ventas.entrySet() ) {

            List<Integer> ventaSucursalAct = e.getValue();
            float promedioVenta = 0;
            int contadorVentas = 0;
            int ventaMasAlta = 0;

            for(Integer venta : ventaSucursalAct){
                promedioVenta += (float)venta;
                total_General += venta;

                if(venta > ventaMasAlta){
                    ventaMasAlta = venta;
                }

                contadorVentas ++;
            }
            if(ventaMasAlta > venta_mas_alta_general){
                venta_mas_alta_general = ventaMasAlta;
                sucursalVentaMasAlta = e.getKey();
            }

            promedioVenta = promedioVenta / contadorVentas;


            System.out.println("NOmbre de la sucursal: "+ e.getKey() + "    Ventas de la sucursal:"+ e.getValue().toString()+"  promedio de venta: "+promedioVenta + "  venta mas alta: "+ ventaMasAlta + "\n\n");
            

            
        }
        System.out.println("La Sucursal con la venta diaria mas alta es: "+ sucursalVentaMasAlta);
        System.out.println("El valor total de venta de todas las sucursales es: " + total_General );



        
    }
    
}
