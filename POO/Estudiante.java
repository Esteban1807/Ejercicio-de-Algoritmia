class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas != null ? notas.clone() : new double[0];
    }

    public double calcularPromedio() {
        if (notas.length == 0) return 0.0;
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }

    public boolean aprueba() {
        return calcularPromedio() >= 3.0;
    }

    public String getNombre() { return nombre; }
}