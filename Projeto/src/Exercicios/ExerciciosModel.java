package Exercicios;

import Utils.SequenceHelper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class ExerciciosModel {

    public static void create(ExerciciosBean e, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("exercicios");
        int novoId = SequenceHelper.getNextSequence(db, "exercicios");

        Integer idEq = (e.getIdEquipamento() != null && e.getIdEquipamento() > 0)
                ? e.getIdEquipamento() : null;

        Document doc = new Document("_id", novoId)
                .append("nome_exercicio", e.getNomeExercicio())
                .append("grupo_muscular", e.getGrupoMuscular())
                .append("id_equipamento", idEq);

        col.insertOne(doc);
    }

    public static List<ExerciciosBean> listAll(MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("exercicios");
        List<ExerciciosBean> list = new ArrayList<>();

        for (Document doc : col.find().sort(Sorts.ascending("_id"))) {
            list.add(new ExerciciosBean(
                    doc.getInteger("_id"),
                    doc.getString("nome_exercicio"),
                    doc.getString("grupo_muscular"),
                    doc.getInteger("id_equipamento")
            ));
        }
        return list;
    }

    public static void update(ExerciciosBean e, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("exercicios");
        Integer idEq = (e.getIdEquipamento() != null && e.getIdEquipamento() > 0)
                ? e.getIdEquipamento() : null;

        col.updateOne(
                Filters.eq("_id", e.getIdExercicio()),
                Updates.combine(
                        Updates.set("nome_exercicio", e.getNomeExercicio()),
                        Updates.set("grupo_muscular", e.getGrupoMuscular()),
                        Updates.set("id_equipamento", idEq)
                )
        );
    }

    public static void remove(int idExercicio, MongoDatabase db) {
        MongoCollection<Document> col = db.getCollection("exercicios");
        col.deleteOne(Filters.eq("_id", idExercicio));
    }
}