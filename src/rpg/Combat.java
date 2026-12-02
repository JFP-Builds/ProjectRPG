package rpg;

public class Combat {
	public void playerAttack(Player player, Enemy enemy)
	{
		int damage = player.getAttack();
		enemy.setHealth(enemy.getHealth() - damage);
		System.out.println(player.getName() + " attacks " + enemy.getName()+ " for " + damage + " damage!" );
		System.out.println(enemy.getName() + " HP: " + enemy.getHealth() + "/" + enemy.getMaxHealth());
	}
	
	public void enemyAttack(Enemy enemy, Player player)
	{
		int damage = enemy.getAttack();
		player.setHealth(player.getHealth() - damage);
		System.out.println(enemy.getName() + " attacks " + player.getName()+ " for " + damage + " damage!" );
		System.out.println(player.getName() + " HP: " + player.getHealth() + "/" + player.getMaxHealth());
	}
	
	public void playerDefend(Player player, Enemy enemy)
	{
		int damage = enemy.getAttack();
		
		double blockRate = 0.20 + (player.getLevel() - 1) * 0.05;
		
		if(blockRate > 0.75)
		{
			blockRate = 0.75;
		}
		
		int reduceDamage = (int) Math.ceil(damage * (1 - blockRate));
		player.setHealth(player.getHealth() - reduceDamage);
		
		System.out.println(enemy.getName() + " attacks " + player.getName()+ " for " + reduceDamage + " damage!" );
		System.out.println(player.getName() + " HP: " + player.getHealth() + "/" + player.getMaxHealth());
	}
	
	public void enemyDefend()
	{
		
	}

}
