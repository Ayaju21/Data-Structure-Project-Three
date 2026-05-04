package application;

import java.util.ArrayList;

import java.util.List;

public class Infix {

    private final List<Equation> equations;

    public Infix() {
        equations = new ArrayList<>();
    }

    public void addEquation(Equation equation) {
        this.equations.add(equation);
    }

    @Override
    public String toString() {
        String output = "Infix: \n";
        for ( Equation equation : equations ) {
            output += "\t* " + equation.toString() + "\n";
        }
        return output;
    }

}
