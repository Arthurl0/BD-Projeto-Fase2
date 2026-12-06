package Matricula;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class MatriculaModel {

    public static void efetivarMatricula(int idAluno, int idPlano, MongoDatabase db) {
        // Validação de integridade referencial na camada de aplicação (NoSQL)
        Document aluno = db.getCollection("alunos").find(Filters.eq("_id", idAluno)).first();
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno selecionado não existe.");
        }

        Document plano = db.getCollection("planos").find(Filters.eq("_id", idPlano)).first();
        if (plano == null) {
            throw new IllegalArgumentException("Plano selecionado não existe.");
        }

        int diasDuracao = plano.getInteger("duracao");
        LocalDate hoje = LocalDate.now();
        LocalDate vencimento = hoje.plusDays(diasDuracao);

        int novoId = SequenceHelper.getNextSequence(db, "matriculas");
        Document doc = new Document("_id", novoId)
                .append("id_aluno", idAluno)
                .append("id_plano", idPlano)
                .append("data_inicio", hoje.toString())
                .append("data_vencimento", vencimento.toString())
                .append("status", "Ativa");

        db.getCollection("matriculas").insertOne(doc);
    }

    public static List<MatriculaBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("matriculas");
        List<MatriculaBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            list.add(new MatriculaBean(
                    doc.getInteger("_id"),
                    doc.getInteger("id_aluno"),
                    doc.getInteger("id_plano"),
                    Date.valueOf(doc.getString("data_inicio")),
                    Date.valueOf(doc.getString("data_vencimento")),
                    doc.getString("status")
            ));
        }
        return list;
    }

    public static void cancelarMatricula(int idMatricula, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("matriculas");
        col.updateOne(
                Filters.eq("_id", idMatricula),
                Updates.set("status", "Cancelada")
        );
    }
}