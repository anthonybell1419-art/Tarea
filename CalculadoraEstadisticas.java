public class CalculadoraEstadisticas {

    public static double calcularPromedioPrecio(Producto[] productos, int cantidad) {
        double suma = 0;
        int contador = 0;

        for (int i = 0; i < cantidad; i++) {
            if (productos[i].getPrecio() > 0) {
                suma += productos[i].getPrecio();
                contador++;
            }
        }

        if (contador == 0) {
            return 0;
        }

        return suma / contador;
    }

    public static Producto encontrarProductoMasCaro(Producto[] productos, int cantidad) {
        if (cantidad == 0) {
            return null;
        }

        Producto masCaro = productos[0];

        for (int i = 1; i < cantidad; i++) {
            if (productos[i].getPrecio() > masCaro.getPrecio()) {
                masCaro = productos[i];
            }
        }

        return masCaro;
    }

    public static Producto encontrarProductoMasBarato(Producto[] productos, int cantidad) {
        if (cantidad == 0) {
            return null;
        }

        Producto masBarato = productos[0];

        for (int i = 1; i < cantidad; i++) {
            if (productos[i].getPrecio() < masBarato.getPrecio()) {
                masBarato = productos[i];
            }
        }

        return masBarato;
    }


    public static int contarProductosPorRangoPrecio(
            Producto[] productos, int cantidad, double min, double max) {

        int contador = 0;

        for (int i = 0; i < cantidad; i++) {
            double precio = productos[i].getPrecio();
            if (precio >= min && precio <= max) {
                contador++;
            }
        }

        return contador;
    }

    public static double calcularValorPromedioInventario(Producto[] productos, int cantidad) {
        if (cantidad == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < cantidad; i++) {
            total += productos[i].calcularValorTotal();
        }

        return total / cantidad;
    }

    public static void mostrarEstadisticas(Producto[] productos, int cantidad) {

        if (cantidad == 0) {
            System.out.println("No hay productos para mostrar estadísticas.");
            return;
        }

        int conStock = 0;
        int sinStock = 0;
        double valorTotal = 0;

        for (int i = 0; i < cantidad; i++) {
            if (productos[i].hayStock()) {
                conStock++;
            } else {
                sinStock++;
            }
            valorTotal += productos[i].calcularValorTotal();
        }

        Producto caro = encontrarProductoMasCaro(productos, cantidad);
        Producto barato = encontrarProductoMasBarato(productos, cantidad);

        System.out.println("=========== ESTADÍSTICAS DEL INVENTARIO ===========");
        System.out.println("Total de productos: " + cantidad);
        System.out.printf("Precio promedio: $%.2f%n",
                calcularPromedioPrecio(productos, cantidad));

        if (caro != null) {
            System.out.printf("Producto más caro: %s ($%.2f)%n",
                    caro.getNombre(), caro.getPrecio());
        }

        if (barato != null) {
            System.out.printf("Producto más barato: %s ($%.2f)%n",
                    barato.getNombre(), barato.getPrecio());
        }

        System.out.printf("Valor total del inventario: $%,.2f%n", valorTotal);
        System.out.println("Productos con stock: " + conStock);
        System.out.println("Productos sin stock: " + sinStock);
        System.out.println("===================================================");
    }
}
