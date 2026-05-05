import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[][] produtos = new String[3][3];
        produtos[0][0] = "110";
        produtos[0][1] = "TV";
        produtos[0][2] = "5.300";

        produtos[1][0] = "335";
        produtos[1][1] = "computador";
        produtos[1][2] = "3.150";

        produtos[2][0] = "545";
        produtos[2][1] = "Camiseta";
        produtos[2][2] = "75.89";


        for (String[] produto : produtos) {
            for (String dadosDoProduto : produto) {
                System.out.print(dadosDoProduto + " ");
            }
            System.out.println();
        }

        Scanner scanner =new Scanner(System.in);

        System.out.print("Digite o codigo do produto que você deseja buscar: ");
        String codigoDoProduto = scanner.nextLine();

         boolean produtoEncontrado = false;

        for (String [] produto : produtos){
          if( produto[0].equals(codigoDoProduto)){
              System.out.println("Produto encontrado");
              System.out.println("Código: " + produto[0] + " Nome: " + produto[1] + " Preço: " + produto[2]);
              produtoEncontrado = true;
              break;
            }
          }
        if (!produtoEncontrado) {
            System.out.println("Produto não encontrado");
        }
        }
    }



