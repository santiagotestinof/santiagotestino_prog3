package uade.prog3.tpo.algorithm;

import org.springframework.stereotype.Component;
import uade.prog3.tpo.model.Item;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * UNIDAD: Divide y Conquista (clase 2)     PUNTAJE: 1 punto
 *
 * IMPORTANTE: no vale llamar a Collections.sort ni a Arrays.sort.
 * El punto se asigna por implementar el algoritmo, no por usarlo.
 */
@Component
public class Ordenamiento {

    /**
     * QuickSort sobre una lista de items.
     *
     * Se utiliza como pivote el último elemento.
     *
     * Complejidad esperada: O(n log n) promedio, O(n^2) peor caso.
     */
    public List<Item> quickSort(List<Item> items, Comparator<Item> criterio) {

        List<Item> resultado = new ArrayList<>(items);

        quickSortRec(resultado, 0, resultado.size() - 1, criterio);

        return resultado;
    }

    private void quickSortRec(List<Item> lista, int inicio, int fin,
                              Comparator<Item> criterio) {

        if (inicio < fin) {

            int posicionPivote = partition(lista, inicio, fin, criterio);

            quickSortRec(lista, inicio, posicionPivote - 1, criterio);
            quickSortRec(lista, posicionPivote + 1, fin, criterio);
        }
    }

    private int partition(List<Item> lista, int inicio, int fin,
                          Comparator<Item> criterio) {

        Item pivote = lista.get(fin);

        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (criterio.compare(lista.get(j), pivote) <= 0) {

                i++;

                Item aux = lista.get(i);
                lista.set(i, lista.get(j));
                lista.set(j, aux);
            }
        }

        Item aux = lista.get(i + 1);
        lista.set(i + 1, lista.get(fin));
        lista.set(fin, aux);

        return i + 1;
    }

    /**
     * MergeSort sobre una lista de items.
     *
     * Se divide la lista en dos mitades, se ordenan recursivamente
     * y luego se mezclan.
     *
     * La mezcla utiliza <= para mantener la estabilidad.
     *
     * Complejidad: O(n log n) siempre.
     */
    public List<Item> mergeSort(List<Item> items, Comparator<Item> criterio) {

        if (items.size() <= 1) {
            return new ArrayList<>(items);
        }

        int medio = items.size() / 2;

        List<Item> izquierda =
                mergeSort(items.subList(0, medio), criterio);

        List<Item> derecha =
                mergeSort(items.subList(medio, items.size()), criterio);

        return merge(izquierda, derecha, criterio);
    }

    private List<Item> merge(List<Item> izquierda,
                             List<Item> derecha,
                             Comparator<Item> criterio) {

        List<Item> resultado = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < izquierda.size() && j < derecha.size()) {

            if (criterio.compare(izquierda.get(i), derecha.get(j)) <= 0) {
                resultado.add(izquierda.get(i));
                i++;
            } else {
                resultado.add(derecha.get(j));
                j++;
            }
        }

        while (i < izquierda.size()) {
            resultado.add(izquierda.get(i));
            i++;
        }

        while (j < derecha.size()) {
            resultado.add(derecha.get(j));
            j++;
        }

        return resultado;
    }
}