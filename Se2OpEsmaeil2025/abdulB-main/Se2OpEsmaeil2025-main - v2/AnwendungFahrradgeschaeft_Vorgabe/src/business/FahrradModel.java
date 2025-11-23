package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import csvtxtimport.ReaderTXTCSVcreatorEsmaeil;
import ownUtil.observable;
import ownUtil.observer;
import csvtxtimport.ReadeCreatorEsmaeil;
import csvtxtimport.ReaderProductEsmaeil;

public class FahrradModel implements observable {

	ArrayList<Fahrrad> fahr = new ArrayList<Fahrrad>();
	
	Vector<observer> observers = new Vector<observer>();
	
	public ArrayList<Fahrrad> getFahr() {
		return fahr;
	}

	private static FahrradModel instance;

	public static FahrradModel getInstance() {

		if (instance == null) {
			instance = new FahrradModel();
		}

		return instance;
	}
	
	public void addFahraeder(Fahrrad f) {
        this.fahr.add(f);
    }

//	public Fahrrad getFahrrad() {
//		return fahrrad;
//	}
//
//	public void setFahrrad(Fahrrad fahrrad) {
//		this.fahrrad = fahrrad;
//	}

//	public void leseAusDatei(String typ) throws IOException {
//
//		if ("csv".equals(typ)) {
//			BufferedReader ein = new BufferedReader(new FileReader("Fahrrad.csv"));
//			String[] zeile = ein.readLine().split(";");
//			this.fahrrad = new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_"));
//			ein.close();
//
//		}
//
//	}

//	public void schreibeFahrraederInCsvDatei() throws IOException {
//
//			BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
//			aus.write(fahrrad.gibFahrradZurueck(';'));
//			aus.close();
//
//		
//	}

	public void leseFahrraederInDatei(String typ) throws IOException {

		ReadeCreatorEsmaeil rcsv = new ReaderTXTCSVcreatorEsmaeil();
		ReaderProductEsmaeil rpscv = rcsv.factorymethod(typ);
		String zeile[] = rpscv.leseAusDatei();

		this.fahr.add(new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_")));
		rpscv.schliesseDatei();
		notifyObserver();
	}

	public void schreibeFahrraederInCsvDatei() throws IOException {

		BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
		// aus.write(fahrrad.gibFahrradZurueck(';'));
		for (Fahrrad fahrrad : fahr) {
			aus.write(fahrrad.gibFahrradZurueck(';'));
		}
		aus.close();
		notifyObserver();
	}
	/*
	 * public void leseFahrraederIntxtDatei() throws IOException {
	 * ReadeCreatorEsmaeil rcsv = new ReaderTXTCSVcreatorEsmaeil();
	 * ReaderProductEsmaeil rpscv = rcsv.factorymethod("txt"); String zeile [] =
	 * rpscv.leseAusDatei(); this.fahrrad = new Fahrrad(zeile[0], zeile[1],
	 * zeile[2], zeile[3].charAt(0), zeile[4].split("_")); rpscv.schliesseDatei();
	 * 
	 * 
	 * 
	 * }
	 */

	@Override
	public void addObserver(observer obs) {
		this.observers.addElement(obs);
		
	}

	@Override
	public void removeObserver(observer obs) {
		this.observers.removeElement(obs);
		
	}

	@Override
	public void notifyObserver() {
		for (observer o : observers) {
			o.update();
		}
		
	}

}
