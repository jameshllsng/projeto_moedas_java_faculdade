import java.util.ArrayList;
import java.util.Scanner;

public class Cofrinho {

    Scanner scanner = new Scanner(System.in);

    private static ArrayList<Moeda> listaMoedas = new ArrayList<Moeda>();

    public void adicionar(Moeda m){
        listaMoedas.add(m);
    }
    public void remover(int tipo, double valor){
        for (int i = 0; i < listaMoedas.size(); i++){
            Moeda m = listaMoedas.get(i);
            if (tipo == 1 && m instanceof Real && m.valor == valor){
                listaMoedas.remove(i);
                break;
            }
            else if (tipo == 2 && m instanceof Dolar && m.valor == valor){
                listaMoedas.remove(i);
                break;
            }
            else if (tipo == 3 && m instanceof Euro && m.valor == valor){
                listaMoedas.remove(i);
                break;
            }
        }
    }

    public void totalConvertido(){
        double total = 0;
        for (int i = 0; i < listaMoedas.size(); i++){
            Moeda m = listaMoedas.get(i);
            total += m.converter();
        }
        System.out.println("Total convertido: R$" + total);
    }

    public void getListaMoedas() {
        System.out.println("\n=== LISTA DE ITENS ===");
        if (listaMoedas.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
        } else {
            for (Moeda moeda : listaMoedas) {
                moeda.info();
            }
        }
        System.out.println("=====================");
    }

}

