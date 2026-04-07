import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        Empresa empresa = new Empresa();
        boolean salir = false;

        while (!salir) {

            String opcion = JOptionPane.showInputDialog(
                    "MENU PARA INGRESAR EMPLEADO\n1.Planta\n2.Ventas\n3.Temporal\n4.Mostrar\n5.Buscar\n6.Mayor salario\n7.Nómina\n8.Resumen\n9.Salir"
            );

            if (opcion == null) ;

            switch (opcion) {

                case "1": agregar(empresa, "PLANTA"); break;
                case "2": agregar(empresa, "VENTAS"); break;
                case "3": agregar(empresa, "TEMPORAL"); break;
                case "4": JOptionPane.showMessageDialog(null, empresa.mostrarEmpleados()); break;

                case "5":
                    String documento = JOptionPane.showInputDialog("Documento:");
                    if (documento != null)
                        JOptionPane.showMessageDialog(null, empresa.buscarEmpleado(documento));
                    break;

                case "6": JOptionPane.showMessageDialog(null, empresa.mayorSalario()); break;
                case "7": JOptionPane.showMessageDialog(null, "Nómina: " + empresa.nominaTotal()); break;
                case "8": JOptionPane.showMessageDialog(null, empresa.mostrarResumenes()); break;
                case "9": salir = true; break;

                default: JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }

    // MÉTODO GENERAL (reemplaza los 3)
    public static void agregar(Empresa empresa, String tipo) {

        String nombre = JOptionPane.showInputDialog("Nombre:");
        String documento = JOptionPane.showInputDialog("Documento:");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));

        double salario = Double.parseDouble(JOptionPane.showInputDialog("Salario base:"));
        if (salario < 0) { JOptionPane.showMessageDialog(null, "Salario inválido"); return; }

        CategoriaEmpleado categoria = pedirCategoria();

        double salud = Double.parseDouble(JOptionPane.showInputDialog("Salud (%):"));
        double pension = Double.parseDouble(JOptionPane.showInputDialog("Pensión (%):"));

        if (salud < 0 || salud > 100 || pension < 0 || pension > 100) {
            JOptionPane.showMessageDialog(null, "Porcentajes inválidos");
            return;
        }

        if (tipo.equals("PLANTA")) {

            String cargo = JOptionPane.showInputDialog("Cargo:");
            int horas = Integer.parseInt(JOptionPane.showInputDialog("Horas extra:"));
            double valorHora = Double.parseDouble(JOptionPane.showInputDialog("Valor hora:"));
            double auxilio = Double.parseDouble(JOptionPane.showInputDialog("Auxilio:"));

            if (horas < 0 || valorHora < 0 || auxilio < 0) {
                JOptionPane.showMessageDialog(null, "Valores inválidos"); return;
            }

            empresa.agregarEmpleado(new EmpleadoPlanta(
                    nombre, documento, edad, salario, categoria,
                    salud, pension, cargo, horas, valorHora, auxilio
            ));
        }

        if (tipo.equals("VENTAS")) {

            double ventas = Double.parseDouble(JOptionPane.showInputDialog("Ventas:"));
            double comision = Double.parseDouble(JOptionPane.showInputDialog("Comisión (%):"));

            if (ventas < 0 || comision < 0 || comision > 100) {
                JOptionPane.showMessageDialog(null, "Valores inválidos"); return;
            }

            empresa.agregarEmpleado(new EmpleadoVentas(
                    nombre, documento, edad, salario, categoria,
                    salud, pension, ventas, comision
            ));
        }

        if (tipo.equals("TEMPORAL")) {

            int dias = Integer.parseInt(JOptionPane.showInputDialog("Días:"));
            double valorDia = Double.parseDouble(JOptionPane.showInputDialog("Valor día:"));

            if (dias < 0 || valorDia < 0) {
                JOptionPane.showMessageDialog(null, "Valores inválidos"); return;
            }

            empresa.agregarEmpleado(new EmpleadoTemporal(
                    nombre, documento, edad, salario, categoria,
                    salud, pension, dias, valorDia
            ));
        }
    }

public static CategoriaEmpleado pedirCategoria() {

    CategoriaEmpleado[] categorias = CategoriaEmpleado.values();

    CategoriaEmpleado seleccion = (CategoriaEmpleado) JOptionPane.showInputDialog(
            null,
            "Seleccione categoría:",
            "Categoría",
            0,
            null,
            categorias,
            categorias[0]
    );

    if (seleccion == null) {
        JOptionPane.showMessageDialog(null, "Categoría inválida");
        return CategoriaEmpleado.JUNIOR;
    }

    return seleccion;
}
}