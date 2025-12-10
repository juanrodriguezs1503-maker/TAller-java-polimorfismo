public class Main {

    public static void main(String[] args) {

        // Empleados a sueldo fijo
        empleado emp1 = new empleadoSueldoFijo("Gonzalo ramirez", 1, 3_273_200, 6);
        empleado emp2 = new empleadoSueldoFijo("Monica Fuentes", 2);

        // Empleados por horas
        empleado emp3 = new empleadoPorHoras("Camila Roman", 3, 2000, 149);
        empleado emp4 = new empleadoPorHoras("Ana Piedra", 4, 9250, 1253);

        // Arreglo polimórfico
        empleado[] empleados = { emp1, emp2, emp3, emp4 };

        System.out.println("-----------------------info-----------------------");
        System.out.println();

        for (empleado emp : empleados) {
            emp.mostrarInfo();
            System.out.println("Salario: " + emp.calcularSalario());
            System.out.println("///////////////////////////////////////////");
        }
    }
}
