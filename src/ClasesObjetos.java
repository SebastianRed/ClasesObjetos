public class ClasesObjetos {

	public static void main(String[] args) { 
		Persona p = new Persona();
		Persona p2 = new Persona();
		p.nombre = "Luis";
		p2.nombre = "Otro Luis";
		p.saludar();
		p2.saludar();

        Mascotas mascota = new Mascotas();
        mascota.nombre = "Luna";
        mascota.tipo = "Perro";
        mascota.edad = 3;
        mascota.mostrarInfo();
	}
}

class Persona {
	String nombre;
	int edad;
	int estatura;
	int peso;

	void saludar() {
		System.out.println("Hola, soy " + nombre);
	}
}

class Mascotas {
    String nombre;
    String tipo;
    int edad;

    public void mostrarInfo() {
        System.out.println("--- Información de la mascota ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Mi mascota se llama " + nombre + ", es un " + tipo + " y tiene " + edad + " años.");
    }
}