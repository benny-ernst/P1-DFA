package fa.dfa;

import fa.State;

import java.util.*;
import java.lang.StringBuilder;

public class DFA implements DFAInterface{
    Set<State> q;
    Set<Character> sigma;
    Map<State, Map<Character, State>> delta;
    State q0;
    Set<State> f;

    /**
     * Initializes a new empty DFA
     */
    public DFA() {
        this.q = new HashSet<>();
        this.sigma = new HashSet<>();
        this.delta = new HashMap<>();
        this.q0 = null;
        this.f = new HashSet<>();
    }

    @Override
    public boolean addTransition(String fromState, String toState, char onSymb) {
        if (!q.contains(fromState) || !q.contains(toState)) {
            return false;
        }
        if (!sigma.contains(onSymb)) {
            return false;
        }

        Map<Character, State> value = new HashMap<>();
        value.put(onSymb, getState(toState));

        delta.put(getState(fromState), value);

        return true;

    }

    @Override
    public DFA swap(char symb1, char symb2) {
        DFA newDFA = new DFA();

        for (char c : this.sigma) {
            newDFA.addSigma(c);
        }

        for (State s : this.q) {
            String name = s.getName();
            newDFA.addState(name);

            if (this.isStart(name)) {
                newDFA.setStart(name);
            }
            if (this.isFinal(name)) {
                newDFA.setFinal(name);
            }
        }

        for (Map.Entry<State, Map<Character, State>> newMap : this.delta.entrySet()) {
            State fromState = newMap.getKey();
            Map<Character, State> map = newMap.getValue();

            for (Map.Entry<Character, State> newMap2 : map.entrySet()) {
                char oldSymb = newMap2.getKey();
                State toState = newMap2.getValue();

                char newSymb = oldSymb;
                if (oldSymb == symb1) {
                    newSymb =symb2;
                } else if (oldSymb == symb2) {
                    newSymb = symb1;
                }

                newDFA.addTransition(fromState.getName(),  toState.getName(), newSymb);
            }
        }

        return newDFA;
    }

    @Override
    public boolean addState(String name) {
        if (Objects.equals(getState(name).toString(), name)) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public boolean setFinal(String name) {
        State state = getState(name);
        if (state != null) {
            f.add(state);
            return true;
        }
        return false;
    }

    @Override
    public boolean setStart(String name) {
        State state = getState(name);
        if (state != null) {
            q0 = state;
            return true;
        }
        return false;
    }

    @Override
    public void addSigma(char symbol) {
        sigma.add(symbol);
    }

    @Override
    public boolean accepts(String s) {
        State current = q0;

        // Characters {0, 1}
        // States {a, b}
        // Transitions:
        // >a -0-> a
        // >a -1-> b
        // (b) -0-> a
        // (b) -1-> b
        // String: 0110
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (!sigma.contains(c)) {
                return false;
            }

            State nextState = delta.get(current.getName()).get(c);
            // current.getName() = q0 (string) -> a
            // Map<State, Map<Character, State>>
            // a -> 1 --> b
            // delta.get(current.getName()) --->  Map<Character, State>

            current = nextState;
            if (current == null) {
                return false;
            }
        }


        if (isFinal(current.getName())) {
            return true;
        }
        return false;
    }

    @Override
    public Set<Character> getSigma() {
        return Collections.unmodifiableSet(sigma);
    }

    @Override
    public State getState(String name) {
        Iterator<State> iter = q.iterator();
        while (iter.hasNext()) {
            State s = iter.next();
            if (s.getName().equals(name)) {
                return s;
            }
        }
        return null;
    }

    @Override
    public boolean isFinal(String name) {
        if (f.contains(getState(name))) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isStart(String name) {
        if (q0.equals(getState(name))) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        Iterator<State> qIter = q.iterator();
        Iterator<Character> sigmaIter = sigma.iterator();
        // TODO: fix implementation
//        Iterator<Character, State>

        s.append("Q = { ");
        while(qIter.hasNext()) {
            s.append(qIter.next() + " ");
        }

        s.append("}\nSigma = { ");
        while(sigmaIter.hasNext()) {
            s.append(sigmaIter.next() + " ");
        }
        s.append("}\ndelta = \n");

        return s.toString();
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

