package Relatorios;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoDatabase;
import java.util.Arrays;
import java.util.List;
import org.bson.Document;

public class RelatoriosModel {

    // Relatório 1: Ficha Completa de Treino (desdobra itens_treino com $unwind e cruza com $lookup)
    public static void relatorioFichaAluno(int idAluno, MongoDatabase db) {
        List<Document> pipeline = Arrays.asList(
                new Document("$match", new Document("id_aluno", idAluno)),
                new Document("$lookup", new Document("from", "alunos")
                        .append("localField", "id_aluno")
                        .append("foreignField", "_id")
                        .append("as", "aluno_doc")),
                new Document("$unwind", "$aluno_doc"),
                new Document("$lookup", new Document("from", "instrutores")
                        .append("localField", "id_instrutor")
                        .append("foreignField", "_id")
                        .append("as", "instrutor_doc")),
                new Document("$unwind", "$instrutor_doc"),
                new Document("$unwind", "$itens_treino"),
                new Document("$lookup", new Document("from", "exercicios")
                        .append("localField", "itens_treino.id_exercicio")
                        .append("foreignField", "_id")
                        .append("as", "exercicio_doc")),
                new Document("$unwind", "$exercicio_doc"),
                new Document("$lookup", new Document("from", "equipamentos")
                        .append("localField", "exercicio_doc.id_equipamento")
                        .append("foreignField", "_id")
                        .append("as", "equipamento_doc")),
                new Document("$unwind", new Document("path", "$equipamento_doc")
                        .append("preserveNullAndEmptyArrays", true)),
                new Document("$project", new Document("aluno", "$aluno_doc.nome")
                        .append("instrutor", "$instrutor_doc.nome")
                        .append("objetivo", "$objetivo")
                        .append("divisao_treino", "$itens_treino.divisao_treino")
                        .append("nome_exercicio", "$exercicio_doc.nome_exercicio")
                        .append("equipamento", new Document("$ifNull", Arrays.asList(
                                "$equipamento_doc.nome", "Sem Equipamento (Peso Corporal)")))
                        .append("series", "$itens_treino.series")
                        .append("repeticoes", "$itens_treino.repeticoes")
                        .append("carga", new Document("$ifNull", Arrays.asList("$itens_treino.carga", 0.0)))),
                new Document("$sort", new Document("divisao_treino", 1).append("nome_exercicio", 1))
        );

        AggregateIterable<Document> resultados = db.getCollection("fichas").aggregate(pipeline);

        System.out.println("\n--- Ficha de Treino ---");
        boolean encontrou = false;
        for (Document doc : resultados) {
            if (!encontrou) {
                System.out.println("Aluno: " + doc.getString("aluno") + " | Instrutor: " + doc.getString("instrutor"));
                System.out.println("Objetivo: " + doc.getString("objetivo"));
                System.out.println("----------------------------------------------------------------------------------------------------");
                System.out.printf("%-25s %-25s %-30s %-8s %-8s %-8s\n",
                        "Divisão", "Exercício", "Equipamento", "Séries", "Reps", "Carga(kg)");
                encontrou = true;
            }
            System.out.printf("%-25s %-25s %-30s %-8d %-8d %-8.2f\n",
                    doc.getString("divisao_treino"),
                    doc.getString("nome_exercicio"),
                    doc.getString("equipamento"),
                    doc.getInteger("series"),
                    doc.getInteger("repeticoes"),
                    ((Number) doc.get("carga")).doubleValue());
        }

        if (!encontrou) {
            System.out.println("Nenhum exercício cadastrado para o aluno ID " + idAluno);
        }
    }

