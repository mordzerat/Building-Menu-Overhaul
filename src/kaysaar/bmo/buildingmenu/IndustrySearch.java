package kaysaar.bmo.buildingmenu;

import ashlib.data.plugins.misc.AshMisc;
import java.util.ArrayList;
import java.util.List;

/** Completions retain only this request. Closing the menu detaches it without retaining any UI. */
final class IndustrySearch {
    private final long start = System.nanoTime();
    private Runnable cancel;
    private boolean failed;
    List<Integer> matches;

    static IndustrySearch submit(List<List<String>> rows, String query) {
        IndustrySearch request = new IndustrySearch();
        try {
            request.cancel = Jobs.submit(rows, query, request);
        } catch (LinkageError unavailable) {
            return null; // Older xCORE releases have no Jobs API.
        }
        return request.cancel == null ? null : request;
    }

    boolean ready() {
        // A campaign transition can suppress both callbacks. Fall back after 100 ms.
        return matches != null || failed || System.nanoTime() - start >= 100_000_000L;
    }

    void cancel() {
        cancel.run();
    }

    static List<Integer> find(List<List<String>> rows, String query) {
        String needle = query.toLowerCase();
        List<Integer> matches = new ArrayList<>();
        for (int i = 0; i < rows.size(); i++) {
            for (String name : rows.get(i)) {
                String target = name.toLowerCase();
                if (target.contains(needle) || (Math.abs(needle.length() - target.length()) <= 2
                        && AshMisc.levenshteinDistance(needle, target) <= 2)) {
                    matches.add(i);
                    break;
                }
            }
        }
        return matches;
    }

    private static final class Jobs {
        static Runnable submit(List<List<String>> rows, String query, IndustrySearch request) {
            if (xcore.XCoreJobs.apiVersion() != 1) return null;
            return xcore.XCoreJobs.trySubmit("bmo", () -> find(rows, query),
                    result -> request.matches = result, error -> request.failed = true)
                    .<Runnable>map(job -> job::cancel).orElse(null);
        }
    }
}
