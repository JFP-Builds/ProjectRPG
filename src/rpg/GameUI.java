package rpg;

import java.awt.FlowLayout;
import javax.swing.*;

public class GameUI {

    JFrame frame;

    public GameUI()
    {
        frame = new JFrame("Project RPG");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new FlowLayout());

        Player player = new Player("Arthur");

        JLabel label = new JLabel(player.getName() + " HP: " + player.getHealth() + "/" + player.getMaxHealth());

        frame.add(label);
        
        Enemy enemy = new Enemy("Goblin");
        Combat battle = new Combat();
        SaveManager saveManager = new SaveManager();
        JLabel label2 = new JLabel(enemy.getName() + " HP: " + enemy.getHealth() + "/" + enemy.getMaxHealth());
        
        JButton attackButton = new JButton("Attack");
        JButton defendButton = new JButton("Defend");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");
        
        loadButton.addActionListener(e -> {
            saveManager.loadGame(player);

            label.setText(player.getName() + " HP: " +
                          player.getHealth() + "/" + player.getMaxHealth());
        });
        
        saveButton.addActionListener(e -> {
            saveManager.saveGame(player);
        });
        
        attackButton.addActionListener(e ->{
        	battle.playerAttack(player, enemy);
        	label2.setText(enemy.getName() + " HP: " + enemy.getHealth() + "/" + enemy.getMaxHealth());
        	if (enemy.getHealth() > 0)
        	{
        	    battle.enemyAttack(enemy, player);

        	    label.setText(player.getName() + " HP: " +
        	                  player.getHealth() + "/" + player.getMaxHealth());
        	}
        	
        	if (enemy.getHealth() <= 0)
        	{
        	    JOptionPane.showMessageDialog(frame, "You Win!");
        	    attackButton.setEnabled(false);
        	    defendButton.setEnabled(false);
        	}
        	else if (player.getHealth() <= 0)
        	{
        		JOptionPane.showMessageDialog(frame, "Game Over!");
        	    attackButton.setEnabled(false);
        	    defendButton.setEnabled(false);
        	}
        });
        
        defendButton.addActionListener(e -> {
        	battle.playerDefend(player, enemy);
        	label.setText(player.getName() + " HP: " + player.getHealth() + "/" + player.getMaxHealth());
        	
        	if (player.getHealth() <= 0)
        	{
        		JOptionPane.showMessageDialog(frame, "Game Over!");
        	    attackButton.setEnabled(false);
        	    defendButton.setEnabled(false);
        	}
        });
        
        frame.add(label2);
        frame.add(attackButton);
        frame.add(defendButton);
        frame.add(saveButton);
        frame.add(loadButton);
        frame.setVisible(true);
    }
}