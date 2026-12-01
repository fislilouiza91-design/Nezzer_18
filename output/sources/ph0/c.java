package ph0;

import android.app.Application;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f65718b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f65719c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f65720d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f65721e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f65722f = 10485760;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f65723g = 1000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f65724h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f65725i = Log.isLoggable("DISK_OPT_LOG", 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f65726j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f65727k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static c f65728l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f65729a;

    public static Long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1284688638") ? (Long) iSurgeon.surgeon$dispatch("-1284688638", new Object[0]) : Long.valueOf(sh0.c.f68229b * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    public static c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-658232246") ? (c) iSurgeon.surgeon$dispatch("-658232246", new Object[0]) : f65728l;
    }

    public static Long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-496824404") ? (Long) iSurgeon.surgeon$dispatch("-496824404", new Object[0]) : Long.valueOf(h.f68244h * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    public static void f(Application application, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944632910")) {
        } else if (f65728l == null) {
            c cVar = new c();
            cVar.f65729a = bVar;
            f65728l = cVar;
        }
    }

    @Deprecated
    public final synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010881503")) {
            iSurgeon.surgeon$dispatch("-1010881503", new Object[]{this});
        }
    }

    public final b d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766697885") ? (b) iSurgeon.surgeon$dispatch("766697885", new Object[]{this}) : this.f65729a;
    }
}
