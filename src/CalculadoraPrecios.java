import java.util.Locale;
import java.util.Scanner;

public class CalculadoraPrecios {
    public static double aplicarDescuento(double precio, String Cliente){
        Cliente=Cliente.toLowerCase();

        switch (Cliente){
            case "estudiante":
                return precio*(1-CalculadoraDescuento.Descuento_Estudiante);

            case "adulto mayor":
            case "adultomayor":
                return precio*(1-CalculadoraDescuento.Descuento_Adulto_Mayor);

            case "vip":
                return precio*(1-CalculadoraDescuento.Descuento_VIP);

            default:
                return precio;
        }
    }

    public static double aplicarIVA(double precioconDescuento){
        return precioconDescuento*(1-CalculadoraDescuento.IVA);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Ingrese el precio base:");
        double preciobase=sc.nextDouble();
        sc.nextLine();

        System.out.println("Ingrese el tipo de cliente (estudiante, adulto mayor, vip");
        String cliente=sc.nextLine();

        double precioconDescuento=aplicarDescuento(preciobase,cliente);

        double preciofinal=aplicarIVA(precioconDescuento);

        System.out.println("==========RESULTADO============");
        System.out.println("Precio base: "+preciobase);
        System.out.println("Precio con descuento: "+precioconDescuento);
        System.out.println("Precio final con IVA: "+preciofinal);

        sc.close();
    }
}
