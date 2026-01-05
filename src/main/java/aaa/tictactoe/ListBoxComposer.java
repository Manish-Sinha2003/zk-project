package aaa.tictactoe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Grid;
import org.zkoss.zul.Label;
import org.zkoss.zul.ListModelList;
import org.zkoss.zul.Listbox;
import org.zkoss.zul.Listcell;
import org.zkoss.zul.Listitem;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Row;
import org.zkoss.zul.Rows;
import org.zkoss.zul.Window;

import DataBaseController.DataBaseConnection;

public class ListBoxComposer extends SelectorComposer<Window> {
	@Wire
	private Button listButton;

	@Wire
	private Button change;

	@Wire
	private Listbox listbox;

	Connection con = null;

	ListModelList lml = new ListModelList<>();

	@Listen("onClick = #listButton")
	public void listbox() {
		try {
			con = new DataBaseConnection().getConnection();

			PreparedStatement st = con.prepareStatement("SELECT * FROM BankAccount");
			ResultSet rs = st.executeQuery();

			List<String[]> model = new ArrayList<>();

			while (rs.next()) {
				model.add(new String[] { rs.getString("id"), rs.getString("name"), rs.getString("type"),
						rs.getString("balance") });
			}

			lml.addAll(model);

			listbox.setModel(lml);

		} catch (Exception e) {
			e.printStackTrace();
			Messagebox.show("Error: " + e.getMessage());
		}
	}

	@Listen("onClick=#change")
	public void change() {
		alert(lml.size() + "");
		Executions.getCurrent().getDesktop().pushHistoryState(null, "ddd", "google.com");
	}

	@Listen("onDelete=#listbox")
	public void delete(Event e) {
		try {

			String[] rowData = (String[]) e.getData();

			String id = rowData[0];

			deleteFromDatabase(id);

			lml.remove(rowData);

			Messagebox.show("Deleted Successfully!");

		} catch (Exception ex) {
			ex.printStackTrace();
			Messagebox.show("Error: " + ex.getMessage());
		}
	}

	void deleteFromDatabase(String id) throws ClassNotFoundException, SQLException {

		con = new DataBaseConnection().getConnection();

		PreparedStatement st = con.prepareStatement("DELETE FROM BankAccount WHERE id = ?");

		st.setString(1, id);

		int rows = st.executeUpdate();

		con.close();
	}

}
