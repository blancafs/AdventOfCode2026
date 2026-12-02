//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws FileNotFoundException {
    ArrayList<Character> chars = new ArrayList<>();

    try {
        chars = getCharsFromFile("inputs/aoc_d2.txt");
        System.out.println("Good news, found the file :)");
    }
    catch (IOException e) {
        System.out.println("Tough titties, you made up that file :(");
    }


    ColourPathDistance solution = new ColourPathDistance();
    var result = solution.calculateMaximumDistance(chars);
    System.out.println("Today's solution: " + result);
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