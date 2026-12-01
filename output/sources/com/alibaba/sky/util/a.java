package com.alibaba.sky.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0144a f14899a = new C0144a();

    /* JADX INFO: renamed from: com.alibaba.sky.util.a$a, reason: collision with other inner class name */
    public static final class C0144a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1934088130")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1934088130", new Object[]{this})).booleanValue();
            }
            IAppConfig iAppConfigA = y51.c.b().a();
            if (iAppConfigA != null) {
                return iAppConfigA.isDebug();
            }
            return false;
        }
    }

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "925738806") ? ((Boolean) iSurgeon.surgeon$dispatch("925738806", new Object[0])).booleanValue() : f14899a.a();
    }
}