    // Relatório 2: Faturamento e Adesões Ativas por Plano ($lookup com filtro + $size + $multiply)
    public static void relatorioFaturamentoPlanos(MongoDatabase db) {
        List<Document> pipeline = Arrays.asList(
                new Document("$lookup", new Document("from", "matriculas")
                        .append("let", new Document("planoId", "$_id"))
                        .append("pipeline", Arrays.asList(
                                new Document("$match", new Document("$expr", new Document("$and", Arrays.asList(
                                        new Document("$eq", Arrays.asList("$id_plano", "$$planoId")),
                                        new Document("$eq", Arrays.asList("$status", "Ativa"))
                                ))))
                        ))
                        .append("as", "matriculas_ativas")),
                new Document("$project", new Document("nome_plano", 1)
                        .append("preco", 1)
                        .append("total_ativas", new Document("$size", "$matriculas_ativas"))
                        .append("receita_total", new Document("$multiply", Arrays.asList(
                                "$preco", new Document("$size", "$matriculas_ativas"))))),
                new Document("$sort", new Document("receita_total", -1))
        );

        AggregateIterable<Document> resultados = db.getCollection("planos").aggregate(pipeline);

        System.out.println("\n--- Relatório de Contratos Ativos e Receitas por Plano ---");
        System.out.printf("%-25s %-15s %-18s %-15s\n", "Plano", "Valor Unit.", "Matrículas Ativas", "Receita Gerada");
        System.out.println("-----------------------------------------------------------------------------------------");

        for (Document doc : resultados) {
            System.out.printf("%-25s R$ %-12.2f %-18d R$ %-12.2f\n",
                    doc.getString("nome_plano"),
                    ((Number) doc.get("preco")).doubleValue(),
                    doc.getInteger("total_ativas"),
                    ((Number) doc.get("receita_total")).doubleValue());
        }
    }

    // Relatório 3: Histórico de Avaliações Físicas com cálculo de IMC no banco ($divide + $round)
    public static void relatorioEvolucaoAluno(int idAluno, MongoDatabase db) {
        List<Document> pipeline = Arrays.asList(
                new Document("$match", new Document("id_aluno", idAluno)),
                new Document("$lookup", new Document("from", "alunos")
                        .append("localField", "id_aluno")
                        .append("foreignField", "_id")
                        .append("as", "aluno_doc")),
                new Document("$unwind", "$aluno_doc"),
                new Document("$lookup", new Document("from", "instrutores")
                        .append("localField", "id_instrutor")
                        .append("foreignField", "_id")
                        .append("as", "instrutor_doc")),
                new Document("$unwind", "$instrutor_doc"),
                new Document("$project", new Document("aluno", "$aluno_doc.nome")
                        .append("data_avaliacao", 1)
                        .append("instrutor", "$instrutor_doc.nome")
                        .append("peso", 1)
                        .append("altura", 1)
                        .append("imc", new Document("$round", Arrays.asList(
                                new Document("$divide", Arrays.asList(
                                        "$peso",
                                        new Document("$multiply", Arrays.asList("$altura", "$altura"))
                                )), 2)))
                        .append("gordura", new Document("$ifNull", Arrays.asList("$percentual_gordura", 0.0)))
                        .append("observacoes", new Document("$ifNull", Arrays.asList("$observacoes", "")))),
                new Document("$sort", new Document("data_avaliacao", 1))
        );

        AggregateIterable<Document> resultados = db.getCollection("avaliacoes_fisicas").aggregate(pipeline);

        System.out.println("\n--- Histórico de Avaliações e Evolução do IMC ---");
        boolean existeAv = false;
        for (Document doc : resultados) {
            if (!existeAv) {
                System.out.println("Aluno: " + doc.getString("aluno"));
                System.out.println("----------------------------------------------------------------------------------------------------");
                System.out.printf("%-12s %-25s %-10s %-10s %-8s %-10s %-30s\n",
                        "Data", "Avaliador", "Peso(kg)", "Alt(m)", "IMC", "% Gordura", "Obs");
                existeAv = true;
            }
            System.out.printf("%-12s %-25s %-10.2f %-10.2f %-8.2f %-10.2f %-30s\n",
                    doc.getString("data_avaliacao"),
                    doc.getString("instrutor"),
                    ((Number) doc.get("peso")).doubleValue(),
                    ((Number) doc.get("altura")).doubleValue(),
                    ((Number) doc.get("imc")).doubleValue(),
                    ((Number) doc.get("gordura")).doubleValue(),
                    doc.getString("observacoes"));
        }

        if (!existeAv) {
            System.out.println("Não existe um histórico de avaliação física localizado para o aluno ID " + idAluno);
        }
    }
}