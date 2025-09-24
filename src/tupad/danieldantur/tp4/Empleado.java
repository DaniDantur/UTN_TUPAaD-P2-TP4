package tupad.danieldantur.tp4;

public class Empleado {
    private static int totalEmpleados;

    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        Empleado.totalEmpleados++;
    }

    public Empleado(String nombre, String puesto) {
        Empleado.totalEmpleados++;
        this.id = Empleado.totalEmpleados;
        this.salario = 50000.0;
        this.nombre = nombre;
        this.puesto = puesto;
    }

    public void actualizarSalario(double porcentaje) {
        this.salario = this.salario * (1 + (porcentaje / 100));
    }

    public void actualizarSalario(int aumentoFijo) {
        // Estoy asumiendo que las sumas serán números sin decimales
        // y normalmente "redondos". Ej: 10.000,00
        this.salario += aumentoFijo;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", puesto='" + puesto + '\'' +
                ", salario=" + salario +
                "'}";
    }

    public static int mostrarTotalEmpleados() {
        return Empleado.totalEmpleados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    
}
