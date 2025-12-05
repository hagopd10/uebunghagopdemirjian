package h2;

import java.util.Arrays;

public class H2_main {
	 public static int[] change(int[] a, int[] b, int start, int end) {

	        if (end <= start) {
	            return new int[0];
	            
	        }

	        if (Arrays.compare(a, b) != 0) {
	            int[] neu = Arrays.copyOf(a, a.length);
	            return neu;
	        }

	        int[] kopie = Arrays.copyOf(a, a.length);
	        Arrays.sort(kopie);

	        int[] ergebnis = Arrays.copyOfRange(kopie, start, end);
	        return ergebnis;
	    }

	    public static void main(String[] args) {

	        int[] a = {2, 7, 1, 9};
	        int[] b = {2, 7, 1, 9};

	        int[] rueckgabe = change(a, b, 2, 4);

	        System.out.println(Arrays.toString(rueckgabe));
	    }
}


