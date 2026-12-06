package Exercicios;

import Equipamentos.EquipamentosController;
import com.mongodb.client.MongoDatabase;
import java.util.List;
import java.util.Scanner;

public class ExerciciosController {

    public void createExercicio(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Cadastro de Novo Exercício ===");
        System.out.print("Nome do Exercício: ");
        String nome = input.nextLine();
        System.out.print("Grupo Muscular: ");
        String grupo = input.nextLine();

        new EquipamentosController().listarEquipamentos(db);
        System.out.print("Informe o ID do Equipamento (vazio para Peso Corporal): ");
        String entradaEq = input.nextLine();
        Integer idEquipamento = null;
        if (!entradaEq.trim().isEmpty() && !entradaEq.trim().equals("0")) {
            idEquipamento = Integer.parseInt(entradaEq);
        }

        ExerciciosBean eb = new ExerciciosBean(nome, grupo, idEquipamento);
        ExerciciosModel.create(eb, db);
        System.out.println("Exercício cadastrado!");
    }

    public void listarExercicios(MongoDatabase db) {
        List<ExerciciosBean> all = ExerciciosModel.listAll(db);
        System.out.println("\n=== Lista de Exercícios ===");
        for (ExerciciosBean e : all) {
            System.out.println(e.toString());
        }
    }

    public void alterarExercicio(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarExercicios(db);
        System.out.print("\nInforme o ID do exercício a alterar: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Nome: ");
        String nome = input.nextLine();
        System.out.print("Grupo Muscular: ");
        String grupo = input.nextLine();

        new EquipamentosController().listarEquipamentos(db);
        System.out.print("ID do Equipamento (vazio para Peso Corporal): ");
        String entradaEq = input.nextLine();
        Integer idEquipamento = null;
        if (!entradaEq.trim().isEmpty() && !entradaEq.trim().equals("0")) {
            idEquipamento = Integer.parseInt(entradaEq);
        }

        ExerciciosBean eb = new ExerciciosBean(id, nome, grupo, idEquipamento);
        ExerciciosModel.update(eb, db);
        System.out.println("Exercício atualizado");
    }

    public void removerExercicio(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarExercicios(db);
        System.out.print("\nInforme o ID do exercício a remover: ");
        int id = Integer.parseInt(input.nextLine());
        ExerciciosModel.remove(id, db);
        System.out.println("Exercício removido!");
    }
}