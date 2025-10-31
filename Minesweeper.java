import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.io.*;
import java.util.*;

public class Minesweeper extends JPanel implements ActionListener, MouseListener
{

	JFrame frame;
	JMenuBar menuBar;
	JMenu game, icons, controls;
	JMenuItem beginner, intermediate, expert;
	JMenuItem basic, futuristic, fantasy;
	JPanel scoreBoard, north;
	java.util.Timer timer;
	JLabel minesL, timerL;
	JButton reset;
	ArrayList<JToggleButton> buttons, mineList;
	BufferedImage flagC, mineImage;
	int gameMode, mines, boardR, boardC;
	GraphicsEnvironment ge;
	Font mineFont;
	boolean gameEnd=true, firstClick;
	int timePassed;
	JToggleButton[][] togglers;


	public Minesweeper()
	{
		mineList = new ArrayList<>();
		timePassed = 0;
		firstClick = true;
		UIManager.put("ToggleButton.select", Color.ORANGE);
		//BorderFactory.createBevelBorder(1);

		try {
		ge =GraphicsEnvironment.getLocalGraphicsEnvironment();
		mineFont=Font.createFont(Font.TRUETYPE_FONT, new File("mine-sweeper.ttf")).deriveFont(20f);
		ge.registerFont(mineFont);
		} catch (IOException|FontFormatException e){}

		mines = 0;
		gameMode = 0;
		frame = new JFrame();
		frame.add(this);
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.addMouseListener(this);

		buttons = new ArrayList<>();

		north = new JPanel();
		north.setLayout(new GridLayout(2, 1));

		menuBar = new JMenuBar();

		game = new JMenu("Game");
		beginner = new JMenuItem("Beginner");
		intermediate = new JMenuItem("Intermediate");
		expert = new JMenuItem("Expert");

		beginner.addActionListener(this);
		intermediate.addActionListener(this);
		expert.addActionListener(this);

		game.add(beginner);
		game.add(intermediate);
		game.add(expert);

		icons = new JMenu("Icons");
		basic = new JMenuItem("Classic");
		futuristic = new JMenuItem("Futuristic");
		fantasy = new JMenuItem("Fantasy");

		basic.addActionListener(this);
		futuristic.addActionListener(this);
		fantasy.addActionListener(this);

		icons.add(basic);
		icons.add(futuristic);
		icons.add(fantasy);


		controls = new JMenu("Controls");

		menuBar.add(game);
		menuBar.add(icons);
		menuBar.add(controls);


		scoreBoard = new JPanel();
		scoreBoard.setLayout(new GridLayout(1,3));

		minesL = new JLabel("0");
		minesL.setFont(mineFont);

		timerL = new JLabel("---");
		timerL.setFont(mineFont);
		reset = new JButton();
		reset.addActionListener(this);
		//reset.setBorderPainted(false);
		//reset.setBorder(BorderFactory.createEmptyBorder());
		//reset.setMargin(new Insets(0, 0, 0, 0));
		//reset.setContentAreaFilled(false);
		//reset.setBackground(Color.RED);
		try{
		BufferedImage buttonIcon = ImageIO.read(new File("smileyC4.png"));
		reset.setIcon(new ImageIcon(buttonIcon));
		}
		catch(Exception e){}
		//reset.setIcon(new ImageIcon(getClass().getResource("flagC.png")));


		//scoreBoard.setSize(500, 200);
		//scoreBoard.setBackground(Color.RED);


		scoreBoard.add(minesL/*,BorderLayout.WEST*/);
		scoreBoard.add(reset);
		scoreBoard.add(timerL/*, BorderLayout.EAST*/);

		north.add(menuBar);
		north.add(scoreBoard);
		frame.add(north, BorderLayout.NORTH);
		try{
		flagC = ImageIO.read(new File("flagged.png"));
		mineImage = ImageIO.read(new File("mine.png"));
		//reset.setIcon(new ImageIcon(buttonIcon));
		}
		catch(Exception e){}
		togglers = new JToggleButton[9][9];
		//this.setBackground(Color.BLUE);
			mines = 10;
			minesL.setText(mines+"");
			buttons.clear();
			this.removeAll();
			this.setLayout(new GridLayout(9, 9));
			boardR = 9;
			boardC = 9;
			for(int i = 0; i < 9; i++)
			{
				for(int j = 0; j < 9; j++)
				{
					togglers[i][j] = new JToggleButton();
					togglers[i][j].putClientProperty("column", j);
					togglers[i][j].putClientProperty("row", i);
					togglers[i][j].putClientProperty("state", 0);
					togglers[i][j].setFocusPainted(false);
					togglers[i][j].addMouseListener(this);
					togglers[i][j].setFont(mineFont.deriveFont(12f));
					togglers[i][j].setBackground(Color.LIGHT_GRAY);
					togglers[i][j].setBorder(BorderFactory.createBevelBorder(1));
					this.add(togglers[i][j]);
				}
			}
			/*for (int i = 0; i < 81; i++)
			{

			}*/

		frame.setVisible(true);

		timer = new java.util.Timer();
		timer.schedule(new UpdateTimer(), 0, 1000);

	}

