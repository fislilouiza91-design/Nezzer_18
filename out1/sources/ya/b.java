package ya;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f17287a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static Boolean f17288b;

    @JvmStatic
    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640550814")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1640550814", new Object[0])).booleanValue();
        }
        return true;
    }

    @JvmStatic
    public static final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876516922")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("876516922", new Object[0])).booleanValue();
        }
        return true;
    }

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927114158")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1927114158", new Object[]{this, str})).booleanValue();
        }
        return true;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250023378")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-250023378", new Object[]{this})).booleanValue();
        }
        if (f17288b == null) {
            f17288b = Boolean.valueOf(za.a.f17434a.d("enable_search_update_sversion", true));
        }
        Boolean bool = f17288b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
