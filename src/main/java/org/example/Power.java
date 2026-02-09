package org.example;

public enum Power {
    B(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    J(10),
    Q(11),
    K(12),
    A(13);

    int power;
    Power(int power) {
        this.power = power;
    }

    public Integer getValue() {
        return power;
    }
}
