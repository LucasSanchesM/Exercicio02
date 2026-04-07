package exercicio02;
import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio02 {

    public static void main(String[] args) {
       ArrayList<Aluno> listaAlunos = new ArrayList<>();
       
       Scanner s = new Scanner(System.in);
       
       int cont = 0;
       int ra = 0;
       while(true){
           System.out.println("Insira o Ra");
           ra = s.nextInt();
           if(ra < 0){
               break;
           }
           else{
               Aluno novoAluno = new Aluno();
               novoAluno.setRa(ra);
               
               //limpar o buffer
               s.nextLine();
               System.out.println("Insira o nome do aluno: ");
               novoAluno.setAluno(s.nextLine());
               
               System.out.println("Insira o email do aluno: ");
               novoAluno.setEmail(s.nextLine());
               
               System.out.println("Insira o numero de celular do aluno: ");
               novoAluno.setCelular(s.nextInt());
               
               System.out.println("Cadastrando...");
               listaAlunos.add(cont, novoAluno);
               System.out.println("Cadastrado!");
           }
           
           cont++;
       }
       s.close();
       for(int i = 0 ; i<listaAlunos.size(); i++){
            System.out.printf("\nAluno = %s ; Ra = %d ; Email = %s ; Celular = %d", listaAlunos.get(i).getAluno(), listaAlunos.get(i).getRa(), listaAlunos.get(i).getEmail(),
                    listaAlunos.get(i).getCelular());
       }
    }
}
