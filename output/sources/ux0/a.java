package ux0;

import br0.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f71126a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static zf1.a f71127b;

    @JvmStatic
    @NotNull
    public static final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1467236430") ? (String) iSurgeon.surgeon$dispatch("1467236430", new Object[0]) : "";
    }

    @JvmStatic
    @Nullable
    public static final zf1.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599875713")) {
            return (zf1.a) iSurgeon.surgeon$dispatch("1599875713", new Object[0]);
        }
        if (f71127b == null) {
            zf1.a aVar = new zf1.a();
            f71127b = aVar;
            aVar.f75346a = true;
            aVar.f75347b = 50;
        }
        return f71127b;
    }

    @JvmStatic
    @NotNull
    public static final f c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565813372") ? (f) iSurgeon.surgeon$dispatch("565813372", new Object[0]) : f71126a;
    }

    @JvmStatic
    public static final boolean d(int i12, int i13, @NotNull byte[] nv21Data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494037850")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("494037850", new Object[]{nv21Data, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
        }
        i.f(nv21Data, "nv21Data");
        int i14 = i12 * i13;
        if (nv21Data.length >= i14 && i14 > 0) {
            long j12 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16 += 16) {
                j12 += (long) (nv21Data[i16] & Draft_75.END_OF_FRAME);
                i15++;
            }
            if (i15 != 0 && j12 / ((long) i15) < 30) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671420884")) {
            iSurgeon.surgeon$dispatch("671420884", new Object[0]);
            return;
        }
        f fVar = f71126a;
        fVar.getClass();
        fVar.f6116a = true;
    }
}
