package z40;

import a50.h;
import a50.i;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public y40.d a;
    public Exception b;
    public MediaMuxer c;
    public int d;
    public MediaExtractor e;
    public CountDownLatch f;
    public h g;

    public final void a() throws Exception {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "209701960")) {
            iSurgeon.surgeon$dispatch("209701960", new Object[]{this});
            return;
        }
        y40.d dVar = this.a;
        MediaExtractor mediaExtractor = this.e;
        dVar.a(mediaExtractor);
        int iC = i.c(mediaExtractor, true);
        if (iC >= 0) {
            mediaExtractor.selectTrack(iC);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iC);
            if (trackFormat.containsKey("mime")) {
                trackFormat.getString("mime");
            }
            if (!this.f.await(3L, TimeUnit.SECONDS)) {
                throw new TimeoutException("wait muxerStartLatch timeout!");
            }
            aVar = this;
            a50.b.d(this.e, this.c, this.d, null, null, aVar);
        } else {
            aVar = this;
        }
        h hVar = aVar.g;
        if (hVar != null) {
            hVar.a(1.0f);
        }
        a50.c.e("Audio Process Done!", new Object[0]);
    }

    public final Exception b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-626549097") ? (Exception) iSurgeon.surgeon$dispatch("-626549097", new Object[]{this}) : this.b;
    }

    public final void c(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060926802")) {
            iSurgeon.surgeon$dispatch("2060926802", new Object[]{this, Float.valueOf(f)});
            return;
        }
        h hVar = this.g;
        if (hVar != null) {
            hVar.a(f);
        }
    }

    public final void d(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281251418")) {
            iSurgeon.surgeon$dispatch("281251418", new Object[]{this, hVar});
        } else {
            this.g = hVar;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        MediaExtractor mediaExtractor = this.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984549189")) {
            iSurgeon.surgeon$dispatch("1984549189", new Object[]{this});
            return;
        }
        super.run();
        try {
            a();
        } catch (Exception e) {
            this.b = e;
            a50.c.b(e);
        } finally {
            mediaExtractor.release();
        }
    }
}
