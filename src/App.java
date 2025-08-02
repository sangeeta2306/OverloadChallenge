public class App {
    public static void main(String[] args) throws Exception {
       System.out.println("5ft, 8 in = " + convertToCentimeters(5, 8));
       System.out.println("68in = " + convertToCentimeters(68));
    }

    public static double convertToCentimeters(int length){
        return (double) length * 2.54;
    }

    public static double convertToCentimeters(int lengthInFeet, int lengthInInches){
        int totalLength = lengthInFeet * 12 + lengthInInches;
       // return convertToCentimeters((lengthInFeet * 12) + lengthInInches);
        return convertToCentimeters(totalLength);
    }
}
