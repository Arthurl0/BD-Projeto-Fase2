package AvaliacaoFisica;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class AvaliacaoFisicaModel {

    public static void registrarAvaliacao(AvaliacaoFisicaBean av, MongoDatabase db) {
        if (db.getCollection("alunos").find(Filters.eq("_id", av.getIdAluno())).first() == null) {
            throw new IllegalArgumentException("Aluno selecionado não existe.");
        }
        if (db.getCollection("instrutores").find(Filters.eq("_id", av.getIdInstrutor())).first() == null) {
            throw new IllegalArgumentException("Instrutor selecionado não existe.");
        }

        int novoId = SequenceHelper.getNextSequence(db, "avaliacoes_fisicas");
        Document doc = new Document("_id", novoId)
                .append("id_aluno", av.getIdAluno())
                .append("id_instrutor", av.getIdInstrutor())
                .append("data_avaliacao", av.getDataAvaliacao().toString())
                .append("peso", av.getPeso())
                .append("altura", av.getAltura())
                .append("percentual_gordura", av.getPercentualGordura())
                .append("observacoes", av.getObservacoes());

        db.getCollection("avaliacoes_fisicas").insertOne(doc);
    }

    public static List<AvaliacaoFisicaBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("avaliacoes_fisicas");
        List<AvaliacaoFisicaBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.descending("data_avaliacao"))) {
            double peso = ((Number) doc.get("peso")).doubleValue();
            double altura = ((Number) doc.get("altura")).doubleValue();
            Object gordObj = doc.get("percentual_gordura");
            Double gordura = (gordObj != null) ? ((Number) gordObj).doubleValue() : null;

            list.add(new AvaliacaoFisicaBean(
                    doc.getInteger("_id"),
                    doc.getInteger("id_aluno"),
                    doc.getInteger("id_instrutor"),
                    Date.valueOf(doc.getString("data_avaliacao")),
                    peso,
                    altura,
                    gordura,
                    doc.getString("observacoes")
            ));
        }
        return list;
    }
}