package pb0;

import android.content.Context;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import i4.e;
import ke.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f65581a;

    @Nullable
    public static Context a(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398298174")) {
            return (Context) iSurgeon.surgeon$dispatch("1398298174", new Object[]{aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return null;
        }
        return aHERuntimeContext.q() instanceof e ? ((e) aHERuntimeContext.q()).a() : aHERuntimeContext.q();
    }

    @Nullable
    public static Context b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296786705")) {
            return (Context) iSurgeon.surgeon$dispatch("1296786705", new Object[]{context});
        }
        if (context == null) {
            return null;
        }
        return context instanceof e ? ((e) context).a() : context;
    }

    @Nullable
    public static f c(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072964309")) {
            return (f) iSurgeon.surgeon$dispatch("-1072964309", new Object[]{aHERuntimeContext});
        }
        Object objA = a(aHERuntimeContext);
        if (objA instanceof f) {
            return (f) objA;
        }
        return null;
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952177368")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("952177368", new Object[0])).booleanValue();
        }
        int i12 = f65581a;
        if (i12 >= 3) {
            return false;
        }
        f65581a = i12 + 1;
        return true;
    }
}
