package org.example.evaluator;

import org.example.Ranking;
import org.example.entity.Cards;
import org.example.entity.Hand;

import java.util.Arrays;
import java.util.List;

public class StraightEvaluator implements RankingEvaluator {
    private Hand hand;

    private RankingEvaluator nextEvaluator = null;

    public StraightEvaluator(Hand hand) {
        this.hand = hand;
    }

    @Override
    public void setHand(Hand hand) {
        this.hand = hand;
    }

    @Override
    public void evaluate() {
        this.hand = hand;
        straightEvaluator(hand);
    }

    @Override
    public void nextEvaluator(RankingEvaluator evaluator) {
        this.nextEvaluator = evaluator;

    }

    private void straightEvaluator(Hand hand) {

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
        if (istrue) {
            hand.setRanking(Ranking.STRAIGHT);
        } else {
            if (nextEvaluator != null) {
                nextEvaluator.evaluate();
            }
        }
    }

}
