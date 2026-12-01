package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "it", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AISkuMainScreenViewModel$getCurSelectedSKUPropValueIds$1 extends Lambda implements kv1.l<GalaxySKUPropertyValue, CharSequence> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AISkuMainScreenViewModel$getCurSelectedSKUPropValueIds$1 INSTANCE = new AISkuMainScreenViewModel$getCurSelectedSKUPropValueIds$1();

    public AISkuMainScreenViewModel$getCurSelectedSKUPropValueIds$1() {
        super(1);
    }

    @NotNull
    public final CharSequence invoke(@Nullable GalaxySKUPropertyValue galaxySKUPropertyValue) {
        String propertyValueId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053967914")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("2053967914", new Object[]{this, galaxySKUPropertyValue});
        }
        return (galaxySKUPropertyValue == null || (propertyValueId = galaxySKUPropertyValue.getPropertyValueId()) == null) ? "null" : propertyValueId;
    }
}
