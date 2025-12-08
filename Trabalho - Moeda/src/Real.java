public class Real extends Moeda{

    Real(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        System.out.println("Real: "+ valor);
    }

    @Override
    double converter() {
        return valor;
    }
}
