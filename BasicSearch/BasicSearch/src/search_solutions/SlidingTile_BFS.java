package search_solutions;

import core_search.BaseSearch;
import core_search.FIFOQueue;
import search_problems.SlidingTile;

import java.util.List;

public class SlidingTile_BFS extends BaseSearch<List<Integer>, String> {
    public SlidingTile_BFS() { super(new SlidingTile(), new FIFOQueue<>());}

    public static void main(String[] args) {
        SlidingTile_BFS t = new SlidingTile_BFS();
        t.search();
    }
}
