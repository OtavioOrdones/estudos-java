
public class Contas{
    public static void main(String[] args) {
        Conta c=new Conta("Ana");
        c.depositar(100);
        c.sacar(30);
        System.out.println(c);
    }
}

class Conta{
    private String titular;
    private double saldo;

    public Conta(String titular){
        this.titular=titular;
    }

    public String gettitular(){
        return titular;
    }

    public double getSaldo(){
        return saldo;
    }

    public boolean depositar(double valor){
        if(valor>=0){
            this.saldo+=valor;
            return true;
        }
        return false;
    }

    public boolean sacar(double valor){
        if(valor>=0 && valor<saldo){
            this.saldo-=valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString(){
        return titular+" - R$ "+saldo;
    }
}