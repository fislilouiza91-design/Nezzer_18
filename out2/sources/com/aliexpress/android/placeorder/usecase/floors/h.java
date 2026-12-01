package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PageConfig;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g a;

    public h(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        this.a = gVar;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483367056")) {
            return (String) iSurgeon.surgeon$dispatch("-1483367056", new Object[]{this});
        }
        PageConfig.LimitInfo limitInfo = this.a.c().getLimitInfo();
        if (limitInfo != null) {
            return limitInfo.getLimitToast();
        }
        return null;
    }

    public final boolean b(@Nullable String str) {
        Integer renderLimit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432449001")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1432449001", new Object[]{this, str})).booleanValue();
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.a;
        PageConfig.LimitInfo limitInfo = gVar.c().getLimitInfo();
        if (limitInfo == null || (renderLimit = limitInfo.getRenderLimit()) == null || renderLimit.intValue() != 1 || !kotlin.jvm.internal.i.a(limitInfo.getGroupTag(), str) || str == null) {
            return false;
        }
        String strConcat = "limitDialogShown_".concat(str);
        Object obj = gVar.a().A().get(strConcat);
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.i.a(obj, bool)) {
            return false;
        }
        gVar.a().A().put(strConcat, bool);
        return true;
    }

    @NotNull
    public final d80.c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210174194")) {
            return (d80.c) iSurgeon.surgeon$dispatch("-1210174194", new Object[]{this});
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.a;
        PageConfig.LimitInfo limitInfo = gVar.c().getLimitInfo();
        if (limitInfo == null) {
            return d80.c.b.a;
        }
        Integer placeLimit = limitInfo.getPlaceLimit();
        if (placeLimit == null || placeLimit.intValue() != 1) {
            return d80.c.b.a;
        }
        if (limitInfo.getGroupTag() != null && !kotlin.jvm.internal.i.a(limitInfo.getGroupTag(), "line_group")) {
            return d80.c.b.a;
        }
        String limitToast = limitInfo.getLimitToast();
        if (limitToast != null && !w.E(limitToast)) {
            gVar.b().a(new e80.a.m(limitToast));
        }
        return new d80.c.a("ITEM_COUNT_LIMIT_CLIENT");
    }
}
