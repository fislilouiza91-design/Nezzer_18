package h40;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static MediaPlayer b;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static void a(boolean z, MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045446785")) {
            iSurgeon.surgeon$dispatch("2045446785", new Object[]{Boolean.valueOf(z), mediaPlayer});
            return;
        }
        c.set(true);
        if (!z || (mediaPlayer2 = b) == null) {
            return;
        }
        mediaPlayer2.start();
    }

    public final void b(final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233293530")) {
            iSurgeon.surgeon$dispatch("-233293530", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        try {
            AssetManager assets = com.aidc.immortal.a.a.getAssets();
            i.e(assets, "getContext().assets");
            AssetFileDescriptor assetFileDescriptorOpenFd = assets.openFd("mp3/shake_music.MP3");
            i.e(assetFileDescriptorOpenFd, "assetManager.openFd(path)");
            MediaPlayer mediaPlayer = new MediaPlayer();
            b = mediaPlayer;
            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            MediaPlayer mediaPlayer2 = b;
            if (mediaPlayer2 != null) {
                mediaPlayer2.prepareAsync();
            }
            MediaPlayer mediaPlayer3 = b;
            if (mediaPlayer3 == null) {
                return;
            }
            mediaPlayer3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: h40.c
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer4) {
                    d.a(z, mediaPlayer4);
                }
            });
        } catch (Exception e) {
            l.a("PopShakeMusicPlayer_initialize", e);
            e.printStackTrace();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114923995")) {
            iSurgeon.surgeon$dispatch("1114923995", new Object[]{this});
            return;
        }
        try {
            if (c.get()) {
                MediaPlayer mediaPlayer = b;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    return;
                }
                MediaPlayer mediaPlayer2 = b;
                if (mediaPlayer2 == null) {
                    return;
                }
                mediaPlayer2.start();
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1603631278")) {
                iSurgeon2.surgeon$dispatch("1603631278", new Object[]{this});
            } else {
                try {
                    b(false);
                } catch (Throwable th) {
                    l.b("PopShakeMusicPlayer_init", th);
                    t30.f.h("PopShakeMusicPlayer.onConfigUpdate error", th);
                }
            }
            b(true);
        } catch (Exception e) {
            l.a("PopShakeMusicPlayer_playMusic", e);
            e.printStackTrace();
        }
    }
}
