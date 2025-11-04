public class Main {
    public static void main(String[] args) {
        // 3

        IShap square = (x, y) -> x * y;
        IShap triangle = (x, y) -> 0.5 * x * y;

        System.out.println("Площадь прямоугольника равна: " + square.getSquare(5, 16));
        System.out.println("Площадь треугольника равна: " + triangle.getSquare(5, 16));

        //4
        int a = 8;
        int b = 8;
        IComparison result = (x, y) -> {
            if (x < y) {
                return x;
            } if (x > y) {
                return y;
            } else {
                return 0;
            }
        };
         int compareResult = result.getComparation(a, b);
        System.out.println(compareResult);

    }
}
