public class BaseballTeamTester {
   public static void main(String[] args) {
      Player coachDavid = new Player("Coach David", 35);
      //String teamName, int numPlayers, boolean isPro, double teamAverage, Player teamManager
      BaseballTeam rainiers = new BaseballTeam("Mariners", 26, true, .213, new Player("Scott Servais", 35));
      System.out.println(rainiers);
   }

}