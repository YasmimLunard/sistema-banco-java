
import javax.swing.JOptionPane;





public class Conta {
    private int numero;
    private String titular;
    private double saldo;

    public Conta(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
    public void depositar(double valor){
        if (valor > 0){
            this.saldo = valor + this.saldo;
        }else{
           JOptionPane.showMessageDialog(
            null,"Valor inválido!",
                   "ERRO",
                    JOptionPane.INFORMATION_MESSAGE
                    );
        }
    }
        public boolean sacar(double valor){
            if (valor > 0 && valor <= this.saldo){
            this.saldo = this.saldo - valor;
            return true;
           }else{
                   JOptionPane.showMessageDialog(
            null,"Saldo insuficiente!",
                   "ERRO",
                    JOptionPane.INFORMATION_MESSAGE
                    );
                   return false;
                   }
        }
        public void exibirSaldo(){
            JOptionPane.showMessageDialog(
            null,"Conta " +numero+ " - " 
                    +titular+ " | Saldo: R$ " +String.format("%.2f", saldo),
                    " ",
            JOptionPane.INFORMATION_MESSAGE
                    );
        }
    }

