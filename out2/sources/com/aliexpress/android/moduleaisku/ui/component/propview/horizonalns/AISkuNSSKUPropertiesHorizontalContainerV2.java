package com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSkuPropertiesContainer;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B^\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizonalns/AISkuNSSKUPropertiesHorizontalContainerV2;", "Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizontal/AISkuSkuPropertiesContainer;", "Landroid/content/Context;", "ctx", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "toggleState", InitSecurityBridge.BLANK_STRING, "asyncSku", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", "Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", "skuCustomParam", "<init>", "(Landroid/content/Context;Lkv1/l;Lkv1/l;Lcom/aliexpress/android/moduleaisku/util/w;Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;)V", "context", "selectChange", "defaultCountry", "Lm70/c;", "createView", "(Landroid/content/Context;Lkv1/l;Ljava/lang/String;)Lm70/c;", "e", "Lkv1/l;", "getAsyncSku", "()Lkv1/l;", "f", "Lcom/aliexpress/android/moduleaisku/util/w;", "getSkuTracker", "()Lcom/aliexpress/android/moduleaisku/util/w;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuNSSKUPropertiesHorizontalContainerV2 extends AISkuSkuPropertiesContainer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final l<String, kotlin.l> asyncSku;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final w skuTracker;

    @Nullable
    public final AISkuCustomParam g;

    public /* synthetic */ AISkuNSSKUPropertiesHorizontalContainerV2(Context context, l lVar, l lVar2, w wVar, AISkuCustomParam aISkuCustomParam, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, lVar2, (i & 8) != 0 ? null : wVar, (i & 16) != 0 ? null : aISkuCustomParam);
    }

    @Override // com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSkuPropertiesContainer
    @NotNull
    public m70.c createView(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> selectChange, @Nullable String defaultCountry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140560926")) {
            return (m70.c) iSurgeon.surgeon$dispatch("-2140560926", new Object[]{this, context, selectChange, defaultCountry});
        }
        i.f(context, "context");
        i.f(selectChange, "selectChange");
        return new AISkuNSSKUPropertyValuesViewV2(context, selectChange, this.asyncSku, this.skuTracker, this.g);
    }

    @NotNull
    public final l<String, kotlin.l> getAsyncSku() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "363867323") ? (l) iSurgeon.surgeon$dispatch("363867323", new Object[]{this}) : this.asyncSku;
    }

    @Nullable
    public final w getSkuTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1194477603") ? (w) iSurgeon.surgeon$dispatch("1194477603", new Object[]{this}) : this.skuTracker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuNSSKUPropertiesHorizontalContainerV2(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @NotNull l<? super String, kotlin.l> lVar2, @Nullable w wVar, @Nullable AISkuCustomParam aISkuCustomParam) {
        super(context, lVar, null, false, 12, null);
        i.f(context, "ctx");
        i.f(lVar, "toggleState");
        i.f(lVar2, "asyncSku");
        this.asyncSku = lVar2;
        this.skuTracker = wVar;
        this.g = aISkuCustomParam;
    }
}
