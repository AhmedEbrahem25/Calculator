import java.util.Scanner;

public class ReductionFormul {


    public static void cosReductionformula( int n) {

        System.out.printf("Integration of Cos^%d(x) is %n",n);
        System.out.printf("I(%d) =∫Cos^%d(x)dx is %n",n,n);
        System.out.println();

            if (n % 2 != 0) {
                for (int i = n; i > 0; i -= 2) {
                    if (i == 1) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫Cos^%d(x) = ", i);
                        System.out.println(" Sin(x) + C ");
                    }
                    else {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" (Cos^%d(x) * Sin(x))/%d  + (%d / %d) * I(%d)", i - 1, i, i - 1, i, i - 2);
                        System.out.println();
                    }
                }
            }
            if (n % 2 == 0) {
                for (int i = n; i >= 0; i -= 2) {
                    if (i == 0) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫Cos^%d(x) = ", i);
                        System.out.println(" X + C ");
                    }
                    else {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" (Cos^%d(x) * Sin(x))/ %d  + (%d / %d) * I(%d)", i - 1, i, i - 1, i, i - 2);
                        System.out.println();
                    }
                }
            }

    }

    public static void secReductionformula(int n) {

        System.out.printf("Integration of Sec^%d(x) is %n",n);
        System.out.printf("I(%d) =∫Sec^%d(x)dx is %n",n,n);
        System.out.println();

            if (n % 2 != 0) {
                for (int i = n; i > 0; i -= 2) {
                    if (i == 1) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫Sec^%d(x) = ", i);

                        System.out.println(" ln(Sec(x)+tan(x)) + C ");
                    }
                    else {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" (Sec^%d(x) * tan(x))/%d  + (%d / %d) * I(%d)", i - 2, i-1, i - 2, i-1, i - 2);
                        System.out.println();
                    }

                }
            }
            if (n % 2 == 0) {
                for (int i = n; i >= 0; i -= 2) {
                    if (i == 0) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫Sec^%d(x) = ", i);
                        System.out.println(" X + C ");
                    }
                    else {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" (Sec^%d(x) * tan(x))/%d  + (%d / %d) * I(%d)", i - 2, i-1, i - 2, i-1, i - 2);
                        System.out.println();
                    }
                }
            }
    }

    public static void tanReductionformula(int n) {

        System.out.printf("Integration of tan^%d(x) is %n",n);
        System.out.printf("I(%d) =∫tan^%d(x)dx is %n",n,n);
        System.out.println();

            if (n % 2 != 0) {
                for (int i = n; i > 0; i -= 2) {
                    if (i == 1) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫tan^%d(x) = ", i);

                        System.out.println(" ln(Sec(x)) + C ");
                    }
                    else {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" tan^%d(x) /%d - I(%d)", i - 1, i-1, i - 2);
                        System.out.println();
                    }

                }
            }
            if (n % 2 == 0) {
                for (int i = n; i >= 0; i -= 2) {
                    if (i == 0) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫tan^%d(x) = ", i);
                        System.out.println(" X + C ");
                    }
                    else {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" tan^%d(x) /%d - I(%d)", i - 1, i-1, i - 2);
                        System.out.println();
                    }
                }
            }
    }
        public static void sinReductionformula(int n) {

        System.out.printf("Integration of Sin^%d(x) is %n",n);
        System.out.printf("I(%d) =∫Sin^%d(x)dx is %n",n,n);
        System.out.println();

            if (n % 2 != 0) {
                for (int i = n; i > 0; i -= 2) {
                    if (i == 1) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫Sin^%d(x) = ", i);

                        System.out.println(" -Cos(x) + C ");
                    }
                    else {
                    System.out.printf("I(%d) =", i);
                    System.out.printf(" (-Sin^%d(x) * Cos(x))/%d  + (%d / %d) * I(%d)", i - 1, i, i - 1, i, i - 2);
                    System.out.println();
                    }
                }
            }
            if (n % 2 == 0) {
                for (int i = n; i >= 0; i -= 2) {
                    if (i == 0) {
                        System.out.printf("I(%d) =", i);
                        System.out.printf(" ∫Sin^%d(x) = ", i);
                        System.out.println(" X + C ");
                    }
                    else {
                    System.out.printf("I(%d) =", i);
                    System.out.printf(" (-Sin^%d(x) * Cos(x))/ %d  + (%d / %d) * I(%d)", i - 1, i, i - 1, i, i - 2);
                    System.out.println();
                    }
                }
            }
    }
    public static void cosReductionformulaLim(int n) {
        System.out.printf("Integration of Cos^%d(x) is %n",n);
        System.out.printf("I(%d) = ∫(0:(π/2)) Cos^%d(x)dx = ",n,n);

        if (n % 2 != 0) {
            System.out.print("(");
            for (int i = n; i > 0; i-=2) {
                if (i==1){
                    System.out.printf("1");
                }
                else {
                    if (i==2){
                        System.out.print("2");
                    }
                    else {
                        System.out.printf("%d * ", i - 1);
                    }
                }
            }
            System.out.printf(") / ");
            System.out.print("(");
            for (int i = n; i > 0; i-=2) {
                if (i==1){
                    System.out.printf(" 1");
                }
                else {
                    if (i==3){
                        System.out.print("3 *");
                    }
                    else {
                        System.out.printf("%d * ", i);
                    }
                }
            }
            System.out.print(")");

        }
        if (n % 2 == 0) {
            System.out.print("(");
            for (int i = n; i >= 0; i-=2) {
                if (i==0){
                    System.out.printf("π");
                }
                else {
                    if (i==1){
                        System.out.printf(" 1 " );
                    }
                    else{
                        System.out.printf("%d * ", i - 1);
                    }
                }
            }
            System.out.printf(") / ");
            System.out.print("(");
            for (int i = n; i > 0; i-=2) {
                if (i==0){
                    System.out.printf(" * 2");
                }
                else {
                    if (i==2){
                        System.out.printf("2" );
                    }
                    else{
                        System.out.printf("%d * ", i);
                    }
                }
            }
            System.out.printf(") ");


        }



    }
        public static void sinReductionformulaLim(int n) {
        System.out.printf("Integration of Sin^%d(x) is %n",n);
        System.out.printf("I(%d) = ∫(0:(π/2)) Sin^%d(x)dx = ",n,n);

            if (n % 2 != 0) {
                   System.out.print("(");
                for (int i = n; i > 0; i-=2) {
                    if (i==1){
                        System.out.printf("1");
                    }
                    else {
                        if (i==2){
                            System.out.print("2");
                        }
                        else {
                            System.out.printf("%d * ", i - 1);
                        }
                    }
                }
                System.out.printf(") / ");
                System.out.print("(");
                for (int i = n; i > 0; i-=2) {
                    if (i==1){
                        System.out.printf(" 1");
                    }
                    else {
                        if (i==3){
                            System.out.print("3 *");
                        }
                        else {
                            System.out.printf("%d * ", i);
                        }
                    }
                }
                 System.out.print(")");

            }
            if (n % 2 == 0) {
                System.out.print("(");
                for (int i = n; i >= 0; i-=2) {
                    if (i==0){
                        System.out.printf("π");
                    }
                    else {
                        if (i==1){
                            System.out.printf(" 1 " );
                        }
                        else{
                        System.out.printf("%d * ", i - 1);
                        }
                    }
                }
                System.out.printf(") / ");
                System.out.print("(");
                for (int i = n; i > 0; i-=2) {
                    if (i==0){
                        System.out.printf(" * 2");
                    }
                    else {
                        if (i==2){
                            System.out.printf("2" );
                        }
                        else{
                        System.out.printf("%d * ", i);
                        }
                    }
                }
                    System.out.printf(") ");


            }
        }
    public static void tanReductionformulaLim(int n) {
        System.out.printf("Integration of Tan^%d(x) is %n",n);
        System.out.printf("I(%d) = ∫(0:(π/4)) Tan^%d(x)dx = ",n,n);
        if (n%2!=0){
            for (int i = n; i > 0 ; i-=2) {
                if (i==1)
                    System.out.print("ln(√2)");
                else
                  System.out.printf("(1/%d) - ", i-1);
            }
        }
        if (n%2==0){
            for (int i = n; i >= 0 ; i-=2) {
                if (i==0)
                    System.out.print("(π/4)");
                else
                    System.out.printf("(1/%d) - ", i-1);
            }
        }
    }



        public static void main (String[]args){
            Scanner in =new Scanner(System.in);
            int choice;
            do {
                System.out.println("");
                System.out.println("Menu:");
                System.out.println("1. Integration of Cos^n(x)");
                System.out.println("2. Integration of Sec^n(x)");
                System.out.println("3. Integration of Tan^n(x)");
                System.out.println("4. Integration of Sin^n(x)");
                System.out.println("5. Integration of Cos^n(x) or Sin^n(x) with limits");
                System.out.println("6. Integration of Tan^n(x) with limits");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = in.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter the value of n for Cos^n(x): ");
                        int n1 = in.nextInt();
                        cosReductionformula(n1);
                        break;
                    case 2:
                        System.out.print("Enter the value of n for Sec^n(x): ");
                        int n2 = in.nextInt();
                        secReductionformula(n2);
                        break;
                    case 3:
                        System.out.print("Enter the value of n for Tan^n(x): ");
                        int n3 = in.nextInt();
                        tanReductionformula(n3);
                        break;
                    case 4:
                        System.out.print("Enter the value of n for Sin^n(x): ");
                        int n4 = in.nextInt();
                        sinReductionformula(n4);
                        break;
                    case 5:
                        System.out.print("Enter the value of n for  Cos^n(x) or Sin^n(x) with limits: ");
                        int n5 = in.nextInt();
                        sinReductionformulaLim(n5);
                        break;
                    case 6:
                        System.out.print("Enter the value of n for Tan^n(x) with limits: ");
                        int n6 = in.nextInt();
                        tanReductionformulaLim(n6);
                        break;
                    case 7:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } while (choice != 7);

        }



        }


