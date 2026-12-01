package a50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6711049")) {
            iSurgeon.surgeon$dispatch("-6711049", new Object[]{"VideoProcessor", str, objArr});
        }
    }

    public static void b(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429207162")) {
            iSurgeon.surgeon$dispatch("-1429207162", new Object[]{exc});
        }
    }

    public static void c(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588921528")) {
            iSurgeon.surgeon$dispatch("588921528", new Object[]{str, objArr});
        }
    }

    public static void d(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94200918")) {
            iSurgeon.surgeon$dispatch("94200918", new Object[]{"VideoProcessor", "outWidth, outHeight, bitrate must be set at least one, or autoCalculateCompressedParams and expectedWidth, expectedHeight, expectedBitrate must be set at least one", objArr});
        }
    }

    public static void e(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436214972")) {
            iSurgeon.surgeon$dispatch("1436214972", new Object[]{str, objArr});
        }
    }

    public static void f(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106774730")) {
            iSurgeon.surgeon$dispatch("106774730", new Object[]{str, objArr});
        }
    }
}
