package example;

import java.awt.Graphics;
import java.util.Random;

public class Food extends MyFrame.SnakeObject
{

	private static final long serialVersionUID = -3641221053272056036L;



	public Food()	{
		this.l= true;

		this.image = ImageUtil.images.get(String.valueOf(new Random().nextInt(10)));

		this.width = image.getWidth(null);
		this.height = image.getHeight(null);

		this.x_coord = (int) (Math.random() * (870 -  + 10));
		this.y_coord = (int) (Math.random() * (560 - height - 40));
	}

	public void eaten(MyFrame.MySnake mySnake)	{

		if (mySnake.getRectangle().intersects(this.getRectangle()) && l && mySnake.l)		{
			this.l = false;
			mySnake.changeLength(mySnake.getLength() + 1);
			mySnake.score += 521;
		}
	}
	@Override
	public void draw(Graphics g)
	{
		g.drawImage(image, x_coord, y_coord, null);
	}
}
