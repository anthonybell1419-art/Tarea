import java.util.Scanner;

public class SistemaGestion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();
        int opcion;

        do {
            System.out.println("========================================");
            System.out.println("  SISTEMA DE GESTIÓN DE PRODUCTOS");
            System.out.println("========================================");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto por código");
            System.out.println("3. Listar todos los productos");
            System.out.println("4. Listar productos con stock");
            System.out.println("5. Listar productos sin stock");
            System.out.println("6. Eliminar producto");
            System.out.println("7. Modificar stock de producto");
            System.out.println("8. Aplicar descuento general");
            System.out.println("9. Mostrar estadísticas");
            System.out.println("10. Calcular valor total del inventario");
            System.out.println("11. Salir");
            System.out.println("========================================");
            System.out.print("Seleccione una opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Opción inválida. Intente nuevamente: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {

                case 1: 

                    System.out.print("Código: ");
                    String codigo = sc.nextLine();

                    if (inventario.buscarProducto(codigo) != null) {
                        System.out.println("Ya existe un producto con ese código.");
                        break;
                    }

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();

                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();

                    if (precio < 0 || cantidad < 0) {
                        System.out.println("Precio o cantidad inválidos.");
                        break;
                    }

                    Producto p = new Producto(codigo, nombre, precio, cantidad);

                    if (inventario.agregarProducto(p)) {
                        System.out.println("Producto agregado correctamente.");
                    } else {
                        System.out.println("No se pudo agregar el producto.");
                    }
                    break;

                case 2: 

                    System.out.print("Ingrese el código: ");
                    codigo = sc.nextLine();

                    Producto encontrado = inventario.buscarProducto(codigo);

                    if (encontrado != null) {
                        encontrado.mostrarInfo();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 3: 

                    inventario.listarProductos();
                    break;

                case 4: 

                    inventario.listarProductosConStock();
                    break;

                case 5: 

                    inventario.listarProductosSinStock();
                    break;

                case 6: 

                    System.out.print("Código del producto a eliminar: ");
                    codigo = sc.nextLine();

                    if (inventario.eliminarProducto(codigo)) {
                        System.out.println("Producto eliminado correctamente.");
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 7: 

                    System.out.print("Código del producto: ");
                    codigo = sc.nextLine();

                    Producto prod = inventario.buscarProducto(codigo);

                    if (prod == null) {
                        System.out.println("Producto no encontrado.");
                        break;
                    }

                    System.out.println("1. Agregar stock");
                    System.out.println("2. Retirar stock");
                    System.out.print("Seleccione: ");
                    int opStock = sc.nextInt();

                    System.out.print("Cantidad: ");
                    int cant = sc.nextInt();
                    sc.nextLine();

                    if (cant <= 0) {
                        System.out.println("Cantidad inválida.");
                        break;
                    }

                    if (opStock == 1) {
                        prod.agregarStock(cant);
                        System.out.println("Stock agregado correctamente.");
                    } else if (opStock == 2) {
                        if (prod.retirarStock(cant)) {
                            System.out.println("Stock retirado correctamente.");
                        } else {
                            System.out.println("Stock insuficiente.");
                        }
                    } else {
                        System.out.println("Opción inválida.");
                    }
                    break;


                case 8: 

                    System.out.print("Porcentaje de descuento: ");
                    double porcentaje = sc.nextDouble();
                    sc.nextLine();

                    inventario.aplicarDescuentoGeneral(porcentaje);
                    System.out.println("Descuento aplicado.");
                    break;

                case 9: 

                    CalculadoraEstadisticas.mostrarEstadisticas(
                            inventario.getProductos(),
                            inventario.getTotalProductos());
                    break;

                case 10: 

                    System.out.printf("Valor total del inventario: $%,.2f%n",
                            inventario.calcularValorTotalInventario());
                    break;

                case 11: 
                
                    System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 11);

        sc.close();
    }
}
