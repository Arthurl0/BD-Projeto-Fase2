package Matricula;

import Alunos.AlunosController;
import Planos.PlanosController;
import com.mongodb.client.MongoDatabase;
import java.util.List;
import java.util.Scanner;

public class MatriculaController {

    public void matricularAluno(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== Efetivar Nova Matrícula ===");

        new AlunosController().listarAlunos(db);
        System.out.print("\nInforme o ID do Aluno: ");
        int idAluno = Integer.parseInt(input.nextLine());

        new PlanosController().listarPlanos(db);
        System.out.print("\nInforme o ID do Plano Desejado: ");
        int idPlano = Integer.parseInt(input.nextLine());

        MatriculaModel.efetivarMatricula(idAluno, idPlano, db);
        System.out.println("Matrícula efetivada com sucesso!");
    }

    public void listarMatriculas(MongoDatabase db) {
        List<MatriculaBean> all = MatriculaModel.listAll(db);
        System.out.println("\n=== Matrículas ===");
        for (MatriculaBean m : all) {
            System.out.println(m.toString());
        }
    }

    public void cancelarMatricula(MongoDatabase db) {
        Scanner input = new Scanner(System.in);
        listarMatriculas(db);
        System.out.print("\nInforme o ID da matrícula a ser cancelada: ");
        int idMatricula = Integer.parseInt(input.nextLine());
        MatriculaModel.cancelarMatricula(idMatricula, db);
        System.out.println("Matrícula " + idMatricula + " Cancelada.");
    }
}