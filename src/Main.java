import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double numero1;
        double numero2;
        int opcion;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite el primer numero: ");
        numero1 = sc.nextDouble();
        System.out.println("Digite el segundo numero: ");
        numero2 = sc.nextDouble();
        System.out.println("Escoja que desea realizar: ");
        System.out.println(" ");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Dividir");
        System.out.println("4. Multiplicar");

        Operaciones op = new Operaciones();

        op.numero1 = numero1;

        op.numero2 = numero2;


        opcion = sc.nextInt();

        switch (opcion){
            case 1:

                op.sumar();

                System.out.println("Resultado "+ op.resultado);

                break;
                case 2:
                    op.restar();
                    System.out.println("Resultado "+ op.resultado);
                    break;
                    case 3:
                        op.dividir();
                        System.out.println("Resultado "+ op.resultado);
                        break;
                        case 4:
                            op.multiplicar();
                            System.out.println("Resultado "+ op.resultado);
                            break;
        }

    }
}
