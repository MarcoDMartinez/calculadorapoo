public class Operaciones {

    double numero1;
    double numero2;
    double resultado;

    public void sumar(){

        resultado = numero1 + numero2;

    }

    public void restar(){

        resultado = numero1 - numero2;

    }

    public void multiplicar(){

        resultado = numero1 * numero2;

    }

    public void dividir(){

        if (numero2 == 0){
            System.out.println("No existe el valor");
        } else {
            resultado = numero1 / numero2;
        }
    }
}
