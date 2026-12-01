package com.aliexpress.android.moduleaisku.viewmodel;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;
    public final boolean e;

    @NotNull
    public final LiveData<GalaxySKUPropertyValue> f;

    @NotNull
    public final LiveData<String> g;

    @NotNull
    public final LiveData<List<GalaxySKUPropertyValue>> h;

    @NotNull
    public final androidx.lifecycle.d0<List<SkuImage>> i;

    @Nullable
    public final String j;
    public final boolean k;
    public final boolean l;
    public final boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        Boolean bool = fields != null ? fields.getBoolean("showLongImage") : null;
        this.e = bool == null ? false : bool.booleanValue();
        this.f = aISkuPanelViewModel.S2();
        this.g = aISkuPanelViewModel.E2();
        LiveData<List<GalaxySKUPropertyValue>> liveDataP2 = aISkuPanelViewModel.p2();
        this.h = liveDataP2;
        final androidx.lifecycle.d0<List<SkuImage>> d0Var = new androidx.lifecycle.d0<>();
        d0Var.n(liveDataP2, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.g2
            public final void onChanged(Object obj) {
                h2.O0(d0Var, this, (List) obj);
            }
        });
        this.i = d0Var;
        JSONObject fields2 = iGalaxyComponent.getFields();
        if (fields2 != null) {
            fields2.getString("stockHint");
        }
        JSONObject fields3 = iGalaxyComponent.getFields();
        this.j = fields3 != null ? fields3.getString("skuTitle") : null;
        JSONObject fields4 = iGalaxyComponent.getFields();
        Boolean bool2 = fields4 != null ? fields4.getBoolean("shrinkImage") : null;
        this.k = bool2 == null ? false : bool2.booleanValue();
        JSONObject fields5 = iGalaxyComponent.getFields();
        Boolean bool3 = fields5 != null ? fields5.getBoolean("supportAnimation") : null;
        this.l = bool3 == null ? false : bool3.booleanValue();
        JSONObject fields6 = iGalaxyComponent.getFields();
        Boolean bool4 = fields6 != null ? fields6.getBoolean("hasSkuSellingPoint") : null;
        this.m = bool4 != null ? bool4.booleanValue() : false;
    }

    public static void O0(androidx.lifecycle.d0 d0Var, h2 h2Var, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389006630")) {
            iSurgeon.surgeon$dispatch("-1389006630", new Object[]{d0Var, h2Var, list});
            return;
        }
        kotlin.jvm.internal.i.f(h2Var, "this$0");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) it.next();
                if (galaxySKUPropertyValue.hasImage()) {
                    List<String> imgPathList = galaxySKUPropertyValue.getImgPathList();
                    if (imgPathList == null || !(!imgPathList.isEmpty())) {
                        String propertyValueId = galaxySKUPropertyValue.getPropertyValueId();
                        String imgPath = galaxySKUPropertyValue.getImgPath();
                        if (imgPath == null) {
                            imgPath = InitSecurityBridge.BLANK_STRING;
                        }
                        arrayList.add(new SkuImage(propertyValueId, imgPath, galaxySKUPropertyValue.getName()));
                    } else {
                        List<String> imgPathList2 = galaxySKUPropertyValue.getImgPathList();
                        if (imgPathList2 != null) {
                            Iterator<T> it2 = imgPathList2.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(new SkuImage(galaxySKUPropertyValue.getPropertyValueId(), (String) it2.next(), galaxySKUPropertyValue.getName()));
                            }
                        }
                    }
                }
            }
        }
        d0Var.m(arrayList);
        if (arrayList.size() > 0) {
            d0Var.o(h2Var.h);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    @Nullable
    public final GalaxySKUPropertyValue P0(int i) {
        String pvId;
        List<GalaxySKUPropertyValue> propValues;
        Object next;
        Object next2;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729514231")) {
            return (GalaxySKUPropertyValue) iSurgeon.surgeon$dispatch("1729514231", new Object[]{this, Integer.valueOf(i)});
        }
        List list = (List) this.i.d();
        if (list != null) {
            pvId = null;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                SkuImage skuImage = (SkuImage) obj;
                if (i2 == i) {
                    pvId = skuImage.getPvId();
                }
                i2 = i3;
            }
        } else {
            pvId = null;
        }
        List list2 = (List) N0().f3().d();
        if (list2 != null) {
            Iterator it = list2.iterator();
            loop1: while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                List<GalaxySKUPropertyValue> propValues2 = ((GalaxySKUProperty) next2).getPropValues();
                if (!(propValues2 instanceof Collection) || !propValues2.isEmpty()) {
                    Iterator<T> it2 = propValues2.iterator();
                    while (it2.hasNext()) {
                        if (((GalaxySKUPropertyValue) it2.next()).hasImage()) {
                            break loop1;
                        }
                    }
                }
            }
            GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) next2;
            if (galaxySKUProperty == null || (propValues = galaxySKUProperty.getPropValues()) == null) {
                propValues = EmptyList.INSTANCE;
            }
        } else {
            propValues = EmptyList.INSTANCE;
        }
        if ((!propValues.isEmpty()) && pvId != null && pvId.length() > 0) {
            Iterator it3 = propValues.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) next;
                if (galaxySKUPropertyValue.hasImage() && kotlin.jvm.internal.i.a(galaxySKUPropertyValue.getPropertyValueId(), pvId)) {
                    break;
                }
            }
            GalaxySKUPropertyValue galaxySKUPropertyValue2 = (GalaxySKUPropertyValue) next;
            if (galaxySKUPropertyValue2 != null) {
                return galaxySKUPropertyValue2;
            }
        }
        return null;
    }

    public final boolean S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-148379586") ? ((Boolean) iSurgeon.surgeon$dispatch("-148379586", new Object[]{this})).booleanValue() : this.m;
    }

    @NotNull
    public final androidx.lifecycle.d0<List<SkuImage>> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-192694113") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-192694113", new Object[]{this}) : this.i;
    }

    @NotNull
    public final LiveData<List<GalaxySKUPropertyValue>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1867891339") ? (LiveData) iSurgeon.surgeon$dispatch("-1867891339", new Object[]{this}) : this.h;
    }

    @NotNull
    public final LiveData<String> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2019826648") ? (LiveData) iSurgeon.surgeon$dispatch("2019826648", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LiveData<GalaxySKUPropertyValue> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-723149625") ? (LiveData) iSurgeon.surgeon$dispatch("-723149625", new Object[]{this}) : this.f;
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1147980305") ? ((Boolean) iSurgeon.surgeon$dispatch("-1147980305", new Object[]{this})).booleanValue() : this.e;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388680958") ? (String) iSurgeon.surgeon$dispatch("388680958", new Object[]{this}) : this.j;
    }

    public final boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1768560532") ? ((Boolean) iSurgeon.surgeon$dispatch("-1768560532", new Object[]{this})).booleanValue() : this.l;
    }

    public final boolean a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578099606") ? ((Boolean) iSurgeon.surgeon$dispatch("-1578099606", new Object[]{this})).booleanValue() : this.k;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "52152195") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("52152195", new Object[]{this}) : this.d;
    }
}
