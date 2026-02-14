package fa.dfa;

import fa.State;

import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
java.lang.StringBuilder;

public class DFA implements DFAInterface{
    Set<State> q = new HashSet<>();
    Set<Character> sigma = new HashSet<>();
    Map<Character, Set<State>> delta = new HashMap<>();
    State q0;
    State f;

    @Override
    public boolean addTransition(String fromState, String toState, char onSymb) {
        return false;
    }

    @Override
    public DFA swap(char symb1, char symb2) {
        return null;
    }

    @Override
    public boolean addState(String name) {
        return false;
    }

    @Override
    public boolean setFinal(String name) {
        return false;
    }

    @Override
    public boolean setStart(String name) {
        return false;
    }

    @Override
    public void addSigma(char symbol) {

    }

    @Override
    public boolean accepts(String s) {
        return false;
    }

    @Override
    public Set<Character> getSigma() {
        return Set.of();
    }

    @Override
    public State getState(String name) {
        return null;
    }

    @Override
    public boolean isFinal(String name) {
        return false;
    }

    @Override
    public boolean isStart(String name) {
        return false;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        Iterator<State> qIter = q.iterator();
        Iterator<Character> sigmaIter = sigma.iterator();
        // TODO: fix implementation
        Iterator<Character, State>

        s.append("Q = { ");
        while(qIter.hasNext()) {
            s.append(qIter.next() + " ");
        }

        s.append("}\nSigma = { ");
        while(sigmaIter.hasNext()) {
            s.append(sigmaIter.next() + " ");
        }
        s.append("}\ndelta = \n");
    }
}

// System.out.println("   0 1");
// System.out.println(" a a a");
// System.out.println(" b a b");

/** System.out.print("\t\t\t");
 * while(iter.hasNext()) {
 *  System.out.print(iter.next() + "\t");
 * }
 *
 */

