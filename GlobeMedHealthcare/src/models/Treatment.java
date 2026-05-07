package models;

import reports.ReportElement;
import reports.ReportVisitor;

public class Treatment implements ReportElement {

    private String name;
    private double cost;

    public Treatment(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    public double getCost() { return cost; }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visit(this);
    }
}