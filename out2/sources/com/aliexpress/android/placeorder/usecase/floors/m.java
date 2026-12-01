package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.half.SemiAddressFloorData;
import com.aliexpress.android.placeorder.types.half.SemiAddressItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857838542")) {
            return (String) iSurgeon.surgeon$dispatch("857838542", new Object[]{this, str, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return str + "&isShowPassportForm=" + z;
    }

    @NotNull
    public final String b(@Nullable SemiAddressItem semiAddressItem) {
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "437233465")) {
            return (String) iSurgeon.surgeon$dispatch("437233465", new Object[]{this, semiAddressItem});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-887031584");
        String string = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            strN = (String) iSurgeon2.surgeon$dispatch("-887031584", new Object[]{this, semiAddressItem});
        } else if (semiAddressItem == null) {
            strN = InitSecurityBridge.BLANK_STRING;
        } else {
            List listG = r.g(new String[]{semiAddressItem.getDetailAddress(), semiAddressItem.getSpareDetailAddress()});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                String str = (String) obj;
                if (str != null && !w.E(str)) {
                    arrayList.add(obj);
                }
            }
            strN = y.N(arrayList, ",", (String) null, (String) null, (kv1.l) null, 62);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1280160367")) {
            string = (String) iSurgeon3.surgeon$dispatch("-1280160367", new Object[]{this, semiAddressItem});
        } else if (semiAddressItem != null) {
            String divisionName = semiAddressItem.getDivisionName();
            List listG2 = (divisionName == null || w.E(divisionName)) ? r.g(new String[]{semiAddressItem.getCity(), semiAddressItem.getState()}) : kotlin.collections.q.b(semiAddressItem.getDivisionName());
            StringBuilder sb = new StringBuilder();
            ArrayList arrayListW = y.W(listG2, semiAddressItem.getCountry());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayListW) {
                String str2 = (String) obj2;
                if (str2 != null && !w.E(str2)) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(",");
            }
            String zip = semiAddressItem.getZip();
            if (zip != null) {
                if (w.E(zip)) {
                    zip = null;
                }
                if (zip != null) {
                    sb.append(zip);
                }
            }
            string = sb.toString();
            kotlin.jvm.internal.i.e(string, "builder.toString()");
        }
        if (strN.length() == 0) {
            return string;
        }
        return string.length() == 0 ? strN : ah1.e.a(' ', strN, string);
    }

    @NotNull
    public final Map<String, String> c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-644560128") ? (Map) iSurgeon.surgeon$dispatch("-644560128", new Object[]{this, Boolean.valueOf(z)}) : i0.k(new Pair[]{new Pair("displayMode", "semi"), new Pair("hasAddress", String.valueOf(z))});
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2002000147") ? (Map) iSurgeon.surgeon$dispatch("-2002000147", new Object[]{this}) : i0.k(new Pair[]{new Pair("displayMode", "semi")});
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x002f A[RETURN] */
    public final String e(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657658568")) {
            return (String) iSurgeon.surgeon$dispatch("-657658568", new Object[]{this, strArr});
        }
        for (String str : strArr) {
            if (str != null && !w.E(str)) {
                if (str == null) {
                    return InitSecurityBridge.BLANK_STRING;
                }
                return str;
            }
        }
        str = null;
        if (str == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        return str;
    }

    public final boolean f(@Nullable SemiAddressFloorData semiAddressFloorData) {
        List<SemiAddressItem> addresses;
        SemiAddressItem semiAddressItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123362068")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1123362068", new Object[]{this, semiAddressFloorData})).booleanValue();
        }
        if (semiAddressFloorData != null && (addresses = semiAddressFloorData.getAddresses()) != null && (semiAddressItem = (SemiAddressItem) y.I(addresses)) != null) {
            String strE = e(semiAddressItem.getId(), semiAddressItem.getAddressId());
            if (strE.length() > 0 && !kotlin.jvm.internal.i.a(strE, "0")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, Object> g(@NotNull f80.a aVar, @Nullable String str, boolean z) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543633189")) {
            return (Map) iSurgeon.surgeon$dispatch("-543633189", new Object[]{this, aVar, str, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(aVar, "target");
        if (aVar instanceof f80.a.c) {
            return i0.e();
        }
        if (aVar.equals(f80.a.b.a)) {
            Boolean bool = Boolean.TRUE;
            Pair pair = new Pair("isFromOrder", bool);
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            return i0.h(new Pair[]{pair, new Pair("targetLang", str), new Pair("isShowPassportForm", Boolean.valueOf(z)), new Pair("hasSelfPickUpPoint", Boolean.FALSE), new Pair("isDisableEditAndDelete", bool)});
        }
        if (!aVar.equals(f80.a.C0113a.a)) {
            throw new NoWhenBranchMatchedException();
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        return i0.h(new Pair[]{new Pair("targetLang", str), new Pair("isShowPassportForm", Boolean.valueOf(z)), new Pair("isFromOrder", Boolean.TRUE)});
    }

    @NotNull
    public final f80.a h(@Nullable SemiAddressFloorData semiAddressFloorData) {
        List<SemiAddressItem> addresses;
        SemiAddressItem semiAddressItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225743462")) {
            return (f80.a) iSurgeon.surgeon$dispatch("1225743462", new Object[]{this, semiAddressFloorData});
        }
        if (!f(semiAddressFloorData)) {
            return f80.a.C0113a.a;
        }
        String clickUrl = (semiAddressFloorData == null || (addresses = semiAddressFloorData.getAddresses()) == null || (semiAddressItem = (SemiAddressItem) y.I(addresses)) == null) ? null : semiAddressItem.getClickUrl();
        return (clickUrl == null || w.E(clickUrl)) ? f80.a.b.a : new f80.a.c(clickUrl);
    }

    @NotNull
    public final String i(@Nullable SemiAddressItem semiAddressItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211217718")) {
            return (String) iSurgeon.surgeon$dispatch("-211217718", new Object[]{this, semiAddressItem});
        }
        return semiAddressItem == null ? InitSecurityBridge.BLANK_STRING : e(semiAddressItem.getCompanyName(), semiAddressItem.getContactPerson());
    }

    public final long j(@Nullable Long l, @Nullable String str, long j, long j2) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887572133")) {
            return ((Long) iSurgeon.surgeon$dispatch("1887572133", new Object[]{this, l, str, Long.valueOf(j), Long.valueOf(j2)})).longValue();
        }
        if (l != null) {
            if (l.longValue() == 0) {
                l = null;
            }
            if (l != null) {
                return l.longValue();
            }
        }
        if (str == null || (lI = s.i(str)) == null || lI.longValue() == 0) {
            lI = null;
        }
        if (lI != null) {
            return lI.longValue();
        }
        Long lValueOf = Long.valueOf(j);
        if (j == 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        Long lValueOf2 = j2 != 0 ? Long.valueOf(j2) : null;
        if (lValueOf2 != null) {
            return lValueOf2.longValue();
        }
        return 0L;
    }
}
