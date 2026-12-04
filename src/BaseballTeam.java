public class BaseballTeam {
   private String teamName;
   private int numPlayers;
   private boolean isPro;
   private double teamAverage;
   private Player teamManager;
   
   public BaseballTeam() {
      teamName = "Seattle Rainiers";
      numPlayers = 12;
      isPro = false;
      teamAverage = 0.450;
      teamManager = new Player("Coach David", 35);
   }
   
   public BaseballTeam(String teamName, int numPlayers, boolean isPro, double teamAverage, Player teamManager) {
      this.teamName = teamName;
      this.numPlayers = numPlayers;
      this.isPro = isPro;
      this.teamAverage = teamAverage;
      this.teamManager = teamManager;      
   }
   
   public String toString(){
      return "teamName: " + teamName + ", " + teamManager;
   }
}