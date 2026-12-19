public class messiclass{

    public static void main (String args[]){
        
       
        Player myplayer = new Player();
        Player myplayer1 = new Player(); 
        myplayer1.name = "Neymar";
        myplayer1.goals=500;
      myplayer.goal();
         myplayer1.goal();
                System.out.println(myplayer.name + ": " + myplayer.goals);
                        
                        System.out.println(myplayer1.name  + ": " + myplayer1.goals);

                       
                       
                        



    }
}
class Player {
    String name = "Messi";
    int goals = 920;
     void goal(){
                            System.out.println(name + ": "+"SHOOT");
                        }
                        
}