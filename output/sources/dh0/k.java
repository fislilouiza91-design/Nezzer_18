package dh0;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f51329a = new LinkedHashMap();

    @JvmStatic
    public static final int a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436941577")) {
            return ((Integer) iSurgeon.surgeon$dispatch("436941577", new Object[]{str})).intValue();
        }
        Integer num = (Integer) f51329a.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @JvmStatic
    public static final boolean b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477661195")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1477661195", new Object[]{str})).booleanValue();
        }
        return a(str) > 0 || "com.alibaba.aliexpresshd.home.ui.MainActivity".equalsIgnoreCase(str);
    }

    @JvmStatic
    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831153662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-831153662", new Object[0])).booleanValue();
        }
        if (Build.VERSION.SDK_INT <= 33) {
            return false;
        }
        return b.f51314b.d();
    }
}
