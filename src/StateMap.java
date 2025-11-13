
import java.util.HashMap;
import java.util.Map;


public class StateMap {

    private Map<StateID, State> states = new HashMap<>();

    public StateMap(GameModel model) {
        states.put(StateID.CLASSROOM_START, new ClassroomStartState());
        states.put(StateID.CLASSROOM_START_2, new ClassroomStart2State());
        states.put(StateID.CLASSROOM_SEARCH_DESK, new ClassroomSearchDeskState());
        states.put(StateID.CLASSROOM_CHECK_DOOR, new ClassroomCheckDoorState());
        states.put(StateID.CLASSROOM_MOVE_CHAIR, new ClassroomMoveChairState());
        states.put(StateID.CEILING_MAIN, new CeilingMainState());
        states.put(StateID.JANITOR_START, new JanitorStartState());
        states.put(StateID.JANITOR_USE_TOWEL, new JanitorUseTowelState());
        states.put(StateID.JANITOR_TAKE_CROWBAR, new JanitorTakeCrowbarState());
        states.put(StateID.JANITOR_TAKE_KEYS, new JanitorTakeKeysState());
        states.put(StateID.JANITOR_LEAVE_TO_F2, new JanitorLeaveToF2State());
        states.put(StateID.HALL_F2, new HallF2State());
        states.put(StateID.CEILING_ANURAG, new CeilingAnuragState());
        states.put(StateID.ANURAG_START, new AnuragStartState());
        states.put(StateID.ANURAG_COMPUTER_LOGIN, new AnuragComputerLoginState());
        states.put(StateID.ANURAG_COMPUTER_CANVAS, new AnuragComputerCanvasState());
        states.put(StateID.ANURAG_GRADE_MENU, new AnuragGradeMenuState());
        states.put(StateID.ANURAG_DESK_SEARCH, new AnuragDeskSearchState());
        states.put(StateID.ANURAG_LEAVE_TO_F2, new AnuragLeaveToF2State());
        states.put(StateID.ANURAG_CHANGE_GRADE_SUCCESS, new AnuragChangeGradeSuccessState());
        states.put(StateID.STAIRWELL, new StairwellState());
        states.put(StateID.STAIRWELL_GO_TO_F1, new StairwellGoToF1State());
        states.put(StateID.STAIRWELL_GO_TO_F3, new StairwellGoToF3State());
        states.put(StateID.F1_START, new F1StartState());
        states.put(StateID.F1_TRY_DOOR, new F1TryDoorState());
        states.put(StateID.F1_NEED_CROWBAR, new F1NeedCrowbarState());
        states.put(StateID.F1_USE_CROWBAR, new F1UseCrowbarState());
        states.put(StateID.F1_BATHROOM_LOCKED, new F1BathroomLockedState());
        states.put(StateID.F3_MAIN, new F3MainState());
        states.put(StateID.F3_OVER_TRASH, new F3OverTrashState());
        states.put(StateID.F3_OVER_TRASH_NAIL, new F3OverTrashNailState());
        states.put(StateID.F3_RUN_WITH_INJURY, new F3RunWithInjuryState());
        states.put(StateID.F3_RIP_SHIRT_TIE_FOOT, new F3RipShirtTieFootState());
        states.put(StateID.F3_AROUND_TRASH, new F3AroundTrashState());
        states.put(StateID.F3_SAW_TABLE_CRAWL, new F3SawTableCrawlState());
        states.put(StateID.F3_SAW_TABLE_BUTTON, new F3SawTableButtonState());
        states.put(StateID.F3_RAT_EVENT, new F3RatEventState());
        states.put(StateID.F3_REACH_EXIT, new F3ReachExitState());
        states.put(StateID.POLICE_INTERACTION, new PoliceInteractionState());
        states.put(StateID.END_ESCAPE, new EndEscapeState());
        states.put(StateID.END_ARREST_GRADES, new EndArrestGradesState());
        states.put(StateID.CEILING_JANITOR, new CeilingJanitorState());
        states.put(StateID.F3_JUMP_FALL, new F3JumpFallState());
        states.put(StateID.END_ARREST_CROWBAR, new EndArrestCrowbarState());

    }

    public State get(StateID id) {
        return states.get(id);
    }
}
