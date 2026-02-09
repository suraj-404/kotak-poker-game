package org.example.entity;

import org.example.Ranking;

import java.util.List;

public class Hand {
   private List<Cards> cards;
   private Ranking ranking = null;

    public Hand(List<Cards> cards) {
    }


    public List<Cards> getCards() {
        return cards;
    }

    public void setCards(List<Cards> cards) {
        this.cards = cards;
    }

    public Ranking getRanking() {
        return ranking;
    }

    public void setRanking(Ranking ranking) {
        this.ranking = ranking;
    }
}
