//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws FileNotFoundException {
    ArrayList<Integer> numbers = new ArrayList<Integer>();
    try {
        Scanner scanner = new Scanner(new File("inputs/aoc_d1.txt"));
        while (scanner.hasNextLine()) {
            int num = Integer.parseInt(scanner.nextLine());
            numbers.add(num);
        }
        System.out.println("Good news, found the file :)");
    }
    catch (FileNotFoundException e) {
        System.out.println("Tough titties, you made up that file :(");
    }


    MostCommonIDs solution = new MostCommonIDs();
    var result = solution.getMultipliedLeastCommonIds(numbers);
    System.out.println("Today's solution: " + result);
}
