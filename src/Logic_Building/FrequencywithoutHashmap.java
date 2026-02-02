package Logic_Building;

public class FrequencywithoutHashmap {

	public static void main(String[] args) {
		String str = "mfd&6g#g#!";
        int[] freq = new int[256];   // ASCII size

        // count frequency
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq[ch]++;
        }

        // print only characters that appeared
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                System.out.println((char) i + " " + freq[i]);
            }
        }
	}

}
