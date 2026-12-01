package z40;

import a50.h;
import a50.i;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final AEApp a;
        public y40.d b;
        public String c;

        @Nullable
        public Integer d;

        @Nullable
        public Integer e;

        @Nullable
        public Integer f;

        @Nullable
        public Integer g;

        @Nullable
        public y40.c h;

        public a(AEApp aEApp) {
            this.a = aEApp;
        }

        public final a a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-237967303") ? (a) iSurgeon.surgeon$dispatch("-237967303", new Object[]{this, Boolean.valueOf(z)}) : this;
        }

        public final a b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1841441893")) {
                return (a) iSurgeon.surgeon$dispatch("-1841441893", new Object[]{this, Integer.valueOf(i)});
            }
            this.f = Integer.valueOf(i);
            return this;
        }

        public final a c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1697073945")) {
                return (a) iSurgeon.surgeon$dispatch("-1697073945", new Object[]{this, str});
            }
            y40.d dVar = new y40.d();
            dVar.a = str;
            this.b = dVar;
            return this;
        }

        public final a d(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "992216755")) {
                return (a) iSurgeon.surgeon$dispatch("992216755", new Object[]{this, Integer.valueOf(i)});
            }
            this.e = Integer.valueOf(i);
            return this;
        }

        public final a e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2005156854")) {
                return (a) iSurgeon.surgeon$dispatch("2005156854", new Object[]{this, Integer.valueOf(i)});
            }
            this.d = Integer.valueOf(i);
            return this;
        }

        public final a f(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2025915656")) {
                return (a) iSurgeon.surgeon$dispatch("-2025915656", new Object[]{this, str});
            }
            this.c = str;
            return this;
        }

        public final void g() throws Exception {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "937635431")) {
                ((Boolean) iSurgeon.surgeon$dispatch("937635431", new Object[]{this})).getClass();
            } else {
                d.b(this.a, this);
            }
        }

        public final a h(y40.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1494174775")) {
                return (a) iSurgeon.surgeon$dispatch("-1494174775", new Object[]{this, cVar});
            }
            this.h = cVar;
            return this;
        }

        public final boolean i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1808665141")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1808665141", new Object[]{this})).booleanValue();
            }
            return false;
        }

        public final boolean j() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1893938887")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1893938887", new Object[]{this})).booleanValue();
            }
            return (this.d == null && this.e == null && this.f == null) ? false : true;
        }
    }

    public static int a(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053441826")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2053441826", new Object[]{mediaMetadataRetriever, Integer.valueOf(i), 0})).intValue();
        }
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (!TextUtils.isEmpty(strExtractMetadata)) {
            try {
                return Integer.parseInt(strExtractMetadata);
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x017b A[RETURN] */
    public static boolean b(@NonNull AEApp aEApp, @NonNull a aVar) throws Exception {
        long jLongValue;
        int i;
        int iAddTrack;
        int i2;
        int i3;
        boolean zBooleanValue;
        float f;
        float f2;
        float f3;
        int i4;
        int i5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494369845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("494369845", new Object[]{aEApp, aVar})).booleanValue();
        }
        boolean zI = aVar.i();
        if (!zI && !aVar.j()) {
            a50.c.d(new Object[0]);
            return false;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        aVar.b.b(mediaMetadataRetriever);
        int iA = a(mediaMetadataRetriever, 18);
        int iA2 = a(mediaMetadataRetriever, 19);
        int iA3 = a(mediaMetadataRetriever, 24);
        int iA4 = a(mediaMetadataRetriever, 20);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-360235925")) {
            jLongValue = ((Long) iSurgeon2.surgeon$dispatch("-360235925", new Object[]{mediaMetadataRetriever, 9, 0L})).longValue();
        } else {
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (TextUtils.isEmpty(strExtractMetadata)) {
                jLongValue = 0;
            } else {
                try {
                    jLongValue = Long.parseLong(strExtractMetadata);
                } catch (NumberFormatException unused) {
                    jLongValue = 0;
                }
            }
        }
        mediaMetadataRetriever.release();
        if (zI) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-898424546")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-898424546", new Object[]{Integer.valueOf(iA), Integer.valueOf(iA2), Integer.valueOf(iA4), aVar})).booleanValue();
            } else {
                boolean z = iA <= iA2;
                if (z) {
                    i3 = iA;
                    i2 = iA2;
                } else {
                    i2 = iA;
                    i3 = iA2;
                }
                boolean z2 = i3 > Integer.MAX_VALUE || i2 > Integer.MAX_VALUE;
                if (z2 || iA4 > Integer.MAX_VALUE) {
                    if (z2) {
                        if (i3 > Integer.MAX_VALUE) {
                            f = 1.0f;
                            f2 = (i3 * 1.0f) / Integer.MAX_VALUE;
                        } else {
                            f = 1.0f;
                            f2 = 1.0f;
                        }
                        if (i2 > Integer.MAX_VALUE) {
                            i = 1;
                            f3 = (i2 * f) / Integer.MAX_VALUE;
                        } else {
                            i = 1;
                            f3 = 1.0f;
                        }
                        if (f2 > f3) {
                            i5 = (int) (((i2 * Integer.MAX_VALUE) * f) / i3);
                            i4 = Integer.MAX_VALUE;
                        } else {
                            i4 = (int) (((i3 * Integer.MAX_VALUE) * f) / i2);
                            i5 = Integer.MAX_VALUE;
                        }
                        if (z) {
                            int i6 = i4;
                            i4 = i5;
                            i5 = i6;
                        }
                        StringBuilder sbB = androidx.recyclerview.widget.b.b(iA, "originWidth:", iA2, ",originHeight:", ",targetWidth:");
                        sbB.append(i5);
                        sbB.append(",targetHeight:");
                        sbB.append(i4);
                        a50.c.a(sbB.toString(), new Object[0]);
                        aVar.d = Integer.valueOf(i5);
                        aVar.e = Integer.valueOf(i4);
                    } else {
                        i = 1;
                        aVar.d = null;
                        aVar.e = null;
                    }
                    if (iA4 > Integer.MAX_VALUE) {
                        a50.c.a(l.c(iA4, "originBitrate:", ",expectedBitrate:2147483647"), new Object[0]);
                        aVar.f = Integer.MAX_VALUE;
                    } else {
                        aVar.f = null;
                    }
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    return false;
                }
            }
            i = 1;
            if (!zBooleanValue) {
                return false;
            }
        } else {
            i = 1;
        }
        if (aVar.f == null) {
            aVar.f = Integer.valueOf(iA4);
        }
        if (aVar.g == null) {
            aVar.g = Integer.valueOf(i);
        }
        Integer num = aVar.d;
        if (num != null) {
            iA = num.intValue();
        }
        Integer num2 = aVar.e;
        if (num2 != null) {
            iA2 = num2.intValue();
        }
        if (iA % 2 != 0) {
            iA++;
        }
        if (iA2 % 2 != 0) {
            iA2++;
        }
        if (iA3 == 90 || iA3 == 270) {
            int i7 = iA2;
            iA2 = iA;
            iA = i7;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        aVar.b.a(mediaExtractor);
        int iC = i.c(mediaExtractor, false);
        int iC2 = i.c(mediaExtractor, true);
        MediaMuxer mediaMuxer = new MediaMuxer(aVar.c, 0);
        if (iC2 >= 0) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iC2);
            int iB = a50.b.b(trackFormat);
            int integer = trackFormat.getInteger("channel-count");
            int integer2 = trackFormat.getInteger("sample-rate");
            int iC3 = a50.b.c(trackFormat);
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", integer2, integer);
            mediaFormatCreateAudioFormat.setInteger("bitrate", iB);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", iC3);
            a50.b.a(mediaFormatCreateAudioFormat, integer2, integer);
            iAddTrack = mediaMuxer.addTrack(mediaFormatCreateAudioFormat);
        } else {
            iAddTrack = 0;
        }
        mediaExtractor.selectTrack(iC);
        mediaExtractor.seekTo(0L, 0);
        h hVar = new h(aVar.h, jLongValue);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        int iIntValue = aVar.f.intValue();
        int iIntValue2 = aVar.g.intValue();
        c cVar = new c("VideoProcessEncodeThread");
        cVar.b = mediaMuxer;
        cVar.c = atomicBoolean;
        cVar.d = countDownLatch;
        cVar.k = mediaExtractor;
        cVar.f = iIntValue;
        cVar.h = iA2;
        cVar.g = iA;
        cVar.i = iIntValue2;
        cVar.l = iC;
        cVar.j = 24;
        cVar.m = new CountDownLatch(1);
        int iB2 = i.b(aVar.b);
        if (iB2 <= 0) {
            iB2 = (int) Math.ceil(i.a(aVar.b));
        }
        Integer numValueOf = Integer.valueOf(iB2);
        b bVar = new b("VideoProcessDecodeThread");
        bVar.a = mediaExtractor;
        bVar.e = iC;
        bVar.c = atomicBoolean;
        bVar.f = cVar;
        bVar.i = 24;
        bVar.j = numValueOf;
        bVar.k = true;
        y40.d dVar = aVar.b;
        z40.a aVar2 = new z40.a("VideoProcessDecodeThread");
        aVar2.a = dVar;
        aVar2.c = mediaMuxer;
        aVar2.d = iAddTrack;
        aVar2.e = new MediaExtractor();
        aVar2.f = countDownLatch;
        cVar.e(hVar);
        aVar2.d(hVar);
        bVar.start();
        cVar.start();
        aVar2.start();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            bVar.join();
            cVar.join();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            aVar2.join();
            a50.c.f("编解码:" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms,音频:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            mediaMuxer.release();
        } catch (Exception unused2) {
        }
        try {
            mediaExtractor.release();
        } catch (Exception unused3) {
        }
        if (cVar.c() != null) {
            throw cVar.c();
        }
        if (bVar.b() != null) {
            throw bVar.b();
        }
        if (aVar2.b() == null) {
            return true;
        }
        throw aVar2.b();
    }

    public static a c(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "338344163") ? (a) iSurgeon.surgeon$dispatch("338344163", new Object[]{aEApp}) : new a(aEApp);
    }
}
