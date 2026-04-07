public class EmpleadoTemporal extends Empleado {

    public int diasTrabajados;
    public double valorDia;

    public EmpleadoTemporal(String nombre, String documento, int edad,
                            double salarioBase, CategoriaEmpleado categoria,
                            double descuentoSalud, double descuentoPension,
                            int diasTrabajados, double valorDia) {

        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);

        this.diasTrabajados = diasTrabajados;
        this.valorDia = valorDia;
    }

    @Override
    public double calcularSalarioBruto() {

        double pagoDias = diasTrabajados * valorDia;
        double bonificacion = calcularBonificacionCategoria();

        return pagoDias + bonificacion;
    }

    @Override
    public String mostrarInformacion() {

        String resultado = "";

        resultado += "Tipo: Empleado Temporal\n";
        resultado += "Nombre: " + nombre + "\n";
        resultado += "Documento: " + documento + "\n";
        resultado += "Edad: " + edad + "\n";
        resultado += "Categoría: " + categoria + "\n";
        resultado += "Días trabajados: " + diasTrabajados + "\n";
        resultado += "Valor por día: " + valorDia + "\n";
        resultado += "Salario bruto: " + calcularSalarioBruto() + "\n";
        resultado += "Descuentos: " + calcularDescuentos() + "\n";
        resultado += "Salario neto: " + calcularSalarioNeto();

        return resultado;
    }
}