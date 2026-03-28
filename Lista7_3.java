/*Escreva uma hierarquia de classes com seus respectivos atributos e métodos para

representar o seguinte cenário.

1. Um banco administra contas que possuem um número e um saldo.

2. Existem 3 tipos de conta: conta comum, conta poupança e conta especial.

3. É possível depositar e sacar dinheiro das contas (não é possível sacar mais do que o

saldo disponível). Também é possível consultar o saldo das contas.

4. A conta especial possui um limite e é possível sacar além do saldo até o limite da

conta.

5. A conta poupança pode ter o saldo aumentado a partir de um percentual de

rendimento.

Criar métodos para sacar e depositar para todas as contas.



Criar o método render para conta poupança. */
abstract class Conta{
    protected String numero;
    protected double saldo;
    public Conta(String numero, double saldo){
        this.saldo = saldo;
        this.numero = numero;
    }
    public String getNumero(){
        return this.numero;
    }
    public double getSaldo(){
        return this.saldo;
    }
    public void depositar(double valor){
        if(valor > 0){
            this.saldo += valor;
        }
    }
    public void sacar(double valor){
        if(valor <= saldo){
            this.saldo -= valor;
        }
    }
    @Override
    public String toString() {
        return String.format("Conta: %s | Saldo: R$ %.2f", this.numero, this.saldo);
    }
}

class ContaComum extends Conta{
    public ContaComum(String numero, double valor){
        super(numero, valor);
    }
}

//class ContaEspecial extends Conta{}
public class Lista7_3 {
    public static void main(String[] args) {
        ContaComum cc = new ContaComum("221-2",500);
        String palavra = cc.toString();
        System.out.println(palavra);
        //System.out.printf("Saldo de %s eh: %.2f", cc.getNumero(), cc.getSaldo());
        cc.depositar(54);
        //System.out.printf("Saldo de %s eh: %.2f", cc.getNumero(), cc.getSaldo());

    }
}
