public class Empleado {
    // Atributos del empleado
    private String nombre;       // Nombre del empleado
    private double salario;      // Salario del empleado
    private String departamento; // Departamento al que pertenece
    // Constructor
    public Empleado(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    // Getter para el nombre
    public String getNombre() {
        return nombre;
    }
    // Getter para el salario
    public double getSalario() {
        return salario;
    }
    // Getter para el departamento
    public String getDepartamento() {
        return departamento;
    }

    // Metodo para mostrar la información del empleado
    public void mostrarInfo() {
        System.out.println(nombre + " _ " + salario + "€ _ " + departamento);
    }
}
