package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.usecase.AISkuSelectHelper;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"<anonymous>", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;", "a", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "b", InitSecurityBridge.BLANK_STRING, "isSPUProduct", InitSecurityBridge.BLANK_STRING, "invoke", "([Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;Ljava/util/List;Ljava/lang/Boolean;)Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUInfo;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$selectSKU$1 extends Lambda implements kv1.q<GalaxySKUPropertyValue[], List<? extends GalaxySKUInfo>, Boolean, GalaxySKUInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ n0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuMainScreenViewModel$selectSKU$1(n0 n0Var) {
        super(3);
        this.this$0 = n0Var;
    }

    @Nullable
    public final GalaxySKUInfo invoke(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, @Nullable List<GalaxySKUInfo> list, @Nullable final Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245824044")) {
            return (GalaxySKUInfo) iSurgeon.surgeon$dispatch("245824044", new Object[]{this, galaxySKUPropertyValueArr, list, bool});
        }
        final n0 n0Var = this.this$0;
        return (GalaxySKUInfo) zk.a.a(new kv1.p<GalaxySKUPropertyValue[], List<? extends GalaxySKUInfo>, GalaxySKUInfo>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuMainScreenViewModel$selectSKU$1.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Nullable
            public final GalaxySKUInfo invoke(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2, @NotNull List<GalaxySKUInfo> list2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1283611698")) {
                    return (GalaxySKUInfo) iSurgeon2.surgeon$dispatch("-1283611698", new Object[]{this, galaxySKUPropertyValueArr2, list2});
                }
                kotlin.jvm.internal.i.f(galaxySKUPropertyValueArr2, "_selectedArray");
                kotlin.jvm.internal.i.f(list2, "skuInfoList");
                AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                if (!aISkuSelectHelper.h(galaxySKUPropertyValueArr2)) {
                    return null;
                }
                GalaxySKUInfo galaxySKUInfoD = aISkuSelectHelper.d(galaxySKUPropertyValueArr2, list2, bool);
                n0Var.S0(galaxySKUInfoD);
                n0Var.P0(galaxySKUInfoD != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfoD) : null);
                n0Var.O0(galaxySKUPropertyValueArr2);
                return galaxySKUInfoD;
            }
        }, galaxySKUPropertyValueArr, list);
    }
}
