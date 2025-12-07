public class Euro extends Moeda{


    Euro(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        System.out.println("Euro: "+ valor);
    }

    @Override
    void converter() {

    }
}
