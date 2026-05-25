public class App {
    public static void main(String[] args) {
        // Ejercicio 1: Mascota
        System.out.println("=== EJERCICIO 1: MASCOTAS ===");
        Mascota mascota1 = new Mascota("Firulais", "Perro", 3);
        Mascota mascota2 = new Mascota("Michi", "Gato", 2);
        
        mascota1.mostrarInfo();
        mascota2.mostrarInfo();
        
        // Ejercicio 2: Telefono
        System.out.println("\n=== EJERCICIO 2: TELEFONO ===");
        Telefono telefono = new Telefono("Samsung", "A15", 250.0);
        
        System.out.println("Información inicial:");
        telefono.mostrarInfo();
        
        System.out.println("\nCambiando precio a 300:");
        telefono.setPrecio(300);
        telefono.mostrarInfo();
        
        System.out.println("\nIntentando precio negativo:");
        telefono.setPrecio(-100);
        telefono.mostrarInfo();
    }
}
