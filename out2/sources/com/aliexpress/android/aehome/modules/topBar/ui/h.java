package com.aliexpress.android.aehome.modules.topBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TopBarModule a;

    public h(TopBarModule topBarModule) {
        this.a = topBarModule;
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256879149")) {
            return (z0.c) iSurgeon.surgeon$dispatch("256879149", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i != 3005) {
            return null;
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(TopBarModule.u(this.a, o.p(0, objArr))));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null && vw.e.a.f()) {
            System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("[TopBarModule] pig WVEvent parse threw: "), new StringBuilder("HomeFlowLog_New: ")));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (((Boolean) obj).booleanValue()) {
            return new z0.c(true);
        }
        return null;
    }
}
