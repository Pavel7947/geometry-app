package ru.practicum;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Square square = new Square(5.0, 7.0);
        Square square1 = new Square(5.0, 6.0);
        System.out.println(square.getPerimeter());
        if (GeometricShapeUtils.compare(square, square1) > 0) {
            System.out.println("Первая фигура больше второй");
        };
    }
}