public class Funcionario {
    private String Nome;
    private String CPF;
    private double Salario;
    private String DataDeNascimento;

    public Funcionario(String Nome, String CPF, double Salario, String DataDeNascimento) {
        this.Nome = Nome;
        this.CPF = CPF;
        this.Salario = Salario;
        this.DataDeNascimento = DataDeNascimento;
 
   }
   public String getNome(){
    return Nome;
   }
   public String getCPF(){
    return CPF;
   }
   public double getSalario(){
    return Salario;
   }
   public String getDataDeNascimento(){
    return DataDeNascimento;
   }

}
