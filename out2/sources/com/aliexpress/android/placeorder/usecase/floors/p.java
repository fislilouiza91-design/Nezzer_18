package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.types.ordertotal.PriceItem;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.types.ordertotal.UtParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a(@Nullable UtParams utParams) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403742926")) {
            return (Map) iSurgeon.surgeon$dispatch("403742926", new Object[]{this, utParams});
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("displayMode", "semi")});
        if (utParams != null && (map = utParams.args) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                kotlin.jvm.internal.i.e(key, "key");
                kotlin.jvm.internal.i.e(value, "value");
                linkedHashMapK.put(key, value);
            }
        }
        return linkedHashMapK;
    }

    @NotNull
    public final Map<String, String> b(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780358017")) {
            return (Map) iSurgeon.surgeon$dispatch("-1780358017", new Object[]{this, utParams});
        }
        Map<String, String> map = utParams != null ? utParams.args : null;
        return map == null ? i0.e() : map;
    }

    @Nullable
    public final String c(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406524249")) {
            return (String) iSurgeon.surgeon$dispatch("406524249", new Object[]{this, utParams});
        }
        String str = utParams != null ? utParams.expName : null;
        if (str == null || w.E(str)) {
            return null;
        }
        return str;
    }

    public final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "193226251")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("193226251", new Object[]{this, str})).booleanValue();
        }
        return !"true".equals(str != null ? w.X(str).toString() : null);
    }

    public final boolean e(@NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700476389")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-700476389", new Object[]{this, priceItem})).booleanValue();
        }
        kotlin.jvm.internal.i.f(priceItem, "row");
        TitleData titleData = priceItem.title;
        String str = titleData != null ? titleData.schema : null;
        if (str == null || w.E(str)) {
            ContentData contentData = priceItem.content;
            String str2 = contentData != null ? contentData.schema : null;
            if (str2 == null || w.E(str2)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final SemiTotalArrowMode f(@NotNull PriceItem priceItem, @NotNull List<? extends PriceItem> list) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570745118")) {
            return (SemiTotalArrowMode) iSurgeon.surgeon$dispatch("570745118", new Object[]{this, priceItem, list});
        }
        kotlin.jvm.internal.i.f(list, "rows");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "2040797729")) {
            List<? extends PriceItem> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        zBooleanValue = false;
                        break;
                    }
                } while (!e((PriceItem) it.next()));
            } else {
                zBooleanValue = false;
                break;
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("2040797729", new Object[]{this, list})).booleanValue();
        }
        if (zBooleanValue) {
            return e(priceItem) ? SemiTotalArrowMode.SHOW : SemiTotalArrowMode.HIDDEN_KEEP_SPACE;
        }
        return SemiTotalArrowMode.NONE;
    }

    @Nullable
    public final o g(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433107178")) {
            return (o) iSurgeon.surgeon$dispatch("433107178", new Object[]{this, str, str2});
        }
        if (str == null || w.E(str)) {
            return null;
        }
        return new o(str, str2);
    }

    @NotNull
    public final CssStyle h(@Nullable CssStyle cssStyle, @Nullable CssStyle cssStyle2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427504480")) {
            return (CssStyle) iSurgeon.surgeon$dispatch("1427504480", new Object[]{this, cssStyle, cssStyle2});
        }
        if (cssStyle == null) {
            return cssStyle2 == null ? new CssStyle() : cssStyle2;
        }
        return cssStyle;
    }
}
