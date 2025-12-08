public abstract class Moeda {

    double valor;

    Moeda(Double valor){
        this.valor = valor;
    }

    abstract void info();
    abstract double converter();

}

