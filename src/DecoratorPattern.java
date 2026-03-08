class DecoratorPattern {
    interface Drink {
        double getPrice();

        String getDescription();
    }

    static class PlainTea implements Drink {
        public double getPrice() {
            return 30;
        }

        public String getDescription() {
            return "Чай";
        }
    }

    static class MilkDecorator implements Drink {
        private final Drink wrap;

        public MilkDecorator(Drink d) {
            this.wrap = d;
        }

        public double getPrice() {
            return wrap.getPrice() + 15;
        }

        public String getDescription() {
            return wrap.getDescription() + " + молоко";
        }
    }

    static class HoneyDecorator implements Drink {
        private final Drink wrap;

        public HoneyDecorator(Drink d) {
            this.wrap = d;
        }

        public double getPrice() {
            return wrap.getPrice() + 20;
        }

        public String getDescription() {
            return wrap.getDescription() + " + мёд";
        }
    }

    public static void demonstration() {
        Drink tea = new PlainTea();
        System.out.println(tea.getDescription() + " ₽" + tea.getPrice());

        tea = new MilkDecorator(tea);
        tea = new HoneyDecorator(tea);
        System.out.println(tea.getDescription() + " ₽" + tea.getPrice());
    }
}