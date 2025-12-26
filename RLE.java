class RLE {

    public String doCompress(
        String input
    ) {
        if (input.length() > 0) {
            String output = ""; int count = 0;
            char previous = '\0';
            for (char c : (input + '\0').toCharArray()) {
                if (previous == c) {
                    count++;
                } else if (count > 1) {
                    output += String.valueOf(count) + previous;
                    count = 1;
                    previous = c;
                } else {
                    output += previous;
                    count = 1;
                    previous = c;
                }
            }
            return output.trim();
        }
        return input.trim();
    }

    public String deCompress(
        String input
    ) {
        if (input.length() > 0) {
            String output = ""; int count = 0;
            for (char c : input.toCharArray()) {
                if (c >= '0' && c <= '9') {
                    count = (count * 10) + (c - '0');
                } else {
                    if (count == 0) {
                        output += c;
                    } else {
                        for (int x = 0; x < count; x++) {
                            output += c;
                        }
                        count = 0;
                    }
                }
            }
            return output.trim();
        }
        return input.trim();
    }

}