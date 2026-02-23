	package javainterview_prepartion;
	
	import java.io.IOException;
	import java.time.LocalDate;
	import java.time.format.DateTimeFormatter;
	import java.util.ArrayList;
	import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
	import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
	import java.util.Locale;
import java.util.Map;
import java.util.Random;
	import java.util.Set;
	import java.util.UUID;
	import java.util.stream.Collectors;
	
	import org.apache.poi.hssf.record.chart.ChartEndBlockRecord;
	
	public class Stringprograms {
		private static void duplicate_based_string_program() {
			String na = "GOPALAKRISHNAN";
			String name = na.toLowerCase();
			int a = 0, e = 0, i1 = 0, o = 0, u = 0;
			// TO FIND LENGTH OF THE CHARATER
			char[] ch = na.toCharArray();
			System.out.println("Length of the character  " + ch.length);
			// TO FIND VOWELS IN THE GIVEN STRING
			String Vowel = "aeiouAEIOU";
			char[] ch1 = Vowel.toCharArray();
			for (int i = 0; i < name.length(); i++) {
				char charAt = name.charAt(i);
				if (charAt == 'a')
					a++;
				else if (charAt == 'e')
					e++;
				else if (charAt == 'i')
					i1++;
				else if (charAt == 'o')
					o++;
				else if (charAt == 'u')
					u++;
				for (int j = 0; j < Vowel.length(); j++) {
	
					if (name.charAt(i) == Vowel.charAt(j)) {
						System.out.println("Vowels present in the name  " + name.charAt(i));
					}
				}
	
			}
			if (a > 0)
				System.out.println("In the name VOWELS present a " + a + "  Times");
	
		}
	
		private static void asce_desc_string() {
			String a = "qwerty";
			char[] charArray = a.toCharArray();
			// first index of the variable
			System.out.println("First index value " + charArray[0]);
	
			for (int i = 0; i < charArray.length; i++) {
	//			char c = charArray[i];
				for (int j = i + 1; j < charArray.length; j++) {
	//				char c1 = charArray[j];
					if (charArray[i] > charArray[j]) {
						char temp = charArray[i];
						charArray[i] = charArray[j];
						charArray[j] = temp;
					}
				}
			}
			String sorted = new String(charArray);
			System.out.println(sorted);
	
		}
	
		private static void duplicate_string() {
			String name = "gopalakrishnan";
			char[] ch = name.toCharArray();
			for (int i = 0; i < ch.length; i++) {
				int count = 1;
				if (ch[i] == 0)
					continue;
	
				for (int j = i + 1; j < ch.length; j++) {
					if (ch[i] == ch[j]) {
						count++;
						ch[j] = 0;
					}
				}
				if (count > 1)
					System.out.println("duplicates Chartceters  " + ch[i] + " count  " + count);
				if (count == 1)
					System.out.println("Unique Charatcters  " + ch[i] + " count " + count);
	
			}
		}
	
		private static void resverse_string() {
			String name = "I love you";
			String[] split = name.split(" ");
			StringBuilder s = new StringBuilder();
			for (String rev : split) {
				if (rev.equalsIgnoreCase("you")) {
					String a = new StringBuilder(rev).reverse().toString();
					s.append(a);
				} else {
					s.append(rev);
				}
			}
			String sorted = new String(s.toString().trim());
			System.out.print(sorted);
		}
	
		private static void second_largest_charcter() {
	
			String alpha = "abcdefg";
			char[] ch = alpha.toCharArray();
			char firstlargest = 0;
			char secondlargest = 0;
			char third = 0;
	
			for (int i = 0; i < alpha.length(); i++) {
				char ch1 = alpha.charAt(i);
	
				if (ch1 > firstlargest) {
					third = secondlargest;
					secondlargest = firstlargest;
					firstlargest = ch1;
				} else if (ch1 > secondlargest && ch1 != firstlargest) {
					third = secondlargest;
					secondlargest = ch1;
				} else if (ch1 > third && ch1 > secondlargest && ch1 != firstlargest) {
					third = ch1;
				}
	
			}
	
			System.out.println("Second largest charater " + third);
	
		}
	
		private static void reeverse() {
	
			String a = "malayalam";
			String b = "";
			for (int i = a.length() - 1; i >= 0; i--) {
				char charAt = a.charAt(i);
				b += charAt;
			}
			if (a == b) {
				System.out.println("Yes its a palindrome");
	
			}
			System.out.println(b);
			System.out.println(a);
	
		}
	
		private static void upper_lowercase() {
	
			String s = "HeXaWarE";
			char[] ch = s.toCharArray();
			StringBuilder b = new StringBuilder();
			int uppercount = 0;
			int lowercount = 0;
	
			for (int i = 0; i < ch.length; i++) {
	
				if (Character.isUpperCase(ch[i])) {
					System.out.println("Uppercase words  " + ch[i]);
					char lowerCase = Character.toLowerCase(ch[i]);
					b.append(lowerCase);
					uppercount++;
				} else if (Character.isLowerCase(ch[i])) {
					System.out.println("Lowercase words  " + ch[i]);
					char upperCase = Character.toUpperCase(ch[i]);
					b.append(upperCase);
					lowercount++;
					System.out.println("lowercase count " + lowercount + "  " + ch[i]);
				}
	
			}
			String sorted = new String(b.toString());
			System.out.println("Wise versa word  " + b);
	//		System.out.println("Uppercase count "+uppercount);
	//		System.out.println("lowercase count "+lowercount);	
	
		}
	
		private static void ascendingalpha() {
	//		String a = "dcba";
			int[] ch = { 1, 3, 4, 5 };
	//		char[] ch = a.toCharArray();
			for (int i = 0; i < ch.length; i++) {
	
				for (int j = i + 1; j < ch.length; j++) {
					if (ch[i] > ch[j]) {
						int next = ch[i];
						ch[i] = ch[j];
						ch[j] = next;
	
					}
				}
				System.out.println(ch[i]);
			}
	
			for (int num : ch) {
				System.out.print(num + " ");
			}
		}
	
		private static void anagram() {
			String a = "listen";
			String b = "silent";
			char[] charArray = b.toCharArray();
			char[] charArray2 = a.toCharArray();
			int length2 = charArray.length;
			int length = a.length();
			System.out.println(length2);
			Arrays.sort(charArray2);
			Arrays.sort(charArray);
			String a1 = new String(charArray2);
			String a2 = new String(charArray);
			if (a1.equals(a2)) {
				System.out.println("Yes Equals also Working its a anagaram");
	
			} else {
				System.out.println("its not a Anagram");
	
			}
	
			boolean equals = Arrays.equals(charArray, charArray2);
	
			if (equals) {
				System.out.println("Yes its anagram");
			} else {
				System.out.println("its not  anagram");
			}
		}
	
		private static void prefix_suffix() {
			String[] a = { "flower", "float", "floor" };
			String[] b = { "running", "talking", "speaking" };
			String prefix = a[0];
			String suffix = b[0];
			for (int i = 0; i < a.length; i++) {
				while (!a[i].startsWith(prefix)) {
					prefix = prefix.substring(0, prefix.length() - 1);
				}
			}
			System.out.println(prefix);
	
			for (int i = 0; i < b.length; i++) {
				while (!b[i].endsWith(suffix)) {
					suffix = suffix.substring(1);
				}
			}
			System.out.println(suffix);
		}
	
		private static void string_Occrance() {
			String a = "gopala";
			char[] ch = a.toCharArray();
			for (int i = 0; i < ch.length; i++) {
				// char ch = a.charAt(i);
				if (ch[i] == 0)
					continue;
				int cont = 1;
				for (int j = i + 1; j < ch.length; j++) {
					if (ch[i] == ch[j]) {
						cont++;
						ch[j] = 0;
					}
				}
				if (cont == 1) {
					System.out.println("one occured string  " + ch[i] + "  " + +cont);
				} else {
					System.out.println("twice or more than twice occured " + ch[i] + " " + cont);
				}
			}
	
		}
	
		private void longestsubstring() {
	
			String a = "heherex";
	
			char[] ch = a.toCharArray();
	
			String l = "";
			
			for (int i = 0; i < ch.length; i++) {
				String b = "";
	
				for (int j = i + 1; j < ch.length; j++) {
					boolean isprime = true;
					String sub = a.substring(i, j);
					int R = 0;
					int L = sub.length() - 1;
					while (R < L) {
						// longest paplindrome substring
						if (sub.charAt(R) != sub.charAt(L)) {
							isprime = false;
							break;
						}
	
						R++;
						L--;
	
					}
	
					if (isprime && l.length() < sub.length()) {
						l = sub;
					}
					// longest sub String
	
	//				if (b.indexOf(ch[j])!=-1) {
	//					break;
	//				}
	//				 b+=ch[j];
	
				}
	
			}
	
			System.out.println(l);
		}
	
		private void randomnumber() throws IOException {
	
			String randomString = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
			System.out.println("Random String: " + randomString);
	
			int length = 8;
			String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
			Random random = new Random();
	
			String randomLetters = random.ints(length, 0, letters.length()).mapToObj(i -> String.valueOf(letters.charAt(i)))
					.collect(Collectors.joining());
	
			System.out.println("Random Letters: " + randomLetters);
	
		}
	
		private void remove_number_andalphat() throws IOException {
	
			String a = "qw45er55";
			char[] c = a.toCharArray();
			String result = "";
			String num = "";
			String f = "qwertyuiopasdfghjklzxcvbnm";
			char[] ch2 = f.toCharArray();
			String d = "123456789";
	
			String replaceAll = a.replaceAll("[0-9]", "");
			System.out.println(a.replaceAll("[a-z]", ""));
			System.out.println(replaceAll);
	
			for (char c1 : c) {
	
				if (Character.isDigit(c1)) {
					num += c1;
				} else if (Character.isAlphabetic(c1)) {
					result += c1;
				}
	
			}
			System.out.println(result);
			System.out.println(num);
	
		}
	
		private void Skill_check() throws InterruptedException {
			String a = "ab cde";
			int indexOf = a.indexOf(" ");
			String ch = a.replace(" ", "");
			char[] ch1 = ch.toCharArray();
			String b = "";
	
			for (int i = ch1.length - 1; i >= 0; i--) {
	
				if (indexOf == i) {
					b += " ";
				}
				b += ch1[i];
	
			}
	
			int i = ch1.length - 1;
	
			while (i >= 0) {
				b += ch1[i];
				if (indexOf == i) {
					b += " ";
				}
				i--;
			}
			System.out.println(b);
		}
	
		private static void Anagram() throws IOException, InterruptedException {
	
			String[] a = { "sat", "ate", "tea", "eat" };
			List<String> list = new ArrayList<>();
			Set<String> set = new HashSet<>();
			Set<String> dup = new HashSet<>();
			String b = a[0];
			char[] ch1 = b.toCharArray();
	
			for (String string : a) {
				char[] ch2 = string.toCharArray();
				Arrays.sort(ch2);
				String s = new String(ch2);
	
				if (!set.add(s)) {
					dup.add(s);
				}
	
			}
	
			for (String n : a) {
	
				char[] ch = n.toCharArray();
				Arrays.sort(ch);
				String s = new String(ch);
	
				if (dup.contains(s)) {
					System.out.println(n);
				}
	
			}
	
		}
	
		private void find_alpha_numeric() throws IOException, InterruptedException {
			// Write code to check given string "Tester458" is alphanumeric or not?
	
			String a1 = "1234";
	
			if (a1.matches(".*[0-9].*") && a1.matches(".*[A-za-z]>*")) {
				System.out.println("Yes");
			} else {
	
				System.out.println("not alpha Numberic");
	
			}
	
			boolean s = false;
			boolean j = false;
			for (int i = 0; i < a1.length(); i++) {
	
				char charAt = a1.charAt(i);
	
				if (Character.isDigit(charAt)) {
					s = true;
				}
				if (Character.isAlphabetic(charAt)) {
					j = true;
				}
			}
			if (s && j) {
				System.out.println("Yes alpha Numberic");
			} else {
	
				System.out.println("not alpha Numberic");
	
			}
	
		}
	
		private void string_date_convert() {
			String a = "23-08-2026";
			LocalDate localate = LocalDate.parse(a, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
	
			DateTimeFormatter out = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
	
			String format = localate.format(out);
			System.out.println(format);
	
		}
	
		private void space_without_chnage() {
	
	// without changing the index of the space reverse the character
			String a = "abc de f";
			char[] ch = a.toCharArray();
			int left = 0;
			int right = a.length() - 1;
	
			while (left < right) {
	
				if (ch[left] == ' ') {
	
					left++;
				} else if (ch[right] == ' ') {
	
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
		private void Longest_substring() throws IOException {

//			String a = "simplei";
			// unique non repetitive characters
			
			String b = "abcabcdabc";
			
			int left = 0;
			int right = 0;
			int max =0;
			
			Set<Character> s= new HashSet<>();
			
			
			while(right<b.length()) {
				
				char ch = b.charAt(right);
				
				while(s.contains(ch)) {
					
					s.remove(b.charAt(left));
					left++;
				}
				s.add(ch);
				
				if (right-left+1>max) {
					max = right-left+1;
				}
				right++;
			}
			
			System.out.println(s);
			
			
		}
		private  void practise() throws IOException {

//			WebDriver driver = new ChromeDriver();
			int[] a = {1,-1,-3,-4,-2,2,3,4};
	//String a = "abcabcabcd";

	  int j = 0;
	  int i = 0;
			
	  List<Integer> l = new LinkedList<>();
			for (int s : a) {
				
				while(i<a.length &&  a[i]<=0) {
					i++;
				}
				if (i<a.length) {
					l.add(a[i]);
					i++;
				}
				
				while(j<a.length&&a[j]>0) {
					j++;
				}
				if (j<a.length) {
					l.add(a[j]);
					j++;
				}
				
				}
			System.out.println(l);
			}
		private  void for_find_bestday_sell_buy() throws IOException {

//			WebDriver driver = new ChromeDriver();
			int[] a = {5,9,1,3,7};
	//String a = "abcabcabcd";

	  int min = a[0];
	  int index = 0;
	  int max = 0;
			
	   List<Integer> l = new LinkedList<>();
			for (int i=0; i<a.length; i++) {
				
			if (min>a[i]) {
				min=a[i];
				index=i;
			}
			
			}
			
			for (int i=0; i<a.length; i++) {
			if (i>index) {
				if (max<a[i]) {
					max=a[i];
				}
			}
			
			}
			System.out.println(index);
			System.out.println(min);
			System.out.println(max);
			}
		
		private void date_sorting() {
			String[] s = {
		            "1d 2h 30 mins",
		            "2d 3h 50 mins",
		            "1d 1h 15 mins"
		        };

		        // Map to store original string + calculated minutes
		        Map<String, Integer> timeMap = new HashMap<>();

		        for (String str : s) {
		            String[] p = str.split(" ");

		            int d = Integer.parseInt(p[0].replace("d", ""));
		            int h = Integer.parseInt(p[1].replace("h", ""));
		            int m = Integer.parseInt(p[2]);

		            int totalMinutes = d * 24 * 60 + h * 60 + m;
		            timeMap.put(str, totalMinutes);
		        }

		}
		
		private  void addnumbers_inarray () throws IOException {

//			WebDriver driver = new ChromeDriver();

			int[][] a = {{4,2,3},{6,7,2},{2,2,2}};
			
			
			for (int i = 0; i < a.length; i++) {
				
				Set<Integer> c = new HashSet<>();
				
				for (int j = 0; j < a[i].length; j++) {
					
					c.add(a[i][j]);
					
				}
				int sum = 0;
				
				for (int integer : c) {
					
					sum+=integer;
					System.out.print(integer);
					
				}
//				System.out.println(sum);
				
				
			}
			
			}
		private  void String_probleam() throws IOException {

//			WebDriver driver = new ChromeDriver();

			String a = "momdadmom";
			String b = "";
			
			
			for (int i = 0; i < a.length(); i++) {
				
				b+=a.charAt(i);
				if (b.length()==3) {
					System.out.println(b);
					b="";
				}
			}
			
			
			
			}
		
		public static void main(String[] args) {
	//		duplicate_based_string_program();
	//		asce_desc_string();
	//		duplicate_string();
	//		resverse_string();
	//		second_largest_charcter();
	//		reeverse();
	//		upper_lowercase();
	//		ascendingalpha();
	//		anagram();
	//		prefix_suffix();
	//		string_Occrance();
		}
	}
