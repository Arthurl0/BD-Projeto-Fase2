import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Conexao {
    private MongoClient mongoClient;
    private MongoDatabase database;

    public Conexao() {
        String uri = "mongodb://localhost:27017";
        String nomeBanco = "Academia";

        try {
            this.mongoClient = MongoClients.create(uri);
            this.database = this.mongoClient.getDatabase(nomeBanco);
            this.database.runCommand(new Document("ping", 1));
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            System.exit(1);
        }
    }

    public MongoDatabase getDatabase() {
        return this.database;
    }

    public void closeConnection() {
        if (this.mongoClient != null) {
            this.mongoClient.close();
        }
    }
}