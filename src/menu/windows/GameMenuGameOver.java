package menu.windows;

import java.awt.Image;
import java.net.URL;

import game.state.GameContext;
import menu.buttons.ExitButton;
import menu.buttons.MainMenuButton;
import menu.components.GameImgIcon;
import menu.components.GameLabelImpl;
import menu.components.GamePanelImpl;

/**
 * This is the game over menu where you can choose two different choices: main
 * menu or exits. This class is designed to automatically scale down based of
 * the main screen size. It implements specific game components that make
 * standard the overall design. For further information see
 * {@link AbstractGameMenu}, {@link GamePanelImpl}, {@link GameLabelImpl},
 * {@link MainMenuButton} and {@link ExitButton} classes.
 */
public class GameMenuGameOver extends AbstractGameMenu {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final String IMAGE_PATH = "MenuComponents/Images/GameOverMenuBackground/";
    private static final URL IMG_URL_GAME_OVER = ClassLoader.getSystemResource(IMAGE_PATH + "GameOver.gif");
    private static final double SCALE = 0.6;

    /**
     * Creates a new GameMenuGameOver frame with default settings.
     * @param gameContext the game context handler. 
     */
    public GameMenuGameOver(final GameContext gameContext) {
        super(gameContext, new GameImgIcon(IMG_URL_GAME_OVER, SCALE, Image.SCALE_DEFAULT));
    }

}
