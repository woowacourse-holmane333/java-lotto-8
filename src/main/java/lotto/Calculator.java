package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Calculator {
    public Map<Rank, Integer> calculateStatistics(List<Lotto> lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = lotto.match(winningLotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }
        return statistics;
    }
}
