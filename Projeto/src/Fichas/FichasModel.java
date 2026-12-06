package Fichas;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class FichasModel {

    // Inserção atômica: cabeçalho da ficha + array de itens_treino em um único documento BSON
    public static void criarFichaComItens(FichasBean ficha, List<ItemTreinoBean> itens, MongoDatabase db) {
        if (db.getCollection("alunos").find(Filters.eq("_id", ficha.getIdAluno())).first() == null) {
            throw new IllegalArgumentException("Aluno selecionado não existe.");
        }
        if (db.getCollection("instrutores").find(Filters.eq("_id", ficha.getIdInstrutor())).first() == null) {
            throw new IllegalArgumentException("Instrutor selecionado não existe.");
        }

        List<Document> itensDocs = new ArrayList<>();
        for (ItemTreinoBean item : itens) {
            Document itemDoc = new Document("divisao_treino", item.getDivisaoTreino())
                    .append("id_exercicio", item.getIdExercicio())
                    .append("series", item.getSeries())
                    .append("repeticoes", item.getRepeticoes())
                    .append("carga", item.getCarga());
            itensDocs.add(itemDoc);
        }

        int novoId = SequenceHelper.getNextSequence(db, "fichas");
        Document fichaDoc = new Document("_id", novoId)
                .append("id_aluno", ficha.getIdAluno())
                .append("id_instrutor", ficha.getIdInstrutor())
                .append("data_inicio", ficha.getDataInicio().toString())
                .append("data_fim", ficha.getDataFim().toString())
                .append("objetivo", ficha.getObjetivo())
                .append("itens_treino", itensDocs);

        db.getCollection("fichas").insertOne(fichaDoc);
    }

    public static List<FichasBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("fichas");
        List<FichasBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            list.add(new FichasBean(
                    doc.getInteger("_id"),
                    doc.getInteger("id_aluno"),
                    doc.getInteger("id_instrutor"),
                    Date.valueOf(doc.getString("data_inicio")),
                    Date.valueOf(doc.getString("data_fim")),
                    doc.getString("objetivo")
            ));
        }
        return list;
    }
}