package Baitapthu;

import java.util.ArrayList;

public class shapemanager

{
    private ArrayList<shape> danhSach = new ArrayList<>();

    // Them hinh vao danh sach
    public void addShape(shape s)
    {
        danhSach.add(s);
    }

    // Hien thi tat ca cac hinh
    public void displayAll()
    {
        for (shape s : danhSach)
        {
            System.out.println("Loai hinh: " + s.getClass().getSimpleName());
            System.out.println("Mau sac: " + s.getColor());
            System.out.println("Dien tich: " + s.getArea());
            System.out.println("--------------------");
        }
    }

    // Tinh tong dien tich cac hinh
    public double calculateTotalArea()
    {
        double tong = 0;

        for (shape s : danhSach)
        {
            tong += s.getArea();
        }

        return tong;
    }
}