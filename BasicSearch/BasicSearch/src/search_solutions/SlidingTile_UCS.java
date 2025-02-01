package search_solutions;

import core_search.BaseSearch;
import core_search.Node;
import core_search.SortedQueue;
import search_problems.SlidingTile;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SlidingTile_UCS extends BaseSearch<List<Integer>, String> {
    public SlidingTile_UCS() {
        super(new SlidingTile(), new SortedQueue<>(new ComparePathCost()));
    }

    public static void main(String[] args) {
        SlidingTile_UCS t = new SlidingTile_UCS();
        t.search();
    }

    public static class ComparePathCost implements
            Comparator<Node<List<Integer>, String>> {
        public int compare(Node<List<Integer>, String> o1,
                           Node<List<Integer>, String> o2) {
            if (o1.getPathCost() < o2.getPathCost()) {
                return -1;
            } else if (o1.getPathCost() == o2.getPathCost()) {
                return 0;
            } else {
                return 1;
            }
        }
    }
}
