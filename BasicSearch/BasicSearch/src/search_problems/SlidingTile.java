package search_problems;

import core_search.Problem;
import core_search.Tuple;

import java.util.ArrayList;
import java.util.List;

public class SlidingTile implements Problem<List<Integer>, String> {
    private final List<Integer> initialState = new ArrayList<>(
            List.of(7, 2, 4, 5, 0, 6, 8, 3, 1)
    );
    private final List<Integer> goalState = new ArrayList<>(
            List.of(0,1,2,3,4,5,6,7,8)
    );
    /* test cases
    private final List<Integer> initialState = new ArrayList<>(
        List.of(12,1,2,15,11,6,5,8,7,10,9,4,0,13,14,3)
        );

     private final List<Integer> goalState = new ArrayList<>(
        List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0)
        );
     */

    public List<Tuple<List<Integer>, String>> execution(List<Integer> puzzlePhase){
        int index = puzzlePhase.indexOf(0);

        int n = (int) Math.sqrt(puzzlePhase.size());
        int size = puzzlePhase.size();

        List<Tuple<List<Integer>, String>> list = new ArrayList<>();

        if (index + n < size){

            List<Integer> copy = new ArrayList<>(puzzlePhase);

            copy.set(index, copy.get(index + n));
            copy.set(index + n, 0);

            Tuple<List<Integer>, String> t = new Tuple<>(copy, "Down", 1);

            list.add(t);
        }
        if(index - n >= 0) {
            List<Integer> copy = new ArrayList<>(puzzlePhase);

            copy.set(index, copy.get(index - n));
            copy.set(index - n, 0);

            Tuple<List<Integer>, String> t = new Tuple<>(copy, "Up", 1);

            list.add(t);
        }
        if(index + 1 < size && (index + 1 ) / n == index / n) {
            List<Integer> copy = new ArrayList<>(puzzlePhase);

            copy.set(index, copy.get(index + 1));
            copy.set(index + 1, 0);


            Tuple<List<Integer>, String> t = new Tuple<>(copy, "Right", 1);

            list.add(t);
        }
        if(index - 1 >= 0 && (index - 1) / n == index / n) {
            List<Integer> copy = new ArrayList<>(puzzlePhase);

            copy.set(index, copy.get(index - 1));
            copy.set(index - 1 , 0);


            Tuple<List<Integer>, String> t = new Tuple<>(copy, "Left", 1);

            list.add(t);
        }

        return list;
    }

    /*
    public int getEstimatedDistance(List<Integer> puzzle) {
        int counter = 0;
        for (int i = 0; i < puzzle.size(); i++) {
            if (puzzle.get(i) != goalState.get(i)) {
                counter += 1;
            }
        }

        return counter;
    }
     */

    public int getEstimatedDistance(List<Integer> puzzle) {
        int sum = 0;
        int difference;

        for(int i = 1; i <= puzzle.size(); i++) {
            difference = Math.abs(puzzle.indexOf(i) - goalState.indexOf(i));
            sum += difference;
        }

        return sum;
    }

    public List<Integer> initialState() { return initialState; }

    public List<Integer> goalState() { return goalState;}

    public void printState(List<Integer> tileState) {
        int n = (int) Math.sqrt(tileState.size());

        for (int i = 0; i < n; i++) {
            System.out.print(tileState.get(i) + " ");
        }
        System.out.println();

        for(int i = n; i < 2 * n; i++) {
            System.out.print(tileState.get(i) + " ");
        }
        System.out.println();

        for(int i = 2 * n; i < 3 * n; i++) {
            System.out.print(tileState.get(i) + " ");
        }
        System.out.println();
    }
}