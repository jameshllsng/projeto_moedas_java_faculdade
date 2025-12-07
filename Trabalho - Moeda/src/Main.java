import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);

    int escolha;

    System.out.println("\n == PROGRAMA DE MOEDAS ==");
    System.out.println("O que gostaria de fazer? \n 1 - Adicionar  \n 2 - Remover \n 3 - Listar \n 4 - Total");
    System.out.println("========================");
    escolha = scanner.nextInt();


    try{
        Cofrinho cofre1 = new Cofrinho();
        if (escolha == 1){
            cofre1.adicionar();
        }
        else if (escolha == 2){
            cofre1.remover();
        }
        else if (escolha == 3){
            ArrayList<Double> listaMoedas = cofre1.getListaMoedas();
        }
        else if (escolha == 4){
            cofre1.totalConvertido();
        }
        else {
            System.out.println("Escolheu um número fora das opções!");
        }
    }catch (Exception e){
        System.out.println(e);
    }



}
