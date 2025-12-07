import java.util.ArrayList;
import java.util.Scanner;

public class Cofrinho {

    Scanner scanner = new Scanner(System.in);

    //0 = Real, 1 = Dolar, 2 = Euro
    private static ArrayList<Double> listaMoedas = new ArrayList<Double>();


//    Função listar
//    public void listagemMoedas() {
//        System.out.println("\n=== LISTA DE ITENS ===");
//        if (listaMoedas.isEmpty()) {
//            System.out.println("Nenhum item cadastrado.");
//        } else {
//            for (int i = 0; i < listaMoedas.size(); i++) {
//                System.out.println((i + 1) + ". " + listaMoedas.get(i));
//            }
//        }
//        System.out.println("=====================");
//    }

    public void adicionar(){
        System.out.println("Escolha um país: \n 1 - Brasil \n 2 - EUA \n 3 - Espanha");
        int pais = scanner.nextInt();
        System.out.println("Informe o valor: ");
        double valor = scanner.nextFloat();
        switch (pais) {
            case 1:
                listaMoedas.set(0, valor);
                break;
            case 2:
                listaMoedas.set(1, valor);
                break;
            case 3:
                listaMoedas.set(2, valor);
                break;
        }

    }
    public void remover(){

    }

    public void totalConvertido(){

    }

    //Getter e Setter ofericido para ser criado automaticamente pelo proprio IntelliJ
    public ArrayList<Double> getListaMoedas() {
        System.out.println("\n=== LISTA DE ITENS ===");
        if (listaMoedas.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
        } else {
            for (int i = 0; i < listaMoedas.size(); i++) {
                System.out.println((i + 1) + ". " + listaMoedas.get(i));
            }
        }
        System.out.println("=====================");
        return listaMoedas;
    }
    public void setListaMoedas(ArrayList<Double> listaMoedas) {
        Cofrinho.listaMoedas = listaMoedas;
    }
}
