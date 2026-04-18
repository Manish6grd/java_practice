package coreJava;

import demopack.CentralTraffic;

public class AustralianTrafic implements CentralTraffic, ContinentalTraffic {

    public static void main(String[] args) {

        // Interface reference (CentralTraffic)
        CentralTraffic a = new AustralianTrafic();
        a.redStop();
        a.FlashYellow();
        a.greenGo();

        System.out.println("-----");

        // Class reference
        AustralianTrafic at = new AustralianTrafic();
        at.walkonsymbol();

        System.out.println("-----");

        // Another interface reference
        ContinentalTraffic ct = new AustralianTrafic();
        ct.Trainsymbol();
    }

    @Override
    public void redStop() {
        System.out.println("Red Stop Implementation");
    }

    @Override
    public void FlashYellow() {
        System.out.println("Flash Yellow Implementation");
    }

    @Override
    public void greenGo() {
        System.out.println("Green Go Implementation");
    }

    @Override
    public void Trainsymbol() {
        System.out.println("Train Symbol Working");
    }

    // Custom method (not part of interface)
    public void walkonsymbol() {
        System.out.println("Walking Symbol");
    }
}