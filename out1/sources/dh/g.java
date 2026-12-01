package dh;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644066240")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1644066240", new Object[0]);
        }
        sf.a.a("GlobalGabManager", "getAllGlobalParams,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put("enable_global_gab", String.valueOf(xf.b.a("enable_global_gab")));
            map.put("push_ring", xf.b.e("push_ring", "none"));
            map.put("renew", xf.b.e("renew", CodeInputView.EMPTY_TEXT));
            return map;
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA != null) {
                aj1.j.f("Page_Push", "getAllGabParams_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, thA.getMessage())));
            }
            return map;
        }
    }

    @JvmStatic
    public static final void b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131181089")) {
            iSurgeon.surgeon$dispatch("131181089", new Object[0]);
            return;
        }
        if (com.aliexpress.service.utils.u.a(com.aidc.immortal.a.f6247a)) {
            sf.a.a("GlobalGabManager", "GlobalGabManager initialize");
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1635325341")) {
                    iSurgeon2.surgeon$dispatch("-1635325341", new Object[]{Boolean.TRUE});
                } else {
                    xf.b.f("enable_global_gab", true);
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isSuccess-impl(obj)) {
                if (c()) {
                    q.f12942a.b();
                    b.f12922a.c();
                }
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                aj1.j.f("Page_Push", "GlobalGabManager_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage())));
            }
        }
    }

    @JvmStatic
    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240023397") ? ((Boolean) iSurgeon.surgeon$dispatch("1240023397", new Object[0])).booleanValue() : xf.b.a("enable_global_gab");
    }
}
