/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package me.accesodatos.hibernate.matriculacion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Matricula;
import me.accesodatos.hibernate.modelo.Modulo;

public class SimulacionMatriculacion {
    
    private static final int MAX_MATRICULAS = 5;

    public static void simulacionMatriculacion(String nombre_pu) {

        MatriculacionServicio ms = new MatriculacionServicio(nombre_pu);

        List<Matricula> existentes = ms.listarMatriculas();
        List<Alumno> alumnos = ms.listarAlumnos();
        List<Modulo> modulos = ms.listarModulos();

        if (existentes == null || alumnos == null || modulos == null) {
            return;
        }

        if (alumnos.isEmpty() || modulos.isEmpty()) {
            System.out.println("Faltan datos: ingesta antes los alumnos (1) y los módulos (10).");
            return;
        }

        int disponibles = MAX_MATRICULAS - existentes.size();
        if (disponibles <= 0) {
            System.out.printf("La tabla ya tiene %d matrículas (máximo %d). Usa la opción 23 para vaciarla.%n",
                    existentes.size(), MAX_MATRICULAS);
            return;
        }

        Set<Integer> modulosUsados = new HashSet<>();
        for (Matricula m : existentes) {
            modulosUsados.add(m.getModuloFP().getId());
        }
        List<Modulo> modulosLibres = new ArrayList<>();
        for (Modulo modulo : modulos) {
            if (!modulosUsados.contains(modulo.getId())) {
                modulosLibres.add(modulo);
            }
        }

        int total = Math.min(disponibles, modulosLibres.size());
        if (total == 0) {
            System.out.println("No quedan módulos libres para matricular.");
            return;
        }

        System.out.println("\n--- Simulación de matriculación ---");
        for (int i = 0; i < total; i++) {
            Alumno alumno = alumnos.get(i % alumnos.size());
            Modulo modulo = modulosLibres.get(i);

            ms.matriculacion(modulo, alumno);
            System.out.printf("Matriculado: %s %s -> %s%n", alumno.getNombre(), alumno.getApellidos(), modulo);
        }

        List<Matricula> actuales = ms.listarMatriculas();
        if (actuales != null) {
            System.out.printf("%nMatrículas en la tabla: %d (máximo %d)%n%n", actuales.size(), MAX_MATRICULAS);
        }
    }

}
