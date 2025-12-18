package nl.rug.oop.rts.util;

import javax.sound.sampled.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Class that plays sounds.
 */

public class SoundPlayer {
    private static final SoundPlayer INSTANCE = new SoundPlayer();
    private static final String SOUND_DIR = "Sounds";
    private final Map<String, InputStream> sounds;
    private final Map<String, Clip> clips;

    private SoundPlayer() {
        sounds = new HashMap<>();
        clips = new HashMap<>();
        initSounds();
    }

    public static SoundPlayer getInstance() {
        return INSTANCE;
    }

    private InputStream getResourceFromPath(String... more) {
        String resourceFilePath = Path.of(SoundPlayer.SOUND_DIR, more).toString();
        ClassLoader classLoader = getClass().getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream(resourceFilePath);

        if (inputStream == null) {
            throw new IllegalArgumentException("File " + resourceFilePath + " not found.");
        }

        return inputStream;
    }

    /**
     * Initializes the sounds.
     */
    private void initSounds() {
        sounds.put("BarbAttack", getResourceFromPath("BarbAttack.wav"));
        sounds.put("BatStart", getResourceFromPath("BatStart.wav"));
        sounds.put("CannonDep", getResourceFromPath("CannonDep.wav"));
        sounds.put("JoinEdge", getResourceFromPath("JoinEdge.wav"));
        sounds.put("legAre", getResourceFromPath("legAre.wav"));
        sounds.put("ResetGraph", getResourceFromPath("ResetGraph.wav"));
        sounds.put("NodeSelect", getResourceFromPath("NodeSelect.wav"));
        sounds.put("ButtonClick", getResourceFromPath("ButtonClickSound.wav"));
        sounds.put("DepTimeTick", getResourceFromPath("DepTimeTick.wav"));
    }

    /**
     * Plays a sound given the name of the sound.
     * @param soundName Name of the sound.
     */
    public void playSound(String soundName) {
        if(clips.containsKey(soundName)) {
            Clip clip = clips.get(soundName);
            clip.setFramePosition(0);
            clip.start();
        } else {
            InputStream sound = sounds.get(soundName);
            try {
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(sound);
                Clip clip = AudioSystem.getClip();
                clips.put(soundName, clip);
                clip.open(audioIn);
                clip.start();
            }  catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
                System.out.println("Error playing sound: " + soundName);
            }
        }
    }
}
