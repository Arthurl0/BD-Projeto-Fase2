package Utils;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.FindOneAndUpdateOptions;
import com.mongodb.client.model.ReturnDocument;
import com.mongodb.client.model.Updates;
import org.bson.Document;

public class SequenceHelper {
    public static int getNextSequence(MongoDatabase db, String colecao) {
        MongoCollection<Document> counters = db.getCollection("counters");
        FindOneAndUpdateOptions options = new FindOneAndUpdateOptions()
                .returnDocument(ReturnDocument.AFTER)
                .upsert(true);

        Document result = counters.findOneAndUpdate(
                Filters.eq("_id", colecao),
                Updates.inc("seq", 1),
                options
        );
        return result.getInteger("seq");
    }
}