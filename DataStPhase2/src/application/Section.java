package application;

public class Section {

    private Infix infix;
    private Postfix postfix;

    public Section(Infix infix , Postfix postfix) {
        this.infix = infix;
        this.postfix = postfix;
    }

    public Section() {
    }

    public void setInfix(Infix infix) {
        this.infix = infix;
    }

    public void setPostfix(Postfix postfix) {
        this.postfix = postfix;
    }

    @Override
    public String toString() {
        String output = "";
        if ( infix != null ) {
            output += this.infix.toString();
        }
        output += "\n";
        if ( postfix != null ) {
            output += this.postfix.toString();
        }
        return output;
    }

}
