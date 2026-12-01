package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B>\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJD\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00022!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizontal/AISkuUSSKUPropertiesHorizontalContainerV2;", "Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizontal/AISkuSkuPropertiesContainer;", "Landroid/content/Context;", "ctx", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "toggleState", "Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", "skuCustomParam", "<init>", "(Landroid/content/Context;Lkv1/l;Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;)V", "context", "selectChange", InitSecurityBridge.BLANK_STRING, "defaultCountry", "Lm70/c;", "createView", "(Landroid/content/Context;Lkv1/l;Ljava/lang/String;)Lm70/c;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuUSSKUPropertiesHorizontalContainerV2 extends AISkuSkuPropertiesContainer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final AISkuCustomParam e;

    public /* synthetic */ AISkuUSSKUPropertiesHorizontalContainerV2(Context context, l lVar, AISkuCustomParam aISkuCustomParam, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, (i & 4) != 0 ? null : aISkuCustomParam);
    }

    @Override // com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSkuPropertiesContainer
    @NotNull
    public m70.c createView(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> selectChange, @Nullable String defaultCountry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221693396")) {
            return (m70.c) iSurgeon.surgeon$dispatch("221693396", new Object[]{this, context, selectChange, defaultCountry});
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(selectChange, "selectChange");
        return new AISkuUSSKUPropertyValuesViewV2(context, selectChange, false, this.e, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuUSSKUPropertiesHorizontalContainerV2(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @Nullable AISkuCustomParam aISkuCustomParam) {
        super(context, lVar, null, false, 12, null);
        kotlin.jvm.internal.i.f(context, "ctx");
        kotlin.jvm.internal.i.f(lVar, "toggleState");
        this.e = aISkuCustomParam;
    }
}
