class Producto {
    private String nombre;
    private double precio;   
    private int cantidad;    

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return precio * cantidad;
    }

    public double aplicarDescuento(double porcentaje) {
        if (porcentaje <= 0) return calcularTotal();
        double total = calcularTotal();
        double desc = total * (porcentaje / 100.0);
        return Math.max(0, total - desc);
    }
}
