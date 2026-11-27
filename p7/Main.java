public class Main {
    public static void main(String[] args) {
        // String message = "Hello, World!";
        
        // System.out.println("pesan adalah :" + message);
        // System.out.println("jumlah karakter: " + message.length());
        
        // charAt()
        // char firstChar = message.charAt(0);
        // System.out.println("karakter pertama: " + firstChar);

        // substring()
        // String substring = message.substring(0, 5);
        // System.out.println("substring: " + substring);

        // uppercase() & lowercase()
        // String uppercase = message.toUpperCase();
        // String lowercase = message.toLowerCase();
        // System.out.println("uppercase: " + uppercase);
        // System.out.println("lowercase: " + lowercase);
        
        // replace()
        // String replaced = message.replace("World", "Java");
        // System.out.println("replaced: " + replaced);
        
        // equals() dan equalsIgnoreCase()
        // String massage2 = "Hello, world!";
        // boolean isEqual = message.equals(massage2);
        // boolean isEqualIgnoreCase = message.equalsIgnoreCase(massage2);
        // System.out.println("isEqual: " + isEqual);
        // System.out.println("isEqualIgnoreCase: " + isEqualIgnoreCase);

        // compareTo()
        // String teks = "Hello, Java!";
        
        
        // int result = teks.compareTo("Jawa!");
        // System.out.println("compareTo: " + result);
        
        // contains()
        // boolean contains = teks.contains("Java");
        // System.out.println("contains: " + contains);
        
        // startsWith() & endsWith()
        // boolean startsWith = teks.startsWith("Hello,");
        // System.out.println("startsWith: " + startsWith);
        
        // boolean endsWith = teks.endsWith("Java!");
        // System.out.println("endsWith: " + endsWith);
        
        // indexOf()
        // int indexOf = teks.indexOf("Java");
        // System.out.println("indexOf: " + indexOf);
        
        // concat()
        String namaDepan = "   Reza Jamal";
        String concat = namaDepan.concat(" Sitompul");
        System.out.println("concat: " + concat);
        
        // trim()
        String trimmed = concat.trim();
        System.out.println("before trim: " + concat);
        System.out.println("trimmed: " + trimmed);
    }
}