package wf;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import ng1.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f16803a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f16804b;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705802786")) {
            iSurgeon.surgeon$dispatch("-1705802786", new Object[]{str, map});
        } else {
            f16803a.c(map);
        }
    }

    @JvmStatic
    public static final int b(int i10, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965895620")) {
            return ((Integer) iSurgeon.surgeon$dispatch("965895620", new Object[]{str, Integer.valueOf(i10)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String strD = InstrumentAPI.support(iSurgeon2, "710677708") ? (String) iSurgeon2.surgeon$dispatch("710677708", new Object[]{f16803a, str, CodeInputView.EMPTY_TEXT}) : xf.a.d(str);
        if (!TextUtils.isEmpty(strD)) {
            if (strD == null) {
                return 0;
            }
            try {
                return Integer.parseInt(strD);
            } catch (Exception e10) {
                i.a("PushOrangeManager_getIntValue", e10);
                e10.printStackTrace();
            }
        }
        return i10;
    }

    @JvmStatic
    public static final void d(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540441694")) {
            iSurgeon.surgeon$dispatch("540441694", new Object[]{application});
            return;
        }
        sf.a.a("push_flow_push_orange_manager", " initChannelOrangeConfig ");
        if (application == null || !kg.a.a()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-410990753")) {
            iSurgeon2.surgeon$dispatch("-410990753", new Object[0]);
        } else if (f16804b) {
            sf.a.a("push_flow_push_orange_manager", " registerOrangeConfigChanged success");
            f16803a.c(zg0.a.c("push_config", new n()));
            f16804b = true;
        }
    }

    public final void c(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074403301")) {
            iSurgeon.surgeon$dispatch("2074403301", new Object[]{this, map});
            return;
        }
        sf.a.a("push_flow_push_orange_manager", kotlin.jvm.internal.i.l(map, " channel push orange data = : "));
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            xf.a.g(entry.getKey(), entry.getValue());
            sf.a.a("push_flow_push_orange_manager", " orange config " + entry.getKey() + " = " + entry.getValue());
        }
    }
}
