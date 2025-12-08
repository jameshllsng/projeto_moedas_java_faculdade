public class Dolar extends Moeda{

    Dolar(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        System.out.println("Dólar: "+ valor);
    }

    @Override
    double converter() {
        double taxaDoDolar = 5.42;
        return valor * taxaDoDolar;
    }
}
