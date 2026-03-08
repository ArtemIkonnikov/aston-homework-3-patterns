class ProxyPattern {
    interface Image {
        void show();
    }

    static class RealImage implements Image {
        private final String file;

        public RealImage(String file) {
            this.file = file;
            System.out.println("Загрузка " + file);
        }

        public void show() {
            System.out.println("Показать " + file);
        }
    }

    static class ImageProxy implements Image {
        private final String file;
        private RealImage real;

        public ImageProxy(String file) {
            this.file = file;
        }

        public void show() {
            if (real == null) {
                real = new RealImage(file);
            } else {
                System.out.println("Используем кэшированое изображение");
            }
            real.show();
        }
    }

    public static void demonstration() {
        Image img = new ImageProxy("photo.png");
        img.show();
        img.show();
    }
}