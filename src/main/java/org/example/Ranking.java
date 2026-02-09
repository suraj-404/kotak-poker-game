package org.example;

public enum Ranking {

    STRAIGHT(13),
    FLUSH(14),
    STRAIGHT_FLUSH(15);

    private int rank;
    Ranking(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }
}

