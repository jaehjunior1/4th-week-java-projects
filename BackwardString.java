class BackwardString implements CharSequence {

    private String text;

    public BackwardString(String text) {
        this.text = text;
    }

    // Method 1
    public int length() {
        return text.length();
    }

    // Method 2
    public char charAt(int index) {
        return text.charAt(text.length() - 1 - index);
    }

    // Method 3
    public CharSequence subSequence(int start, int end) {
        String reversed = toString();
        return reversed.substring(start, end);
    }

    // Method 4
    public String toString() {
        StringBuilder reversed = new StringBuilder(text);
        return reversed.reverse().toString();
    }
}