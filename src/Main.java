import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int opcion;
        double descuento1;
        double descuento2;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println(" ");
            System.out.println("1. Info");
            System.out.println("2. Hacer Descuento");
            System.out.println("3. Calcular Valor del Stock");
            System.out.println("4. Mostrar Disponibilidad");
            System.out.println("5. Salir");

            Producto p1 = new Producto("Vaso de Plástico", 2.99, 5);
            Producto p2 = new Producto("Plato de Unicel", 5.99, 20);


            opcion = sc.nextInt();

            switch (opcion) {
                case 1:

                    p1.mostrarInfo();
                    p2.mostrarInfo();

                    break;
                case 2:
                    System.out.println("Ingresa el valor del descuento para: " + p1.nombre);
                    descuento1 = sc.nextInt();
                    System.out.println("Ingresa el valor del descuento para: " + p2.nombre);
                    descuento2 = sc.nextInt();

                    p1.descuento(descuento1);
                    p2.descuento(descuento2);

                    break;
                case 3:

                    p1.valorInventario();
                    p2.valorInventario();

                    break;
                case 4:

                    p1.disponibilidad();
                    p2.disponibilidad();

                    break;
            }
        } while (opcion != 5);
    }
}