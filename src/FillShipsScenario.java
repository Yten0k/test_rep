public class FillShipsScenario implements Scenario {
    private boolean flag = false;

    @Override
    public State Process(DrawField drawer, Field field, String callBack, int PlayerID, int[] coordinate) {

        if(field.fillField(callBack, coordinate)) {
            field.outFild();
            drawer.DrawPlayerField(field.field);
            if(flag)
                return State.FillingShips;
            else flag=true;
        }
        return State.FillingShips;
    }
}
