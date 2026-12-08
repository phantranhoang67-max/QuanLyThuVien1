package Baitapthu;

public class triangle extends shape
{
    private int day;
    private int cao;

    public triangle(String color,int day, int cao)
    {
        super(color);
        this.day=day;
        this.cao=cao;
    }
    @Override 
    public double getArea()
    {
        return day*cao/2.0;
    }
    
}
