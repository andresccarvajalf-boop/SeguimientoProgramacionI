public class EmpleadoPlanta extends Empleado {

    public String cargo;
    public int horasExtra;
    public double valorHoraExtra;
    public double auxilioTransporte;

    public EmpleadoPlanta(String nombre, String documento, int edad,
                          double salarioBase, CategoriaEmpleado categoria,
                          double descuentoSalud, double descuentoPension,
                          String cargo, int horasExtra,
                          double valorHoraExtra, double auxilioTransporte) {

        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);

        this.cargo = cargo;
        this.horasExtra = horasExtra;
        this.valorHoraExtra = valorHoraExtra;
        this.auxilioTransporte = auxilioTransporte;
    }

    @Override
    public double calcularSalarioBruto() {

        double extra = horasExtra * valorHoraExtra;
        double bonificacion = calcularBonificacionCategoria();

        return salarioBase + bonificacion + extra + auxilioTransporte;
    }

    @Override
    public String mostrarInformacion() {

        String resultado = "";

        resultado += "Tipo: Empleado Planta\n";
        resultado += "Nombre: " + nombre + "\n";
        resultado += "Documento: " + documento + "\n";
        resultado += "Cargo: " + cargo + "\n";
        resultado += "Salario neto: " + calcularSalarioNeto();

        return resultado;
    }
}