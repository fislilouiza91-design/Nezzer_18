package e51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196436859")) {
            iSurgeon.surgeon$dispatch("-1196436859", new Object[]{str, str2});
        } else {
            if (str2 == null) {
                return;
            }
            l.a(i.l(str, "AEWidget:"), str, str2);
        }
    }

    @JvmStatic
    public static final void b(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265143140")) {
            iSurgeon.surgeon$dispatch("265143140", new Object[]{str, str2});
        } else {
            if (str2 == null) {
                return;
            }
            l.c(i.l(str, "AEWidget:"), str, str2);
        }
    }

    @JvmStatic
    public static final void c(@NotNull String tag, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816495840")) {
            iSurgeon.surgeon$dispatch("1816495840", new Object[]{tag, str});
            return;
        }
        i.f(tag, "tag");
        if (str == null) {
            return;
        }
        l.e(i.l(tag, "AEWidget:"), tag, str);
    }
}
