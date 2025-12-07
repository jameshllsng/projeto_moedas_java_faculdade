public class Dolar extends Moeda{

    Dolar(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        System.out.println("Dólar: "+ valor);
    }

    @Override
    void converter() {

    }
}
