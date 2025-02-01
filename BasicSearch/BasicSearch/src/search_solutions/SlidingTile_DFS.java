package search_solutions;

import core_search.BaseSearch;
import core_search.FILOQueue;
import search_problems.SlidingTile;

import java.util.List;

public class SlidingTile_DFS extends BaseSearch<List<Integer>, String> {
    public SlidingTile_DFS() { super(new SlidingTile(), new FILOQueue<>()); }

    public static void main(String[] args) {
        SlidingTile_DFS t = new SlidingTile_DFS();
        t.search();
    }
}
