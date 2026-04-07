
public class Empleado {
    public String tipo;
    public String nombre;
    public String documento;
    public int edad;
    public double salarioBase;
    public CategoriaEmpleado categoria;
    public double descuentoSalud;
    public double descuentoPension;

    public Empleado(String nombre, String documento, int edad,
                    double salarioBase, CategoriaEmpleado categoria,
                    double descuentoSalud, double descuentoPension) {

        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.salarioBase = salarioBase;
        this.categoria = categoria;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
    }

    public double calcularSalarioBruto() {
        return salarioBase;
    }

    public double calcularBonificacionCategoria() {

        if (categoria == CategoriaEmpleado.JUNIOR) {
            return salarioBase * 0.05;
        }

        if (categoria == CategoriaEmpleado.SEMI_SENIOR) {
            return salarioBase * 0.10;
        }

        if (categoria == CategoriaEmpleado.SENIOR) {
            return salarioBase * 0.15;
        }

        return 0;
    }

    public double calcularDescuentos() {

        double bruto = calcularSalarioBruto();

        double salud = bruto * descuentoSalud / 100;
        double pension = bruto * descuentoPension / 100;

        return salud + pension;
    }

    public double calcularSalarioNeto() {

        return calcularSalarioBruto() - calcularDescuentos();
    }

    public String mostrarInformacion() {

        String resultado = "";

        resultado += "Nombre: " + nombre + "\n";
        resultado += "Documento: " + documento + "\n";
        resultado += "Edad: " + edad + "\n";
        resultado += "Categoría: " + categoria + "\n";
        resultado += "Salario bruto: " + calcularSalarioBruto() + "\n";
        resultado += "Descuentos: " + calcularDescuentos() + "\n";
        resultado += "Salario neto: " + calcularSalarioNeto();

        return resultado;
    }

    public ResumenPago generarResumenPago() {

        return new ResumenPago(
                documento,
                nombre,
                "Empleado",
                calcularSalarioBruto(),
                calcularDescuentos(),
                calcularSalarioNeto()
        );
    }
}