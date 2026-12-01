package z40;

import a50.h;
import a50.i;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public MediaCodec a;
    public MediaMuxer b;
    public AtomicBoolean c;
    public CountDownLatch d;
    public Exception e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public MediaExtractor k;
    public int l;
    public volatile CountDownLatch m;
    public volatile Surface n;
    public h o;

    public final void a() throws IOException {
        int i;
        boolean z;
        int i2 = 0;
        int i3 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685356207")) {
            iSurgeon.surgeon$dispatch("685356207", new Object[]{this});
            return;
        }
        MediaFormat trackFormat = this.k.getTrackFormat(this.l);
        int integer = this.j;
        if (integer <= 0) {
            integer = trackFormat.containsKey("frame-rate") ? trackFormat.getInteger("frame-rate") : 24;
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.g, this.h);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", integer);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.i);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.a = mediaCodecCreateEncoderByType;
        if (i.d(mediaCodecCreateEncoderByType, mediaFormatCreateVideoFormat)) {
            a50.c.e("supportProfileHigh,enable ProfileHigh", new Object[0]);
        }
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.f);
        this.a.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.n = this.a.createInputSurface();
        this.a.start();
        this.m.countDown();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i4 = (int) (1000000.0f / integer);
        int i5 = -5;
        boolean z2 = false;
        int i6 = 0;
        int iAddTrack = -5;
        boolean z3 = false;
        long j = -1;
        while (true) {
            if (this.c.get() && !z2) {
                this.a.signalEndOfInputStream();
                z2 = true;
            }
            int iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 2500L);
            a50.c.e(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "encode outputBufferIndex = "), new Object[i2]);
            if (z2 && iDequeueOutputBuffer == -1) {
                i6 += i3;
                if (i6 > 10) {
                    a50.c.c("INFO_TRY_AGAIN_LATER 10 times,force End!", new Object[i2]);
                    i = 0;
                    break;
                }
            } else {
                i6 = 0;
            }
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = this.a.getOutputFormat();
                    if (iAddTrack == i5) {
                        iAddTrack = this.b.addTrack(outputFormat);
                        this.b.start();
                        this.d.countDown();
                    }
                    a50.c.e("encode newFormat = " + outputFormat, new Object[i2]);
                } else {
                    if (iDequeueOutputBuffer < 0) {
                        a50.c.c(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "unexpected result from decoder.dequeueOutputBuffer: "), new Object[i2]);
                    } else {
                        ByteBuffer outputBuffer = this.a.getOutputBuffer(iDequeueOutputBuffer);
                        if (bufferInfo.flags == 4 && bufferInfo.presentationTimeUs < 0) {
                            bufferInfo.presentationTimeUs = 0L;
                        }
                        if (!z3 && j != -1 && bufferInfo.presentationTimeUs < ((long) (i4 / 2)) + j) {
                            StringBuilder sbA = androidx.concurrent.futures.a.a(j, "video 时间戳错误，lastVideoFrameTimeUs:", " info.presentationTimeUs:");
                            sbA.append(bufferInfo.presentationTimeUs);
                            sbA.append(" VIDEO_FRAME_TIME_US:");
                            sbA.append(i4);
                            a50.c.c(sbA.toString(), new Object[0]);
                            z3 = true;
                        }
                        if (z3) {
                            bufferInfo.presentationTimeUs = ((long) i4) + j;
                            a50.c.c("video 时间戳错误，使用修正的时间戳:" + bufferInfo.presentationTimeUs, new Object[0]);
                            z = false;
                        } else {
                            z = z3;
                        }
                        if (bufferInfo.flags != 2) {
                            j = bufferInfo.presentationTimeUs;
                        }
                        a50.c.e("writeSampleData,size:" + bufferInfo.size + " time:" + (bufferInfo.presentationTimeUs / 1000), new Object[0]);
                        this.b.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "684216914")) {
                            iSurgeon2.surgeon$dispatch("684216914", new Object[]{this, bufferInfo});
                        } else {
                            h hVar = this.o;
                            if (hVar != null) {
                                hVar.c((bufferInfo.flags & 4) > 0 ? Long.MAX_VALUE : bufferInfo.presentationTimeUs);
                            }
                        }
                        i = 0;
                        this.a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if (bufferInfo.flags == 4) {
                            a50.c.e("encoderDone", new Object[0]);
                            h hVar2 = this.o;
                            if (hVar2 == null) {
                                break;
                            }
                            hVar2.b();
                            break;
                        }
                        z3 = z;
                    }
                    z2 = z2;
                    i2 = 0;
                    i3 = 1;
                    i5 = -5;
                }
                z2 = z2;
                i2 = 0;
                i3 = 1;
                i5 = -5;
            }
        }
        a50.c.e("Video Encode Done!", new Object[i]);
    }

    public final CountDownLatch b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62088973") ? (CountDownLatch) iSurgeon.surgeon$dispatch("62088973", new Object[]{this}) : this.m;
    }

    public final Exception c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1750694067") ? (Exception) iSurgeon.surgeon$dispatch("-1750694067", new Object[]{this}) : this.e;
    }

    public final Surface d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-575720183") ? (Surface) iSurgeon.surgeon$dispatch("-575720183", new Object[]{this}) : this.n;
    }

    public final void e(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883802212")) {
            iSurgeon.surgeon$dispatch("883802212", new Object[]{this, hVar});
        } else {
            this.o = hVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c A[PHI: r0
      0x002c: PHI (r0v8 'e' java.lang.Exception) = (r0v2 'e' java.lang.Exception), (r0v9 'e' java.lang.Exception) binds: [B:27:0x004d, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Exception exc;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146099407")) {
            iSurgeon.surgeon$dispatch("146099407", new Object[]{this});
            return;
        }
        super.run();
        try {
            try {
                a();
                try {
                    MediaCodec mediaCodec = this.a;
                    if (mediaCodec != null) {
                        mediaCodec.stop();
                        this.a.release();
                    }
                } catch (Exception e) {
                    e = e;
                    exc = this.e;
                    if (exc == null) {
                        exc = e;
                    }
                    this.e = exc;
                    a50.c.b(e);
                }
            } catch (Throwable th) {
                try {
                    MediaCodec mediaCodec2 = this.a;
                    if (mediaCodec2 != null) {
                        mediaCodec2.stop();
                        this.a.release();
                    }
                } catch (Exception e2) {
                    Exception exc2 = this.e;
                    if (exc2 == null) {
                        exc2 = e2;
                    }
                    this.e = exc2;
                    a50.c.b(e2);
                }
                throw th;
            }
        } catch (Exception e3) {
            a50.c.b(e3);
            this.e = e3;
            try {
                if (this.a != null) {
                    this.a.stop();
                    this.a.release();
                }
            } catch (Exception e4) {
                e = e4;
                exc = this.e;
                if (exc == null) {
                    exc = e;
                }
                this.e = exc;
                a50.c.b(e);
            }
        }
    }
}
