public class Main {

    public static void main(String[] args) {
        int ax1 = 6, ay1 = 1;
        int bx1 = 9, by1 = 9;

        int ax2 =3, ay2 = 3;
        int bx2 = 6, by2 = 5;


        int xLeft = Math.max(ax1, ax2);
        int xRight = Math.min(bx1, bx2);
        int yBottom = Math.max(ay1, ay2);
        int yTop = Math.min(by1, by2);

        int width = xRight - xLeft;
        int height = yTop - yBottom;

        if (width < 0 || height < 0) {
            System.out.println("Перетину немає");
        } else if (width == 0 && height == 0) {
            System.out.println("Перетин є точкою");
        } else if (width == 0 && height > 0) {
            System.out.println("Перетин є вертикальною лінією");
        } else if (width > 0 && height == 0) {
            System.out.println("Перетин є горизонтальною лінією");
        } else {
            System.out.println("Перетин є прямокутником");
        }
    }
}
