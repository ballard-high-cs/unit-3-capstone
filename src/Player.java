public class Player {
   private String playerName;
   private int age;
   
   public Player(String playerName, int age) {
      this.playerName = playerName;
      this.age = age;
   }
   
   public String toString() {
      return "Player Name: " + playerName + ", age: " + age;
   }
}