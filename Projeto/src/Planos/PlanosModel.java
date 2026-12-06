package Planos;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class PlanosModel {

    public static void create(PlanosBean p, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("planos");
        int novoId = SequenceHelper.getNextSequence(db, "planos");

        Document doc = new Document("_id", novoId)
                .append("nome_plano", p.getNomePlano())
                .append("preco", p.getPreco())
                .append("descricao", p.getDescricao())
                .append("duracao", p.getDuracao());

        col.insertOne(doc);
    }

    public static List<PlanosBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("planos");
        List<PlanosBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            double preco = ((Number) doc.get("preco")).doubleValue();
            list.add(new PlanosBean(
                    doc.getInteger("_id"),
                    preco,
                    doc.getString("descricao"),
                    doc.getString("nome_plano"),
                    doc.getInteger("duracao")
            ));
        }
        return list;
    }

    public static void update(PlanosBean p, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("planos");
        col.updateOne(
                Filters.eq("_id", p.getIdPlano()),
                Updates.combine(
                        Updates.set("nome_plano", p.getNomePlano()),
                        Updates.set("preco", p.getPreco()),
                        Updates.set("descricao", p.getDescricao()),
                        Updates.set("duracao", p.getDuracao())
                )
        );
    }

    public static void remove(int idPlano, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("planos");
        col.deleteOne(Filters.eq("_id", idPlano));
    }
}