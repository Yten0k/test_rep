public class Field{
    public boolean[][] field = new boolean[10][10];
    public ShipClass[] fleet = new ShipClass[10];
    private ShipClass tempShip = new ShipClass();
    public int numberOfShip = 0;

    Ships shipType = Ships.Battelship;


    private boolean spacePlace(int coordinateX, int coordinateY){
        if(coordinateX<0 || coordinateY<0 || coordinateY>9 || coordinateX>9) return false;
        int[][] cell = new int[8][2];
        for (int i = 0; i<8;i++){
            cell[i][0] = coordinateX;
            cell[i][1] = coordinateY;
            if(i == 0 || i == 1 || i ==2)
                cell[i][0]-=1;
            if(i==5 || i==6 || i ==7)
                cell[i][0]+=1;
            if(i==0 || i==3 || i==5)
                cell[i][1]-=1;
            if(i==2 || i==4 || i==7)
                cell[i][1]+=1;
        }

        for(int i = 0; i<8; i++){
            if(cell[i][0]<0 || cell[i][1]<0 || cell[i][0]>9 || cell[i][1]>9){
                cell[i][0]=-1;
                cell[i][1]=-1;
            }
        }
        for(int i = 0; i<8; i++){
            if(cell[i][0]!=-1)
                if(field[cell[i][0]][cell[i][1]])
                    return false;
        }
        return true;
    }

    private Ships fillBattelship(String callBack, int[] coordinate){
        int coordinateX = coordinate[0];
        int coordinateY = coordinate[1];
        if(tempShip.lenghtOfShip()==0){
            tempShip = new ShipClass(4, coordinateX, coordinateY);
            return Ships.Battelship;
        }
        callBack = tempShip.buildShip(coordinateX, coordinateY) ? "" : "invalid position";
        if(tempShip.lenghtOfShip()!=4){
            return Ships.Battelship;
        }
        tempShip.postShip(field);
        fleet[numberOfShip] = new ShipClass(tempShip);
        ++numberOfShip;
        tempShip = new ShipClass();
        outFild();
        return Ships.Cruiser;
    }

    private Ships fillCruiser(String callBack, int[] coordinate) {
        int coordinateX = coordinate[0];
        int coordinateY = coordinate[1];
        if(tempShip.lenghtOfShip()==0){
            if(spacePlace(coordinateX,coordinateY) &&
                    (spacePlace(coordinateX+2, coordinateY) //Kill ur self
                    || spacePlace(coordinateX-2,coordinateY)
                    || spacePlace(coordinateX,coordinateY+2)
                    || spacePlace(coordinateX, coordinateY-2)
                    || (spacePlace(coordinateX + 1,coordinateY) && spacePlace(coordinateX-1,coordinateY))
                    || (spacePlace(coordinateX,coordinateY+1) && spacePlace(coordinateX,coordinateY-1))))
                tempShip = new ShipClass(3,coordinateX,coordinateY);
            else {
                System.out.println("invalid ship");
                callBack = "invalid ship";
            }
            return Ships.Cruiser;
        }
        if(spacePlace(coordinateX,coordinateY))
            callBack = tempShip.buildShip(coordinateX, coordinateY) ? "" : "invalid position";
        else {
            System.out.println("invalid ship");
            callBack = "invalid ship";
        }
        if(tempShip.lenghtOfShip()!=3)
            return  Ships.Cruiser;

        tempShip.postShip(field);
        fleet[numberOfShip] = new ShipClass(tempShip);
        ++numberOfShip;
        tempShip = new ShipClass();
        outFild();
        if(numberOfShip == 2)
            return Ships.Cruiser;
        return Ships.Distroyer;
    }


    private Ships fillDistroyer(String callBack, int[] coordinate){
        return Ships.Boat;
    }
    private Ships fillBoat(String callBack, int[] coordinate){
        return Ships.End;
    }




    public void outFild(){
        for(int i = 0; i<10 ; i++) {
            for (int j = 0; j < 10; j++) {
                if (field[i][j]) System.out.printf(" 00 ");
                else System.out.printf(" [] ");
            }
            System.out.printf("\n");
        }
    }

    public boolean fillField(String callBack, int[] coordinate){
        if(numberOfShip == 11) return true;
        switch (shipType){
            case Battelship -> shipType = fillBattelship(callBack, coordinate);
            case Cruiser -> shipType = fillCruiser(callBack, coordinate);
            case Distroyer -> shipType = fillDistroyer(callBack, coordinate);
            case Boat -> shipType = fillBoat(callBack, coordinate);

            case End -> {

                return true;
            }
        }
        return false;
    }
}
