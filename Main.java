import java.util.ArrayList;

public class Main {
  public static void main(String[] args){

    ArrayList<User> readUsers = JsonReader.readUsers("users.json");
    JsonReader.writeUsers(readUsers, "output1.json");
    System.out.println(readUsers);
    ArrayList<User> outputtedUsers = JsonReader.readUsers("output1.json");
    System.out.println(outputtedUsers.equals(readUsers));
  }
}
