import logic.FancyMicrowave;

void main() throws FileNotFoundException {
    try {
        var solution = new FancyMicrowave();
        var result = solution.getSumOfMaxFOURANDNOTTHREEDigitButtonCombinationResults(getSpaceSeparatedStringsFromFile("inputs/aoc_d5.txt"));
        System.out.println("Today's solution: " + result);
    }
    catch (IOException e) {
        System.out.println("Tough day, you made up that file :(");
    }

}

public ArrayList<String> getSpaceSeparatedStringsFromFile(String filename) throws IOException {
    ArrayList<String> instructions = new ArrayList<String>();
    Scanner scanner = new Scanner(new File(filename));
    while (scanner.hasNext()) {
        instructions.add(String.valueOf(scanner.next()));
    }

    return instructions;
}

public String getGiantBarcodeFromFile(String filename) throws IOException {
    String giantBarcode = "";
    Scanner scanner = new Scanner(new File(filename));
    while (scanner.hasNextLine()) {
        String barcode = String.valueOf(scanner.nextLine());
        giantBarcode = giantBarcode.concat(barcode);
    }

    return giantBarcode;
}

public ArrayList<String> getNewLineSeparatedStringsFromFile(String filename) throws IOException {
    ArrayList<String> barcodes = new ArrayList<String>();
    Scanner scanner = new Scanner(new File(filename));
    while (scanner.hasNextLine()) {
        String barcode = String.valueOf(scanner.nextLine());
        barcodes.add(barcode);
    }

    return barcodes;
}

public List<Integer> getNumbersListFromFile(String fileName) throws FileNotFoundException {
    ArrayList<Integer> numbers = new ArrayList<Integer>();
    Scanner scanner = new Scanner(new File(fileName));
    while (scanner.hasNextLine()) {
        int num = Integer.parseInt(scanner.nextLine());
        numbers.add(num);
    }

    return numbers;
}

public ArrayList<Character> getCharsFromFile(String filename) throws IOException {
    String content = Files.readString(Path.of(filename));
    return new ArrayList<>(content.chars().mapToObj(c -> (char) c).toList());
}

public ArrayList<ArrayList<Integer>> getTreesFromFile(String fileName) throws FileNotFoundException {
    ArrayList<ArrayList<Integer>> numbers = new ArrayList<>();
    Scanner scanner = new Scanner(new File(fileName));
    while (scanner.hasNextLine()) {
        char[] trees = scanner.nextLine().toCharArray();
        ArrayList<Integer> treeBinary = new ArrayList<>();
        for (char c : trees) {
            treeBinary.add(c == '#' ? 1 : 0);
        }
        numbers.add(treeBinary);
    }

    return numbers;
}