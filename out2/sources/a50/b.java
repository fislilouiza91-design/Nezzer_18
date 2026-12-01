package a50;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(a.c(11, map, a.c(10, map, a.c(9, map, a.c(8, map, a.c(7, map, a.c(6, map, a.c(5, map, a.c(4, map, a.c(3, map, a.c(2, map, a.c(1, map, a.c(0, map, 96000, 88200), 64000), 48000), 44100), 32000), 24000), 22050), 16000), 12000), 11025), 8000), 7350), 12);
    }

    public static void a(MediaFormat mediaFormat, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456105833")) {
            iSurgeon.surgeon$dispatch("-456105833", new Object[]{mediaFormat, 2, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        HashMap map = a;
        int iIntValue = map.containsKey(Integer.valueOf(i)) ? ((Integer) map.get(Integer.valueOf(i))).intValue() : 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.put(0, (byte) ((iIntValue >> 1) | 16));
        byteBufferAllocate.put(1, (byte) ((i2 << 3) | ((iIntValue & 1) << 7)));
        mediaFormat.setByteBuffer("csd-0", byteBufferAllocate);
    }

    public static int b(MediaFormat mediaFormat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71530712")) {
            return ((Integer) iSurgeon.surgeon$dispatch("71530712", new Object[]{mediaFormat})).intValue();
        }
        if (mediaFormat.containsKey("bitrate")) {
            return mediaFormat.getInteger("bitrate");
        }
        return 192000;
    }

    public static int c(MediaFormat mediaFormat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345659728")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1345659728", new Object[]{mediaFormat})).intValue();
        }
        return mediaFormat.containsKey("max-input-size") ? mediaFormat.getInteger("max-input-size") : SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED;
    }

    public static void d(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, int i, Long l, Long l2, z40.a aVar) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211886842")) {
            ((Long) iSurgeon.surgeon$dispatch("1211886842", new Object[]{mediaExtractor, mediaMuxer, Integer.valueOf(i), l, l2, aVar})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1281591292")) {
            ((Long) iSurgeon2.surgeon$dispatch("-1281591292", new Object[]{mediaExtractor, mediaMuxer, Integer.valueOf(i), l, l2, 0L, aVar})).getClass();
            return;
        }
        int iC = i.c(mediaExtractor, true);
        mediaExtractor.selectTrack(iC);
        Long l3 = l == null ? 0L : l;
        mediaExtractor.seekTo(l3.longValue(), 2);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iC);
        long j = trackFormat.getLong("durationUs");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(trackFormat.getInteger("max-input-size"));
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            long sampleTime = mediaExtractor.getSampleTime();
            if (sampleTime == -1) {
                return;
            }
            if (sampleTime < l3.longValue()) {
                mediaExtractor.advance();
            } else {
                if (l2 != null && sampleTime > l2.longValue()) {
                    return;
                }
                bufferInfo.presentationTimeUs = sampleTime - l3.longValue();
                bufferInfo.flags = mediaExtractor.getSampleFlags();
                int sampleData = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                bufferInfo.size = sampleData;
                if (sampleData < 0) {
                    return;
                }
                c.e("writeAudioSampleData,time:" + (bufferInfo.presentationTimeUs / 1000.0f), new Object[0]);
                mediaMuxer.writeSampleData(i, byteBufferAllocateDirect, bufferInfo);
                float fLongValue = (sampleTime - l3.longValue()) / (l2 == null ? j : l2.longValue() - l3.longValue());
                if (fLongValue < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    fLongValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                }
                if (fLongValue > 1.0f) {
                    fLongValue = 1.0f;
                }
                aVar.c(fLongValue);
                mediaExtractor.advance();
            }
        }
    }
}
