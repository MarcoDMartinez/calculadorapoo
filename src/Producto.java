public class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: "+nombre);
        System.out.println("Precio: "+precio);
    }

    public void valorInventario(){
        double valor = precio*cantidad;
        System.out.println("Valor del Inventario: "+valor);
    }

    public void descuento(double descuento){

        double Descuento = precio * (descuento / 100);
        precio = precio - Descuento;

        System.out.println("Precio: "+precio);

    }

    public  void disponibilidad(){
        if (cantidad>0){
            System.out.println("Hay Stock");
        } else {
            System.out.println("No hay stock");
        }
    }
}
