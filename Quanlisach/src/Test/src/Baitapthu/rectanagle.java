package Baitapthu;

public class rectanagle extends shape 
{
    private int dai;
    private int rong;

    public rectanagle(String color,int dai,int rong)
    {
        super(color);
        this.dai=dai;
        this.rong=rong;
    }
    @Override 
    public double getArea()
    {
        return dai*rong;
    } 
}