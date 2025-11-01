interface Scenario{
    State Process(DrawField drawer, Field field, String callBack, int PlayerID, int[] command);
}