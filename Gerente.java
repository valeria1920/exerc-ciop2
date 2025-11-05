public class Gerente extends Funcionario {
    public Gerente (String Nome, String CPF, double Salario, String DataDeNascimento){
        super (Nome, CPF, Salario, DataDeNascimento);
    }
    @Override
    public double getSalario(){
        return super.getSalario () + 2000.0;
    }
    
}
