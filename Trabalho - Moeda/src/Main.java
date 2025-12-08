import java.util.Scanner;

void main() {

    Scanner scanner = new Scanner(System.in);
    int escolha;

    Cofrinho cofre = new Cofrinho();

    System.out.println("\n ======= COFRE =======");
    System.out.println("O que gostaria de fazer? \n 1 - Adicionar  \n 2 - Remover \n 3 - Listar \n 4 - Total \n 0 - Encerrar");
    System.out.println("========================");
    escolha = scanner.nextInt();

    while (escolha != 0) {
        switch (escolha) {
            case 1:
                int opcao = 0;
                while(opcao > 3 || opcao <= 0){
                    System.out.println("Escolha a moeda que deseja adicionar: \n 1 - Real \n 2 - Dólar \n 3 - Euro");
                    opcao = scanner.nextInt();
                }
                System.out.println("Informe o valor: ");
                double valorOpcao = scanner.nextDouble();

                Moeda moedaOpcao = null;
                if(opcao == 1){
                    moedaOpcao = new Real(valorOpcao);
                } else if (opcao == 2) {
                    moedaOpcao = new Dolar(valorOpcao);
                } else {
                    moedaOpcao = new Euro(valorOpcao);
                }
                cofre.adicionar(moedaOpcao);

                break;
            case 2:
                int opcao2 = 0;
                while(opcao2 > 3 || opcao2 <= 0){
                    System.out.println("Escolha a moeda que deseja remover: \n 1 - Real \n 2 - Dólar \n 3 - Euro");
                    opcao2 = scanner.nextInt();
                }
                System.out.println("Informe o valor: ");
                double valorOpcao2 = scanner.nextDouble();

                Moeda moedaOpcao2 = null;
                if(opcao2 == 1){
                    cofre.remover(opcao2, valorOpcao2);
                } else if (opcao2 == 2) {
                    cofre.remover(opcao2, valorOpcao2);
                } else {
                    cofre.remover(opcao2, valorOpcao2);
                }
                break;
            case 3:
                cofre.getListaMoedas();
                break;
            case 4:
                cofre.totalConvertido();
                break;
            default:
                System.out.println("Opção inválida!");
        }

        System.out.println("\n == PROGRAMA DE MOEDAS ==");
        System.out.println("O que gostaria de fazer? \n 1 - Adicionar  \n 2 - Remover \n 3 - Listar \n 4 - Total \n 0 - Encerrar");
        System.out.println("========================");
        escolha = scanner.nextInt();

    }
}
