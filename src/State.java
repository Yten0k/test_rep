public enum State {
    FillingShips(new FillShipsScenario());
    //Playing,
    //Finish,
    //Waiting;

    public final Scenario scenario;

    private State(Scenario scenario) {
        this.scenario = scenario;
    }
}