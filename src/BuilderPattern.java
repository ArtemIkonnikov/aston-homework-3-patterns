class BuilderPattern {
    static class Person {
        private final String name;
        private final String surname;
        private final int age;
        private final String phone;

        private Person(Builder b) {
            this.name = b.name;
            this.surname = b.surname;
            this.age = b.age;
            this.phone = b.phone;
        }

        public static class Builder {
            private final String name;
            private final String surname;
            private int age = 0;
            private String phone = "";

            public Builder(String name, String surname) {
                this.name = name;
                this.surname = surname;
            }

            public Builder age(int age) {
                this.age = age;
                return this;
            }

            public Builder phone(String phone) {
                this.phone = phone;
                return this;
            }

            public Person build() {
                return new Person(this);
            }
        }

        @Override
        public String toString() {
            return name + " " + surname + ", возраст: " + age + ", телефон: " + phone;
        }
    }

    public static void demonstration() {
        Person p = new Person.Builder("Рик", "Санчес")
                .age(70)
                .phone("+799988877766")
                .build();
        System.out.println(p);
    }
}