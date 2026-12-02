package rpg;

public class Player {
	private String name;
	private int health;
	private int maxHealth;
	private int attack;
	private int level;
	
	public Player()
	{
		this.name = "Hero";
		this.health = 100;
		this.maxHealth = 100;
		this.attack = 15;
		this.level = 1;
	}
	
	public Player(String aN)
	{
	    this(); // Calls the default constructor
	    this.setName(aN);
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public void setName(String aN)
	{
		if(aN != null) 
		{
			this.name = aN;
		}
		else
		{
			this.name = "Hero";
		}
	}
	
	public int getHealth()
	{
		return this.health;
	}
	
	public void setHealth(int aH)
	{
		if(aH > 0 && aH <= maxHealth)
		{
			this.health = aH;
		}
		else if(aH > maxHealth)
		{
			this.health = this.maxHealth;
		}
		else
		{
			this.health = 0;
		}
	}
	
	public int getMaxHealth()
	{
		return this.maxHealth;
	}
	
	//setter not needed yet
	
	public int getAttack()
	{
		return this.attack;
	}
	
	public void setAttack(int aA)
	{
		if(aA > 0)
		{
			this.attack = aA;
		}
		else
		{
			this.attack = 1; //easter egg :)
			System.out.println("Really?");
		}
	}
	
	public int getLevel()
	{
		return this.level;
	}
	
}
