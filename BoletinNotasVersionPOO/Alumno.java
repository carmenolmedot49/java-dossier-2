package BoletinNotasVersionPOO;

import java.util.ArrayList;
import java.util.List;


class Alumno {

    // Atributos del alumno
    private String nombre;
    private List<Double> notas;

    // Constructor
    public Alumno(String nombre) {
        this.nombre = nombre;
        this.notas = new ArrayList<>();
    }

    // Getter del nombre
    public String getNombre() {
        return nombre;
    }

    // Getter de las notas
    public List<Double> getNotas() {
        return notas;
    }

    // Añadir una nota
    public void agregarNota(double nota) {
        notas.add(nota);
    }

    // Calcular la media utilizando Streams
    public double calcularMedia() {
        return notas.stream()
                .mapToDouble(nota -> nota)
                .average()
                .orElse(0);
    }
}