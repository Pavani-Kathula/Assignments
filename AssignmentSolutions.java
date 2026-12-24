public class AssignmentSolutions {

    public static void main(String[] args) {
        System.out.println("===== PART 1: LOGICAL OPERATORS =====");
        logical1();
        logical2();
        logical3();
        logical4();
        logical5();

        System.out.println("\n===== PART 2: TERNARY / CONDITIONAL STATEMENTS =====");
        ternary1();
        ternary2();
        conditional3();
        conditional4();
        conditional5();
        conditional6();
        conditional7();

        System.out.println("\n===== A: EXPRESSION-BASED PROBLEMS =====");
        a1();
        a2();
        a3();
        a4();
        a5();
        a6();

        System.out.println("\n===== B: MULTIPLE VARIABLE CHALLENGES =====");
        b1();
        b2();
        b3();
        b4();
        b5();
        b6();
        b7();
    }

    // Part 1: Logical Operators (&&, ||, !)

    // 1. Check whether a number is between 10 and 50
    static void logical1() {
        int num = 25;
        if (num >= 10 && num <= 50) {
            System.out.println("Number is between 10 and 50");
        } else {
            System.out.println("Number is not between 10 and 50");
        }
    }

    // 2. Check whether a number is divisible by 3 or 5
    static void logical2() {
        int num = 15;
        if (num % 3 == 0 || num % 5 == 0) {
            System.out.println("Divisible by 3 or 5");
        } else {
            System.out.println("Not divisible by 3 or 5");
        }
    }

    // 3. Check whether a person is not eligible for voting
    static void logical3() {
        int age = 16;
        if (!(age >= 18)) {
            System.out.println("Not Eligible");
        } else {
            System.out.println("Eligible");
        }
    }

    // 4. Check whether a student passed both Java and SQL (marks >= 40)
    static void logical4() {
        int java = 60;
        int sql = 45;
        if (java >= 40 && sql >= 40) {
            System.out.println("Passed both subjects");
        } else {
            System.out.println("Failed");
        }
    }

    // 5. Check whether a person can travel by bus or train
    static void logical5() {
        boolean busPass = false;
        boolean trainTicket = true;
        if (busPass || trainTicket) {
            System.out.println("Can travel");
        } else {
            System.out.println("Cannot travel");
        }
    }

    // Part 2: Ternary Operator and Conditional Statements

    // 1. Student pass or fail (marks >= 40)
    static void ternary1() {
        int marks = 45;
        String result = (marks >= 40) ? "Pass" : "Fail";
        System.out.println(result);
    }

    // 2. Find the largest of two numbers
    static void ternary2() {
        int a = 20;
        int b = 30;
        int largest = (a > b) ? a : b;
        System.out.println("Largest = " + largest);
    }

    // 3. Eligible to vote
    static void conditional3() {
        int age = 20;
        if (age >= 18) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }
    }

    // 4. Pass or fail (passing marks = 35)
    static void conditional4() {
        int marks = 28;
        if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }

    // 5. Divisible by 5
    static void conditional5() {
        int num = 45;
        if (num % 5 == 0) {
            System.out.println("Divisible by 5");
        } else {
            System.out.println("Not divisible by 5");
        }
    }

    // 6. Grade calculator
    static void conditional6() {
        int marks = 85;
        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else if (marks >= 35) {
            System.out.println("Grade D");
        } else if (marks >= 0) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid marks");
        }
    }

    // 7. Age category
    static void conditional7() {
        int age = 18;
        if (age >= 0 && age <= 12) {
            System.out.println("Child");
        } else if (age >= 13 && age <= 19) {
            System.out.println("Teenager");
        } else if (age >= 20 && age <= 59) {
            System.out.println("Adult");
        } else if (age >= 60) {
            System.out.println("Senior Citizen");
        } else {
            System.out.println("Invalid age");
        }
    }

    // A: Expression-Based Problems

    // A1
    static void a1() {
        int a = 10;
        int b = a++ + ++a;
        System.out.println(a);
        System.out.println(b);
    }

    // A2
    static void a2() {
        int a = 15;
        int b = --a + a++;
        System.out.println(a);
        System.out.println(b);
    }

    // A3
    static void a3() {
        int x = 5;
        int y = 10;
        int z = x++ + ++y - --x + y--;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }

    // A4 (same expression as A3 in the supplied PDF)
    static void a4() {
        int x = 5;
        int y = 10;
        int z = x++ + ++y - --x + y--;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }

    // A5
    static void a5() {
        int a = 20;
        int b = a-- + --a + ++a;
        System.out.println(a);
        System.out.println(b);
    }

    // A6
    static void a6() {
        int x = 8;
        int y = -x++ + ++x - --x;
        System.out.println(x);
        System.out.println(y);
    }

    // B: Multiple Variable Challenges

    // B1
    static void b1() {
        int a = 5;
        int b = 8;
        int c = 12;
        int result = ++a + b-- - c++ + --b;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(result);
    }

    // B2
    static void b2() {
        int x = 10;
        int y = 20;
        x = x++ + ++y - --x;
        System.out.println(x);
        System.out.println(y);
    }

    // B3: The supplied PDF marks this as a compilation error.
    // Original incomplete expression:
    // int c = a++ ++b + --a b--;
    static void b3() {
        System.out.println("B3: Compilation error in the original incomplete expression.");
    }

    // B4
    static void b4() {
        int a = 5;
        int result = a++ + a++ + ++a + ++a;
        System.out.println(a);
        System.out.println(result);
    }

    // B5
    static void b5() {
        int x = 10;
        int result = -x++ + + ++x - -x--;
        System.out.println(x);
        System.out.println(result);
    }

    // B6: The supplied PDF marks this as a compilation error.
    // Original incomplete expression:
    // int result = ++a b-- + a++ / ++b - --a;
    static void b6() {
        System.out.println("B6: Compilation error in the original incomplete expression.");
    }

    // B7: The supplied PDF marks this as a compilation error.
    // Original incomplete expression:
    // int result = x++ + ++x y-- - --y + x--;
    static void b7() {
        System.out.println("B7: Compilation error in the original incomplete expression.");
    }
}
