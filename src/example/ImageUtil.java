package example;

import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

public class ImageUtil
{
	public static Map<String, Image> images = new HashMap<>();

	static
	{
		// snake
		images.put("snake-head-right", GameUtil.getImage("/pngs/snake-head-right.png"));
		images.put("snake-body", GameUtil.getImage("/pngs/snake-body.png"));

		// obstacles
		images.put("0", GameUtil.getImage("/pngs/food-kiwi.png"));
		images.put("1", GameUtil.getImage("/pngs/food-lemon.png"));
		images.put("2", GameUtil.getImage("/pngs/food-litchi.png"));
		images.put("3", GameUtil.getImage("/pngs/food-mango.png"));
		images.put("4", GameUtil.getImage("/pngs/food-apple.png"));
		images.put("5", GameUtil.getImage("/pngs/food-banana.png"));
		images.put("6", GameUtil.getImage("/pngs/food-blueberry.png"));
		images.put("7", GameUtil.getImage("/pngs/food-cherry.png"));
		images.put("8", GameUtil.getImage("/pngs/food-durian.png"));
		images.put("9", GameUtil.getImage("/pngs/food-grape.png"));
		images.put("10", GameUtil.getImage("/pngs/food-grapefruit.png"));
		images.put("11", GameUtil.getImage("/pngs/food-peach.png"));
		images.put("12", GameUtil.getImage("/pngs/food-pear.png"));
		images.put("13", GameUtil.getImage("/pngs/food-orange.png"));
		images.put("14", GameUtil.getImage( "/pngs/food-pineapple.png"));
		images.put("15", GameUtil.getImage("/pngs/food-strawberry.png"));
		images.put("16", GameUtil.getImage("/pngs/food-watermelon.png"));
		images.put("UI-background", GameUtil.getImage("/pngs/UI-background.png"));
		images.put("game-scene-01", GameUtil.getImage("/jpgs/game-scene-01.jpg"));
	}
}
