package oc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.config.EnvConfig;
import com.aliexpress.service.utils.u;
import com.taobao.android.job.core.task.Task;
import dh0.p;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f15058a = new a();

    public final synchronized void a() {
        EnvConfig envConfigH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99011848")) {
            iSurgeon.surgeon$dispatch("99011848", new Object[]{this});
            return;
        }
        if (!com.alibaba.aliexpress.gundam.init.b.j()) {
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            if (aEApp == null) {
                return;
            }
            if (p.h()) {
                tr0.a.b bVar = tr0.a.a;
                Task taskZ = bVar.z("SecurityManager");
                if (taskZ != null) {
                }
                Task taskZ2 = bVar.z("InitNetworkSDK");
                if (taskZ2 != null) {
                }
                Task taskZ3 = bVar.z("InitNetworkCombine");
                if (taskZ3 != null) {
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1113825115")) {
                envConfigH = (EnvConfig) iSurgeon2.surgeon$dispatch("1113825115", new Object[]{this});
            } else {
                envConfigH = k.d(za0.g.class).h();
                i.e(envConfigH, "runtimeEnv.envConfig");
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            com.alibaba.aliexpress.gundam.init.b.f(aEApp, envConfigH, InstrumentAPI.support(iSurgeon3, "-1365759052") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1365759052", new Object[]{this})).booleanValue() : k.d(za0.g.class).v(), u.a(aEApp));
        }
    }
}
