public class Hello {
    public static void main(String[] args) {
        escreveSaudacao();
        Alemon.escreveSaudacaoAlemao();
    }

    private static void escreveSaudacao() {
        System.out.println("Hello World!");
    }
}

class Alemon {
    public static void escreveSaudacaoAlemao() {
        System.out.println("Hallo Welt!");
    }
}