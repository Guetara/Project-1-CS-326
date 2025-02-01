package search_solutions;

import core_search.*;
import search_problems.SlidingTile;

import java.util.Comparator;
import java.util.List;

public class SlidingTile_GBFS extends BaseSearch<List<Integer>, String> {
    public SlidingTile_GBFS() { super(
            new SlidingTile(),
            new SortedQueue<>(new CompareEstimates(new SlidingTile())));
    }

    public static class CompareEstimates implements Comparator<Node<List<Integer>, String>> {
        public final SlidingTile problem;
        public CompareEstimates(SlidingTile problem) {this.problem = problem; }

        public int compare(Node<List<Integer>, String> o1, Node<List<Integer>, String> o2) {
            if(problem.getEstimatedDistance(o1.getState()) <
                    problem.getEstimatedDistance(o2.getState())){
                return -1;
            }else if(problem.getEstimatedDistance(o1.getState()) ==
                    problem.getEstimatedDistance(o2.getState())){
                return 0;
            }else{
                return 1;
            }
        }
    }

    public static void main(String[] args) {
        SlidingTile_GBFS t = new SlidingTile_GBFS();
        t.search();
    }


}
