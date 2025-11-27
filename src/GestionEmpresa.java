import java.util.Scanner;
public class GestionEmpresa {
    // Constante que define el número máximo de empleados
    private static final int MAX_EMPLEADOS = 10;
    // Array que almacena los empleados
    private Empleado[] empleados = new Empleado[MAX_EMPLEADOS];
    // Contador de empleados actuales
    private int contador = 0;

    // Metodo para contratar un nuevo empleado
    public void contratarEmpleado(String nombre, double salario, String departamento) {
        if (contador < MAX_EMPLEADOS) {
            // Creamos el empleado y lo añadimos al array
            empleados[contador++] = new Empleado(nombre, salario, departamento);
            System.out.println("Empleado contratado: " + nombre);
        } else {
            // No se pueden contratar más empleados
            System.out.println("No se pueden contratar más empleados.");
        }
    }
    // Metodo para mostrar información de todos los empleados
    public void mostrarEmpleados() {
        System.out.println("Lista de empleados:");
        for (int i = 0; i < contador; i++) {
            empleados[i].mostrarInfo();
        }
    }
    // Metodo para calcular la nómina total de la empresa
    public void calcularNominaTotal() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            total += empleados[i].getSalario();
        }
        System.out.println("Nómina total: " + total + "€");
    }
    // Metodo para buscar un empleado por nombre
    public void buscarEmpleado(String nombre) {
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (empleados[i].getNombre().equalsIgnoreCase(nombre)) {
                empleados[i].mostrarInfo();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Empleado no encontrado: " + nombre);
        }
    }

    // Metodo principal
    public static void main(String[] args) {
        GestionEmpresa empresa = new GestionEmpresa();
        Scanner sc = new Scanner(System.in);
        // Contrato 4 empleados de ejemplo
        empresa.contratarEmpleado("Ana", 1500, "Ventas");
        empresa.contratarEmpleado("Luis", 1800, "IT");
        empresa.contratarEmpleado("Marta", 2000, "Marketing");
        empresa.contratarEmpleado("Pedro", 2200, "Finanzas");
        // Muestro la lista de empleados
        empresa.mostrarEmpleados();
        // Calculo y mostramos la nómina total
        empresa.calcularNominaTotal();
        // Busco un empleado por nombre
        System.out.print("Buscar empleado por nombre: ");
        String nombre = sc.nextLine();
        empresa.buscarEmpleado(nombre);
    }
}

