package logic;

import java.lang.classfile.Instruction;
import java.util.*;

public class FancyMicrowave {

    public int getSumOfMaxFOURANDNOTTHREEDigitButtonCombinationResults(ArrayList<String> instructions) {
        Set<Integer> reachable = new HashSet<>();
        reachable.add(0);

        // 20 is pretty arbitrary, I just want it to stop *eventually*, a guesstimate if you will
        for (int i=0; i<20; i++) {
            System.out.println("Round " + i);
            Set<Integer> next = new HashSet<>();

            for (int number : reachable) {
                for (String instruction : instructions) {
                    int result = applyInstructionToMicrowaveInput(String.valueOf(number), instruction);
                    if (String.valueOf(result).length() < 5) {
                        next.add(result);
                    }
                }
            }

            reachable.addAll(next);
        }

        System.out.println("Reachable: " + Arrays.toString(reachable.stream().sorted().toArray()));

        return reachable.stream().mapToInt(Integer::intValue).sum();
    }

    // part 1
    public int getSumOfThreeButtonCombinationResults(ArrayList<String> instructions) {
        Set<Integer> reachable = new HashSet<>();
        reachable.add(0);

        for (int i=0; i<3; i++) {
            System.out.println("Round " + i);
            Set<Integer> next = new HashSet<>();

            for (int number : reachable) {
                for (String instruction : instructions) {
                    next.add(applyInstructionToMicrowaveInput(String.valueOf(number), instruction));
                }
            }

            reachable.addAll(next);
        }

        System.out.println("Reachable: " + Arrays.toString(reachable.stream().sorted().toArray()));

        return reachable.stream().mapToInt(Integer::intValue).sum();
    }

    // This is a fun mess of string and ints and char ats and string to ints and ints to strings
    // BUT does it do the job?
    private int applyInstructionToMicrowaveInput(String microwaveInput, String instruction) {
        // this does not account for if the number, aka A, is not a single digit
        int microwaveInputInt = Integer.parseInt(microwaveInput);
        int result = 0;
        if (instruction.equals("[oct]")) {
            result = convertNumberToOctal(microwaveInputInt);
            System.out.println("Input: " + microwaveInput + " + instruction: " + instruction + " = " + result);
            return result;
        }
        if (instruction.equals("[bksp]")) {
            if (microwaveInput.length() < 2) {
                result = 0;
                System.out.println("Input: " + microwaveInput + " + instruction: " + instruction + " = " + result);
                return result;
            } else {
                String shortenedInput = microwaveInput.substring(0, microwaveInput.length() - 1);
                result = Integer.parseInt(shortenedInput);
                System.out.println("Input: " + microwaveInput + " + instruction: " + instruction + " = " + result);
                return result;
            }
        }
        if (instruction.contains("*")) {
            int multiplier = Integer.parseInt(Character.toString(instruction.charAt(2)));
            result = microwaveInputInt * multiplier;
            System.out.println("Multiplier: " + multiplier + "Input: " + microwaveInput + " + instruction: " +
                            instruction + " = + result");
            return result;
        }
        if (instruction.contains("/")) {
            int divider = Integer.parseInt(Character.toString(instruction.charAt(2)));
            result = Math.floorDiv(microwaveInputInt, divider);
            System.out.println("Input: " + microwaveInput + " + instruction: " + instruction + " = " + result);
            return result;
        }
        if (instruction.contains("->")) {
            int replaced = Integer.parseInt(Character.toString(instruction.charAt(1)));
            int with = Integer.parseInt(Character.toString(instruction.charAt(4)));
            result = Integer.parseInt(microwaveInput.replace(String.valueOf(replaced), String.valueOf(with)));
            System.out.println("Input: " + microwaveInput + " + instruction: " + instruction + " = " + result);
            return result;
        }

        // we are left with just a number
        result = Integer.parseInt(microwaveInput + Integer.parseInt(Character.toString(instruction.charAt(1))));

        System.out.println("Input: " + microwaveInput + " + instruction: " + instruction + " = " + result);
        return result;
    }
    // yes yes it does

    private static int convertNumberToOctal(int number){
        // i thought there would already be a nice way to do this in java but this is the best i have for you folks
        // like why does it need to be a string my dear java
        return Integer.parseInt(Integer.toOctalString(number));
    }
}
