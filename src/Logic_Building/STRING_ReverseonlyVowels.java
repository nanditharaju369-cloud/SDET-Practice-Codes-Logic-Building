package Logic_Building;

public class STRING_ReverseonlyVowels {

	public static void main(String[] args) {
		String input = "hello";
		char ch[] = input.toCharArray();
		int left = 0;
		int right = ch.length - 1;
		while (left < right) {
			if (!(ch[left] == 'a' || ch[left] == 'e' || ch[left] == 'i' || ch[left] == 'o' || ch[left] == 'u')) {
				left++;

			}
			if (!(ch[right] == 'a' || ch[right] == 'e' || ch[right] == 'i' || ch[right] == 'o' || ch[right] == 'u')) {

				right--;
			} else {
				char temp = ch[left];
				ch[left] = ch[right];
				ch[right] = temp;

				left++;
				right--;
			}

		}
		System.out.println(new String(ch));
	}
}
