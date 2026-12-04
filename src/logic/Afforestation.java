package logic;

import java.util.ArrayList;

public class Afforestation {

    public int getNumberOfSquaresInGrid(ArrayList<ArrayList<Integer>> grid) {
        int numberOfSquares = 0;

        for (int i=0; i<grid.size(); i++ ) {
            for (int j=0; j<grid.get(i).size(); j++) {
                numberOfSquares += getHowManySquares(i, j, grid);
            }
        }

        return numberOfSquares;
    }

    private int getHowManySquares(int i, int j, ArrayList<ArrayList<Integer>> grid) {
        int numberOfSquares = 0;
        if (grid.get(i).get(j) != 1 ) {
            return numberOfSquares;
        }

        var row = grid.get(i);

        if (j == row.size() - 1) {
            return numberOfSquares;
        }

        for (int k=j+1; k<row.size(); k++) {
            if (row.get(k) == 1) {
                int squareLength = k-j;
                int nextYCoor = i+squareLength;
                int nextXCoor = j+squareLength;

                if (nextXCoor > grid.get(i).size() - 1) {
                    break;
                }

                if (nextYCoor > grid.size() - 1) {
                    break;
                }

                boolean isSquare = grid.get(i+squareLength).get(j) == 1 && grid.get(i+squareLength).get(j+squareLength) == 1;

                if (isSquare) {
                    numberOfSquares++;
                }
            }
        }

        return numberOfSquares;
    }
}
