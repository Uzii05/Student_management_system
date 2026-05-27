package users;

public abstract class Person { 
	
	protected String username;

	public Person(String username) {
		super();
		this.username = username;
	}
	
	//Abstraction method 
	public abstract void role();

}
