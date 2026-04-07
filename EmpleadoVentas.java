public class EmpleadoVentas extends Empleado {

    public double totalVentas;
    public double porcentajeComision;

    public EmpleadoVentas(String nombre, String documento, int edad,
                          double salarioBase, CategoriaEmpleado categoria,
                          double descuentoSalud, double descuentoPension,
                          double totalVentas, double porcentajeComision) {

        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);

        this.totalVentas = totalVentas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSalarioBruto() {

        double comision = totalVentas * porcentajeComision / 100;
        double bonificacion = calcularBonificacionCategoria();

        return salarioBase + bonificacion + comision;
    }

    @Override
    public String mostrarInformacion() {

        String resultado = "";

        resultado += "Tipo: Empleado Ventas\n";
        resultado += "Nombre: " + nombre + "\n";
        resultado += "Documento: " + documento + "\n";
        resultado += "Edad: " + edad + "\n";
        resultado += "Categoría: " + categoria + "\n";
        resultado += "Total ventas: " + totalVentas + "\n";
        resultado += "Porcentaje comisión: " + porcentajeComision + "\n";
        resultado += "Salario bruto: " + calcularSalarioBruto() + "\n";
        resultado += "Descuentos: " + calcularDescuentos() + "\n";
        resultado += "Salario neto: " + calcularSalarioNeto();

        return resultado;
    }
}