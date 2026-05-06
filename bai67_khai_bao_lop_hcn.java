import java.util.*;

public class bai67_khai_bao_lop_hcn {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int w = sc.nextInt(), h = sc.nextInt();
            String s = sc.next().toLowerCase();
            String c = s.substring(0, 1).toUpperCase() + s.substring(1);

            if(w >= 0 && h >= 0) System.out.printf("%d %d %s", (w + h) * 2, h * w, c);
            else System.out.println("INVALID");
        }
    }

    static class rectange {
        double width, height;
        String color;

        rectange() {}

        rectange(double width, double height, String color) {
            this.width = width;
            this.height = height;
            this.color = color.substring(0, 1).toUpperCase() + color.substring(1).toLowerCase();
        }

        double getWidth() {
            return this.width;
        }

        double getHeigth() {
            return this.height;
        }

        String getColor() {
            return this.color;
        }

        void setWidth(double width) {
            this.width = width;
        }

        void setHeight(double height) {
            this.height = height;
        }

        void setColor(String color) {
            this.color = color.substring(0, 1).toUpperCase() + color.substring(1).toLowerCase();
        }

        double findArea() {
            return this.width * this.height;
        }

        double findPerimeter() {
            return (this.width + this.height) * 2;
        }
    }
}


