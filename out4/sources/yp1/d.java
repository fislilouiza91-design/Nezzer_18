package yp1;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import jp1.i;
import pl1.e;
import zp1.f;
import zp1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public e a;
    public String b;

    @Nullable
    public Integer c;

    @Nullable
    public Integer d;

    @Nullable
    public Integer e;

    @Nullable
    public Integer f;

    @Nullable
    public i.a g;

    public final void a() throws Exception {
        int iAddTrack;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        String str = (String) this.a.a;
        if (str != null) {
            mediaMetadataRetriever.setDataSource(str);
        } else {
            mediaMetadataRetriever.setDataSource((Context) null, (Uri) null);
        }
        int iIntValue = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
        int iIntValue2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
        int i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
        int i2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        int i3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        mediaMetadataRetriever.release();
        if (this.e == null) {
            this.e = Integer.valueOf(i2);
        }
        if (this.f == null) {
            this.f = 1;
        }
        Integer num = this.c;
        if (num != null) {
            iIntValue = num.intValue();
        }
        Integer num2 = this.d;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        if (iIntValue % 2 != 0) {
            iIntValue++;
        }
        if (iIntValue2 % 2 != 0) {
            iIntValue2++;
        }
        if (i == 90 || i == 270) {
            int i4 = iIntValue2;
            iIntValue2 = iIntValue;
            iIntValue = i4;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        String str2 = (String) this.a.a;
        if (str2 != null) {
            mediaExtractor.setDataSource(str2);
        } else {
            mediaExtractor.setDataSource((Context) null, (Uri) null, (Map<String, String>) null);
        }
        int iA = g.a(mediaExtractor, false);
        int iA2 = g.a(mediaExtractor, true);
        MediaMuxer mediaMuxer = new MediaMuxer(this.b, 0);
        if (iA2 >= 0) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iA2);
            HashMap map = zp1.a.a;
            int integer = trackFormat.containsKey("bitrate") ? trackFormat.getInteger("bitrate") : 192000;
            int integer2 = trackFormat.getInteger("channel-count");
            int integer3 = trackFormat.getInteger("sample-rate");
            int integer4 = trackFormat.containsKey("max-input-size") ? trackFormat.getInteger("max-input-size") : 100000;
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", integer3, integer2);
            mediaFormatCreateAudioFormat.setInteger("bitrate", integer);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", integer4);
            HashMap map2 = zp1.a.a;
            int iIntValue3 = map2.containsKey(Integer.valueOf(integer3)) ? ((Integer) map2.get(Integer.valueOf(integer3))).intValue() : 4;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
            byteBufferAllocate.put(0, (byte) ((iIntValue3 >> 1) | 16));
            byteBufferAllocate.put(1, (byte) (((iIntValue3 & 1) << 7) | (integer2 << 3)));
            mediaFormatCreateAudioFormat.setByteBuffer("csd-0", byteBufferAllocate);
            iAddTrack = mediaMuxer.addTrack(mediaFormatCreateAudioFormat);
        } else {
            iAddTrack = 0;
        }
        mediaExtractor.selectTrack(iA);
        mediaExtractor.seekTo(0L, 0);
        i.a aVar = this.g;
        f fVar = new f();
        fVar.a = aVar;
        fVar.d = i3;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        int iIntValue4 = this.e.intValue();
        int iIntValue5 = this.f.intValue();
        c cVar = new c("VideoProcessEncodeThread");
        cVar.b = mediaMuxer;
        cVar.c = atomicBoolean;
        cVar.d = countDownLatch;
        cVar.k = mediaExtractor;
        cVar.f = iIntValue4;
        cVar.h = iIntValue2;
        cVar.g = iIntValue;
        cVar.i = iIntValue5;
        cVar.l = iA;
        cVar.j = 24;
        cVar.m = new CountDownLatch(1);
        e eVar = this.a;
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        int iCeil = -1;
        try {
            String str3 = (String) eVar.a;
            if (str3 != null) {
                mediaExtractor2.setDataSource(str3);
            } else {
                mediaExtractor2.setDataSource((Context) null, (Uri) null, (Map<String, String>) null);
            }
            MediaFormat trackFormat2 = mediaExtractor2.getTrackFormat(g.a(mediaExtractor2, false));
            if (trackFormat2.containsKey("frame-rate")) {
                iCeil = trackFormat2.getInteger("frame-rate");
            }
        } catch (IOException unused) {
        } finally {
            mediaExtractor2.release();
        }
        if (iCeil <= 0) {
            e eVar2 = this.a;
            MediaExtractor mediaExtractor3 = new MediaExtractor();
            String str4 = (String) eVar2.a;
            if (str4 != null) {
                mediaExtractor3.setDataSource(str4);
            } else {
                mediaExtractor3.setDataSource((Context) null, (Uri) null, (Map<String, String>) null);
            }
            mediaExtractor3.selectTrack(g.a(mediaExtractor3, false));
            long j = 0;
            int i5 = 0;
            while (true) {
                long sampleTime = mediaExtractor3.getSampleTime();
                if (sampleTime < 0) {
                    break;
                }
                i5++;
                mediaExtractor3.advance();
                j = sampleTime;
            }
            mediaExtractor3.release();
            iCeil = (int) Math.ceil(i5 / ((j / 1000.0f) / 1000.0f));
        }
        Integer numValueOf = Integer.valueOf(iCeil);
        b bVar = new b("VideoProcessDecodeThread");
        bVar.a = mediaExtractor;
        bVar.e = iA;
        bVar.c = atomicBoolean;
        bVar.f = cVar;
        bVar.i = 24;
        bVar.j = numValueOf;
        bVar.k = true;
        e eVar3 = this.a;
        a aVar2 = new a("VideoProcessDecodeThread");
        aVar2.a = eVar3;
        aVar2.c = mediaMuxer;
        aVar2.d = iAddTrack;
        aVar2.e = new MediaExtractor();
        aVar2.f = countDownLatch;
        cVar.o = fVar;
        aVar2.g = fVar;
        bVar.start();
        cVar.start();
        aVar2.start();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            bVar.join();
            cVar.join();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            aVar2.join();
            String.format("编解码:%dms,音频:%dms", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            mediaMuxer.release();
            mediaExtractor.release();
        } catch (Exception unused2) {
        }
        Exception exc = cVar.e;
        if (exc != null) {
            throw exc;
        }
        Exception exc2 = bVar.d;
        if (exc2 != null) {
            throw exc2;
        }
        Exception exc3 = aVar2.b;
        if (exc3 != null) {
            throw exc3;
        }
    }
}
