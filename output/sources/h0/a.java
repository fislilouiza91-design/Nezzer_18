package h0;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import sr.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile m f54273a;

    @Nullable
    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1894158541") ? (b) iSurgeon.surgeon$dispatch("-1894158541", new Object[0]) : f54273a;
    }

    public static void b(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010491585")) {
            iSurgeon.surgeon$dispatch("1010491585", new Object[]{mVar});
        } else {
            f54273a = mVar;
        }
    }
}
