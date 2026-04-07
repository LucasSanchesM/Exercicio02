package exercicio02;

public class Aluno {
    private int ra;
    private String aluno;
    private String email;
    private int celular;
    
    public void setRa(int entraRa){
        this.ra = entraRa;
    }
    
    public void setAluno(String entraAluno){
        this.aluno = entraAluno;
    }
    public void setEmail(String entraEmail){
        this.email = entraEmail;
    }
    public void setCelular(int entraCelular){
        this.celular = entraCelular;
    }
    
    public int getRa(){
        return this.ra;
    }
    public String getAluno(){
        return this.aluno;
    }
    public String getEmail(){
        return this.email;
    }
    public int getCelular(){
        return this.celular;
    }
    
    
    
}
