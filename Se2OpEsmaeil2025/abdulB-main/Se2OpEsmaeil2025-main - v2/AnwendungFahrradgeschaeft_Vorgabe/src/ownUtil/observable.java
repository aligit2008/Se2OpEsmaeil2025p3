package ownUtil;

public interface observable {
		
	
	void addObserver(observer obs);
	void removeObserver(observer obs);
	void notifyObserver();
}
