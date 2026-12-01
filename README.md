# U2-R1-Estructura-de-datos
## 1. Metodo agregar al inicio

<img width="574" height="366" alt="image" src="https://github.com/user-attachments/assets/9ad59abd-1de0-4ed9-b0ff-5b1c4a1fb566" /><br><br>

#### Método `agregarInicio()`

1. **Paso 1:** Se crea un nuevo nodo con la instrucción:
   ```java
   Nodo<T> nuevo = new Nodo<>(dato);
   ```

2. **Paso 2:** Hace que el nuevo nodo apunte a la cabeza con la siguiente instrucción:
   ```java
   nuevo.setSiguiente(cabeza);
   ```

3. **Paso 3:** El nuevo nodo se asigna como la cabeza:
   ```java
   cabeza = nuevo;
   ```
   Así ya tendremos el nodo creado en la cabeza de la lista.

#### Fin del método `agregarInicio()`<br><br>

  

### Pruebas del metodo agregar inicio

<img width="1097" height="440" alt="image" src="https://github.com/user-attachments/assets/48adaf06-e06c-48ca-821f-1fb631779aa8" /><br><br>

## 2. Metodo eliminar Inicio

<img width="567" height="335" alt="image" src="https://github.com/user-attachments/assets/81b3de32-afbc-4ce8-b13e-dabb8eaf3b6c" /><br><br>

#### Método `eliminarInicio()`

1. **Paso 1:** El primer paso es verificar si nuestra lista contiene datos. Si la cabeza de la lista apunta a `null`, significa que no hay datos para eliminar y termina la ejecución del método:
   ```java
   if (cabeza == null) {
       // Si está vacía, lanza una excepción y termina el método.
       throw new java.util.NoSuchElementException("La lista está vacía");
   }
   ```

2. **Paso 2:** Cuando la cabeza de la lista apunta a un siguiente nodo, significa que sí existen datos para eliminar. En este paso se guarda el primer elemento de la lista en la variable `dato` para mostrarlo después de eliminarlo:
   ```java
   T dato = cabeza.getDato();
   ```

3. **Paso 3:** Se actualiza la cabeza al siguiente nodo y asi se elimina el primero:
   ```java
   cabeza = cabeza.getSiguiente();
   ```

4. **Paso 3:** Esta instruccion lleva un contador de los nodos del arreglo. Al eliminar un nodo disminuye el contador:
   ```java
   tamaño--;
   ```

4. **Paso 3:** Regresa el dato que guardamos al principio:
   ```java
   return dato;
   ```
   

#### Fin del método `eliminarInicio()`<br><br>



### Pruebas del metodo elimnarInicio()

<img width="1542" height="486" alt="image" src="https://github.com/user-attachments/assets/82655ac1-d9fa-4bd2-829f-0acf862db11e" /><br><br>


## 3. Metodo Obtener

<img width="1232" height="1601" alt="image" src="https://github.com/user-attachments/assets/4b74a8b6-cf25-4931-af2c-d7a50a3d2b41" /><br><br>

#### Método `obtener()`

1. **Paso 1:** Primero verifica que la posición del dato que queremos obtener este dentro del rango de la lista. Si la posición es menor a 0 o mayor/igual al tamaño de la lista, lanza una excepción y termina el método:
   ```java
   if (pos < 0 || pos >= tamaño) {
       // Si la posición no existe, lanza una excepción y termina el método.
       throw new IndexOutOfBoundsException("No existe esa posicion en la lista");
   }
   ```

2. **Paso 2:** Crea una referencia en la variable `actual` que apunta a la cabeza de la lista para empezar a recorrerla desde el inicio:
   ```java
   Nodo<T> actual = cabeza;
   ```

3. **Paso 3:** Recorre la lista con un ciclo hasta llegar a la posición del dato que se quiere obtener:
   ```java
   for (int i = 0; i < pos; i++) {
       // En cada recorrido avanza una posición si aún no llega a la solicitada.
       actual = actual.getSiguiente();
   }
   ```

4. **Paso 4:** Cuando encuantra el nodo de la posición solicitada, devuelve el ultimo dato que se guardo en la variable `actual` cuando termino el ciclo anterior:
   ```java
   return actual.getDato();
   ```

#### Fin del método `obtener()`<br><br>



### Pruebas del metodo Obtener
<img width="1542" height="486" alt="image" src="https://github.com/user-attachments/assets/0828b6a9-fa94-4a6f-92f6-d22da2517b2b" />
