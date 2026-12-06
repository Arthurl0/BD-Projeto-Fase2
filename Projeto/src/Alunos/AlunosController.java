package Alunos;

import com.mongodb.client.MongoDatabase;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class AlunosController {

    public void createAluno(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Cadastro de Novo Aluno ===");
        System.out.print("Nome completo: ");
        String nome = input.nextLine();
        System.out.print("Telefone: ");
        String telefone = input.nextLine();
        System.out.print("Data de Nascimento (AAAA-MM-DD): ");
        Date dataNasc = Date.valueOf(input.nextLine());
        System.out.print("Email: ");
        String email = input.nextLine();
        System.out.print("CPF: ");
        String cpf = input.nextLine();
        System.out.print("Endereço: ");
        String endereco = input.nextLine();

        AlunosBean ab = new AlunosBean(nome, telefone, dataNasc, email, cpf, endereco);
        AlunosModel.create(ab, db);
        System.out.println("Aluno cadastrado!");
    }

    public void listarAlunos(MongoDatabase db) {
        List<AlunosBean> all = AlunosModel.listAll(db);
        System.out.println("\n=== Lista de Alunos ===");
        for (AlunosBean a : all) {
            System.out.println(a.toString());
        }
    }

    public void alterarAluno(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarAlunos(db);
        System.out.print("\nInforme o ID do aluno a ser alterado: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Nome: ");
        String nome = input.nextLine();
        System.out.print("Telefone: ");
        String telefone = input.nextLine();
        System.out.print("Data Nascimento (AAAA-MM-DD): ");
        Date dataNasc = Date.valueOf(input.nextLine());
        System.out.print("Email: ");
        String email = input.nextLine();
        System.out.print("CPF: ");
        String cpf = input.nextLine();
        System.out.print("Endereço: ");
        String endereco = input.nextLine();

        AlunosBean ab = new AlunosBean(id, nome, telefone, dataNasc, email, cpf, endereco);
        AlunosModel.update(ab, db);
        System.out.println("Informações atualizadas!");
    }

    public void removerAluno(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarAlunos(db);
        System.out.print("\nInforme o ID do aluno a remover: ");
        int id = Integer.parseInt(input.nextLine());
        AlunosModel.remove(id, db);
        System.out.println("Aluno removido!");
    }
}