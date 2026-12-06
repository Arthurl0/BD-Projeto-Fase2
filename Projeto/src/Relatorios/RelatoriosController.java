package Relatorios;

import Alunos.AlunosController;
import com.mongodb.client.MongoDatabase;
import java.util.Scanner;

public class RelatoriosController {

    public void executarRelatorioFicha(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        new AlunosController().listarAlunos(db);
        System.out.print("\nInforme o ID do Aluno para gerar a Ficha de Treino: ");
        int idAluno = Integer.parseInt(input.nextLine());
        RelatoriosModel.relatorioFichaAluno(idAluno, db);
    }

    public void executarRelatorioFaturamento(MongoDatabase db) {
        RelatoriosModel.relatorioFaturamentoPlanos(db);
    }

    public void executarRelatorioEvolucao(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        new AlunosController().listarAlunos(db);
        System.out.print("\nInforme o ID do Aluno para consultar o Histórico: ");
        int idAluno = Integer.parseInt(input.nextLine());
        RelatoriosModel.relatorioEvolucaoAluno(idAluno, db);
    }
}