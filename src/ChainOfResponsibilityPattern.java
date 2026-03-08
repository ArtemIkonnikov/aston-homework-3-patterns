class ChainOfResponsibilityPattern {
    static class Request {
        int level;
        String text;

        Request(int level, String text) {
            this.level = level;
            this.text = text;
        }
    }

    static abstract class Handler {
        protected Handler next;

        public void setNext(Handler next) {
            this.next = next;
        }

        public abstract void handle(Request r);
    }

    static class FirstHandler extends Handler {
        public void handle(Request r) {
            if (r.level <= 1) {
                System.out.println("FirstHandler handled: " + r.text);
            } else if (next != null) {
                next.handle(r);
            } else {
                System.out.println("FirstHandler: nothing handled " + r.text);
            }
        }
    }

    static class SecondHandler extends Handler {
        public void handle(Request r) {
            if (r.level == 2) {
                System.out.println("SecondHandler handled: " + r.text);
            } else if (next != null) {
                next.handle(r);
            } else {
                System.out.println("SecondHandler: nothing handled " + r.text);
            }
        }
    }

    static class ThirdHandler extends Handler {
        public void handle(Request r) {
            if (r.level >= 3) {
                System.out.println("ThirdHandler handled: " + r.text);
            } else if (next != null) {
                next.handle(r);
            } else {
                System.out.println("ThirdHandler: nothing handled " + r.text);
            }
        }
    }

    public static void demonstration() {
        FirstHandler first = new FirstHandler();
        SecondHandler secondHandler = new SecondHandler();
        ThirdHandler thirdHandler = new ThirdHandler();

        first.setNext(secondHandler);
        secondHandler.setNext(thirdHandler);

        first.handle(new Request(1, "simple job"));
        first.handle(new Request(2, "medium job"));
        first.handle(new Request(5, "urgent job"));
    }
}