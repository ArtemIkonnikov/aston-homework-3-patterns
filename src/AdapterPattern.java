class AdapterPattern {
    interface Shape {
        void drawRectangle(int x, int y, int width, int height);
    }

    static class OldRectangle {
        public void drawRectangle(int x1, int y1, int x2, int y2) {
            System.out.println("Рисуем прямоугольник от точки (" + x1 + "," + y1 + ") до точки (" + x2 + "," + y2 + ")");
        }
    }

    static class RectangleAdapter implements Shape {
        private final OldRectangle oldRect = new OldRectangle();

        public void drawRectangle(int x, int y, int width, int height) {
            int x2 = x + width;
            int y2 = y + height;
            oldRect.drawRectangle(x, y, x2, y2);
        }
    }

    public static void demonstration() {
        Shape s = new RectangleAdapter();
        s.drawRectangle(5, 5, 10, 8);
    }
}