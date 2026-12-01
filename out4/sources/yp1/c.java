package yp1;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import jp1.i;
import zp1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends Thread {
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
    public f o;

    public final void a() throws IOException {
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
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodecCreateEncoderByType.getCodecInfo().getCapabilitiesForType("video/avc").profileLevels;
        if (codecProfileLevelArr != null) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 8 && codecProfileLevel.level == 512) {
                    mediaFormatCreateVideoFormat.setInteger(CommonConstant.SCOPE.SCOPE_ACCOUNT_PROFILE, 8);
                    mediaFormatCreateVideoFormat.setInteger(FirebaseAnalytics.Param.LEVEL, 512);
                    break;
                }
            }
        }
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.f);
        this.a.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.n = this.a.createInputSurface();
        this.a.start();
        this.m.countDown();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i = (int) (1000000.0f / integer);
        int i2 = -5;
        boolean z = false;
        int i3 = 0;
        int iAddTrack = -5;
        boolean z2 = false;
        long j = -1;
        while (true) {
            if (this.c.get() && !z) {
                this.a.signalEndOfInputStream();
                z = true;
            }
            int iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 2500L);
            if (z && iDequeueOutputBuffer == -1) {
                i3++;
                if (i3 > 10) {
                    return;
                }
            } else {
                i3 = 0;
            }
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = this.a.getOutputFormat();
                    if (iAddTrack == i2) {
                        iAddTrack = this.b.addTrack(outputFormat);
                        this.b.start();
                        this.d.countDown();
                    }
                    Objects.toString(outputFormat);
                } else {
                    if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer outputBuffer = this.a.getOutputBuffer(iDequeueOutputBuffer);
                        int i4 = bufferInfo.flags;
                        if (i4 == 4 && bufferInfo.presentationTimeUs < 0) {
                            bufferInfo.presentationTimeUs = 0L;
                        }
                        if (!z2 && j != -1 && bufferInfo.presentationTimeUs < ((long) (i / 2)) + j) {
                            z2 = true;
                        }
                        if (z2) {
                            bufferInfo.presentationTimeUs = ((long) i) + j;
                            z2 = false;
                        }
                        if (i4 != 2) {
                            j = bufferInfo.presentationTimeUs;
                        }
                        this.b.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                        f fVar = this.o;
                        if (fVar != null) {
                            long j2 = (bufferInfo.flags & 4) > 0 ? Long.MAX_VALUE : bufferInfo.presentationTimeUs;
                            i.a aVar = fVar.a;
                            if (aVar != null) {
                                float f = ((j2 / 1000.0f) - 0) / fVar.d;
                                fVar.b = f;
                                if (f < BitmapDescriptorFactory.HUE_RED) {
                                    f = BitmapDescriptorFactory.HUE_RED;
                                }
                                fVar.b = f;
                                if (f > 1.0f) {
                                    f = 1.0f;
                                }
                                fVar.b = f;
                                aVar.a((f + fVar.c) / 2.0f);
                            }
                        }
                        this.a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if (bufferInfo.flags == 4) {
                            return;
                        }
                    }
                    i2 = -5;
                }
                i2 = -5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[PHI: r1
      0x0019: PHI (r1v6 java.lang.Exception) = (r1v5 java.lang.Exception), (r1v7 java.lang.Exception) binds: [B:24:0x0034, B:10:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        MediaCodec mediaCodec;
        Exception exc;
        super.run();
        try {
            a();
            try {
                if (this.a != null) {
                }
            } catch (Exception e) {
                e = e;
                exc = this.e;
                if (exc != null) {
                    e = exc;
                }
                this.e = e;
            }
        } catch (Exception e2) {
            this.e = e2;
            try {
                if (this.a != null) {
                    mediaCodec = this.a;
                }
            } catch (Exception e3) {
                e = e3;
                exc = this.e;
                if (exc != null) {
                    e = exc;
                }
                this.e = e;
            }
        } finally {
            try {
                mediaCodec = this.a;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.a.release();
                }
            } catch (Exception e4) {
                e = e4;
                Exception exc2 = this.e;
                if (exc2 != null) {
                    e = exc2;
                }
                this.e = e;
            }
        }
    }
}
