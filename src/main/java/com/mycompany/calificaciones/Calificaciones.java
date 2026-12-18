/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calificaciones;

/**
 *
 * @author s8435
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Calificaciones {

    public record Entrega(String alumnoId, double calificacion) {}

    private final Map<String, Double> porAlumno = new HashMap<>();
    private final List<Entrega> ordenadas = new ArrayList<>();

    // Registrar o actualizar entrega (resuelve "corregir calificaciones erróneas")
    public void registrarOActualizar(String alumnoId, double calificacion) {
        porAlumno.put(alumnoId, calificacion);
        reconstruirOrden();
    }

    // Eliminar entrega inválida
    public boolean eliminar(String alumnoId) {
        if (porAlumno.remove(alumnoId) == null) {
            return false;
        }
        reconstruirOrden();
        return true;
    }

    private void reconstruirOrden() {
        ordenadas.clear();
        for (Map.Entry<String, Double> e : porAlumno.entrySet()) {
            ordenadas.add(new Entrega(e.getKey(), e.getValue()));
        }
        ordenadas.sort(Comparator.comparingDouble(Entrega::calificacion)
                                  .thenComparing(Entrega::alumnoId));
    }

    public List<Entrega> verOrdenadas() {
        return Collections.unmodifiableList(ordenadas);
    }

    public int totalEntregas() {
        return ordenadas.size();
    }

    public double minima() {
        return ordenadas.get(0).calificacion();
    }

    public double maxima() {
        return ordenadas.get(ordenadas.size() - 1).calificacion();
    }

    public Entrega enPosicion(int indice) {
        return ordenadas.get(indice);
    }

    public double mediana() {
        int n = ordenadas.size();
        if (n == 0) throw new IllegalStateException("Sin entregas");
        int mid = n / 2;
        if (n % 2 == 1) {
            return ordenadas.get(mid).calificacion();
        }
        return (ordenadas.get(mid - 1).calificacion() + ordenadas.get(mid).calificacion()) / 2.0;
    }

    public boolean existeCalificacion(double objetivo) {
        for (Entrega e : ordenadas) {
            if (Double.compare(e.calificacion(), objetivo) == 0) {
                return true;
            }
        }
        return false;
    }
        public static void main(String[] args) {
        Calificaciones gestor = new Calificaciones();
        gestor.registrarOActualizar("A01", 85.0);
        gestor.registrarOActualizar("A02", 95.0);
        gestor.registrarOActualizar("A03", 78.0);

        System.out.println("Ordenadas: " + gestor.verOrdenadas());
        System.out.println("Total: " + gestor.totalEntregas());
        System.out.println("Minima: " + gestor.minima());
        System.out.println("Maxima: " + gestor.maxima());
        System.out.println("Mediana: " + gestor.mediana());
        System.out.println("Existe 95.0?: " + gestor.existeCalificacion(95.0));

        gestor.registrarOActualizar("A03", 88.0);
        gestor.eliminar("A01");
        System.out.println("Tras corregir/eliminar: " + gestor.verOrdenadas());
    }

}