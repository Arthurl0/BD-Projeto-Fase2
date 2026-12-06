package AvaliacaoFisica;

import Alunos.AlunosController;
import Instrutores.InstrutoresController;
import com.mongodb.client.MongoDatabase;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class AvaliacaoFisicaController {

    public void registrarAvaliacao(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Registrar Avaliação Física ===");

        new AlunosController().listarAlunos(db);
        System.out.print("\nInforme o ID do Aluno a ser avaliado: ");
        int idAluno = Integer.parseInt(input.nextLine());

        new InstrutoresController().listarInstrutores(db);
        System.out.print("\nInforme o ID do Instrutor avaliador: ");
        int idInstrutor = Integer.parseInt(input.nextLine());

        System.out.print("Peso do aluno em kg: ");
        double peso = Double.parseDouble(input.nextLine().replace(",", "."));

        System.out.print("Altura do aluno em metros: ");
        double altura = Double.parseDouble(input.nextLine().replace(",", "."));

        System.out.print("Percentual de gordura corporal: ");
        String gorduraStr = input.nextLine();
        Double percentualGordura = null;
        if (!gorduraStr.trim().isEmpty()) {
            percentualGordura = Double.parseDouble(gorduraStr.replace(",", "."));
        }

        System.out.print("Observações e metas: ");
        String observacoes = input.nextLine();

        double imc = peso / (altura * altura);
        String diagnostico;
        if (imc < 18.5) diagnostico = "Abaixo do peso ideal";
        else if (imc < 25.0) diagnostico = "Peso adequado";
        else if (imc < 30.0) diagnostico = "Sobrepeso";
        else diagnostico = "Obesidade";

        System.out.printf("\nDiagnóstico - IMC: %.2f (%s)\n", imc, diagnostico);

        AvaliacaoFisicaBean av = new AvaliacaoFisicaBean(
                idAluno, idInstrutor, Date.valueOf(LocalDate.now()),
                peso, altura, percentualGordura, observacoes
        );
        AvaliacaoFisicaModel.registrarAvaliacao(av, db);
        System.out.println("Avaliação física registrada!");
    }

    public void listarAvaliacoes(MongoDatabase db) {
        List<AvaliacaoFisicaBean> all = AvaliacaoFisicaModel.listAll(db);
        System.out.println("\n=== Histórico Geral de Avaliações Físicas ===");
        for (AvaliacaoFisicaBean av : all) {
            System.out.println(av.toString());
        }
    }
}