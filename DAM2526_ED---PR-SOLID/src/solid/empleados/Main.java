package solid.empleados;

public class Main {
    public static void main(String[] args) {

        Empleado empleado = new Empleado(1, "Juan Pérez", "Desarrollador");

        new GestEmpleados().guardarEmpleado(empleado);
        new InfoEmpleados().generarInformeEmpleado(empleado);
        new GestEmpleados().eliminarEmpleado(empleado);
    }
}
