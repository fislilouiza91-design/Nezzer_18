package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001BJ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012#\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00022!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0005H\u0014¢\u0006\u0004\b!\u0010\"R&\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a0#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizontal/AISkuSkuPropertiesContainer;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "ctx", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "toggleState", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", InitSecurityBridge.BLANK_STRING, "supportsNoStock", "<init>", "(Landroid/content/Context;Lkv1/l;Lcom/aliexpress/android/moduleaisku/util/w;Z)V", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "skuPropertyList", "setData", "(Ljava/util/List;)V", "context", "selectChange", InitSecurityBridge.BLANK_STRING, "defaultCountry", "Lm70/c;", "createView", "(Landroid/content/Context;Lkv1/l;Ljava/lang/String;)Lm70/c;", "skuPropertyModel", "addPropertySkuView", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;)Lm70/c;", "skuItem", "dispatchOnItemChange", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;)V", InitSecurityBridge.BLANK_STRING, "d", "Ljava/util/Map;", "getPropViews", "()Ljava/util/Map;", "propViews", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public class AISkuSkuPropertiesContainer extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final l<GalaxySKUPropertyValue, kotlin.l> a;

    @Nullable
    public final w b;
    public final boolean c;

    @NotNull
    public final LinkedHashMap d;

    public /* synthetic */ AISkuSkuPropertiesContainer(Context context, l lVar, w wVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, (i & 4) != 0 ? null : wVar, (i & 8) != 0 ? false : z);
    }

    public static final void access$onSelectItem(AISkuSkuPropertiesContainer aISkuSkuPropertiesContainer, GalaxySKUPropertyValue galaxySKUPropertyValue) {
        aISkuSkuPropertiesContainer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285171330")) {
            iSurgeon.surgeon$dispatch("285171330", new Object[]{aISkuSkuPropertiesContainer, galaxySKUPropertyValue});
            return;
        }
        l<GalaxySKUPropertyValue, kotlin.l> lVar = aISkuSkuPropertiesContainer.a;
        if (lVar != null) {
            lVar.invoke(galaxySKUPropertyValue);
        }
        aISkuSkuPropertiesContainer.dispatchOnItemChange(galaxySKUPropertyValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final m70.c addPropertySkuView(@NotNull GalaxySKUProperty skuPropertyModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116633010")) {
            return (m70.c) iSurgeon.surgeon$dispatch("-2116633010", new Object[]{this, skuPropertyModel});
        }
        kotlin.jvm.internal.i.f(skuPropertyModel, "skuPropertyModel");
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        m70.c cVarCreateView = createView(context, new AISkuSkuPropertiesContainer$addPropertySkuView$skuPropertyView$1(this), skuPropertyModel.getDefaultCountry());
        this.d.put(skuPropertyModel.getSkuPropertyId(), cVarCreateView);
        if (cVarCreateView instanceof View) {
            addView((View) cVarCreateView);
        }
        cVarCreateView.setData(skuPropertyModel);
        return cVarCreateView;
    }

    @NotNull
    public m70.c createView(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> selectChange, @Nullable String defaultCountry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-912897014")) {
            return (m70.c) iSurgeon.surgeon$dispatch("-912897014", new Object[]{this, context, selectChange, defaultCountry});
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(selectChange, "selectChange");
        return new AISkuSKUPropertyValuesView(context, selectChange, this.b, this.c, defaultCountry);
    }

    public void dispatchOnItemChange(@NotNull GalaxySKUPropertyValue skuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160514612")) {
            iSurgeon.surgeon$dispatch("160514612", new Object[]{this, skuItem});
        } else {
            kotlin.jvm.internal.i.f(skuItem, "skuItem");
        }
    }

    @NotNull
    public final Map<String, m70.c> getPropViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2028463782") ? (Map) iSurgeon.surgeon$dispatch("-2028463782", new Object[]{this}) : this.d;
    }

    public void setData(@NotNull List<GalaxySKUProperty> skuPropertyList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722215947")) {
            iSurgeon.surgeon$dispatch("-722215947", new Object[]{this, skuPropertyList});
            return;
        }
        kotlin.jvm.internal.i.f(skuPropertyList, "skuPropertyList");
        LinkedHashMap linkedHashMap = this.d;
        if (linkedHashMap.isEmpty()) {
            for (GalaxySKUProperty galaxySKUProperty : skuPropertyList) {
                if (galaxySKUProperty.getNeedToDisplay()) {
                    addPropertySkuView(galaxySKUProperty);
                }
            }
            return;
        }
        for (GalaxySKUProperty galaxySKUProperty2 : skuPropertyList) {
            m70.c cVar = (m70.c) linkedHashMap.get(galaxySKUProperty2.getSkuPropertyId());
            if (cVar != null) {
                cVar.refresh(galaxySKUProperty2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuSkuPropertiesContainer(@NotNull Context context, @Nullable l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @Nullable w wVar, boolean z) {
        super(context);
        kotlin.jvm.internal.i.f(context, "ctx");
        this.a = lVar;
        this.b = wVar;
        this.c = z;
        this.d = new LinkedHashMap();
        setOrientation(1);
    }
}
