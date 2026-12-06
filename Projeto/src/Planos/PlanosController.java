package Planos;

import com.mongodb.client.MongoDatabase;
import java.util.List;
import java.util.Scanner;

public class PlanosController {

    public void createPlano(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Cadastro de Novo Plano ===");
        System.out.print("Nome do Plano: ");
        String nome = input.nextLine();
        System.out.print("Descrição: ");
        String descricao = input.nextLine();
        System.out.print("Preço: ");
        double preco = Double.parseDouble(input.nextLine().replace(",", "."));
        System.out.print("Duração em dias: ");
        int duracao = Integer.parseInt(input.nextLine());

        PlanosBean pb = new PlanosBean(preco, descricao, nome, duracao);
        PlanosModel.create(pb, db);
        System.out.println("Plano cadastrado!");
    }

    public void listarPlanos(MongoDatabase db) {
        List<PlanosBean> all = PlanosModel.listAll(db);
        System.out.println("\n=== Lista de Planos ===");
        for (PlanosBean p : all) {
            System.out.println(p.toString());
        }
    }

    public void alterarPlano(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarPlanos(db);
        System.out.print("\nInforme o ID do plano a ser alterado: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Nome: ");
        String nome = input.nextLine();
        System.out.print("Descrição: ");
        String descricao = input.nextLine();
        System.out.print("Preço: ");
        double preco = Double.parseDouble(input.nextLine().replace(",", "."));
        System.out.print("Duração em dias: ");
        int duracao = Integer.parseInt(input.nextLine());

        PlanosBean pb = new PlanosBean(id, preco, descricao, nome, duracao);
        PlanosModel.update(pb, db);
        System.out.println("Plano atualizado!");
    }

    public void removerPlano(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarPlanos(db);
        System.out.print("\nInforme o ID do plano a remover: ");
        int id = Integer.parseInt(input.nextLine());
        PlanosModel.remove(id, db);
        System.out.println("Plano removido!");
    }
}