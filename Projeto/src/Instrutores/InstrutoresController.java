package Instrutores;

import com.mongodb.client.MongoDatabase;
import java.util.List;
import java.util.Scanner;

public class InstrutoresController {

    public void createInstrutor(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Cadastro de Novo Instrutor ===");
        System.out.print("Nome completo: ");
        String nome = input.nextLine();
        System.out.print("CPF: ");
        String cpf = input.nextLine();
        System.out.print("CREF: ");
        String cref = input.nextLine();
        System.out.print("Telefone: ");
        String telefone = input.nextLine();
        System.out.print("Email: ");
        String email = input.nextLine();
        System.out.print("Endereço: ");
        String endereco = input.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = input.nextLine();

        InstrutoresBean ib = new InstrutoresBean(cpf, cref, nome, telefone, email, endereco, especialidade);
        InstrutoresModel.create(ib, db);
        System.out.println("Instrutor cadastrado!");
    }

    public void listarInstrutores(MongoDatabase db) {
        List<InstrutoresBean> all = InstrutoresModel.listAll(db);
        System.out.println("\n=== Lista de Instrutores ===");
        for (InstrutoresBean i : all) {
            System.out.println(i.toString());
        }
    }

    public void alterarInstrutor(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarInstrutores(db);
        System.out.print("\nInforme o ID do instrutor a ser alterado: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Nome: ");
        String nome = input.nextLine();
        System.out.print("CPF: ");
        String cpf = input.nextLine();
        System.out.print("CREF: ");
        String cref = input.nextLine();
        System.out.print("Telefone: ");
        String telefone = input.nextLine();
        System.out.print("Email: ");
        String email = input.nextLine();
        System.out.print("Endereço: ");
        String endereco = input.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = input.nextLine();

        InstrutoresBean ib = new InstrutoresBean(id, cpf, cref, nome, telefone, email, endereco, especialidade);
        InstrutoresModel.update(ib, db);
        System.out.println("Instrutor atualizado!");
    }

    public void removerInstrutor(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarInstrutores(db);
        System.out.print("\nInforme o ID do instrutor a remover: ");
        int id = Integer.parseInt(input.nextLine());
        InstrutoresModel.remove(id, db);
        System.out.println("Instrutor removido!");
    }
}