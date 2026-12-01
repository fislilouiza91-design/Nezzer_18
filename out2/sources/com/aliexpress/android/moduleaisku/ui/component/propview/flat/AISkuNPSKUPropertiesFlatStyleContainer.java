package com.aliexpress.android.moduleaisku.ui.component.propview.flat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import kv1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B®\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012:\b\u0002\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013\u0012f\b\u0002\u0010\u001b\u001a`\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!JB\u0010%\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u00022!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\u0010#\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b*\u0010+J/\u0010.\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\b\u0010,\u001a\u0004\u0018\u00010\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b.\u0010/J\u001b\u00100\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b0\u00101R2\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/flat/AISkuNPSKUPropertiesFlatStyleContainer;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "ctx", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "toggleState", InitSecurityBridge.BLANK_STRING, "asyncSku", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", InitSecurityBridge.BLANK_STRING, "showBigImage", "showLongImage", "unfoldIcon", "Lkotlin/Function2;", "context", "imgUrl", "jumpBigImageBrowserPage", "Lkotlin/Function4;", InitSecurityBridge.BLANK_STRING, "position", "selectPv", "jumpNewBigImageBrowserPage", "Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", "skuCustomParam", "Lcom/alibaba/fastjson/JSONObject;", "extraInfo", "<init>", "(Landroid/content/Context;Lkv1/l;Lkv1/l;Lcom/aliexpress/android/moduleaisku/util/w;ZZLjava/lang/String;Lkv1/p;Lkv1/r;Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;Lcom/alibaba/fastjson/JSONObject;)V", "selectChange", "defaultCountry", "Lm70/d;", "createView", "(Landroid/content/Context;Lkv1/l;Ljava/lang/String;)Lm70/d;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "skuPropertyList", "setData", "(Ljava/util/List;)V", "cautionIcon", "cautionText", "refreshNonSelectTipsUi", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getFrontSelectedPropViewsHeight", "(Ljava/util/List;)I", "a", "Lkv1/l;", "getToggleState", "()Lkv1/l;", "b", "getAsyncSku", "c", "Lcom/aliexpress/android/moduleaisku/util/w;", "getSkuTracker", "()Lcom/aliexpress/android/moduleaisku/util/w;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuNPSKUPropertiesFlatStyleContainer extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final l<GalaxySKUPropertyValue, kotlin.l> toggleState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final l<String, kotlin.l> asyncSku;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final w skuTracker;
    public final boolean d;
    public final boolean e;

    @Nullable
    public final String f;

    @Nullable
    public final p<Context, String, kotlin.l> g;

    @Nullable
    public final r<Context, String, Integer, GalaxySKUPropertyValue, kotlin.l> h;

    @Nullable
    public final AISkuCustomParam i;

    @Nullable
    public final JSONObject j;

    @NotNull
    public final LinkedHashMap k;

    public /* synthetic */ AISkuNPSKUPropertiesFlatStyleContainer(Context context, l lVar, l lVar2, w wVar, boolean z, boolean z2, String str, p pVar, r rVar, AISkuCustomParam aISkuCustomParam, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, lVar2, (i & 8) != 0 ? null : wVar, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : str, (i & 128) != 0 ? null : pVar, (i & 256) != 0 ? null : rVar, (i & 512) != 0 ? null : aISkuCustomParam, (i & 1024) != 0 ? null : jSONObject);
    }

    public static final void access$onSelectItem(AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer, GalaxySKUPropertyValue galaxySKUPropertyValue) {
        aISkuNPSKUPropertiesFlatStyleContainer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530717021")) {
            iSurgeon.surgeon$dispatch("-530717021", new Object[]{aISkuNPSKUPropertiesFlatStyleContainer, galaxySKUPropertyValue});
        } else {
            aISkuNPSKUPropertiesFlatStyleContainer.toggleState.invoke(galaxySKUPropertyValue);
        }
    }

    @NotNull
    public final m70.d createView(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> selectChange, @Nullable String defaultCountry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254962368")) {
            return (m70.d) iSurgeon.surgeon$dispatch("-1254962368", new Object[]{this, context, selectChange, defaultCountry});
        }
        i.f(context, "context");
        i.f(selectChange, "selectChange");
        return new AISkuNPSKUFlatStylePropertyValuesView(context, selectChange, this.asyncSku, this.skuTracker, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    @NotNull
    public final l<String, kotlin.l> getAsyncSku() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1402273668") ? (l) iSurgeon.surgeon$dispatch("1402273668", new Object[]{this}) : this.asyncSku;
    }

    public final int getFrontSelectedPropViewsHeight(@NotNull List<GalaxySKUProperty> skuPropertyList) {
        Object next;
        int height = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146991793")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-146991793", new Object[]{this, skuPropertyList})).intValue();
        }
        i.f(skuPropertyList, "skuPropertyList");
        LinkedHashMap linkedHashMap = this.k;
        if (!linkedHashMap.isEmpty()) {
            for (GalaxySKUProperty galaxySKUProperty : skuPropertyList) {
                m70.d dVar = (m70.d) linkedHashMap.get(galaxySKUProperty.getSkuPropertyId());
                if (dVar instanceof AISkuNPSKUFlatStylePropertyValuesView) {
                    Iterator<T> it = galaxySKUProperty.getPropValues().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((GalaxySKUPropertyValue) next).isSelected());
                    if (((GalaxySKUPropertyValue) next) != null) {
                        height = ((AISkuNPSKUFlatStylePropertyValuesView) dVar).getHeight() + height;
                    }
                }
            }
        }
        return height;
    }

    @Nullable
    public final w getSkuTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2110943252") ? (w) iSurgeon.surgeon$dispatch("-2110943252", new Object[]{this}) : this.skuTracker;
    }

    @NotNull
    public final l<GalaxySKUPropertyValue, kotlin.l> getToggleState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1851388248") ? (l) iSurgeon.surgeon$dispatch("-1851388248", new Object[]{this}) : this.toggleState;
    }

    public final void refreshNonSelectTipsUi(@NotNull List<GalaxySKUProperty> skuPropertyList, @Nullable String cautionIcon, @Nullable String cautionText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606513830")) {
            iSurgeon.surgeon$dispatch("606513830", new Object[]{this, skuPropertyList, cautionIcon, cautionText});
            return;
        }
        i.f(skuPropertyList, "skuPropertyList");
        LinkedHashMap linkedHashMap = this.k;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        for (GalaxySKUProperty galaxySKUProperty : skuPropertyList) {
            m70.d dVar = (m70.d) linkedHashMap.get(galaxySKUProperty.getSkuPropertyId());
            if (dVar instanceof AISkuNPSKUFlatStylePropertyValuesView) {
                ((AISkuNPSKUFlatStylePropertyValuesView) dVar).refreshNonSelectTipsUi(galaxySKUProperty, cautionIcon, cautionText);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setData(@NotNull List<GalaxySKUProperty> skuPropertyList) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522010356")) {
            iSurgeon.surgeon$dispatch("522010356", new Object[]{this, skuPropertyList});
            return;
        }
        i.f(skuPropertyList, "skuPropertyList");
        LinkedHashMap linkedHashMap = this.k;
        if (!linkedHashMap.isEmpty()) {
            for (Object obj : skuPropertyList) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) obj;
                m70.d dVar = (m70.d) linkedHashMap.get(galaxySKUProperty.getSkuPropertyId());
                if (dVar != null) {
                    dVar.refresh(galaxySKUProperty, i);
                }
                i = i2;
            }
            return;
        }
        if (z.a.B() && getChildCount() != 0) {
            removeAllViews();
        }
        int i3 = 0;
        for (Object obj2 : skuPropertyList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            GalaxySKUProperty galaxySKUProperty2 = (GalaxySKUProperty) obj2;
            if (galaxySKUProperty2.getNeedToDisplay()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1479429045")) {
                } else {
                    Context context = getContext();
                    i.e(context, "context");
                    m70.d dVarCreateView = createView(context, new AISkuNPSKUPropertiesFlatStyleContainer$addPropertySkuView$skuPropertyView$1(this), galaxySKUProperty2.getDefaultCountry());
                    if (!TextUtils.isEmpty(galaxySKUProperty2.getSkuPropertyId())) {
                        linkedHashMap.put(galaxySKUProperty2.getSkuPropertyId(), dVarCreateView);
                    }
                    if (dVarCreateView instanceof View) {
                        addView((View) dVarCreateView);
                    }
                    dVarCreateView.setData(galaxySKUProperty2, i3);
                }
            }
            i3 = i4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuNPSKUPropertiesFlatStyleContainer(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @NotNull l<? super String, kotlin.l> lVar2, @Nullable w wVar, boolean z, boolean z2, @Nullable String str, @Nullable p<? super Context, ? super String, kotlin.l> pVar, @Nullable r<? super Context, ? super String, ? super Integer, ? super GalaxySKUPropertyValue, kotlin.l> rVar, @Nullable AISkuCustomParam aISkuCustomParam, @Nullable JSONObject jSONObject) {
        super(context);
        i.f(context, "ctx");
        i.f(lVar, "toggleState");
        i.f(lVar2, "asyncSku");
        this.toggleState = lVar;
        this.asyncSku = lVar2;
        this.skuTracker = wVar;
        this.d = z;
        this.e = z2;
        this.f = str;
        this.g = pVar;
        this.h = rVar;
        this.i = aISkuCustomParam;
        this.j = jSONObject;
        this.k = new LinkedHashMap();
        setOrientation(1);
    }
}
