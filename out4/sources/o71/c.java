package o71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564189208")) {
            iSurgeon.surgeon$dispatch("-1564189208", new Object[]{str, str2});
        } else {
            l.a("AEGTraffic::".concat(str), str2, new Object[0]);
        }
    }

    @JvmStatic
    public static final void b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102609209")) {
            iSurgeon.surgeon$dispatch("-102609209", new Object[]{str, str2});
        } else {
            l.c("AEGTraffic::".concat(str), str2, new Object[0]);
        }
    }

    @JvmStatic
    public static final void c(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448743491")) {
            iSurgeon.surgeon$dispatch("1448743491", new Object[]{str, str2});
        } else {
            l.e("AEGTraffic::".concat(str), str2, new Object[0]);
        }
    }
}
