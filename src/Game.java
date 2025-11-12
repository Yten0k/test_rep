public class Game {
    private Field fieldFirstPlayer = new Field();
    private Field fieldSecondPlayer = new Field();

    private DrawField DrawerFirstPlayer = new DrawField(1);
    private DrawField DrawerSecondPlayer = new DrawField(2);

    private String[] parsCommand;
    private int[] coordinate = new int[2];

    private State state = State.FillingShips;

    public State getState(){ return state; }


    public String Process(int PlayerID, String command){
        Field playField = PlayerID == 1 ? fieldFirstPlayer : fieldSecondPlayer;

        String callBack = new String();

        parsCommand = command.split(" ");
        coordinate[0] = Integer.parseInt(parsCommand[0]) - 1;
        coordinate[1] = Integer.parseInt(parsCommand[1]) - 1;

        state = state.scenario.Process(DrawerFirstPlayer, playField, callBack, PlayerID, coordinate);

        return callBack;
    }

}

