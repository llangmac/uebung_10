package h1;

public class Cell {

    private int indexRow, indexCol, numLivingNeighbors = 0;
    private boolean alive, isAliveNextGen = true;

    public void setIndexRow(int i){indexRow = i;}
    public int getIndexRow() {return indexRow;}

    public void setIndexCol(int i){indexCol = i;}
    public int getIndexCol() {return indexCol;}

    public void setNumLivingNeighbors(int i) {numLivingNeighbors = i;}
    public int getNumLivingNeighbors() {return numLivingNeighbors;}

    public void setAlive(boolean b) {alive = b;}
    public boolean getAlive() {return alive;}

    public void setAliveNextGen(boolean b) {isAliveNextGen = b;}
    public boolean getIsAliveNextGen() {return isAliveNextGen;}

    Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    Cell(int indexRow, int indexCol) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
    }

    public void countLivingNeighbors(Cell[][] gridArray)  {

        numLivingNeighbors = 0;

        for(int i = -1; i <= 1; i++) {
            for (int x = -1; x <= 1; x ++) {

                int checkingRow = getIndexRow() + i;
                int checkingCol = getIndexCol() + x;

                //Check if self
                if (checkingRow != indexRow || checkingCol != indexCol) {
                    if (checkingRow >= 0 && checkingCol >= 0) {
                        if (checkingRow < gridArray.length && checkingCol < gridArray[0].length) {
                            if (gridArray[checkingRow][checkingCol].getAlive()) {
                                numLivingNeighbors++;
                            }
                        }
                    }
                }
            }
        }

        decideNextStatus();
    }

    private void decideNextStatus() {

        if(alive && numLivingNeighbors == 3) {
            setAliveNextGen(true);
        }
        else if(alive && numLivingNeighbors == 2) {
            setAliveNextGen(true);
        }
        else if((!alive) && numLivingNeighbors == 3) {
            System.out.println(indexRow + ", " + indexCol);
            setAliveNextGen(true);
        }
        else {
            setAliveNextGen(false);
        }
    }
}
