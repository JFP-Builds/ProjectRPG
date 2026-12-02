package rpg;

public class Enemy {
	private String name;
	private int health;
	private int maxHealth;
	private int attack;
	
	public Enemy()
	{
		this.name = "Goblin";
		this.health = 40;
		this.maxHealth = 40;
		this.attack = 8;
	}
	
	public Enemy(String aN)
	{
		this();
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
			this.name = "Goblin";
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
	
	public int getAttack()
	{
		return this.attack;
	}
}
