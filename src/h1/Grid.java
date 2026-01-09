package h1;

import java.lang.reflect.Array;

public class Grid {

    Cell[][] gridArray;
    int rows, columns;


    Grid(Cell[] cells, int gridRows, int gridCols) {
        gridArray = new Cell[gridRows][gridCols];

        for (int i = 0; i < gridRows; i++) {
            for(int x = 0; x < gridCols; x++) {
                Cell c = new Cell(i, x);
                gridArray[i][x] = c;
            }
        }

        rows = gridRows;
        columns = gridCols;

        for(Cell c : cells) {
            if((c.getIndexRow() <= gridRows) && (c.getIndexCol() <= gridCols) ) {
                gridArray[c.getIndexRow()][c.getIndexCol()].setAlive(true);
            }
        }
        /*
        for(int i = 0; i < rows; i++) {
            for(int x = 0; x < columns; x++) {
                gridArray[i][x].countLivingNeighbors(gridArray);
            }
        }
         */

    }

    public void computeNextGen() {

        for (int i = 0; i < rows; i++) {
            for (int x = 0; x < columns; x++) {
                gridArray[i][x].countLivingNeighbors(gridArray);
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int x = 0; x < columns; x++) {
                gridArray[i][x].setAlive(gridArray[i][x].getIsAliveNextGen());
            }
        }


    }

    public void computeGeneration(int n) {
        for(int i = 0; i < n; i++) {
            computeNextGen();
        }

    }

    /* -- Debug Game Field Print --
    public void print() {

        StringBuilder line = new StringBuilder();

        for(int i = 0; i < rows; i++) {
            for(int x = 0; x < columns; x++) {
                if ((gridArray[i][x].getAlive())) {
                    line.append(" 1 ");
                }
                else {
                    line.append(" 0 ");
                }
            }
            System.out.println(line);
            line.delete(0, line.length());
        }

    }
     */

}
