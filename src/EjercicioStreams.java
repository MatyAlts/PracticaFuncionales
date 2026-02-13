import java.util.*;
import java.util.stream.*;

/**
 * EJERCICIO PRACTICO: Procesador de Productos con Streams
 *
 * Completa cada ejercicio reemplazando los "TODO" con codigo funcional.
 * Usa Streams, lambdas e interfaces funcionales segun lo visto en clase.
 *
 * Tip: Ejecuta el programa despues de completar cada ejercicio para
 * verificar tus resultados.
 */
public class EjercicioStreams {

    public static List<Producto> crearInventario() {
        return Arrays.asList(
            new Producto("Laptop",        1200.00, "Electronica",  5),
            new Producto("Mouse",           25.00, "Electronica", 50),
            new Producto("Teclado",         45.00, "Electronica", 30),
            new Producto("Monitor",        350.00, "Electronica", 12),
            new Producto("Escritorio",     200.00, "Muebles",      8),
            new Producto("Silla Gamer",    450.00, "Muebles",      6),
            new Producto("Lampara",         35.00, "Muebles",     20),
            new Producto("Cuaderno",         5.00, "Papeleria",  100),
            new Producto("Boligrafo",        2.50, "Papeleria",  200),
            new Producto("Mochila",         60.00, "Papeleria",   15),
            new Producto("Audifonos",       80.00, "Electronica", 25),
            new Producto("Cable USB",        8.00, "Electronica", 80),
            new Producto("Estante",        150.00, "Muebles",     10),
            new Producto("Webcam",          95.00, "Electronica", 18)
        );
    }

    public static void main(String[] args) {
        List<Producto> productos = crearInventario();

        System.out.println("==============================================");
        System.out.println("  EJERCICIO PRACTICO - STREAMS EN JAVA");
        System.out.println("==============================================\n");

        // ---------------------------------------------------------------
        // EJERCICIO 1: FILTER + FOREACH
        // Imprime los productos de la categoria "Electronica"
        // que cuesten mas de $50
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 1: Electronica > $50 ---");

        // TODO: Usa productos.stream(), filter() y forEach()
        //productos.stream()..



        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 2: MAP + COLLECT
        // Obtiene una lista con SOLO los nombres de todos los productos
        // en mayusculas
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 2: Nombres en mayusculas ---");

        // TODO: Usa stream(), map() y collect() para crear List<String>
        // List<String> nombres = ...


        //System.out.println(nombres);
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 3: FILTER + SORTED + COLLECT
        // Obtiene los productos con precio > $30, ordenados por precio
        // de menor a mayor, y los guarda en una nueva lista
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 3: Productos > $30 ordenados ---");

        // TODO: Usa filter(), sorted() con Comparator y collect()
        // List<Producto> ordenados = ...

        // ordenados.forEach(System.out::println);
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 4: REDUCE
        // Calcula el valor total del inventario (precio * stock de cada
        // producto, sumados)
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 4: Valor total del inventario ---");

        // TODO: Usa stream(), map() para obtener precio*stock, luego reduce()
        // double valorTotal = ...

        // System.out.println("Valor total: $" + valorTotal);
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 5: DISTINCT + COUNT
        // Cuenta cuantas categorias diferentes existen en el inventario
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 5: Categorias unicas ---");

        // TODO: Usa map() para extraer categorias, distinct() y count()
        // long totalCategorias = ...

        // System.out.println("Categorias distintas: " + totalCategorias);
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 6: GROUPING BY (Collectors.groupingBy)
        // Agrupa los productos por categoria.
        // El resultado debe ser un Map<String, List<Producto>>
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 6: Agrupados por categoria ---");

        // TODO: Usa collect(Collectors.groupingBy(...))
        // Map<String, List<Producto>> porCategoria = ...

        // porCategoria.forEach((cat, prods) -> {
        //     System.out.println(cat + ":");
        //     prods.forEach(p -> System.out.println("  " + p));
        // });
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 7: OPTIONAL con findFirst
        // Busca el primer producto que tenga stock mayor a 100.
        // Si no existe, imprime "No encontrado"
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 7: Primer producto con stock > 100 ---");

        // TODO: Usa filter(), findFirst() y orElse() u orElseThrow()
        // Optional<Producto> encontrado = ...

        // System.out.println(encontrado...);
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 8: ESTADISTICAS (DoubleSummaryStatistics)
        // Obtiene las estadisticas de precios: min, max, promedio, suma
        // Tip: usa mapToDouble() y summaryStatistics()
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 8: Estadisticas de precios ---");

        // TODO: Usa mapToDouble() y summaryStatistics()
        // DoubleSummaryStatistics stats = ...

        // System.out.println("Precio minimo:  $" + stats.getMin());
        // System.out.println("Precio maximo:  $" + stats.getMax());
        // System.out.println("Precio promedio: $" + stats.getAverage());
        // System.out.println("Suma total:     $" + stats.getSum());
        System.out.println();

        // ---------------------------------------------------------------
        // EJERCICIO 9: PIPELINE COMPLETO
        // En UN solo pipeline: filtra productos de Electronica con
        // stock > 10, transforma a "NOMBRE: $precio", ordena
        // alfabeticamente y recolecta en una lista de Strings
        // ---------------------------------------------------------------
        System.out.println("--- Ejercicio 9: Pipeline completo ---");

        // TODO: Un unico pipeline que combine filter, map, sorted, collect
        // List<String> resultado = ...

        // resultado.forEach(System.out::println);
        System.out.println();

        System.out.println("==============================================");
        System.out.println("  FIN DEL EJERCICIO");
        System.out.println("==============================================");
    }
}
