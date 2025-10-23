import java.util.Arrays;

public class EmpresaTransporte {
    private String nombre;
    private Vehiculo[] flota;
    private int contador;

    public EmpresaTransporte(String nombre, int capacidadMaxima) {
        this.nombre = nombre;
        this.flota = new Vehiculo[capacidadMaxima];
        this.contador = 0;
    }

    
    public void agregarVehiculo(Vehiculo v) {
        if (contador < flota.length) {
            flota[contador] = v;
            contador++;
        } else {
            System.out.println("No se pueden agregar más vehículos.");
        }
    }

    
    public void mostrarFlota() {
        System.out.println("=== Flota de " + nombre + " ===");
        for (int i = 0; i < contador; i++) {
            System.out.println(flota[i].mostrarDatos());
        }
    }

    
    public int calcularCapacidadTotal() {
        int total = 0;
        for (int i = 0; i < contador; i++) {
            total += flota[i].getCapacidad();
        }
        return total;
    }

    
    public void ordenarPorCapacidad() {
        Arrays.sort(flota, 0, contador, (v1, v2) -> Integer.compare(v2.getCapacidad(), v1.getCapacidad()));
    }

    
    public void buscarPorTipo(String tipo) {
        System.out.println("=== Vehículos del tipo " + tipo + " ===");
        for (int i = 0; i < contador; i++) {
            if (tipo.equalsIgnoreCase("Auto") && flota[i] instanceof Auto) {
                System.out.println(flota[i].mostrarDatos());
            } else if (tipo.equalsIgnoreCase("Camion") && flota[i] instanceof Camion) {
                System.out.println(flota[i].mostrarDatos());
            }
        }
    }
}