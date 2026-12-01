package a50;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static float a(y40.d dVar) throws IOException {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116429850")) {
            return ((Float) iSurgeon.surgeon$dispatch("2116429850", new Object[]{dVar})).floatValue();
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        dVar.a(mediaExtractor);
        mediaExtractor.selectTrack(c(mediaExtractor, false));
        long j = 0;
        while (true) {
            long sampleTime = mediaExtractor.getSampleTime();
            if (sampleTime < 0) {
                mediaExtractor.release();
                return i / ((j / 1000.0f) / 1000.0f);
            }
            i++;
            mediaExtractor.advance();
            j = sampleTime;
        }
    }

    public static int b(y40.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722045037")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-722045037", new Object[]{dVar})).intValue();
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            dVar.a(mediaExtractor);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(c(mediaExtractor, false));
            return trackFormat.containsKey("frame-rate") ? trackFormat.getInteger("frame-rate") : -1;
        } catch (IOException e) {
            c.b(e);
            return -1;
        } finally {
            mediaExtractor.release();
        }
    }

    public static int c(MediaExtractor mediaExtractor, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1966390828")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1966390828", new Object[]{mediaExtractor, Boolean.valueOf(z)})).intValue();
        }
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (z) {
                if (string.startsWith("audio/")) {
                    return i;
                }
            } else {
                if (string.startsWith("video/")) {
                    return i;
                }
            }
        }
        return -5;
    }

    public static boolean d(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412110742")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-412110742", new Object[]{mediaCodec, "video/avc", mediaFormat, 8, 512})).booleanValue();
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodec.getCodecInfo().getCapabilitiesForType("video/avc").profileLevels;
        if (codecProfileLevelArr != null) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 8 && codecProfileLevel.level == 512) {
                    mediaFormat.setInteger("profile", 8);
                    mediaFormat.setInteger("level", 512);
                    return true;
                }
            }
        }
        return false;
    }
}
