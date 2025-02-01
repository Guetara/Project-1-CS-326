package search_solutions;

import core_search.BaseSearch;
import core_search.Node;
import core_search.SortedQueue;
import search_problems.SlidingTile;

import java.util.Comparator;
import java.util.List;

public class SlidingTile_AStar extends BaseSearch<List<Integer>, String> {
    public SlidingTile_AStar() { super(
            new SlidingTile(),
            new SortedQueue<>(new CompareEstimates(new SlidingTile()))
    );
    }

    public static class CompareEstimates implements Comparator<Node<List<Integer>, String>> {
        public final SlidingTile problem;
        public CompareEstimates(SlidingTile problem) {this.problem = problem; }

        public int compare(Node<List<Integer>, String> o1, Node<List<Integer>, String> o2) {
            if(o1.getPathCost() + problem.getEstimatedDistance(o1.getState()) <
                    o2.getPathCost() + problem.getEstimatedDistance(o2.getState())){
                return -1;
            }else if(o1.getPathCost() + problem.getEstimatedDistance(o1.getState()) ==
                    o2.getPathCost() + problem.getEstimatedDistance(o2.getState())){
                return 0;
            }else{
                return 1;
            }
        }
    }

    public static void main(String[] args) {
        SlidingTile_AStar t = new SlidingTile_AStar();
        t.search();
    }
}
