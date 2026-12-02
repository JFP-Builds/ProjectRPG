package rpg;
import java.io.*;
import java.util.Scanner;

public class SaveManager {
	
	public void saveGame(Player player)
	{
		String fileName = "SaveFile.txt";
		

		try(PrintWriter writer = new PrintWriter(new FileWriter(fileName)))
		{
			writer.println(player.getName());
			writer.println(player.getHealth());
			writer.println(player.getMaxHealth());
			writer.println(player.getAttack());
			writer.println(player.getLevel());
			System.out.println("Finished writing to file");
		}
		catch(IOException e)
		{
			System.out.println("Error saving game.");
		}
	}
	
	public void loadGame(Player player)
	{
		try (Scanner reader = new Scanner(new File("SaveFile.txt")))
		{
		    	String playerName = reader.nextLine();
		    	int health = reader.nextInt();
		    	int maxHealth = reader.nextInt();
		    	int attack = reader.nextInt();
		    	int level = reader.nextInt();
		    	
		    	player.setHealth(health);
		    	System.out.println("Loaded HP: " + player.getHealth());
		}
		catch (FileNotFoundException e)
		{
		    System.out.println("No save file found.");
		}
	}
}
