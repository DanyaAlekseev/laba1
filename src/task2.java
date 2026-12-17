    public class task2 {
        public static void main(String[] args) {
            // 3.1 присваивание
            int a1 = 15;
            double b1 = 15.2353;
            System.out.println("\n3.1 присваивание");
            System.out.println(a1);
            System.out.println(b1);

            //3.3 расширяющее преобразование примитивных типов
            int x = 100;
            double y = x;
            System.out.println("\n3.3 расширяющее преобразование");
            System.out.println("int: " + x);
            System.out.println("double: " + y);

            //3.4 сужающее преобразование типов
            double d = 25.25;
            int n = (int) d;
            System.out.println("\n3.4 сужающее преобразование");
            System.out.println("double: " + d);
            System.out.println("int: " + n);

            // 3.5 арифметические операции
            double x1 = 10.2 + 10.4;
            int x2 = 10 + 10;
            double x1x2 = x1 + x2;
            System.out.println("\n3.5 арифметические операции");
            System.out.println(x1);
            System.out.println(x2);
            System.out.println(x1x2);

            // 3.6 унарные операции
            int value = 10;
            System.out.println("\n3.6 унарные операции");
            System.out.println("+value = " + (++value));
            System.out.println("-value = " + (--value));

            //3.7 отличия инкрементов
            int xx = 5;
            int a = xx++;  // a = 5 x = 6
            int b = ++xx;  // x = 7 b = 7
            System.out.println("a=" + a + "; b=" + b + "; x=" + xx);  // a=5 b=7 x=7

            //3.8 операции сравнения
            int first = 10;
            int second = 20;
            System.out.println("\n3.8 Операции сравнения:");
            System.out.println("first == second: " + (first == second));
            System.out.println("first != second: " + (first != second));
            System.out.println("first > second: " + (first > second));
            System.out.println("first < second: " + (first < second));
            System.out.println("first >= second: " + (first >= second));
            System.out.println("first <= second: " + (first <= second));

            // 3.9. Логические И и ИЛИ
            boolean c1 = true;
            boolean c2 = false;
            System.out.println("\n3.9 логические операции");
            System.out.println("и: " + (c1 && c2));
            System.out.println("или: " + (c1 || c2));

            // 3.10 операция instanceof
            Object obj = "test";
            System.out.println("\n3.10 операция instanceof");
            if (obj instanceof String s && s.length() > 3) {
                System.out.println("Строка длиной " + s.length());
            }

            // 3.11 Тернарная операция
            int xxx = 7;
            String s = xxx % 2 == 0 ? "чётное" : "нечётное";
            System.out.println("\n3.11 Тернарная операция");
            System.out.println(s);  // нечётное

            // 3.12 Битовые операции
            int aa = 6;  // 110
            int bb = 3;  // 011
            System.out.println("\n3.12 Битовые операции");
            System.out.println(aa & bb);
            System.out.println(aa | bb);
            System.out.println(aa ^ bb);
            System.out.println(~aa);
            System.out.println(aa << 1);
            System.out.println(aa >> 1);
            System.out.println(-8 >> 1);
            System.out.println(-8 >>> 28);

            // 3.13 присвоение с выполнением другой операции
            int aa1 = 250;
            int b2 = 170;
            aa1 += 150;
            b2 += 130;
            System.out.println("\n3.13 присвоение с выполнением другой операции");
            System.out.println("aа1 = " + aa1 + "\nb2 = " + b2);

            // 3.14 Приоритеты операций

        }
    }