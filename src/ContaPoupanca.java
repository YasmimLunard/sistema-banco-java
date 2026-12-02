
import javax.swing.JOptionPane;





public class ContaPoupanca extends Conta implements FechamentoMensal{
    private double taxaJuros;

    public ContaPoupanca(int numero, String titular, double taxaJuros) {
        super(numero, titular);
        this.taxaJuros = taxaJuros;
    }
    public void aplicarJuros(){
        double juros = getSaldo() * taxaJuros;
        super.depositar(juros);
        JOptionPane.showMessageDialog(
            null,"Juros de R$ " +String.format("%.2f", juros)+ 
                    " aplicados na conta " +getNumero(),
                    " ",
            JOptionPane.INFORMATION_MESSAGE
                    );
       
    }
 
    @Override
    public void fecharMes() {
        this.aplicarJuros();
    }

}
