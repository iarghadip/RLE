class Main {

    public static void main(
        String[] args
    ) {
        RLE rle = new RLE();

        String phrase = "INFORMATION ASSISTANT";

        // for (char c = 'A'; c <= 'Z'; c++) {
        //     for (int x = 0; x < 5; x++) {
        //         phrase += c;
        //     }
        // }

        String compressed = rle.doCompress(phrase);
        String uncompressed = rle.deCompress(compressed);

        System.out.println(phrase);
        System.out.println(compressed);
        System.out.println(uncompressed);
    }

}