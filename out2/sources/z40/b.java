package z40;

import a50.e;
import a50.f;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public MediaExtractor a;
    public MediaCodec b;
    public AtomicBoolean c;
    public Exception d;
    public int e;
    public c f;
    public e g;
    public f h;
    public Integer i;
    public Integer j;
    public boolean k;
    public a50.d l;

    /* JADX WARN: Code duplicated, block: B:101:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x012e  */
    /* JADX WARN: Code duplicated, block: B:44:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0159  */
    /* JADX WARN: Code duplicated, block: B:51:0x0167  */
    /* JADX WARN: Code duplicated, block: B:53:0x017b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x018d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:63:0x0196  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x0202  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0196, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0202, please report this as an issue */
    public final void a() throws IOException {
        boolean z;
        boolean z2;
        int iDequeueOutputBuffer;
        a50.d dVar;
        boolean z3;
        boolean z4;
        int iDequeueInputBuffer;
        Integer num;
        Integer num2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922277633")) {
            iSurgeon.surgeon$dispatch("-1922277633", new Object[]{this});
            return;
        }
        c cVar = this.f;
        try {
            if (!cVar.b().await(5L, TimeUnit.SECONDS)) {
                this.d = new TimeoutException("wait eglContext timeout!");
                return;
            }
            e eVar = new e(cVar.d());
            this.g = eVar;
            eVar.b();
            MediaExtractor mediaExtractor = this.a;
            int i = this.e;
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            this.b = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
            f fVar = new f();
            this.h = fVar;
            this.b.configure(trackFormat, fVar.c(), (MediaCrypto) null, 0);
            this.b.start();
            if (this.k && (num = this.j) != null && (num2 = this.i) != null && num.intValue() > num2.intValue()) {
                int iIntValue = this.j.intValue();
                int iIntValue2 = num2.intValue();
                a50.d dVar2 = new a50.d();
                dVar2.a = iIntValue;
                dVar2.b = iIntValue2;
                if (iIntValue <= iIntValue2) {
                    a50.c.c(j.d(iIntValue, "原始帧率:", iIntValue2, "小于目标帧率:", "，不支持补帧"), new Object[0]);
                    dVar2.c = true;
                }
                this.l = dVar2;
                a50.c.f("帧率过高，需要丢帧:" + this.j + "->" + num2, new Object[0]);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            boolean z5 = false;
            boolean z6 = false;
            int i2 = 0;
            int i3 = 0;
            long j = -1;
            while (!z5) {
                long j2 = 2500;
                if (!z6) {
                    int sampleTrackIndex = mediaExtractor.getSampleTrackIndex();
                    if (sampleTrackIndex == i) {
                        int iDequeueInputBuffer2 = this.b.dequeueInputBuffer(2500L);
                        if (iDequeueInputBuffer2 >= 0) {
                            int sampleData = mediaExtractor.readSampleData(this.b.getInputBuffer(iDequeueInputBuffer2), 0);
                            if (sampleData < 0) {
                                this.b.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                                z5 = true;
                            } else {
                                this.b.queueInputBuffer(iDequeueInputBuffer2, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                mediaExtractor.advance();
                            }
                        }
                    } else {
                        z4 = sampleTrackIndex == -1;
                        if (z4) {
                            a50.c.e("inputDone", new Object[0]);
                            iDequeueInputBuffer = this.b.dequeueInputBuffer(2500L);
                            if (iDequeueInputBuffer >= 0) {
                                this.b.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                z = z5;
                                z6 = true;
                            }
                        }
                        z2 = !z;
                        if (z) {
                            a50.c.e(androidx.work.impl.utils.d.a("decoderOutputAvailable:", z2), new Object[0]);
                        }
                        while (true) {
                            if (!z) {
                                iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, j2);
                                a50.c.e(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "outputBufferIndex = "), new Object[0]);
                                if (z6 || iDequeueOutputBuffer != -1) {
                                    i2 = 0;
                                } else {
                                    i2++;
                                    if (i2 > 10) {
                                        a50.c.c("INFO_TRY_AGAIN_LATER 10 times,force End!", new Object[0]);
                                    }
                                    z5 = true;
                                }
                                if (iDequeueOutputBuffer != -1) {
                                    if (iDequeueOutputBuffer == -2) {
                                        a50.c.e("decode newFormat = " + this.b.getOutputFormat(), new Object[0]);
                                    } else if (iDequeueOutputBuffer < 0) {
                                        a50.c.c(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "unexpected result from decoder.dequeueOutputBuffer: "), new Object[0]);
                                    } else if (bufferInfo.flags == 4) {
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        a50.c.e("decoderDone", new Object[0]);
                                        z5 = true;
                                    } else {
                                        dVar = this.l;
                                        if (dVar == null && dVar.a(i3)) {
                                            a50.c.f(androidx.appcompat.view.menu.c.a(i3, "帧率过高，丢帧:"), new Object[0]);
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                        i3++;
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, z3);
                                        if (z3) {
                                            try {
                                                this.h.a();
                                                if (j == -1) {
                                                    j = bufferInfo.presentationTimeUs;
                                                    a50.c.e("videoStartTime:" + (j / 1000), new Object[0]);
                                                }
                                                this.h.b();
                                                long j3 = (bufferInfo.presentationTimeUs - j) * 1000;
                                                a50.c.e("drawImage,setPresentationTimeMs:" + ((j3 / 1000) / 1000), new Object[0]);
                                                this.g.d(j3);
                                                this.g.e();
                                            } catch (Exception e) {
                                                a50.c.c(e.getMessage(), new Object[0]);
                                                j2 = 2500;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    j2 = 2500;
                                }
                            }
                            z5 = z;
                        }
                    }
                    if (z4) {
                        a50.c.e("inputDone", new Object[0]);
                        iDequeueInputBuffer = this.b.dequeueInputBuffer(2500L);
                        if (iDequeueInputBuffer >= 0) {
                            this.b.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z = z5;
                            z6 = true;
                        }
                    }
                    z2 = !z;
                    if (z) {
                        a50.c.e(androidx.work.impl.utils.d.a("decoderOutputAvailable:", z2), new Object[0]);
                    }
                    while (true) {
                        if (!z) {
                            iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, j2);
                            a50.c.e(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "outputBufferIndex = "), new Object[0]);
                            if (z6) {
                                i2 = 0;
                                if (iDequeueOutputBuffer != -1) {
                                    if (iDequeueOutputBuffer == -2) {
                                        a50.c.e("decode newFormat = " + this.b.getOutputFormat(), new Object[0]);
                                    } else if (iDequeueOutputBuffer < 0) {
                                        a50.c.c(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "unexpected result from decoder.dequeueOutputBuffer: "), new Object[0]);
                                    } else if (bufferInfo.flags == 4) {
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        a50.c.e("decoderDone", new Object[0]);
                                    } else {
                                        dVar = this.l;
                                        if (dVar == null) {
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                        }
                                        i3++;
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, z3);
                                        if (z3) {
                                            this.h.a();
                                            if (j == -1) {
                                                j = bufferInfo.presentationTimeUs;
                                                a50.c.e("videoStartTime:" + (j / 1000), new Object[0]);
                                            }
                                            this.h.b();
                                            long j4 = (bufferInfo.presentationTimeUs - j) * 1000;
                                            a50.c.e("drawImage,setPresentationTimeMs:" + ((j4 / 1000) / 1000), new Object[0]);
                                            this.g.d(j4);
                                            this.g.e();
                                        } else {
                                            continue;
                                        }
                                    }
                                    j2 = 2500;
                                }
                            } else {
                                i2 = 0;
                                if (iDequeueOutputBuffer != -1) {
                                    if (iDequeueOutputBuffer == -2) {
                                        a50.c.e("decode newFormat = " + this.b.getOutputFormat(), new Object[0]);
                                    } else if (iDequeueOutputBuffer < 0) {
                                        a50.c.c(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "unexpected result from decoder.dequeueOutputBuffer: "), new Object[0]);
                                    } else if (bufferInfo.flags == 4) {
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        a50.c.e("decoderDone", new Object[0]);
                                    } else {
                                        dVar = this.l;
                                        if (dVar == null) {
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                        }
                                        i3++;
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, z3);
                                        if (z3) {
                                            this.h.a();
                                            if (j == -1) {
                                                j = bufferInfo.presentationTimeUs;
                                                a50.c.e("videoStartTime:" + (j / 1000), new Object[0]);
                                            }
                                            this.h.b();
                                            long j5 = (bufferInfo.presentationTimeUs - j) * 1000;
                                            a50.c.e("drawImage,setPresentationTimeMs:" + ((j5 / 1000) / 1000), new Object[0]);
                                            this.g.d(j5);
                                            this.g.e();
                                        } else {
                                            continue;
                                        }
                                    }
                                    j2 = 2500;
                                }
                            }
                            z5 = true;
                        }
                        z5 = z;
                    }
                }
                z = z5;
                z2 = !z;
                if (z) {
                    a50.c.e(androidx.work.impl.utils.d.a("decoderOutputAvailable:", z2), new Object[0]);
                }
                while (true) {
                    if (!z) {
                        iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, j2);
                        a50.c.e(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "outputBufferIndex = "), new Object[0]);
                        if (z6) {
                            i2 = 0;
                            if (iDequeueOutputBuffer != -1) {
                                if (iDequeueOutputBuffer == -2) {
                                    a50.c.e("decode newFormat = " + this.b.getOutputFormat(), new Object[0]);
                                } else if (iDequeueOutputBuffer < 0) {
                                    a50.c.c(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "unexpected result from decoder.dequeueOutputBuffer: "), new Object[0]);
                                } else if (bufferInfo.flags == 4) {
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    a50.c.e("decoderDone", new Object[0]);
                                } else {
                                    dVar = this.l;
                                    if (dVar == null) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    i3++;
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, z3);
                                    if (z3) {
                                        this.h.a();
                                        if (j == -1) {
                                            j = bufferInfo.presentationTimeUs;
                                            a50.c.e("videoStartTime:" + (j / 1000), new Object[0]);
                                        }
                                        this.h.b();
                                        long j6 = (bufferInfo.presentationTimeUs - j) * 1000;
                                        a50.c.e("drawImage,setPresentationTimeMs:" + ((j6 / 1000) / 1000), new Object[0]);
                                        this.g.d(j6);
                                        this.g.e();
                                    } else {
                                        continue;
                                    }
                                }
                                j2 = 2500;
                            }
                        } else {
                            i2 = 0;
                            if (iDequeueOutputBuffer != -1) {
                                if (iDequeueOutputBuffer == -2) {
                                    a50.c.e("decode newFormat = " + this.b.getOutputFormat(), new Object[0]);
                                } else if (iDequeueOutputBuffer < 0) {
                                    a50.c.c(androidx.appcompat.view.menu.c.a(iDequeueOutputBuffer, "unexpected result from decoder.dequeueOutputBuffer: "), new Object[0]);
                                } else if (bufferInfo.flags == 4) {
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    a50.c.e("decoderDone", new Object[0]);
                                } else {
                                    dVar = this.l;
                                    if (dVar == null) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    i3++;
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, z3);
                                    if (z3) {
                                        this.h.a();
                                        if (j == -1) {
                                            j = bufferInfo.presentationTimeUs;
                                            a50.c.e("videoStartTime:" + (j / 1000), new Object[0]);
                                        }
                                        this.h.b();
                                        long j7 = (bufferInfo.presentationTimeUs - j) * 1000;
                                        a50.c.e("drawImage,setPresentationTimeMs:" + ((j7 / 1000) / 1000), new Object[0]);
                                        this.g.d(j7);
                                        this.g.e();
                                    } else {
                                        continue;
                                    }
                                }
                                j2 = 2500;
                            }
                        }
                        z5 = true;
                    }
                    z5 = z;
                }
            }
            a50.c.e("Video Decode Done!", new Object[0]);
            this.c.set(true);
        } catch (InterruptedException e2) {
            a50.c.b(e2);
            this.d = e2;
        }
    }

    public final Exception b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1879229323") ? (Exception) iSurgeon.surgeon$dispatch("-1879229323", new Object[]{this}) : this.d;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a A[PHI: r0
      0x003a: PHI (r0v10 'e' java.lang.Exception) = (r0v4 'e' java.lang.Exception), (r0v13 'e' java.lang.Exception) binds: [B:39:0x0069, B:20:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Exception exc;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434764121")) {
            iSurgeon.surgeon$dispatch("-434764121", new Object[]{this});
            return;
        }
        super.run();
        try {
            try {
                a();
                e eVar = this.g;
                if (eVar != null) {
                    eVar.c();
                }
                f fVar = this.h;
                if (fVar != null) {
                    fVar.d();
                }
                try {
                    MediaCodec mediaCodec = this.b;
                    if (mediaCodec != null) {
                        mediaCodec.stop();
                        this.b.release();
                    }
                } catch (Exception e) {
                    e = e;
                    exc = this.d;
                    if (exc == null) {
                        exc = e;
                    }
                    this.d = exc;
                    a50.c.b(e);
                }
            } catch (Throwable th) {
                e eVar2 = this.g;
                if (eVar2 != null) {
                    eVar2.c();
                }
                f fVar2 = this.h;
                if (fVar2 != null) {
                    fVar2.d();
                }
                try {
                    MediaCodec mediaCodec2 = this.b;
                    if (mediaCodec2 != null) {
                        mediaCodec2.stop();
                        this.b.release();
                    }
                } catch (Exception e2) {
                    Exception exc2 = this.d;
                    if (exc2 == null) {
                        exc2 = e2;
                    }
                    this.d = exc2;
                    a50.c.b(e2);
                }
                throw th;
            }
        } catch (Exception e3) {
            this.d = e3;
            a50.c.b(e3);
            if (this.g != null) {
                this.g.c();
            }
            f fVar3 = this.h;
            if (fVar3 != null) {
                fVar3.d();
            }
            try {
                MediaCodec mediaCodec3 = this.b;
                if (mediaCodec3 != null) {
                    mediaCodec3.stop();
                    this.b.release();
                }
            } catch (Exception e4) {
                e = e4;
                exc = this.d;
                if (exc == null) {
                    exc = e;
                }
                this.d = exc;
                a50.c.b(e);
            }
        }
    }
}
