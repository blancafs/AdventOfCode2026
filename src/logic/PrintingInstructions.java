package logic;

import java.util.ArrayList;

public class PrintingInstructions {
    public int getSumOfMinimumRequiredInstructions(ArrayList<String> barcodes) {
        int total = 0;

        for (String barcode : barcodes) {
            total += getMinimumRequiredInstructions(barcode);
        }

        return total;
    }

    private int getMinimumRequiredInstructions(String barcode) {
        for (int i=1; i<barcode.length(); i++) {
            boolean result = isBarcodePossibleWithInstructionNumber(barcode, i);
            if (result) {
                return i;
            }
        }

        return barcode.length();
    }


    private boolean isBarcodePossibleWithInstructionNumber(String barcode, int instructions) {
        for (int i=0; i<barcode.length(); i++) {
            char currChar = barcode.charAt(i);
            if (currChar == '?') {
                continue;
            }

            int j = i + instructions;
            while (j < barcode.length()) {
                if (barcode.charAt(j) != '?' && currChar != barcode.charAt(j)) {
                    return false;
                }

                j += instructions;
            }
        }

        return true;
    }
}
