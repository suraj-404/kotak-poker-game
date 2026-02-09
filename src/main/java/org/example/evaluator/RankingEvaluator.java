package org.example.evaluator;

import org.example.entity.Hand;

public interface RankingEvaluator {

    Hand hand = null;


    void setHand(Hand hand);

    void evaluate();

    void nextEvaluator(RankingEvaluator evaluator);
}
