import com.github.cliftonlabs.json_simple.JsonArray;
import com.github.cliftonlabs.json_simple.JsonObject;
import com.github.cliftonlabs.json_simple.Jsoner;
import com.github.cliftonlabs.json_simple.JsonException;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class JsonReader {
  public static ArrayList<User> readUsers(String filename){
    ArrayList<User> users = new ArrayList<>();
    try (FileReader file = new FileReader(filename)){
      JsonArray values = (JsonArray) Jsoner.deserialize(file);

      for(Object user : values){
        JsonObject inner = (JsonObject) user;
        String username = (String) inner.get("username");
        String name = (String) inner.get("name");
        int age = ((Number) inner.get("age")).intValue();

        JsonArray accountsArray = (JsonArray) inner.get("accounts");
        ArrayList<String> accounts = new ArrayList<>();
        for(Object account : accountsArray){
          accounts.add((String) account);
        }
        User u = new User(username, name, age, accounts);
        users.add(u);
      }
    } catch(JsonException err){
      System.err.printf("Json Error: %s", err.getMessage());
    } catch(IOException err){
      System.err.printf("IO Error: %s", err.getMessage());
    }
    return users;
  }

  public static void writeUsers(ArrayList<User> users, String outFile){
    JsonArray array = new JsonArray();
    for(User user : users){
      JsonObject currUser = new JsonObject();
      currUser.put("username", user.username);
      currUser.put("name", user.name);
      currUser.put("age", user.age);
      JsonArray curr_user_accounts = new JsonArray();
      for(String account : user.accounts){
        curr_user_accounts.add(account);
      }
      currUser.put("accounts", curr_user_accounts);
      array.add(currUser);
    }

    try(FileWriter fileWriter = new FileWriter(outFile)){
      Jsoner.serialize(array, fileWriter);
    } catch(IOException err){
      System.err.printf("IO Error: %s", err.getMessage());
    }
  }
}
