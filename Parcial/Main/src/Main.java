public class Main {
    public static void main(String[] args) {
        EmpresaTransporte empresa = new EmpresaTransporte("Transporte 2025", 10);

        Vehiculo v1 = new Auto("AA123BB", "Toyota", 5, 5);
        Vehiculo v2 = new Auto("BB234CC", "Ford", 4, 4);
        Vehiculo v3 = new Camion("CC345DD", "Scania", 10, 15.5);
        Vehiculo v4 = new Camion("DD456EE", "Volvo", 8, 12.0);

        empresa.agregarVehiculo(v1);
        empresa.agregarVehiculo(v2);
        empresa.agregarVehiculo(v3);
        empresa.agregarVehiculo(v4);
        empresa.mostrarFlota();
        empresa.ordenarPorCapacidad();
        System.out.println("\n=== Flota ordenada por capacidad (de mayor a menor) ===");
        empresa.mostrarFlota();
        System.out.println();
        empresa.buscarPorTipo("Auto");
        System.out.println();
        empresa.buscarPorTipo("Camion");
        System.out.println("\nCapacidad total de la flota: " + empresa.calcularCapacidadTotal());
    }
}