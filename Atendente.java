public class Atendente extends Funcionario{
    private double Comissao;
    public Atendente (String Nome, String CPF, double Salario, String DataDeNascimento, double Comissao){
        super (Nome, CPF, Salario, DataDeNascimento);
        this.Comissao=Comissao;
    }
    @Override
    public double getSalario(){
        return super.getSalario() + Comissao;

    } 

    
}
