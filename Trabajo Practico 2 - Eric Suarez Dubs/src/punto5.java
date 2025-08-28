 class Main {

    public static void main(String[] args) {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        mostrarArrayRecursivo(precios, 0);

        System.out.println("\nPrecios modificados:");
        modificarYMostrarRecursivo(precios, 0, 2, 129.99);
    }

    public static void mostrarArrayRecursivo(double[] array, int indice) {
        if (indice == array.length) return; 
        System.out.println("Precio: $" + array[indice]);
        mostrarArrayRecursivo(array, indice + 1);
    }

    public static void modificarYMostrarRecursivo(double[] array, int indice, int indiceModificado, double nuevoValor) {
        if (indice == array.length) return; 
        if (indice == indiceModificado) {
            array[indice] = nuevoValor;
        }
        System.out.println("Precio: $" + array[indice]);
        modificarYMostrarRecursivo(array, indice + 1, indiceModificado, nuevoValor);
    }
}
