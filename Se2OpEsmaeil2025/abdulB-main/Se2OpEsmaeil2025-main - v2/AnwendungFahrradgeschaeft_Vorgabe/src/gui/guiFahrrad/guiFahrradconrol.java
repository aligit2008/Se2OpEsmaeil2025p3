package gui.guiFahrrad;

import business.FahrradModel;
import gui.guiFahrradgeschäft.Fahrradview;
import javafx.stage.Stage;

public class guiFahrradconrol {
	
	
	private FahrradModel frmodel;	
	private guiFahrradview frview;
	
	
	public guiFahrradconrol(Stage st) {

		this.frmodel = frmodel.getInstance(); 
		
		//
		
		this.frview = new guiFahrradview(frmodel, st,this);
		
		
	}
	
	
	
}
