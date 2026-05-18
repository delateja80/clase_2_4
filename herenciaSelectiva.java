public class herenciaSelectiva {
    public static void main(String[] args) {
        Circulo miCirculo = new Circulo(5);
        System.out.println("Area del circulo: " + miCirculo.calcularArea()); // usa el metodo redefinido
        miCirculo.dibujar(); // usa el metodo heredado sin cambios
    }

}

class Figura {
    public double calcularArea() {
        return 0;
    }

    public void dibujar() {
        System.out.println("Dibujando figura generica.");
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {   // metodo seleccionado para redefinir
        return Math.PI * radio * radio;
    }
    // dibujar() se hereda sin modificacion
}
