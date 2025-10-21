
//importacion Scanner
import java.util.Scanner;

// Excepcion personalizada para item no encontrado
class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

public class GroceryShopping {

    // Funcion para mostrar items y precios
    public static void displayItems(String[] item, float[] price, int[] stock) {
        System.out.println("Items disponibles:");
        for (int i = 0; i < item.length; i++) {
            System.out.println((i + 1) + ". " + item[i] + " - $" + price[i] + "    - Disponible: " + stock[i]);
        }
    }

    // Funcion para mostrar total del carrito
    public static void displayCartTotal(float total) {
        System.out.println("Total del carrito: $" + total);
    }

    public static void main(String s[]) {
        boolean shopping = true;
        // Arreglos para items y precios
        String[] item = new String[10];
        float[] price = new float[10];
        float carritoTotal = 0.0f;
        // Añadiendo Items y precios
        item[0] = "Manzanas";
        price[0] = 1.50f;
        item[1] = "Pan";
        price[1] = 2.00f;
        item[2] = "Leche";
        price[2] = 0.99f;
        item[3] = "Huevos";
        price[3] = 2.50f;
        item[4] = "Queso";
        price[4] = 3.75f;
        item[5] = "Arroz";
        price[5] = 1.20f;
        item[6] = "Pollo";
        price[6] = 5.00f;
        item[7] = "Tomates";
        price[7] = 1.80f;
        item[8] = "Cereal";
        price[8] = 3.25f;
        item[9] = "Jugo de Naranja";
        price[9] = 2.99f;

        // Stock
        int[] stock = new int[10];
        for (int i = 0; i < stock.length; i++) {
            stock[i] = 10; // Cada item tiene un stock inicial de 10 unidades
        }
        // Objeto Scanner
        Scanner scanner = new Scanner(System.in);

        // Bucle de compra
        while (shopping) {
            System.out.println(
                    "Ingrese 'mostrar' para ver los items disponibles, o 'salir' para terminar:");
            String userInput = scanner.nextLine();

            if (userInput.equalsIgnoreCase("salir")) {
                System.out.println("Gracias por usar el carrito de compras. ¡Hasta luego!");
                shopping = false;
            } else if (userInput.equalsIgnoreCase("mostrar")) {
                displayItems(item, price, stock);
                System.out.println("Ingrese el nombre del item que desea añadir al carrito:");
                String selectedItem = scanner.nextLine();

                try {
                    boolean itemFound = false;
                    for (int i = 0; i < item.length; i++) {
                        if (item[i].equalsIgnoreCase(selectedItem)) {
                            System.out.print("¿Cuántas unidades desea? ");
                            itemFound = true;
                            int cantidad = Integer.parseInt(scanner.nextLine());

                            if (cantidad > stock[i]) {
                                System.out.println(
                                        "Lo siento, solo quedan " + stock[i] + " unidades disponibles de " + item[i]);
                            } else if (cantidad <= 0) {
                                System.out.println("Por favor ingrese una cantidad válida (mayor que 0).");
                            } else {
                                carritoTotal += price[i] * cantidad;
                                stock[i] -= cantidad; // Actualizar stock
                                System.out.println(cantidad + " x " + selectedItem + " añadido al carrito.");
                                displayCartTotal(carritoTotal);
                                itemFound = true;
                                break;
                            }
                        }
                    }
                    if (!itemFound) {
                        throw new ItemNotFoundException("Item no encontrado.");
                    }
                } catch (ItemNotFoundException e) {
                    System.out.println(e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, ingrese un número válido para la cantidad.");
                }
            } /*
               * else if (userInput.equalsIgnoreCase("comprar")) {
               * displayCartTotal(carritoTotal);
               * }
               */ else {
                System.out.println("Opción no reconocida. Intente de nuevo.");
            }
        }
        scanner.close();
    }
}