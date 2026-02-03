package main;

public class MetricTapeMeasure {

    private int currLength;
    private final int maxLength;

    public MetricTapeMeasure() {
        this.currLength = 0;
        this.maxLength = 10;
    }

    public MetricTapeMeasure(int maxLength) {
        this.currLength = 0;
        this.maxLength = maxLength;
    }

    public void extend(int length) {
        this.currLength += length;

        if (this.currLength > this.maxLength) {
            this.currLength = this.maxLength;
        }
    }

    public void setCurrLength(int length) {
        currLength = length;
    }

    public int getCurrLength() {
        return this.currLength;
    }

}