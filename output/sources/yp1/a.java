package yp1;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import jp1.i;
import pl1.e;
import zp1.f;
import zp1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f74778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Exception f74779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaMuxer f74780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediaExtractor f74782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CountDownLatch f74783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f74784g;

    public final void a() throws Exception {
        e eVar = this.f74778a;
        MediaExtractor mediaExtractor = this.f74782e;
        String str = (String) eVar.f65803a;
        if (str != null) {
            mediaExtractor.setDataSource(str);
        } else {
            mediaExtractor.setDataSource((Context) null, (Uri) null, (Map<String, String>) null);
        }
        int iA = g.a(mediaExtractor, true);
        if (iA >= 0) {
            mediaExtractor.selectTrack(iA);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iA);
            if (trackFormat.containsKey("mime")) {
                trackFormat.getString("mime");
            }
            if (!this.f74783f.await(3L, TimeUnit.SECONDS)) {
                throw new TimeoutException("wait muxerStartLatch timeout!");
            }
            HashMap map = zp1.a.f75608a;
            int iA2 = g.a(mediaExtractor, true);
            mediaExtractor.selectTrack(iA2);
            Integer num = 0;
            mediaExtractor.seekTo(num.intValue(), 2);
            MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(iA2);
            long j12 = trackFormat2.getLong("durationUs");
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(trackFormat2.getInteger("max-input-size"));
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                long sampleTime = mediaExtractor.getSampleTime();
                if (sampleTime == -1) {
                    break;
                }
                if (sampleTime < num.intValue()) {
                    mediaExtractor.advance();
                } else {
                    bufferInfo.presentationTimeUs = sampleTime - ((long) num.intValue());
                    bufferInfo.flags = mediaExtractor.getSampleFlags();
                    int sampleData = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                    bufferInfo.size = sampleData;
                    if (sampleData < 0) {
                        break;
                    }
                    this.f74780c.writeSampleData(this.f74781d, byteBufferAllocateDirect, bufferInfo);
                    float fIntValue = (sampleTime - ((long) num.intValue())) / j12;
                    if (fIntValue < 0.0f) {
                        fIntValue = 0.0f;
                    }
                    if (fIntValue > 1.0f) {
                        fIntValue = 1.0f;
                    }
                    f fVar = this.f74784g;
                    if (fVar != null) {
                        fVar.f75635c = fIntValue;
                        i.a aVar = fVar.f75633a;
                        if (aVar != null) {
                            aVar.a((fVar.f75634b + fIntValue) / 2.0f);
                        }
                    }
                    mediaExtractor.advance();
                }
            }
        }
        f fVar2 = this.f74784g;
        if (fVar2 != null) {
            fVar2.f75635c = 1.0f;
            i.a aVar2 = fVar2.f75633a;
            if (aVar2 != null) {
                aVar2.a((fVar2.f75634b + 1.0f) / 2.0f);
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        MediaExtractor mediaExtractor = this.f74782e;
        super.run();
        try {
            a();
        } catch (Exception e12) {
            this.f74779b = e12;
        } finally {
            mediaExtractor.release();
        }
    }
}
