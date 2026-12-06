package Fichas;

import Alunos.AlunosController;
import Exercicios.ExerciciosController;
import Instrutores.InstrutoresController;
import com.mongodb.client.MongoDatabase;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FichasController {

    public void prescreverFicha(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Criar Ficha de Treino ===");

        new AlunosController().listarAlunos(db);
        System.out.print("\nInforme o ID do Aluno: ");
        int idAluno = Integer.parseInt(input.nextLine());

        new InstrutoresController().listarInstrutores(db);
        System.out.print("\nInforme o ID do Instrutor Responsável: ");
        int idInstrutor = Integer.parseInt(input.nextLine());

        System.out.print("Objetivo do treino: ");
        String objetivo = input.nextLine();

        System.out.print("Validade do treino em dias: ");
        int validadeDias = Integer.parseInt(input.nextLine());

        LocalDate dataInicio = LocalDate.now();
        LocalDate dataFim = dataInicio.plusDays(validadeDias);

        FichasBean ficha = new FichasBean(idAluno, idInstrutor, Date.valueOf(dataInicio), Date.valueOf(dataFim), objetivo);
        List<ItemTreinoBean> itens = new ArrayList<>();

        System.out.println("\n=== Adicionar Exercícios na Ficha ===");
        new ExerciciosController().listarExercicios(db);

        int adicionarMais = 1;
        do {
            System.out.print("\nInforme o ID do Exercício a incluir: ");
            int idExercicio = Integer.parseInt(input.nextLine());

            System.out.print("Divisão do Treino: ");
            String divisao = input.nextLine();

            System.out.print("Quantidade de séries: ");
            int series = Integer.parseInt(input.nextLine());

            System.out.print("Quantidade de repetições: ");
            int repeticoes = Integer.parseInt(input.nextLine());

            System.out.print("Carga em kg: ");
            String cargaStr = input.nextLine();
            Double carga = null;
            if (!cargaStr.trim().isEmpty()) {
                carga = Double.parseDouble(cargaStr.replace(",", "."));
            }

            itens.add(new ItemTreinoBean(idExercicio, divisao, series, repeticoes, carga));

            System.out.print("\nDeseja adicionar outro exercício a esta ficha? (1 - Sim / 0 - Não): ");
            adicionarMais = Integer.parseInt(input.nextLine());
        } while (adicionarMais == 1);

        FichasModel.criarFichaComItens(ficha, itens, db);
        System.out.println("\nFicha de treino:  " + itens.size() + " exercício(s).");
    }

    public void listarFichas(MongoDatabase db) {
        List<FichasBean> all = FichasModel.listAll(db);
        System.out.println("\n=== Fichas de Treino ===");
        for (FichasBean f : all) {
            System.out.println(f.toString());
        }
    }
}