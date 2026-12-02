
import javax.swing.JOptionPane;





public class ContaCorrente extends Conta implements FechamentoMensal {
private double taxaManutencao;

    public ContaCorrente(int numero, String titular, double taxaManutencao) {
        super(numero, titular);
        this.taxaManutencao = taxaManutencao;
    }

    
    public void cobrarManutencao(){
        if(sacar(taxaManutencao)){
             JOptionPane.showMessageDialog(
            null,"Manutenção de R$ " 
                     +String.format("%.2f", taxaManutencao)+ 
                     " cobrada da conta " +getNumero(),
                    "",
            JOptionPane.INFORMATION_MESSAGE
                    );
        }
     
    }

    @Override
    public void fecharMes(){
        this.cobrarManutencao();
    }
    
    
}

