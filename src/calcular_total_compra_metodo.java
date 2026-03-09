import java.util.Scanner;

public class calcular_total_compra_metodo {
    public static void main(String[] args) throws Exception {
        
        Scanner lee = new Scanner(System.in);
        
        System.out.println("----- Sistema de Calculo de Total ------");
        System.out.println();
        
        System.out.print("Ingrese Precio del Producto: ");
        double precio = lee.nextDouble();
        
        System.out.println();
        System.out.print("Ingrese Cantidad Vendida: ");
        int cantidad = lee.nextInt();

        double valor = CalculoTotal(precio,cantidad);

        System.out.println();
        System.out.println("El total es vendido es: "+ valor);

        System.out.println();
        System.out.println("----- Gracias por usar el sistema ------");

        lee.close();
    }//Fin del metodo Main


    //Metodo para calcular el total
    static double CalculoTotal(double precio, int cantidad)
    {
        double valor = precio * cantidad;
        return valor;
    }

}//Fin de la Clase