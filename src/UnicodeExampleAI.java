public class UnicodeExampleAI {
public static void main(String[] args) {
// Representing the Unicode character 🄱
String unicodeChar = "\uD83C\uDD17"; // Surrogate pair for U+1F117
System.out.println("Unicode Character: " + unicodeChar);

// Using code points to represent the same character
int codePoint = 0x1F117;
String fromCodePoint = new String(Character.toChars(codePoint));
System.out.println("From Code Point: " + fromCodePoint);
}
}
