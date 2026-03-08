class StrategyPatern {
    public static void demonstration() {
        Calculator calc = new Calculator(new AddStrategy());
        System.out.println("3 + 4 = " + calc.compute(3, 4));

        calc.setStrategy(new MultiplyStrategy());
        System.out.println("3 * 4 = " + calc.compute(3, 4));

        calc.setStrategy(new SubtractStrategy());
        System.out.println("10 - 6 = " + calc.compute(10, 6));
    }

    interface Strategy {
        int calculate(int a, int b);
    }

    static class AddStrategy implements Strategy {
        public int calculate(int a, int b) {
            return a + b;
        }
    }

    static class MultiplyStrategy implements Strategy {
        public int calculate(int a, int b) {
            return a * b;
        }
    }

    static class SubtractStrategy implements Strategy {
        public int calculate(int a, int b) {
            return a - b;
        }
    }

    static class Calculator {
        private Strategy strategy;

        public Calculator(Strategy strategy) {
            this.strategy = strategy;
        }

        public void setStrategy(Strategy strategy) {
            this.strategy = strategy;
        }

        public int compute(int a, int b) {
            return strategy.calculate(a, b);
        }
    }
}