import java.util.ArrayList;

public class User {
  String username;
  String name;
  int age;
  ArrayList<String> accounts;

  public User(String username, String name, int age, ArrayList<String> accounts){
    this.username = username;
    this.name = name;
    this.age = age;
    this.accounts = accounts;
  }

  @Override
  public String toString(){
    return String.format("[%s]: %s - %d; {%d alternative accounts}", username, name, age, accounts.size());
  }

  @Override
  public boolean equals(Object other){
    if(!(other instanceof User)){
      return false;
    }
    User o = (User) other;
    return o.username.equalsIgnoreCase(username) && o.name.equalsIgnoreCase(name) && o.age == age && o.accounts.equals(accounts);
  }
}
