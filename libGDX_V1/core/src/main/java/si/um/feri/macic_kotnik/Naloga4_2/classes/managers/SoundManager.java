package si.um.feri.macic_kotnik.Naloga4_2.classes.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

public class SoundManager
{
    private Music backgroundMusic;
    private Sound coinCollectSound;
    private Sound hitSound;

    public SoundManager(String backgroungMusic_Path, String coinCollectSound_Path, String hitSound_Path)
    {
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal(backgroungMusic_Path));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.5f);

        coinCollectSound = Gdx.audio.newSound(Gdx.files.internal(coinCollectSound_Path));
        hitSound = Gdx.audio.newSound(Gdx.files.internal(hitSound_Path));
    }

    public void playBackgroundMusic()
    {
        backgroundMusic.play();
    }
    public void playCoinCollectSound()
    {
        coinCollectSound.play();
    }
    public void playHitSound()
    {
        hitSound.play();
    }
    public void dispose()
    {
        backgroundMusic.dispose();
        coinCollectSound.dispose();
        hitSound.dispose();
    }
    public void restart()
    {
        backgroundMusic.stop();
        backgroundMusic.play();
    }

}
