package src;

public class Main {

    public static void main(String[] args) {
//Metodo agregarInicio() cuando la lista esta vacia
        //Se crea la lista vacia.
        ListaEnlazada<Integer> lista = new ListaEnlazada<>();

        System.out.println("### 1. Metodo agregarInicio cuando la lista esta vacia");

        //Se imprime la lista antes de ejecutar el metodo.
        System.out.print("Antes de agregar: ");
        lista.imprimirLista();

        //Se agrega el dato cuando la lista esta vacia.
        lista.agregarInicio(10);

        //Imprimimos la lista cuando el dato ya esta agregado.
        System.out.print("Después: ");
        lista.imprimirLista();



//Metodo agregarInicio cuando la lista contiene datos.
        System.out.println("\n### 2. Metodo agregarInicio cuando la lista contiene datos");

        //Imprimimos la lista anterior a la que le insertamos el numero 10.
        System.out.print("Antes de agregar: ");
        lista.imprimirLista();

        //Ahora agregamos el numero 20 a la lista.
        lista.agregarInicio(20);

        //Imprimimos la lista despues de agregar el numero 20.
        System.out.print("Después: ");
        lista.imprimirLista();



//Metodo  eliminarInicio() cuando la lista  esta vacia
        System.out.println("\n### 3. Metodo eliminarInicio cuando la lista esta vacia");

        //Se crea una nueva listga vacia sin datos.
        ListaEnlazada<Integer> listaVacia = new ListaEnlazada<>();

        //Imprime la lista vacia.
        System.out.print("Antes: ");
        listaVacia.imprimirLista();

        //Lanza una excepción NoSuchElementException porque la cabeza apunta a null y no existe ningún elemento para eliminar.
        System.out.println("\nEn este caso el codigo lanzaria una Excepcion porque no hay ningun dato para eliminar y aqui terminaria el programa. Se deja comentado en el codigo");
        //Lo dejo comentado porque si no terminaria aqui las pruebas.
        //listaVacia.eliminarInicio();

        //Imprimo la lista nuevamente porque no eliminamos nada.
        System.out.print("\nDespués: ");
        listaVacia.imprimirLista();


//Metodo eliminarInicio() cuando la lista si contiene datos

        System.out.println("\n### 4. Metodo eliminarInicio cuando la lista contiene datos");

        //Imprimimos la lista anterior que tenia los numeros 10 y 20.
        System.out.print("Antes de eliminar: ");
        lista.imprimirLista();

        //Se elimina el primer dato que en este caso es 20 y se imprime el dato eliminado.
        System.out.println("Dato eliminado: " + lista.eliminarInicio());

        //Se imprime la lista despues de elimnar el dato.
        System.out.print("Después: ");
        lista.imprimirLista();


//Metodo obtener() cuando la lista esta vacia

        System.out.println("\n### 5. Metodo obtener() cuando la lista esta vacia");

        //Imprime la lista vacia que ya se habia creado anteriormente.
        System.out.print("Lista vacia: ");
        listaVacia.imprimirLista();

        //Lanza una excepción porque la lista no contiene ningun elemento.
        System.out.println("\nEn este caso tambien lanza una excepcion porque no existe ningun dato para obtener y terminaria el codigo. Se deja comentado.");
        //Lo dejo comentado porque tambien aqui terminaria el programa.
        // System.out.println(listaVacia.obtener(0));


//Metodo obtener() cuando si existe el dato solicitado.

        System.out.println("\n### 6. Metodo obtener() cuando si existe el dato solicitado.");

        //Agregamos mas elementos a la lista que ya teniamos creada.
        lista.agregarInicio(20);
        lista.agregarInicio(30);

        //Imprime la lista con los datos que ya se agregaron.
        System.out.print("Lista: ");
        lista.imprimirLista();

        //Se obtiene el dato de la posicion 1. Como los datos comienzan a contarse desde el 0 esperamos obtener el numero 20.
        System.out.println("Se obtendra el dato 1");
        System.out.println("Dato obtenido: " + lista.obtener(1));

//Metodo obtener() cuando no existe la posicion del dato que solicitamos.

        System.out.println("\n### 7. Obtener - Posición inexistente");

        //Imprime la lista que ya teniamos anteriormente.
        System.out.print("Lista: ");
        lista.imprimirLista();

        //Lanza una excepción IndexOutOfBoundsException porque se solicita una posicion que no existe en la lista.
        //Como ya es el ultimo metodo y aqui termina el codigo dejo que se muestre la excepcion.
        System.out.println("Se obtendra el dato 1");
        System.out.println(lista.obtener(5));

    }
}