	public void actionPerformed(ActionEvent e)
	{
		System.out.println(e.getSource() instanceof JButton);
		if(e.getSource() instanceof JButton)
		{
			if((JButton)e.getSource() == reset)
			{
			//firstClick = true;
			System.out.println("Hello");
			buttons.clear();
			this.removeAll();
			//mines = 0;
			gameEnd = true;
			switch(gameMode)
			{
				case 0:
				setBoard(0, 9, 9, 10);
				break;
				case 1:
				setBoard(1, 16, 16, 40);
				break;
				case 2:
				setBoard(2, 16, 30, 99);
				break;
			}
			//timerL.setText("0");
			//minesL.setText("0");
			//timer.stop();
			//e.setActionCommand("Beginner");

			}
			frame.setVisible(true);

		}
		if(e.getActionCommand().equals("Beginner"))
			setBoard(0, 9, 9, 10);

		if(e.getActionCommand().equals("Intermediate"))
			setBoard(1, 16, 16, 40);

		if(e.getActionCommand().equals("Expert"))
			setBoard(2, 16, 30, 99);

		repaint();
	}
	/*public void setGrid()
	{

	}*/

	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

	}

	public void mouseExited(MouseEvent e)
	{
		//System.out.println(e.toString());
	}
	public void mouseEntered(MouseEvent e)
	{

		//System.out.println(e.toString());
	}
	public void mouseReleased(MouseEvent e)
	{

		//gameEnd = false;
		/*if(e.getSource() instanceof JToggleButton)
		{


				if(e.getButton() == 3 && !gameEnd)
				{
					JToggleButton tB = (JToggleButton)e.getSource();
					if(tB.getIcon()==null && mines>0 && !tB.isSelected())
					{
						tB.setIcon(new ImageIcon(flagC));
						tB.setEnabled(false);
						mines--;

					}
					else
					{
						if(tB.getIcon()!=null)
						{
							tB.setIcon(null);
							tB.setEnabled(true);
							mines++;
						}
					}
				}
				else
				{

				}


		}
		//System.out.println(e.toString());
		//minesL.setText(mines+"");
		//repaint();
		//System.out.println(mines+"   "+(mines>=0));*/
	}
	public void mousePressed(MouseEvent e)
	{

	}
	public void mouseClicked(MouseEvent e)
	{
		if(e.getSource() instanceof JToggleButton)
		{

			JToggleButton temp = null;
			System.out.println("First statement");
			if(e.getButton() == 1)
			{
							if(firstClick)
							{
								gameEnd = false;
								setBoard((JToggleButton)e.getSource());
								firstClick = false;
			}
				System.out.println("Second statement");
				//System.out.println("EXPANDING");
				temp = (JToggleButton)e.getSource();
				if(Integer.parseInt(""+temp.getClientProperty("state"))==9)
				{
					System.out.println("Mine statement");
					for(JToggleButton mine : mineList)
						mine.setIcon(new ImageIcon(mineImage));
					;temp.setIcon(new ImageIcon(mineImage));
					gameEnd = true;
					gameOver();
				}
				else
				{
					System.out.println("Not Mine statement");
					//expand(Integer.parseInt(""+temp.getClientProperty("row")), Integer.parseInt(""+temp.getClientProperty("column")));
				}
				expand(Integer.parseInt(""+temp.getClientProperty("row")), Integer.parseInt(""+temp.getClientProperty("column")));
				//System.out.println(togglers[Integer.parseInt(""+temp.getClientProperty("row"))-1][Integer.parseInt(""+temp.getClientProperty("column"))-1].isSelected());

			}
			if(e.getButton() == 3)
			{

			}
		}
		//System.out.println("click");
	}

	public void setBoard(JToggleButton selected)
	{
		int minesCreated = 0;
		while(minesCreated < mines)
		{
			//System.out.println(toggleState == selected);
			int r = (int)(Math.random()*boardR);
			int c = (int)(Math.random()*boardC);
			int toggleState=Integer.parseInt(""+togglers[r][c].getClientProperty("state"));
			if(toggleState == 0 && togglers[r][c] != selected)
			{
				togglers[r][c].putClientProperty("state", 9);
				mineList.add(togglers[r][c]);
				//togglers[r][c].setText("MINE");
				System.out.println("Mine generated at: "+ r+", "+c);
				minesCreated++;
			}
		}
		int tempC = 0;
		for(int  i = 0 ; i < boardR; i++)
		{
			for(int j = 0; j < boardC; j++)
			{
				if(Integer.parseInt(""+togglers[i][j].getClientProperty("state")) != 9)
				{
					System.out.println(tempC);
					tempC++;
					//JToggleButton = togglers[i][j];
					for(int x = -1; x < 2; x++)
					{
						//if(i == 0)
						int xC = i+x;
						if(xC >= 0 && xC < boardR)
						{
							for(int y = -1; y < 2; y++)
							{
								int yC = j + y;
								if(yC >= 0 && yC  < boardC)
								{
									//togglers[xC][yC].setText(x+" "+y);
									if(xC != i || yC != j)
									{
										//togglers[xC][yC].setText(x+" "+y);
										if(Integer.parseInt(""+togglers[xC][yC].getClientProperty("state")) == 9)
										{

											//String val = (String)togglers[i][j].getClientProperty("state");
											int newVal = Integer.parseInt(""+togglers[i][j].getClientProperty("state"))+1;
											togglers[i][j].putClientProperty("state", newVal);
											//togglers[i][j].setText(""+togglers[i][j].getClientProperty("state"));
										}

									}
								}
							}
						}
					}
				}
				//if(!togglers[i][j].getText().equals("MINE"))
					//togglers[i][j].setText(""+togglers[i][j].getClientProperty("state"));
			}
		}

		//togglers[0][0].setText(""+togglers[0][0].getClientProperty("state"));
	}


	public static void main(String[]args)
	{
		Minesweeper app = new Minesweeper();
	}

	void setBoard(int mode, int r, int c, int minesN)
	{
		gameMode = mode;
		firstClick = true;
		togglers = new JToggleButton[r][c];
		mines = minesN;
		minesL.setText(mines+"");
		buttons.clear();
		this.removeAll();
		this.setLayout(new GridLayout(r, c));
		boardR = r;
		boardC = c;
		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				togglers[i][j] = (new JToggleButton());
				SwingUtilities.updateComponentTreeUI(togglers[i][j]);
				togglers[i][j].putClientProperty("column", j);
				togglers[i][j].putClientProperty("row", i);
				togglers[i][j].putClientProperty("state", 0);
				togglers[i][j].setFocusPainted(false);
				togglers[i][j].addMouseListener(this);
				togglers[i][j].setFont(mineFont.deriveFont(12f));
				togglers[i][j].setBackground(Color.LIGHT_GRAY);
				togglers[i][j].setBorder(BorderFactory.createBevelBorder(1));
				//togglers[i][j].setDisabledIcon(new ImageIcon(flagC));
				this.add(togglers[i][j]);
			}
		}
		frame.setVisible(true);
	}

	void gameOver()
	{

	}

	void expansionAlgo(int r, int c)
	{
		/**/ // put in the mouse clicked method later
		JToggleButton tempB = togglers[r][c];

		if(tempB.getIcon()==null && Integer.parseInt(""+tempB.getClientProperty("state")) != 9)
		{
			tempB.setSelected(true);
			if(Integer.parseInt(""+tempB.getClientProperty("state")) > 0 )
			{
				tempB.setText(""+tempB.getClientProperty("state"));
			}
			else
			{
				System.out.println("coordinate: "+r+", "+c);
					for(int i = r-1; i <= r+1; i++)
					{
						for(int j = c-1; j <= c+1; j++)
						{
							try{
							togglers[i][j].setText("CHECKING");
							//System.out.println(i+", "+j);
							if(!togglers[i][j].isSelected() && (j!=c || i!=r))
								expansionAlgo(j, c);
							System.out.println("DONE");
							}
							catch(Exception e)
							{
								continue;
							}
						}
					}
			}
		}

	}

	public void expand(int r, int c)
	{
		if(!togglers[r][c].isSelected())
			togglers[r][c].setSelected(true);

		int state = Integer.parseInt(""+togglers[r][c].getClientProperty("state"));
		if(state > 0)
		{
			writeText(r, c, state);
		}
		else
		{
			for(int r1=r-1; r1<=r+1; r1++)
			{
				for(int c1=c-1; c1<=c+1; c1++)
				{
					if(!(r1==r && c1 == c))
					{
						try
						{
							//state = Integer.parseInt(""+togglers[r1][c1].getClientProperty("state"));
							if(!togglers[r1][c1].isSelected())
							{
								expand(r1, c1);
							}
						}catch(ArrayIndexOutOfBoundsException e)
						{}
					}
				}
			}
		}
	}

	public void writeText(int r, int c, int state)
	{
		switch(state)
		{
			case 1: togglers[r][c].setForeground(Color.BLUE);
				break;
			case 2: togglers[r][c].setForeground(Color.GREEN);
				break;
			case 3: togglers[r][c].setForeground(Color.RED);
				break;
			case 4: togglers[r][c].setForeground(new Color(128, 0, 128));
				break;
			case 5: togglers[r][c].setForeground(new Color(128, 0, 0));
				break;
			case 6: togglers[r][c].setForeground(Color.CYAN);
				break;
			case 7: togglers[r][c].setForeground(Color.BLACK);
				break;
			case 8: togglers[r][c].setForeground(Color.GRAY);
				break;
			case 9: //togglers[r][c].setIcon(Color.GRAY);
				break;
		}
		if(state!=9)
			togglers[r][c].setText(""+state);
	}

	class UpdateTimer extends TimerTask {
		public void run() {
			if(!gameEnd){
				//System.out.println("game running");
				timePassed++;
				timerL.setText("  "+timePassed);
				frame.setVisible(true);
				repaint();
			}
			else
			{
				timePassed = 0;
				timerL.setText(""+timePassed);
				minesL.setText(mines+"");
				frame.setVisible(true);
				repaint();
			}
		}
	}
}