import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
class FDemo extends JFrame 
{
	JPDemo jp;
	FDemo()
	{
		setTitle("Snake Game");
		
	    jp=new JPDemo();
        add(jp);	
	}
}
class JPDemo extends JPanel implements ActionListener,KeyListener 
{
	ImageIcon img1,img2,img3,img4;
	Image bg,dot,head,food;
	int x[]=new int[100];
	int y[]=new int[100];
	int dots=5;
	int s=0;
	int h=0;
	int speed=120;
	boolean start_game=false;
	boolean end_game=false;
	boolean left=false,right=false,up=false,down=false;
	int r1=0,r2=0;
	JButton b1;
    Timer t=new Timer(speed,this);
	JPDemo()
	{
		x[0]=120;
		y[0]=100;
		x[1]=100;
		y[1]=100;
		x[2]=80;
		y[2]=100;
		x[3]=60;
		y[3]=100;
		x[4]=40;
		y[4]=100;
	        img1=new ImageIcon("bg.png");
	        bg=img1.getImage();
	        img2=new ImageIcon("dot.jpeg");
	        dot=img2.getImage();
	        img3=new ImageIcon("head.jpeg");
	        head=img3.getImage();
	        img4=new ImageIcon("food.png");
	        food=img4.getImage();
	
	    Timer t=new Timer(120,this);
	    t.start();
	
	    addKeyListener(this);
	    setFocusable(true);
	
	    randomDemo();
	}
	    //random food generate
	    void randomDemo()
	    {
	        r1=(int)Math.round(Math.random()*45+1);
	        r1=r1*20;
	        r2=(int)Math.round(Math.random()*45+1);
	        r2=r2*20;
	    }
    
        public void paintComponent(Graphics g)
        {
	        super.paintComponent(g);
            g.drawImage(bg,0,0,1900,1000,this);
	        g.drawImage(food,r1,r2,20,20,this);
	        for(int i=0;i<dots;i++)
	        {
	            if(i==0)
	            {
	               g.drawImage(head,x[i],y[i],20,20,this);	
	            }		
	            else
	            {
	               g.drawImage(dot,x[i],y[i],this);	
	            }
	
	             Font f=new Font("",Font.BOLD,50);
	             g.setFont(f);
	             Color c=new Color(248,255,26);
	             g.setColor(c);
	             g.drawString("score",1610,180);
                 g.drawString(""+s,1610,230);
	             g.drawString("High score",1610,70);
                 g.drawString(""+h,1610,120);
	
	            //after game is over	
	            if(end_game==true)
	            {  
                    Font f1=new Font("Arial ",Font.BOLD,40);
	                g.setFont(f1);
	                Color c1=new Color(150,250,230);
	                g.setColor(c1);
	                g.drawString("your score "+s,750,200);
	                g.drawString("high score "+h,750,150);
	                Font f2=new Font("Arial Black",Font.BOLD,70);
	                g.setFont(f2);
	                Color c2=new Color(222,20,10);
	                g.setColor(c2);
	                g.drawString("Game Over",700,500);
	                g.drawString("Press 'R' to restart",570,600);
       	  
                }
	        }
        }
            public void actionPerformed(ActionEvent e)
            {
	            //game over
	            if((x[0]==0 || x[0]==1900) || (y[0]==0 || y[0]==1000))
	            {
	              t.stop();
	              end_game=true;
	            }
	
	                for(int i=dots;i>0;i--)
	                {
	                    if(i>3 && x[0]==x[i-1] && y[0]==y[i-1])
	                    {
		                    t.stop();
		                    end_game=true;
	                    }
	                }
	
	                 //food biting
	                    if(x[0]==r1 && y[0]==r2)
	                    {
	                       dots++;
	                       s++;
	                       if(s>h)
	                       //h++;
	
	
	                       // try{
	                        // FileInputStream fi=new FileInputStream("score.txt");
	                       // byte[] high=(byte)fi.read();
	                       // String s1=new String(high);
	                       // h=Byte.parseByte(s1.trim());
	                       // fi.close();
	                        // }
	                       // catch(Exception ex)
	                         // {}	
	                         //try{
	                            // FileOutputStream fi=new FileOutputStream("score.txt");
	                            // fi.write(String.valueOf(h).getBytes());
	                          // fi.close();
	                            // }
	                           // catch(Exception ex)
	                             // {}
	
	                          {h++;}
                                if(speed>30)
	                            {
                                  speed-=3;
	                              t.setDelay(speed);
	                            }	
                                   randomDemo();	
	                    }
	
	                        if(start_game)
	                        {
	                                for(int i=dots;i>0;i--)
	                                {
	                                  x[i]=x[i-1];
	                                  y[i]=y[i-1];
	                                }		
	                            if(left)
	                            {
		                            x[0]=x[0]-20;
	                            }
	                            if(right)
	                            {
		                            x[0]=x[0]+20;
	                            }
	                            if(up)
	                            {
		                            y[0]=y[0]-20;
	                            }
	                            if(down)
	                            {
		                            y[0]=y[0]+20;
	                            }
	                        }
	
	                        repaint();
            }
                public void keyReleased(KeyEvent e){}
                public void keyPressed(KeyEvent e)
                {
	              start_game=true;
	
	              //restart
	               if(e.getKeyCode()==KeyEvent.VK_R)
	               {
		
		              dots=5;
                      s=0;
		             //if(s>h)
		             //{s=h;}
                      speed=120;
		              t.setDelay(speed);
                      start_game=false;
		              t.start();
	                  end_game=false;
 		              x[0]=120;
		              y[0]=100;
		              x[1]=100;
		              y[1]=100;
		              x[2]=80;
		              y[2]=100;
		              x[3]=60;
		              y[3]=100;
		              x[4]=40;
		              y[4]=100;
	
                     repaint();		
	                }
	              //arrow keys 
	                if(e.getKeyCode()==KeyEvent.VK_LEFT)
	                {
	                 left=true;
                     right=false;
	                 up=false;
	                 down=false;
	                }
	                if(e.getKeyCode()==KeyEvent.VK_RIGHT)
	                {
	                 left=false;
                     right=true;
	                 up=false;
	                 down=false;
	                } 
	                if(e.getKeyCode()==KeyEvent.VK_UP)
	                {
	                 left=false;
                     right=false;
	                 up=true;
	                 down=false;
	                }
	                if(e.getKeyCode()==KeyEvent.VK_DOWN)
	                {
	                 left=false;
                     right=false;
	                 up=false;
	                 down=true;
	                }
	
                }
                public void keyTyped(KeyEvent e){}
}
class snk
{
	public static void main(String args[])
	{
	   FDemo f=new FDemo();
	   f.setVisible(true);
	   f.setSize(1900,1000);
	   f.setLocation(0,0);
	   f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
    }
}