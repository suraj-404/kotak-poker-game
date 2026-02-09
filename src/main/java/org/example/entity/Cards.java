package org.example.entity;

import org.example.Power;
import org.example.Suites;

public class Cards {

    private Suites suites;
    private Power power;

    public Cards(Suites suites, Power power) {
        this.suites = suites;
    }

    public Suites getSuites() {
        return suites ;

    }

    public void setSuites(Suites suites) {
        this.suites = suites;
    }

    public Power getPower() {
        return power;
    }

    public void setPower(Power power) {
        this.power = power;
    }
}
