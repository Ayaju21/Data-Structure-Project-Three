package application;

import java.util.ArrayList;
import java.util.List;

public class Postfix {

    private List<Equation> equations;

    public Postfix() {
        equations = new ArrayList<>();
    }

    public void addEquation(Equation equation) {
        this.equations.add(equation);
    }

    @Override
    public String toString() {
        String output = "Postfix: \n";
        for ( Equation equation : equations ) {
            output += "\t* " + equation.toString() + "\n";
        }
        return output;
    }

}
