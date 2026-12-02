package rpg;
import java.util.Scanner;

public class MaIn {

	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		new GameUI();

		Player p1 = new Player("Arthur");
		System.out.println("Player: " + p1.getName());
		System.out.println("Health: " + p1.getHealth());
		System.out.println("Max Health: " + p1.getMaxHealth());
		System.out.println("Attack: " + p1.getAttack());
		System.out.println("Level: " + p1.getLevel());

		p1.setHealth(65);
		System.out.println("After taking damage: " + p1.getHealth());

		p1.setHealth(200);
		System.out.println("After using healing: " + p1.getHealth());
		System.out.println("Max Health: " + p1.getMaxHealth());

		Enemy e1 = new Enemy();
		System.out.println("Enemy: " + e1.getName());
		System.out.println("Health: " + e1.getHealth());
		System.out.println("Max Health: " + e1.getMaxHealth());
		System.out.println("Attack: " + e1.getAttack());

		Combat battle = new Combat();


		while(p1.getHealth() > 0 && e1.getHealth() > 0)
		{
			System.out.println("\n=== YOUR TURN ===");
			System.out.println("1. Attack");
			System.out.println("2. Defend");
			System.out.print("Choose an action: ");

			int choice = k.nextInt();

			switch(choice)
			{
			case 1:
				battle.playerAttack(p1, e1);
				break;

			case 2:
				battle.playerDefend(p1, e1);
				break;

			default:
				System.out.println("Invalid choice!");
				continue;
			}

			if(e1.getHealth() > 0 && choice == 1)
			{
				battle.enemyAttack(e1, p1);
			}
		}


		if(e1.getHealth() == 0)
		{
			System.out.println(p1.getName() + " wins!");
		}
		else if(p1.getHealth() == 0)
		{
			System.out.println(e1.getName() + " wins!");
		}
	}

}
