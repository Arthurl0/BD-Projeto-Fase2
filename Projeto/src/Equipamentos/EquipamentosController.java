package Equipamentos;

import com.mongodb.client.MongoDatabase;
import java.util.List;
import java.util.Scanner;

public class EquipamentosController {

    public void createEquipamento(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Cadastro de Equipamento ===");
        System.out.print("Nome do equipamento: ");
        String nome = input.nextLine();
        System.out.print("Marca: ");
        String marca = input.nextLine();
        System.out.print("Status: ");
        String status = input.nextLine();

        EquipamentosBean eb = new EquipamentosBean(nome, marca, status);
        EquipamentosModel.create(eb, db);
        System.out.println("Equipamento cadastrado!");
    }

    public void listarEquipamentos(MongoDatabase db) {
        List<EquipamentosBean> all = EquipamentosModel.listAll(db);
        System.out.println("\n=== Parque de Equipamentos ===");
        for (EquipamentosBean e : all) {
            System.out.println(e.toString());
        }
    }

    public void alterarEquipamento(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarEquipamentos(db);
        System.out.print("\nInforme o ID do equipamento a ser alterado: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Novo Nome: ");
        String nome = input.nextLine();
        System.out.print("Nova Marca: ");
        String marca = input.nextLine();
        System.out.print("Novo Status: ");
        String status = input.nextLine();

        EquipamentosBean eb = new EquipamentosBean(id, nome, marca, status);
        EquipamentosModel.update(eb, db);
        System.out.println("Equipamento atualizado!");
    }

    public void removerEquipamento(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarEquipamentos(db);
        System.out.print("\nInforme o ID do equipamento a remover: ");
        int id = Integer.parseInt(input.nextLine());
        EquipamentosModel.remove(id, db);
        System.out.println("Equipamento removido!");
    }
}