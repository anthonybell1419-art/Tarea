public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int cantidad;


    public Producto() {
        this.codigo = "";
        this.nombre = "";
        this.precio = 0.0;
        this.cantidad = 0;
    }


    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;

        if (precio >= 0) {
            this.precio = precio;
        } else {
            this.precio = 0.0;
        }

        if (cantidad >= 0) {
            this.cantidad = cantidad;
        } else {
            this.cantidad = 0;
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("El precio no puede ser negativo.");
        }
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad >= 0) {
            this.cantidad = cantidad;
        } else {
            System.out.println("La cantidad no puede ser negativa.");
        }
    }

    public double calcularValorTotal() {
        return precio * cantidad;
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje >= 0 && porcentaje <= 100) {
            precio = precio - (precio * porcentaje / 100);
        } else {
            System.out.println("El porcentaje debe estar entre 0 y 100.");
        }
    }

    public boolean hayStock() {
        return cantidad > 0;
    }

    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.cantidad += cantidad;
        } else {
            System.out.println("La cantidad a agregar debe ser positiva.");
        }
    }

    public boolean retirarStock(int cantidad) {
        if (cantidad > 0 && this.cantidad >= cantidad) {
            this.cantidad -= cantidad;
            return true;
        }
        return false;
    }

    public void mostrarInfo() {
        System.out.println("=================================");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.printf("Precio: $%.2f%n", precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.printf("Valor Total: $%,.2f%n", calcularValorTotal());
        System.out.println("Stock: " + (hayStock() ? "Disponible" : "No disponible"));
        System.out.println("=================================");
    }
}
