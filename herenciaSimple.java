public class herenciaSimple {
    public static void main(String[] args) {
        Perro miPerro = new Perro("Rex", "Labrador");
        miPerro.comer();  // método heredado de Animal
        miPerro.dormir(); // método heredado de Animal
        miPerro.ladrar(); // método específico de Perro
    }
}

class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void comer() {
        System.out.println(nombre + " esta comiendo.");
    }

    public void dormir() {
        System.out.println(nombre + " esta durmiendo.");
    }
}

class Perro extends Animal {
    private String raza;

    public Perro(String nombre, String raza) {
        super(nombre);  // inicializa atributo del padre
        this.raza = raza;
    }

    public void ladrar() {
        System.out.println(nombre + " esta ladrando.");
    }
}
