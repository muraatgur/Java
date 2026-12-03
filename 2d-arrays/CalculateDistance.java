public class CalculateDistance {
   public static void main(String[] args) {
      double[][] stations = {
         {-1, 3},
         {-1, -1},
         {1, 1},
         {2, 0.5},
         {4, -0.5}
      };

      // Find nearest stations
      minStations(stations);

      System.out.print("\n");

      // Find farthest stations
      maxStations(stations);
   }

   public static double distance(double[] station1, double[] station2) {
      return Math.sqrt(
         Math.pow(station2[0] - station1[0], 2) +
         Math.pow(station2[1] - station1[1], 2)
      );
   }

   public static void minStations(double[][] array) {
      int station1 = 1;
      int station2 = 2;
      double minDistance = distance(array[0], array[1]);

      for (int i = 0; i < array.length; i++) {
         for (int k = i + 1; k < array.length; k++) {
            double d = distance(array[i], array[k]);
            if (d < minDistance) {
               minDistance = d;
               station1 = i + 1;
               station2 = k + 1;
            }
         }
      }

      System.out.println("En yakin iki istasyon: Istasyon " + station1 + " ve Istasyon " + station2);
      System.out.println("Aralarindaki mesafe: " + minDistance);
   }

   public static void maxStations(double[][] array) {
      int station1 = 1;
      int station2 = 2;
      double maxDistance = distance(array[0], array[1]);

      for (int i = 0; i < array.length; i++) {
         for (int k = i + 1; k < array.length; k++) {
            double d = distance(array[i], array[k]);
            if (d > maxDistance) {
               maxDistance = d;
               station1 = i + 1;
               station2 = k + 1;
            }
         }
      }

      System.out.println("En uzak istasyon: Istasyon " + station1 + " ve Istasyon " + station2);
      System.out.println("Aralarindaki mesafe: " + maxDistance);
   }
}
