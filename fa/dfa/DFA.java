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
        this.q = new LinkedHashSet<>();
        this.sigma = new LinkedHashSet<>();
        this.delta = new LinkedHashMap<>();
        q0 = new DFAState(null);
        this.f = new LinkedHashSet<>();
    }

    @Override
    public boolean addTransition(String fromState, String toState, char onSymb) {
        State from = getState(fromState);
        State to = getState(toState);

        if (from == null || to == null) {
            return false;
        }
        if (!sigma.contains(onSymb)) {
            return false;
        }

        delta.putIfAbsent(from, new HashMap<>());
        delta.get(from).put(onSymb, to);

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
        if (getState(name) != null) {
            return false;
        } else {
            q.add(new DFAState(name));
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
        if (state == null) {
            return false;
        }
        q0 = state;
        return true;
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

            Map<Character, State> transitions = delta.get(current);

            if (transitions == null) {
                return false;
            }

            State nextState = transitions.get(c);

            if (current == null) {
                return false;
            }
            current = nextState;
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
        Iterator<State>  fIter = f.iterator();

        s.append("Q = { ");
        while(qIter.hasNext()) {
            s.append(qIter.next() + " ");
        }

        s.append("}\nSigma = { ");
        while(sigmaIter.hasNext()) {
            s.append(sigmaIter.next() + " ");
        }
        s.append("}\ndelta = \n");

        s.append("\t");
        sigmaIter = sigma.iterator();
        while(sigmaIter.hasNext()) {
            s.append(sigmaIter.next() + "\t");
        }
        s.append("\n");

        qIter = q.iterator();
        while (qIter.hasNext()) {
            State current = qIter.next();
            s.append(current + "\t");
            Map<Character, State> innerMap = delta.get(current);
            for (Character key : sigma) {
                s.append(innerMap.get(key) + "\t");
            }
            s.append("\n");
        }

        s.append("q0 = " + q0 + "\n");

        s.append("F = { ");
        while(fIter.hasNext()) {
            s.append(fIter.next() + " ");
        }
        s.append("}\n");

        return s.toString();
    }
}