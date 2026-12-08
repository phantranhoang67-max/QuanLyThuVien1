package baitapthu;

public class test
{
    public static void main(String[] args)
    {
        ShapeManager quanLy = new ShapeManager();

        // Tao cac doi tuong
        Rectangle hcn1 = new Rectangle("Do", 5, 3);
        Rectangle hcn2 = new Rectangle("Vang", 4, 2);

        Triangle tamGiac1 = new Triangle("Xanh", 6, 4);
        Triangle tamGiac2 = new Triangle("Tim", 8, 5);

        // Them hinh vao danh sach
        quanLy.addShape(hcn1);
        quanLy.addShape(hcn2);
        quanLy.addShape(tamGiac1);
        quanLy.addShape(tamGiac2);

        // Hien thi danh sach
        System.out.println("DANH SACH HINH HOC");
        quanLy.displayAll();

        // Tinh tong dien tich
        System.out.println("Tong dien tich: " + quanLy.calculateTotalArea());
    }
}