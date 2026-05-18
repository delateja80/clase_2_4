public class herenciaVirtual {
    public static void main(String[] args) {
        D d = new D();
        d.mensaje(); // Resuelve el conflicto usando el método de B
    }
    
}
interface A {
    default void mensaje() {
        System.out.println("Mensaje de A");
    }
}

interface B extends A {
    default void mensaje() {
        System.out.println("Mensaje de B");
    }
}

interface C extends A {
    default void mensaje() {
        System.out.println("Mensaje de C");
    }
}

// Java obliga a resolver el conflicto explicitamente
class D implements B, C {
    @Override
    public void mensaje() {
        B.super.mensaje(); // el programador decide
    }
}
