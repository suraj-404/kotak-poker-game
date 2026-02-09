package org.example;

import org.example.entity.Hand;
import org.example.entity.Player;
import org.example.evaluator.FlushEvaluator;
import org.example.evaluator.RankingEvaluator;
import org.example.evaluator.StraightEvaluator;
import org.example.evaluator.StraightFlush;

import java.util.ArrayList;
import java.util.List;

public class PokerSimulator {

    private final List<Player> players = new ArrayList<>();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public Player simulate() {
        if (players.isEmpty()) {
            throw new IllegalStateException("No players added");
        }

        Player winner = null;
        int bestRank = -1;

        for (Player player : players) {
            Hand hand = new Hand(player.getCards());

            RankingEvaluator evaluatorChain = buildEvaluatorChain(hand);
            evaluatorChain.evaluate();

            int rank = hand.getRanking() != null ? hand.getRanking().getRank() : 0;

            if (rank > bestRank) {
                bestRank = rank;
                winner = player;
            }
        }

        return winner;
    }

    private RankingEvaluator buildEvaluatorChain(Hand hand) {
        RankingEvaluator straight = new StraightEvaluator(hand);
        RankingEvaluator flush = new FlushEvaluator(hand);
        RankingEvaluator straightFlush = new StraightFlush(hand);

        straight.nextEvaluator(flush);
        flush.nextEvaluator(straightFlush);

        return straight;
    }
}
