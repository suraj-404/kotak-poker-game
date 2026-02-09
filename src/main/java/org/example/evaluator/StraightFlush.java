package org.example.evaluator;

import org.example.Ranking;
import org.example.Suites;
import org.example.entity.Cards;
import org.example.entity.Hand;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StraightFlush implements RankingEvaluator {
    private Hand hand;

    private RankingEvaluator nextEvaluator = null;

    public StraightFlush(Hand hand) {
        this.hand = hand;

    }


    @Override
    public void setHand(Hand hand) {
        this.hand = hand;
    }

    @Override
    public void evaluate() {
        straightFlushEvaluator(hand);
    }

    @Override
    public void nextEvaluator(RankingEvaluator evaluator) {
        this.nextEvaluator = evaluator;
    }

    private void straightFlushEvaluator(Hand hand) {

        List<Cards> cards = hand.getCards();
        cards.sort((a, b) -> {
            return a.getPower().getValue().compareTo(b.getPower().getValue());
        });
        boolean istrue = true;
        for (int i = 0; i < cards.size() - 1; i++) {
            if (cards.get(i).getPower().getValue() != cards.get(i + 1).getPower().getValue() - 1) {
                istrue = false;
            }
        }
        Set<Suites> set = new HashSet<>();
        cards.stream().forEach(row -> set.add(row.getSuites()));
        if (set.size() == 1) {

            hand.setRanking(Ranking.STRAIGHT_FLUSH);

        }

        return;
    }
}
