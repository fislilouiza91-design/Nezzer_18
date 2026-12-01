package com.aliexpress.android.aesearch.srp.module.appbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.base.LayoutAreaType;
import com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/d;", "Lj00/a;", "Lcom/aliexpress/android/aesearch/srp/module/appbar/c;", InitSecurityBridge.BLANK_STRING, "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends j00.a<c, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final wz.a e;

    @NotNull
    public final ArrayList f;

    @NotNull
    public final ArrayList g;

    @Nullable
    public wx.a h;

    @Nullable
    public String i;
    public boolean j;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LayoutAreaType.values().length];
            iArr[LayoutAreaType.STICK_TOP_HEADER.ordinal()] = 1;
            iArr[LayoutAreaType.HALF_STICKY_HEADER.ordinal()] = 2;
            iArr[LayoutAreaType.LIST_HEADER.ordinal()] = 3;
            iArr[LayoutAreaType.STICKY_HEADER.ordinal()] = 4;
            a = iArr;
        }
    }

    public d() {
        wz.a aVar = new wz.a();
        super(new c());
        this.e = aVar;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Nullable
    public final wx.a T0() {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897562483")) {
            return (wx.a) iSurgeon.surgeon$dispatch("-1897562483", new Object[]{this, "bigSaleBanner"});
        }
        Iterator it = y.V(y.V(this.f, this.g), r.h(this.h)).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (i.a(((wx.a) next).getViewTypeId(), "bigSaleBanner")) {
                return (wx.a) next;
            }
        }
        next = null;
        return (wx.a) next;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664367821") ? (String) iSurgeon.surgeon$dispatch("-664367821", new Object[]{this}) : this.i;
    }

    @Nullable
    public final wx.a V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1323845266") ? (wx.a) iSurgeon.surgeon$dispatch("1323845266", new Object[]{this}) : this.h;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-287397749") ? ((Boolean) iSurgeon.surgeon$dispatch("-287397749", new Object[]{this})).booleanValue() : this.j;
    }

    @NotNull
    public final List<wx.a> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1201788915") ? (List) iSurgeon.surgeon$dispatch("-1201788915", new Object[]{this}) : this.g;
    }

    @NotNull
    public final List<wx.a> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "618193452") ? (List) iSurgeon.surgeon$dispatch("618193452", new Object[]{this}) : this.f;
    }

    public final void Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978433720")) {
            iSurgeon.surgeon$dispatch("-1978433720", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Iterator it = y.V(y.V(this.f, this.g), r.h(this.h)).iterator();
        while (it.hasNext()) {
            ((wx.a) it.next()).setShow(z);
        }
    }

    public final void a1(@NotNull LinkedHashMap<String, wx.a> linkedHashMap) {
        boolean zBooleanValue;
        e eVar;
        String strT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414311320")) {
            iSurgeon.surgeon$dispatch("-1414311320", new Object[]{this, linkedHashMap});
            return;
        }
        i.f(linkedHashMap, "floorModels");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "1623530583")) {
            Collection<wx.a> collectionValues = linkedHashMap.values();
            i.e(collectionValues, "floorModels.values");
            Collection<wx.a> collection = collectionValues;
            if (collection.isEmpty()) {
                zBooleanValue = false;
                break;
            }
            Iterator<T> it = collection.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((wx.a) it.next()) instanceof com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c) {
                        zBooleanValue = true;
                        break;
                    }
                } else {
                    zBooleanValue = false;
                    break;
                }
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1623530583", new Object[]{this, linkedHashMap})).booleanValue();
        }
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = this.f;
        String str = null;
        if (zBooleanValue) {
            eVar = null;
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1140108588")) {
                eVar = (e) iSurgeon3.surgeon$dispatch("-1140108588", new Object[]{this});
            } else {
                ArrayList arrayListV = y.V(y.V(arrayList2, arrayList), r.h(this.h));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayListV) {
                    if (obj instanceof e) {
                        arrayList3.add(obj);
                    }
                }
                eVar = (e) y.I(arrayList3);
            }
        }
        arrayList2.clear();
        arrayList.clear();
        this.h = null;
        List<wx.a> listB = this.e.b(linkedHashMap, eVar);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1283361365")) {
            iSurgeon4.surgeon$dispatch("-1283361365", new Object[]{this, listB});
        } else {
            for (wx.a aVar : listB) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1257940621") ? ((Boolean) iSurgeon5.surgeon$dispatch("1257940621", new Object[]{this, aVar})).booleanValue() : !(aVar instanceof com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c) || ((com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c) aVar).c1()) {
                    int i = a.a[aVar.N0().ordinal()];
                    if (i == 1) {
                        arrayList2.add(aVar);
                    } else if (i == 2 || i == 3) {
                        arrayList.add(aVar);
                    } else if (i == 4 && this.h == null) {
                        this.h = aVar;
                    }
                }
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "158718698")) {
            iSurgeon6.surgeon$dispatch("158718698", new Object[]{this, linkedHashMap});
        } else {
            Collection<wx.a> collectionValues2 = linkedHashMap.values();
            i.e(collectionValues2, "floorModels.values");
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : collectionValues2) {
                if (obj2 instanceof com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.d) {
                    arrayList4.add(obj2);
                }
            }
            com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.d dVar = (com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.d) y.I(arrayList4);
            if (dVar != null && (strT0 = dVar.T0()) != null && strT0.length() > 0) {
                str = strT0;
            }
            this.i = str;
        }
        P0();
    }

    public final void b1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592064199")) {
            iSurgeon.surgeon$dispatch("-592064199", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.j = z;
        }
    }
}
