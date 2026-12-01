package vw;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f71779a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f71780b = Log.isLoggable("HomeFlowLog", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f71781c = Log.isLoggable("storeHomeFlowLog", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f71782d = Log.isLoggable("enableHomeCDN", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f71783e = !Log.isLoggable("disableHomeSnapshot", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f71784f = Log.isLoggable("enableSnapshotOnly", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f71785g = Log.isLoggable("enableHomeFpsOpt", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final ArrayList<String> f71786h = new ArrayList<>();

    @NotNull
    public final ArrayList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "153233525") ? (ArrayList) iSurgeon.surgeon$dispatch("153233525", new Object[]{this}) : f71786h;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404789172") ? ((Boolean) iSurgeon.surgeon$dispatch("-404789172", new Object[]{this})).booleanValue() : f71782d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-751997905") ? ((Boolean) iSurgeon.surgeon$dispatch("-751997905", new Object[]{this})).booleanValue() : f71785g;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-368658123") ? ((Boolean) iSurgeon.surgeon$dispatch("-368658123", new Object[]{this})).booleanValue() : f71783e;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "787727337") ? ((Boolean) iSurgeon.surgeon$dispatch("787727337", new Object[]{this})).booleanValue() : f71784f;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-310209889") ? ((Boolean) iSurgeon.surgeon$dispatch("-310209889", new Object[]{this})).booleanValue() : f71780b;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942188103") ? ((Boolean) iSurgeon.surgeon$dispatch("-1942188103", new Object[]{this})).booleanValue() : f71781c;
    }
}
