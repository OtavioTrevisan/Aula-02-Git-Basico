public class Hello {
    public static void main(String[] args) {
        escreveSaudacao();
        Italiaano.escreveSaudacaoItaliano();
    }

    private static void escreveSaudacao() {
        System.out.println("Hello World!");
    }
}

class Italiaano {
    public static void escreveSaudacaoItaliano() {
        System.out.println("Ciao Mondo!");
    }
}

