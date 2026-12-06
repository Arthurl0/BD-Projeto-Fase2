package Equipamentos;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class EquipamentosModel {

    public static void create(EquipamentosBean e, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("equipamentos");
        int novoId = SequenceHelper.getNextSequence(db, "equipamentos");

        Document doc = new Document("_id", novoId)
                .append("nome", e.getNome())
                .append("marca", e.getMarca())
                .append("status", e.getStatus());

        col.insertOne(doc);
    }

    public static List<EquipamentosBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("equipamentos");
        List<EquipamentosBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            list.add(new EquipamentosBean(
                    doc.getInteger("_id"),
                    doc.getString("nome"),
                    doc.getString("marca"),
                    doc.getString("status")
            ));
        }
        return list;
    }

    public static void update(EquipamentosBean e, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("equipamentos");
        col.updateOne(
                Filters.eq("_id", e.getIdEquipamento()),
                Updates.combine(
                        Updates.set("nome", e.getNome()),
                        Updates.set("marca", e.getMarca()),
                        Updates.set("status", e.getStatus())
                )
        );
    }

    public static void remove(int idEquipamento, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("equipamentos");
        col.deleteOne(Filters.eq("_id", idEquipamento));
    }
}