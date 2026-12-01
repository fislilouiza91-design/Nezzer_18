package com.aliexpress.android.moduleaisku.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final AISkuPanelViewModel f23192a;

    public w() {
        this(null, 3);
    }

    public static void a(w wVar, String str, String str2, String str3, LinkedHashMap linkedHashMap, boolean z12, int i12) {
        if ((i12 & 2) != 0) {
            str2 = "skuboard";
        }
        if ((i12 & 4) != 0) {
            str3 = "0";
        }
        if ((i12 & 8) != 0) {
            linkedHashMap = null;
        }
        if ((i12 & 32) != 0) {
            z12 = true;
        }
        wVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704048855")) {
            iSurgeon.surgeon$dispatch("-704048855", new Object[]{wVar, str, str2, str3, linkedHashMap, "a1z65.skuselecting", Boolean.valueOf(z12)});
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel = wVar.f23192a;
        if (aISkuPanelViewModel != null) {
            if (z12) {
                try {
                    if (aISkuPanelViewModel.l2().contains(str)) {
                        return;
                    }
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                    return;
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(o.f23181a.e(aISkuPanelViewModel, false));
            if (linkedHashMap != null) {
                linkedHashMap2.putAll(linkedHashMap);
            }
            ke.i.e("Page_SKUSelecting", str, "a1z65.skuselecting." + str2 + '.' + str3, linkedHashMap2);
            if (!TextUtils.isEmpty(str)) {
                aISkuPanelViewModel.l2().add(str);
            }
        }
        Result.m197constructorimpl(kotlin.l.f58020a);
    }

    public static void c(w wVar, String str, String str2, String str3, Map map, int i12) {
        Set<String> setE2;
        Map mapE;
        if ((i12 & 2) != 0) {
            str2 = "skuboard";
        }
        if ((i12 & 4) != 0) {
            str3 = "0";
        }
        if ((i12 & 8) != 0) {
            map = null;
        }
        boolean z12 = (i12 & 16) == 0;
        wVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591841339")) {
            iSurgeon.surgeon$dispatch("-591841339", new Object[]{wVar, str, str2, str3, map, Boolean.valueOf(z12), "a1z65.skuselecting", "Page_SKUSelecting"});
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel = wVar.f23192a;
        if (z12 && aISkuPanelViewModel != null) {
            try {
                Set<String> setE3 = aISkuPanelViewModel.e2();
                if (setE3 != null && setE3.contains(str)) {
                    return;
                }
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aISkuPanelViewModel != null && (mapE = o.f23181a.e(aISkuPanelViewModel, false)) != null) {
            linkedHashMap.putAll(mapE);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ke.i.E("Page_SKUSelecting", str, "a1z65.skuselecting." + str2 + '.' + str3, linkedHashMap);
        if (!TextUtils.isEmpty(str) && aISkuPanelViewModel != null && (setE2 = aISkuPanelViewModel.e2()) != null) {
            setE2.add(str);
        }
        Result.m197constructorimpl(kotlin.l.f58020a);
    }

    public final void b(@NotNull String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1839865539")) {
            iSurgeon.surgeon$dispatch("1839865539", new Object[]{this, str, map});
        } else {
            ke.i.t("Page_SKUSelecting", str, map);
        }
    }

    public w(AISkuPanelViewModel aISkuPanelViewModel, int i12) {
        this.f23192a = (i12 & 2) != 0 ? null : aISkuPanelViewModel;
    }
}
