
public class Main {
    public static void main(String[] args) {
        double x = 3.8;

        long terms =500;
        double result1 = maclaurinSin(x, terms);
        System.out.println(result1);
        System.out.println(Math.sin(3.8));

        double result = calculateLogSeries(x, terms);

        System.out.printf("ln(1 + %.2f) = %.5f%n", x, result);
        System.out.println(Math.log(4.8));
    }


    public static double calculateLogSeries(double x, long terms) {
        double sum = 0;

        for (long n = 0; n < terms; n++) {
            double term = (Math.pow(-1, n) * (Math.pow(x, n + 1)) / (n + 1));
            sum += term;
        }
        return sum;
    }

        public static double maclaurinE(double x, long terms) {
            double result = 0;

            for (long i = 0; i <=terms; i++) {
                if (i==0)
                result += Math.pow(x, i) ;
                else
                    result += Math.pow(x, i) /factorial(i);
            }

            return result;
        }

        public static double maclaurinSin(double x, long terms) {
            double result = 0;

            for (long i = 1; i < terms; i++) {
                result += (Math.pow(-1, i) * Math.pow(x, 2 * i + 1)) / factorial(2 *( i + 1));
            }

            return result;
        }

        public static double maclaurinCos(double x, long terms) {
            double result = 0;

            for (long i = 0; i < terms; i++) {
                result += Math.pow(-1, i) * Math.pow(x, 2 * i) / factorial(2 * i);
            }

            return result;
        }

        public static long factorial(long num) {
            long fac = 1;
            for (long i = 1; i <=num; i++) {
                fac *= i;
            }
            return fac;
        }

    }

