package yp1;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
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
    public e a;
    public Exception b;
    public MediaMuxer c;
    public int d;
    public MediaExtractor e;
    public CountDownLatch f;
    public f g;

    public final void a() throws Exception {
        e eVar = this.a;
        MediaExtractor mediaExtractor = this.e;
        String str = (String) eVar.a;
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
            if (!this.f.await(3L, TimeUnit.SECONDS)) {
                throw new TimeoutException("wait muxerStartLatch timeout!");
            }
            HashMap map = zp1.a.a;
            int iA2 = g.a(mediaExtractor, true);
            mediaExtractor.selectTrack(iA2);
            Integer num = 0;
            mediaExtractor.seekTo(num.intValue(), 2);
            MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(iA2);
            long j = trackFormat2.getLong("durationUs");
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
                    this.c.writeSampleData(this.d, byteBufferAllocateDirect, bufferInfo);
                    float fIntValue = (sampleTime - ((long) num.intValue())) / j;
                    if (fIntValue < BitmapDescriptorFactory.HUE_RED) {
                        fIntValue = BitmapDescriptorFactory.HUE_RED;
                    }
                    if (fIntValue > 1.0f) {
                        fIntValue = 1.0f;
                    }
                    f fVar = this.g;
                    if (fVar != null) {
                        fVar.c = fIntValue;
                        i.a aVar = fVar.a;
                        if (aVar != null) {
                            aVar.a((fVar.b + fIntValue) / 2.0f);
                        }
                    }
                    mediaExtractor.advance();
                }
            }
        }
        f fVar2 = this.g;
        if (fVar2 != null) {
            fVar2.c = 1.0f;
            i.a aVar2 = fVar2.a;
            if (aVar2 != null) {
                aVar2.a((fVar2.b + 1.0f) / 2.0f);
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        MediaExtractor mediaExtractor = this.e;
        super.run();
        try {
            a();
        } catch (Exception e) {
            this.b = e;
        } finally {
            mediaExtractor.release();
        }
    }
}
