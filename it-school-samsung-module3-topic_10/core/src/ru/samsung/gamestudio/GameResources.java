package ru.samsung.gamestudio;

import ru.samsung.gamestudio.managers.MemoryManager;

public class GameResources {

    // Images for textures

    public static final String BACKGROUND_IMG_PATH = "textures/background.png";

    public static final String BLACKOUT_FULL_IMG_PATH = "textures/blackout_full.png";
    public static final String BLACKOUT_TOP_IMG_PATH = "textures/blackout_top.png";
    public static final String BLACKOUT_MIDDLE_IMG_PATH = "textures/blackout_middle.png";

    public static final String BUTTON_SHORT_BG_IMG_PATH = "textures/button_background_short.png";
    public static final String BUTTON_LONG_BG_IMG_PATH = "textures/button_background_long.png";

    public static final String PAUSE_IMG_PATH = "textures/pause_icon.png";
    public static final String LIVE_IMG_PATH = "textures/life.png";

    public static final String BULLET_IMG_PATH = "textures/bullet.png";
    public static final String SHIP_IMG_PATH = "textures/ship.png";
    public static final String TRASH_IMG_PATH = "textures/trash.png";

    // Sounds and music for audio

    public static final String BACKGROUND_MUSIC_PATH = "sounds/background_music.mp3";
    public static final String DESTROY_SOUND_PATH = "sounds/destroy.mp3";
    public static final String SHOOT_SOUND_PATH = "sounds/shoot.mp3";

    // Fonts for text

    public static final String FONT_PATH = "fonts/Montserrat-Bold.ttf";

    public static String getTexturePath(String path) {
        if (MemoryManager.loadIsHighQualityOn()) {
            int lastSlashIndex = path.lastIndexOf("/");
            if (lastSlashIndex != -1) {
                return path.substring(0, lastSlashIndex + 1) + "high_quality_" + path.substring(lastSlashIndex + 1);
            } else {
                return "high_quality_" + path;
            }
        }
        return path;
    }

}
