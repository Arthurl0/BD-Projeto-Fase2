package Instrutores;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class InstrutoresModel {

    public static void create(InstrutoresBean i, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("instrutores");
        int novoId = SequenceHelper.getNextSequence(db, "instrutores");

        Document doc = new Document("_id", novoId)
                .append("cpf", i.getCpf())
                .append("cref", i.getCref())
                .append("nome", i.getNome())
                .append("telefone", i.getTelefone())
                .append("email", i.getEmail())
                .append("endereco", i.getEndereco())
                .append("especialidade", i.getEspecialidade());

        col.insertOne(doc);
    }

    public static List<InstrutoresBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("instrutores");
        List<InstrutoresBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            list.add(new InstrutoresBean(
                    doc.getInteger("_id"),
                    doc.getString("cpf"),
                    doc.getString("cref"),
                    doc.getString("nome"),
                    doc.getString("telefone"),
                    doc.getString("email"),
                    doc.getString("endereco"),
                    doc.getString("especialidade")
            ));
        }
        return list;
    }

    public static void update(InstrutoresBean i, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("instrutores");
        col.updateOne(
                Filters.eq("_id", i.getIdInstrutor()),
                Updates.combine(
                        Updates.set("cpf", i.getCpf()),
                        Updates.set("cref", i.getCref()),
                        Updates.set("nome", i.getNome()),
                        Updates.set("telefone", i.getTelefone()),
                        Updates.set("email", i.getEmail()),
                        Updates.set("endereco", i.getEndereco()),
                        Updates.set("especialidade", i.getEspecialidade())
                )
        );
    }

    public static void remove(int idInstrutor, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("instrutores");
        col.deleteOne(Filters.eq("_id", idInstrutor));
    }
}