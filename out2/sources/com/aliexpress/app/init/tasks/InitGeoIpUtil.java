package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitGeoIpUtil;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitGeoIpUtil extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String AE_U_P_S_KEY = "ae_u_p_s";

    @NotNull
    public static final String TAG = "GeoIpUtil";

    @NotNull
    public static final String UPS_D = "ups_d";

    public static final class b implements vg0.d.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1464311891")) {
                iSurgeon.surgeon$dispatch("-1464311891", new Object[]{this, Boolean.valueOf(z)});
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1760322800")) {
                iSurgeon.surgeon$dispatch("-1760322800", new Object[]{this});
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1577379349")) {
                iSurgeon.surgeon$dispatch("1577379349", new Object[]{this});
            } else {
                if (!vg0.d.i().n() || vg0.d.i().f() < 0 || TextUtils.isEmpty(vg0.d.i().j())) {
                    return;
                }
                UTAnalytics.getInstance().updateSessionProperties(i0.i(new Pair[]{new Pair(InitGeoIpUtil.AE_U_P_S_KEY, String.valueOf(vg0.d.i().f())), new Pair(InitGeoIpUtil.UPS_D, vg0.d.i().j().toString())}));
            }
        }
    }

    public InitGeoIpUtil() {
        super(TAG);
        shouldRunImmediately(true);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820727963")) {
            iSurgeon.surgeon$dispatch("1820727963", new Object[]{this, app, params});
        } else {
            vg0.d.i().m();
            vg0.d.i().u(new b());
        }
    }
}
