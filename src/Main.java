public class Main {
    public static void main(String[] args) {
        System.out.println("Strategy");
        StrategyPatern.demonstration();
        System.out.println();

        System.out.println("Chain of Responsibility");
        ChainOfResponsibilityPattern.demonstration();
        System.out.println();

        System.out.println("Builder");
        BuilderPattern.demonstration();
        System.out.println();

        System.out.println("Proxy");
        ProxyPattern.demonstration();
        System.out.println();

        System.out.println("Decorator");
        DecoratorPattern.demonstration();
        System.out.println();

        System.out.println("Adapter");
        AdapterPattern.demonstration();
        System.out.println();
    }
}