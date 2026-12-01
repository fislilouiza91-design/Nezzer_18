package com.aliexpress.android.moduleaisku.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.AISkuPropertyValueItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuSelectHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AISkuSelectHelper a = new AISkuSelectHelper();

    @NotNull
    public final Set<String> a(@NotNull List<GalaxySKUInfo> list) {
        List listF0;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756180783")) {
            return (Set) iSurgeon.surgeon$dispatch("-756180783", new Object[]{this, list});
        }
        i.f(list, "skuInfoList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GalaxySKUInfo) obj).getSalable()) {
                arrayList.add(obj);
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1995205829")) {
            return (Set) iSurgeon2.surgeon$dispatch("-1995205829", new Object[]{this, arrayList});
        }
        HashSet<String> hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String skuPropertyIds = ((GalaxySKUInfo) it.next()).getSkuPropertyIds();
            if (skuPropertyIds != null) {
                hashSet.add(skuPropertyIds);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1903031427")) {
            return (Set) iSurgeon3.surgeon$dispatch("1903031427", new Object[]{this, hashSet});
        }
        HashSet hashSet2 = new HashSet();
        for (String str : hashSet) {
            if (str.length() != 0) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1694514889") ? ((Boolean) iSurgeon4.surgeon$dispatch("1694514889", new Object[]{this, str})).booleanValue() : w.u(str, ",", false)) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "129974479")) {
                        iSurgeon5.surgeon$dispatch("129974479", new Object[]{this, str, hashSet2});
                    } else {
                        List listSplit = new Regex(",").split(str, 0);
                        if (listSplit.isEmpty()) {
                            listF0 = EmptyList.INSTANCE;
                            break;
                        }
                        ListIterator listIterator = listSplit.listIterator(listSplit.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                listF0 = EmptyList.INSTANCE;
                                break;
                            }
                            if (((String) listIterator.previous()).length() != 0) {
                                listF0 = y.f0(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        String[] strArr = (String[]) listF0.toArray(new String[0]);
                        int iPow = ((int) Math.pow(2.0d, strArr.length)) - 1;
                        if (1 <= iPow) {
                            while (true) {
                                StringBuilder sb = new StringBuilder();
                                int length = strArr.length;
                                for (int i2 = 0; i2 < length; i2++) {
                                    if (((1 << i2) & i) > 0) {
                                        sb.append(',');
                                        sb.append(strArr[i2]);
                                    }
                                }
                                if (sb.length() > 0) {
                                    hashSet2.add(sb.substring(1));
                                }
                                i = i != iPow ? i + 1 : 1;
                            }
                        }
                    }
                } else {
                    hashSet2.add(str);
                }
            }
        }
        return hashSet2;
    }

    @NotNull
    public final Set<String> b(@NotNull List<AISkuPropertyValueItem> list, @Nullable List<GalaxyProductDetail.GalaxySkuProperty> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296758559")) {
            return (Set) iSurgeon.surgeon$dispatch("-296758559", new Object[]{this, list, list2});
        }
        i.f(list, "skuInfoList");
        return EmptySet.INSTANCE;
    }

    @NotNull
    public final String c(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974070691")) {
            return (String) iSurgeon.surgeon$dispatch("974070691", new Object[]{this, galaxySKUPropertyValueArr});
        }
        i.f(galaxySKUPropertyValueArr, "valueIds");
        return y.N(o.l(galaxySKUPropertyValueArr), ",", (String) null, (String) null, new l<GalaxySKUPropertyValue, CharSequence>() { // from class: com.aliexpress.android.moduleaisku.usecase.AISkuSelectHelper$galaxyPropertyValueArrayToPropIds$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-740248829")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-740248829", new Object[]{this, galaxySKUPropertyValue});
                }
                i.f(galaxySKUPropertyValue, "it");
                return galaxySKUPropertyValue.getPropertyValueId();
            }
        }, 30);
    }

    @Nullable
    public final GalaxySKUInfo d(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, @NotNull List list, @Nullable Boolean bool) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030262450")) {
            return (GalaxySKUInfo) iSurgeon.surgeon$dispatch("2030262450", new Object[]{this, bool, list, galaxySKUPropertyValueArr});
        }
        i.f(galaxySKUPropertyValueArr, "selectedArray");
        if (i.a(bool, Boolean.TRUE)) {
            return (GalaxySKUInfo) y.I(list);
        }
        String strC = c(galaxySKUPropertyValueArr);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (i.a(strC, String.valueOf(((GalaxySKUInfo) next).getSkuPropertyIds()))) {
                return (GalaxySKUInfo) next;
            }
        }
        next = null;
        return (GalaxySKUInfo) next;
    }

    public final boolean e(String str, Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208446355")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-208446355", new Object[]{this, set, str})).booleanValue();
        }
        if (set.isEmpty() || !w.E(str)) {
            return set.contains(str);
        }
        return true;
    }

    public final boolean f(@NotNull List list, @Nullable Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459875500")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-459875500", new Object[]{this, set, list})).booleanValue();
        }
        i.f(list, "curSelectPropValueIds");
        if (set == null || set.isEmpty()) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return e(InstrumentAPI.support(iSurgeon2, "-756777807") ? (String) iSurgeon2.surgeon$dispatch("-756777807", new Object[]{this, list}) : y.N(y.E(list), ",", (String) null, (String) null, (l) null, 62), set);
    }

    public final boolean g(@Nullable Set<String> set, @NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775486624")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-775486624", new Object[]{this, set, galaxySKUPropertyValueArr})).booleanValue();
        }
        i.f(galaxySKUPropertyValueArr, "curSelectPropValueIds");
        if (set == null || set.isEmpty()) {
            return false;
        }
        return e(c(galaxySKUPropertyValueArr), set);
    }

    public final boolean h(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964254217")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1964254217", new Object[]{this, galaxySKUPropertyValueArr})).booleanValue();
        }
        i.f(galaxySKUPropertyValueArr, "selectedStateArray");
        for (GalaxySKUPropertyValue galaxySKUPropertyValue : galaxySKUPropertyValueArr) {
            if (galaxySKUPropertyValue == null) {
                z = true;
                break;
            }
        }
        return !z;
    }
}
