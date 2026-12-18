public class Question {
    private String text;
    private String[] choice;
    private int CorrectIndex;

    Question(String text, String[] choice, int CorrectIndex){
        this.text = text;
        this.choice = choice;
        this.CorrectIndex = CorrectIndex;
    }

    //getters
    public String getText(){
        return text;
    }

    public String[] getChoices(){
        return choice;
    }

    public int getCorrectIndex(){
        return CorrectIndex;
    }
    
    //setters
    public void setText(String text){
        this.text = text;
    }

    public void setChoices(String[] choice){
        this.choice = choice;
    }

    public void setCorrectIndex(int CorrectIndex){
        this.CorrectIndex = CorrectIndex;
    }
}
