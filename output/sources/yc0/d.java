package yc0;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface d {
    void enterFullScreen();

    boolean exitFullScreen();

    boolean exitTinyWindow();

    int getBufferPercentage();

    long getCurrentPosition();

    long getDuration();

    boolean isBufferingPaused();

    boolean isBufferingPlaying();

    boolean isDataWarning();

    boolean isFullScreen();

    boolean isIdle();

    boolean isNormal();

    boolean isPaused();

    boolean isPlaying();

    boolean isTinyWindow();

    void pause();

    void release();

    void releasePlayer();

    void resume();

    void seekTo(long j12);

    void setUp(@NotNull String str, @Nullable Map<String, String> map);

    void setVideoVolume(float f12);

    void start();

    void start(long j12);
}
