package Alunos;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class AlunosModel {

    public static void create(AlunosBean a, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("alunos");
        int novoId = SequenceHelper.getNextSequence(db, "alunos");

        Document doc = new Document("_id", novoId)
                .append("nome", a.getNome())
                .append("telefone", a.getTelefone())
                .append("data_nascimento", a.getDataNascimento().toString())
                .append("email", a.getEmail())
                .append("cpf", a.getCpf())
                .append("endereco", a.getEndereco());

        col.insertOne(doc);
    }

    public static List<AlunosBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("alunos");
        List<AlunosBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            list.add(new AlunosBean(
                    doc.getInteger("_id"),
                    doc.getString("nome"),
                    doc.getString("telefone"),
                    Date.valueOf(doc.getString("data_nascimento")),
                    doc.getString("email"),
                    doc.getString("cpf"),
                    doc.getString("endereco")
            ));
        }
        return list;
    }

    public static void update(AlunosBean a, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("alunos");
        col.updateOne(
                Filters.eq("_id", a.getIdAluno()),
                Updates.combine(
                        Updates.set("nome", a.getNome()),
                        Updates.set("telefone", a.getTelefone()),
                        Updates.set("data_nascimento", a.getDataNascimento().toString()),
                        Updates.set("email", a.getEmail()),
                        Updates.set("cpf", a.getCpf()),
                        Updates.set("endereco", a.getEndereco())
                )
        );
    }

    public static void remove(int idAluno, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("alunos");
        col.deleteOne(Filters.eq("_id", idAluno));
    }
}