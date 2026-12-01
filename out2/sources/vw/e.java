package vw;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();
    public static final boolean b = Log.isLoggable("HomeFlowLog", 2);
    public static final boolean c = Log.isLoggable("storeHomeFlowLog", 2);
    public static final boolean d = Log.isLoggable("enableHomeCDN", 2);
    public static final boolean e = !Log.isLoggable("disableHomeSnapshot", 2);
    public static final boolean f = Log.isLoggable("enableSnapshotOnly", 2);
    public static final boolean g = Log.isLoggable("enableHomeFpsOpt", 2);

    @NotNull
    public static final ArrayList<String> h = new ArrayList<>();

    @NotNull
    public final ArrayList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "153233525") ? (ArrayList) iSurgeon.surgeon$dispatch("153233525", new Object[]{this}) : h;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404789172") ? ((Boolean) iSurgeon.surgeon$dispatch("-404789172", new Object[]{this})).booleanValue() : d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-751997905") ? ((Boolean) iSurgeon.surgeon$dispatch("-751997905", new Object[]{this})).booleanValue() : g;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-368658123") ? ((Boolean) iSurgeon.surgeon$dispatch("-368658123", new Object[]{this})).booleanValue() : e;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "787727337") ? ((Boolean) iSurgeon.surgeon$dispatch("787727337", new Object[]{this})).booleanValue() : f;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-310209889") ? ((Boolean) iSurgeon.surgeon$dispatch("-310209889", new Object[]{this})).booleanValue() : b;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942188103") ? ((Boolean) iSurgeon.surgeon$dispatch("-1942188103", new Object[]{this})).booleanValue() : c;
    }
}
