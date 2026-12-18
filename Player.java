public class Player{
    private String name;
    private int score = 0;

    Player(String name){
        this.name = name;
    }

    //getters
    public String getName(){
        return name;
    }

    public int getScore(){
        return score;
    }

    //setters
    public void setName(String name){
        this.name = name;
    }

    public void setScore(int score){
        this.score = score;
    }

    public void addScore(){
        score++;
    }
}