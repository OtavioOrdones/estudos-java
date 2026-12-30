import java.util.ArrayList;
import java.util.Scanner;

public class Produtos{

    public static void main(String[] args) {
        Scanner dado=new Scanner(System.in);
        ArrayList<Item> lista=new ArrayList<>();

        // No main, para o produto 1:
        System.out.print("Digite o nome do produto 1: ");
        Item i1 = new Item(dado.nextLine()); 

        boolean gravou;
        do {
            System.out.print("Digite o preço do produto 1: ");
            gravou = i1.setPreco(dado.nextDouble());
            dado.nextLine();   // limpa o buffer
            if (!gravou) {
                System.out.println("Preço inválido, digite novamente!");
            }
        } while (!gravou);

        lista.add(i1);


        System.out.print("Digite o nome do produto 2: ");
        Item i2 = new Item(dado.nextLine()); 

        do {
            System.out.print("Digite o preço do produto 2: ");
            gravou = i2.setPreco(dado.nextDouble());
            dado.nextLine();   // limpa o buffer
            if (!gravou) {
                System.out.println("Preço inválido, digite novamente!");
            }
        } while (!gravou);

        lista.add(i2);

        double soma = 0;
        for (Item item : lista) {
            item.mostrar();
            soma += item.getPreco();
        }
        System.out.printf("Soma dos preços: %.2f%n", soma);
    }

}

class Item{
    private String nome;
    private double preco;

    public Item(String nome){
        this.nome=nome;
    }

    public double getPreco(){
        return preco;
    }
    public boolean setPreco(double preco){
        if(preco>0){
            this.preco=preco;
            return true;
        }
        return false;
    }

    public void mostrar(){
        System.out.println("Produto: "+nome+"- R$ "+preco);

    }

    @Override
    public String toString(){
        return nome+" - R$ "+preco;
    }


}
