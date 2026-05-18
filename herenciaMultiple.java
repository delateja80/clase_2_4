public class herenciaMultiple {
    public static void main(String[] args) {
        Pato miPato = new Pato();
        miPato.volar();  // método de Volador
        miPato.nadar();  // método de Nadador
        miPato.graznar(); // método específico de Pato
    }
    
}

interface Volador {
    void volar();
}

interface Nadador {
    void nadar();
}

class Pato implements Volador, Nadador {

    @Override
    public void volar() {
        System.out.println("El pato vuela bajo.");
    }

    @Override
    public void nadar() {
        System.out.println("El pato nada en el estanque.");
    }

    public void graznar() {
        System.out.println("El pato grazna.");
    }
}
