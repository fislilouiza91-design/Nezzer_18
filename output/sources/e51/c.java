package e51;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f51930a = new c();

    @JvmStatic
    public static final boolean a() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74486989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-74486989", new Object[0])).booleanValue();
        }
        if (b.d()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1615855996")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1615855996", new Object[]{f51930a})).booleanValue();
            } else {
                zBooleanValue = Build.VERSION.SDK_INT < 30;
            }
            if (zBooleanValue) {
                return false;
            }
        }
        return true;
    }
}
