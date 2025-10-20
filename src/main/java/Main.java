import java.util.Scanner;

  public class Main{
      public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);

          System.out.println("Wybierz działanie:");
          System.out.println("1 - a^2");
          System.out.println("2 - (a / b) * c");
          System.out.println("3 - pole prostokąta (a * b)");
          System.out.println("4 - pole trójkąta (wzór Herona)");

          System.out.print("Wpisz cyfrę od 1 do 4: ");
          int wybor = scanner.nextInt();

          if (wybor < 1 || wybor > 4) {
              System.out.println("Niepoprawny wybór!");
              scanner.close();
              return;
          }

          System.out.print("Podaj pierwszą liczbę (a): ");
          double a = scanner.nextDouble();

          System.out.print("Podaj drugą liczbę (b): ");
          double b = scanner.nextDouble();

          double wynik;

          switch (wybor) {
              case 1:
                  
                  wynik = a * a;
                  System.out.println("Wynik a^2 = " + wynik);
                  break;

              case 2:
                  
                  System.out.print("Podaj trzecią liczbę (c): ");
                  double c = scanner.nextDouble();
                  if (b == 0) {
                      System.out.println("Błąd: dzielenie przez zero!");
                  } else {
                      wynik = (a / b) * c;
                      System.out.println("Wynik (a / b) * c = " + wynik);
                  }
                  break;

              case 3:
                  
                  wynik = a * b;
                  System.out.println("Pole prostokąta = " + wynik);
                  break;

              case 4:
                  
                  System.out.print("Podaj trzeci bok trójkąta (c): ");
                  double c2 = scanner.nextDouble();

                  if (!czyMoznaZbudowacTrojkat(a, b, c2)) {
                      System.out.println("Nie można zbudować trójkąta z podanych boków!");
                  } else {
                      double p = (a + b + c2) / 2;
                      wynik = Math.sqrt(p * (p - a) * (p - b) * (p - c2));
                      System.out.println("Pole trójkąta wg wzoru Herona = " + wynik);
                  }
                  break;

              default:
                  System.out.println("Nieznana opcja.");
          }

          scanner.close();
      }

      private static boolean czyMoznaZbudowacTrojkat(double a, double b, double c) {
          return a + b > c && a + c > b && b + c > a;
      }
  }
