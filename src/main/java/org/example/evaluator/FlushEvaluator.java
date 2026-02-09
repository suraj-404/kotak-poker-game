package org.example.evaluator;

import org.example.Ranking;
import org.example.Suites;
import org.example.entity.Cards;
import org.example.entity.Hand;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FlushEvaluator implements RankingEvaluator {
    private Hand hand;

    private RankingEvaluator nextEvaluator = null;

    public FlushEvaluator(Hand hand) {
        this.hand = hand;
    }

    @Override
    public void setHand( Hand hand) {
        this.hand = hand;
    }

    @Override
    public void evaluate() {
        this.hand = hand;
        isFlush(hand);
    }

    @Override
    public void nextEvaluator(RankingEvaluator evaluator) {
        this.nextEvaluator = evaluator;

    }

    public void isFlush(Hand hand) {

        List<Cards> cards = hand.getCards();
        Set<Suites> set = new HashSet<>();
        cards.stream().forEach(row-> set.add(row.getSuites()));
        if (set.size()==1) {
            hand.setRanking(Ranking.FLUSH);

        }
        if (nextEvaluator != null) {
            nextEvaluator.evaluate();
        }

        return;
    }
}
