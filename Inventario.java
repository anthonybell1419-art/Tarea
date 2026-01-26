public class Inventario {

    private Producto[] productos;
    private int totalProductos;

    public Inventario() {
        productos = new Producto[100];
        totalProductos = 0;
    }

    public boolean agregarProducto(Producto p) {
        if (totalProductos >= 100 || p == null) {
            return false;
        }

        for (int i = 0; i < totalProductos; i++) {
            if (productos[i].getCodigo().equals(p.getCodigo())) {
                return false;
            }
        }

        productos[totalProductos] = p;
        totalProductos++;
        return true;
    }

    public Producto buscarProducto(String codigo) {
        for (int i = 0; i < totalProductos; i++) {
            if (productos[i].getCodigo().equals(codigo)) {
                return productos[i];
            }
        }
        return null;
    }

    public boolean eliminarProducto(String codigo) {
        for (int i = 0; i < totalProductos; i++) {
            if (productos[i].getCodigo().equals(codigo)) {

                for (int j = i; j < totalProductos - 1; j++) {
                    productos[j] = productos[j + 1];
                }

                productos[totalProductos - 1] = null;
                totalProductos--;
                return true;
            }
        }
        return false;
    }

    public double calcularValorTotalInventario() {
        double total = 0;
        for (int i = 0; i < totalProductos; i++) {
            total += productos[i].calcularValorTotal();
        }
        return total;
    }

    public void listarProductos() {
        if (totalProductos == 0) {
            System.out.println("No hay productos en el inventario.");
            return;
        }

        for (int i = 0; i < totalProductos; i++) {
            productos[i].mostrarInfo();
        }
    }

    public void listarProductosConStock() {
        boolean hay = false;

        for (int i = 0; i < totalProductos; i++) {
            if (productos[i].hayStock()) {
                productos[i].mostrarInfo();
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay productos con stock disponible.");
        }
    }

    public void listarProductosSinStock() {
        boolean hay = false;

        for (int i = 0; i < totalProductos; i++) {
            if (!productos[i].hayStock()) {
                productos[i].mostrarInfo();
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay productos sin stock.");
        }
    }

    public void aplicarDescuentoGeneral(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            System.out.println("Porcentaje inválido.");
            return;
        }

        for (int i = 0; i < totalProductos; i++) {
            productos[i].aplicarDescuento(porcentaje);
        }
    }

    public int contarProductosConStock() {
        int contador = 0;

        for (int i = 0; i < totalProductos; i++) {
            if (productos[i].hayStock()) {
                contador++;
            }
        }

        return contador;
    }
}
