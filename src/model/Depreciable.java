package model;

//Anything that loses value over time
public interface Depreciable {

    //How much value is lost each year
    public double getDepreciationRate();

    //Estimated value after a number of years
    public double getValueAfter(int years);
}
