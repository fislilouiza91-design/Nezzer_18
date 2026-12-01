package r3;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.util.ALog;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f15571a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f15572b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SessionCenter.a f15573c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f15574d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f15575e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile String f15576f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile int f15577g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile ArrayList f15578h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f15579i = false;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892098452")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1892098452", new Object[0])).intValue();
        }
        if (f15571a > 0 && System.currentTimeMillis() - f15572b > 0) {
            f15572b = 0L;
            f15571a = 0;
        }
        return f15571a;
    }

    public static synchronized Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180437348")) {
            return (Map) iSurgeon.surgeon$dispatch("1180437348", new Object[0]);
        }
        return Collections.EMPTY_MAP;
    }

    public static h c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-965980396") ? (h) iSurgeon.surgeon$dispatch("-965980396", new Object[0]) : f15573c;
    }

    public static boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004308792")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1004308792", new Object[]{str})).booleanValue();
        }
        if (f15577g != 0 && f15578h != null && !f15578h.isEmpty() && !TextUtils.isEmpty(str)) {
            if (f15577g == 1) {
                return f15578h.contains(str);
            }
            if (f15577g == 2) {
                return !f15578h.contains(str);
            }
        }
        return true;
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354431481")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1354431481", new Object[0])).booleanValue();
        }
        return true;
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "608896938") ? ((Boolean) iSurgeon.surgeon$dispatch("608896938", new Object[0])).booleanValue() : f15579i;
    }

    public static void g(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437657552")) {
            iSurgeon.surgeon$dispatch("1437657552", new Object[]{str, str2, str3});
            return;
        }
        f15575e = str;
        f15576f = str2;
        f15574d = str3;
    }

    public static void h(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422889002")) {
            iSurgeon.surgeon$dispatch("-422889002", new Object[]{context});
        }
    }

    public static void i(int i10, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870119027")) {
            iSurgeon.surgeon$dispatch("1870119027", new Object[]{Integer.valueOf(i10), arrayList});
            return;
        }
        if ((i10 != 1 && i10 != 2) || arrayList.isEmpty()) {
            f15577g = 0;
            ALog.e("awcn.AmdcRuntimeInfo", "[setControlMode]", null, "mode", Integer.valueOf(f15577g));
        } else {
            f15577g = i10;
            f15578h = new ArrayList(arrayList);
            ALog.e("awcn.AmdcRuntimeInfo", "[setControlMode]", null, "mode", Integer.valueOf(f15577g), VerifyEntryActivity.SCENE_LIST, f15578h);
        }
    }

    public static void j(SessionCenter.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734557026")) {
            iSurgeon.surgeon$dispatch("1734557026", new Object[]{aVar});
        } else {
            f15573c = aVar;
        }
    }

    public static void k(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294316794")) {
            iSurgeon.surgeon$dispatch("1294316794", new Object[]{Boolean.valueOf(z10)});
        } else {
            f15579i = z10;
        }
    }

    public static void l(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813263076")) {
            iSurgeon.surgeon$dispatch("813263076", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        ALog.f("awcn.AmdcRuntimeInfo", "set amdc limit", null, "level", Integer.valueOf(i10), Log.FIELD_NAME_TIME, Integer.valueOf(i11));
        if (i10 < 0 || i10 > 3) {
            return;
        }
        f15571a = i10;
        f15572b = (((long) i11) * 1000) + System.currentTimeMillis();
    }
}
