package aaa.tictactoe;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Page;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.event.EventQueues;
import org.zkoss.zk.ui.metainfo.ComponentInfo;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;
import org.zkoss.zul.theme.Themes;

public class TicTacToeComposer extends SelectorComposer<Window> {

    private static final long serialVersionUID = 1L;
    
    boolean flag = true; 
    
    @Wire
    Button b00, b01, b02, b10, b11, b12, b20, b21, b22, reset;

    int[][] array = {
        {-1, -1, -1},
        {-1, -1, -1},
        {-1, -1, -1}
    };
    
    @Override
    public ComponentInfo doBeforeCompose(Page page, Component parent, ComponentInfo compInfo) {
    	// TODO Auto-generated method stub
    	Themes.setTheme(Executions.getCurrent(), "breeze");
    	return super.doBeforeCompose(page, parent, compInfo);
        
        
    }

    @Override
    public void doAfterCompose(Window comp) throws Exception {
        super.doAfterCompose(comp);
        
 
      
        EventQueues.lookup("tictactoe", EventQueues.APPLICATION, true).subscribe(new EventListener<Event>() {
            @Override
            public void onEvent(Event event) throws Exception {
                if ("play".equals(event.getName())) {
                    updateBoard((String) event.getData());
                } else {
                    resetLocal();
                }
            }
        });
    }

    @Listen("onClick=#b00,#b01,#b02,#b10,#b11,#b12,#b20,#b21,#b22")
    public void play(Event event) {
        Button b = (Button) event.getTarget();
        String id = b.getId();

        // Publish move to other players
        EventQueues.lookup("tictactoe", EventQueues.APPLICATION, true).publish(new Event("play", null, id));
    }

    private void updateBoard(String id) {
    	
        Button b = (Button) this.getSelf().getFellow(id);
        int row = Character.getNumericValue(id.charAt(1));
        int col = Character.getNumericValue(id.charAt(2));

        int player = flag ? 1 : 0;
        b.setLabel(flag ? "X" : "O");
        flag = !flag;
        array[row][col] = player;
        b.setDisabled(true);

        if (isWin(player)) {
            Messagebox.show((player == 1 ? "X" : "O") + " wins!");
            disableAllButtons();
        } else if (isDraw()) {
            Messagebox.show("Match Draw!");
        }
    }

    private boolean isWin(int player) {

        if ((array[0][0] == player && array[0][1] == player && array[0][2] == player) ||
            (array[1][0] == player && array[1][1] == player && array[1][2] == player) ||
            (array[2][0] == player && array[2][1] == player && array[2][2] == player))
            return true;


        if ((array[0][0] == player && array[1][0] == player && array[2][0] == player) ||
            (array[0][1] == player && array[1][1] == player && array[2][1] == player) ||
            (array[0][2] == player && array[1][2] == player && array[2][2] == player))
            return true;


        if ((array[0][0] == player && array[1][1] == player && array[2][2] == player) ||
            (array[0][2] == player && array[1][1] == player && array[2][0] == player))
            return true;

        return false;
    }

    private boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (array[i][j] == -1)
                    return false;
            }
        }
        return true;
    }

    @Listen("onClick=#reset")
    public void resetGame(Event event) {
    
    	 Button b = (Button) event.getTarget();
         String id = b.getId();
        EventQueues.lookup("tictactoe", EventQueues.APPLICATION, true).publish(new Event("reset", null, id));
    }

    private void resetLocal() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                array[i][j] = -1;
            }
        }
        Button[] btns = { b00, b01, b02, b10, b11, b12, b20, b21, b22 };

        for (Button btn : btns) {
            btn.setLabel("");
            btn.setDisabled(false);
        }
        flag = true;
    }

    private void disableAllButtons() {
        Button[] btns = { b00, b01, b02, b10, b11, b12, b20, b21, b22 };
        for (Button btn : btns) {
            btn.setDisabled(true);
        }
    }
}
