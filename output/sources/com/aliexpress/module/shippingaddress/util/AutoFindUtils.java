package com.aliexpress.module.shippingaddress.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class AutoFindUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f36306b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Object f36305a = f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<AutoFindUtils>() { // from class: com.aliexpress.module.shippingaddress.util.AutoFindUtils$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final AutoFindUtils invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1170205049") ? (AutoFindUtils) iSurgeon.surgeon$dispatch("-1170205049", new Object[]{this}) : new AutoFindUtils();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @NotNull
        public final AutoFindUtils a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1519993297") ? (AutoFindUtils) iSurgeon.surgeon$dispatch("1519993297", new Object[]{this}) : (AutoFindUtils) AutoFindUtils.f36305a.getValue();
        }
    }

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702642982")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-702642982", new Object[]{this, str})).booleanValue();
        }
        return "address_association_tr".equals(str) || "address_association_es".equals(str);
    }
}
