package yp1;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaCodec f74797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaMuxer f74798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicBoolean f74799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CountDownLatch f74800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f74801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f74804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaExtractor f74807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f74808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile CountDownLatch f74809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile Surface f74810n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f f74811o;

    public final void a() throws IOException {
        MediaFormat trackFormat = this.f74807k.getTrackFormat(this.f74808l);
        int integer = this.f74806j;
        if (integer <= 0) {
            integer = trackFormat.containsKey("frame-rate") ? trackFormat.getInteger("frame-rate") : 24;
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.f74803g, this.f74804h);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", integer);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.f74805i);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.f74797a = mediaCodecCreateEncoderByType;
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
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.f74802f);
        this.f74797a.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f74810n = this.f74797a.createInputSurface();
        this.f74797a.start();
        this.f74809m.countDown();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i12 = (int) (1000000.0f / integer);
        int i13 = -5;
        boolean z12 = false;
        int i14 = 0;
        int iAddTrack = -5;
        boolean z13 = false;
        long j12 = -1;
        while (true) {
            if (this.f74799c.get() && !z12) {
                this.f74797a.signalEndOfInputStream();
                z12 = true;
            }
            int iDequeueOutputBuffer = this.f74797a.dequeueOutputBuffer(bufferInfo, 2500L);
            if (z12 && iDequeueOutputBuffer == -1) {
                i14++;
                if (i14 > 10) {
                    return;
                }
            } else {
                i14 = 0;
            }
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = this.f74797a.getOutputFormat();
                    if (iAddTrack == i13) {
                        iAddTrack = this.f74798b.addTrack(outputFormat);
                        this.f74798b.start();
                        this.f74800d.countDown();
                    }
                    Objects.toString(outputFormat);
                } else {
                    if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer outputBuffer = this.f74797a.getOutputBuffer(iDequeueOutputBuffer);
                        int i15 = bufferInfo.flags;
                        if (i15 == 4 && bufferInfo.presentationTimeUs < 0) {
                            bufferInfo.presentationTimeUs = 0L;
                        }
                        if (!z13 && j12 != -1 && bufferInfo.presentationTimeUs < ((long) (i12 / 2)) + j12) {
                            z13 = true;
                        }
                        if (z13) {
                            bufferInfo.presentationTimeUs = ((long) i12) + j12;
                            z13 = false;
                        }
                        if (i15 != 2) {
                            j12 = bufferInfo.presentationTimeUs;
                        }
                        this.f74798b.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                        f fVar = this.f74811o;
                        if (fVar != null) {
                            long j13 = (bufferInfo.flags & 4) > 0 ? Long.MAX_VALUE : bufferInfo.presentationTimeUs;
                            i.a aVar = fVar.f75633a;
                            if (aVar != null) {
                                float f12 = ((j13 / 1000.0f) - 0) / fVar.f75636d;
                                fVar.f75634b = f12;
                                if (f12 < 0.0f) {
                                    f12 = 0.0f;
                                }
                                fVar.f75634b = f12;
                                if (f12 > 1.0f) {
                                    f12 = 1.0f;
                                }
                                fVar.f75634b = f12;
                                aVar.a((f12 + fVar.f75635c) / 2.0f);
                            }
                        }
                        this.f74797a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if (bufferInfo.flags == 4) {
                            return;
                        }
                    }
                    i13 = -5;
                }
                i13 = -5;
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
                if (this.f74797a != null) {
                }
            } catch (Exception e12) {
                e = e12;
                exc = this.f74801e;
                if (exc != null) {
                    e = exc;
                }
                this.f74801e = e;
            }
        } catch (Exception e13) {
            this.f74801e = e13;
            try {
                if (this.f74797a != null) {
                    mediaCodec = this.f74797a;
                }
            } catch (Exception e14) {
                e = e14;
                exc = this.f74801e;
                if (exc != null) {
                    e = exc;
                }
                this.f74801e = e;
            }
        } finally {
            try {
                mediaCodec = this.f74797a;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.f74797a.release();
                }
            } catch (Exception e15) {
                e = e15;
                Exception exc2 = this.f74801e;
                if (exc2 != null) {
                    e = exc2;
                }
                this.f74801e = e;
            }
        }
    }
}
