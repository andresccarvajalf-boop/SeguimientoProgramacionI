import java.util.ArrayList;

public class Empresa {

    public ArrayList<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado emp) {
        if (emp != null) empleados.add(emp);
    }

    public String mostrarEmpleados() {

        if (empleados.isEmpty()) return "No hay empleados registrados";

        String resultado = "";

        for (Empleado e : empleados) {
            resultado += e.mostrarInformacion() + "\n\n";
        }

        return resultado;
    }

    public String buscarEmpleado(String documento) {

        if (documento == null) return "Documento inválido";

        for (Empleado e : empleados) {
            if (e.documento.equals(documento)) return e.mostrarInformacion();
        }

        return "Empleado no encontrado";
    }

    public String mayorSalario() {

        if (empleados.isEmpty()) return "No hay empleados registrados";

        Empleado mayor = empleados.get(0);

        for (Empleado e : empleados) {
            if (e.calcularSalarioNeto() > mayor.calcularSalarioNeto()) {
                mayor = e;
            }
        }

        return "Empleado con mayor salario:\n\n" + mayor.mostrarInformacion();
    }

    public double nominaTotal() {

        double total = 0;

        for (Empleado e : empleados) {
            total += e.calcularSalarioNeto();
        }

        return total;
    }

    public String mostrarResumenes() {

        if (empleados.isEmpty()) return "No hay empleados registrados";

        String resultado = "";

        for (Empleado e : empleados) {

            ResumenPago r = e.generarResumenPago();

            resultado += "Documento: " + r.documento() + "\n";
            resultado += "Nombre: " + r.nombre() + "\n";
            resultado += "Tipo: " + r.tipoEmpleado() + "\n"; // ← AQUÍ se usa el tipo
            resultado += "Salario bruto: " + r.salarioBruto() + "\n";
            resultado += "Descuentos: " + r.descuentos() + "\n";
            resultado += "Salario neto: " + r.salarioNeto() + "\n";
            resultado += "\n------------------------\n\n";
        }

        return resultado;
    }
}