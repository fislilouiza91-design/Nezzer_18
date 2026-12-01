package com.aliexpress.module.smart.sku.biz.track;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.smart.sku.anc.galaxy.GalaxySkuViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GalaxySkuViewModel f37967a;

    public l() {
        this(null, 3);
    }

    public static void a(l lVar, String str, String str2, String str3, LinkedHashMap linkedHashMap, int i12) {
        Set<String> setL2;
        if ((i12 & 2) != 0) {
            str2 = "skuboard";
        }
        if ((i12 & 4) != 0) {
            str3 = "0";
        }
        if ((i12 & 8) != 0) {
            linkedHashMap = null;
        }
        boolean z12 = (i12 & 32) != 0;
        lVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107905007")) {
            iSurgeon.surgeon$dispatch("1107905007", new Object[]{lVar, str, str2, str3, linkedHashMap, "a1z65.skuselecting", Boolean.valueOf(z12)});
            return;
        }
        GalaxySkuViewModel galaxySkuViewModel = lVar.f37967a;
        if (galaxySkuViewModel != null) {
            if (z12) {
                try {
                    Set<String> setL3 = galaxySkuViewModel.l2();
                    if (setL3 != null && setL3.contains(str)) {
                        return;
                    }
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                    return;
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Map mapE = i.f37962a.e(galaxySkuViewModel, false);
            if (mapE != null) {
                linkedHashMap2.putAll(mapE);
            }
            if (linkedHashMap != null) {
                linkedHashMap2.putAll(linkedHashMap);
            }
            ke.i.e("Page_SKUSelecting", str, "a1z65.skuselecting." + str2 + '.' + str3, linkedHashMap2);
            if (!TextUtils.isEmpty(str) && (setL2 = galaxySkuViewModel.l2()) != null) {
                setL2.add(str);
            }
        }
        Result.m197constructorimpl(kotlin.l.f58020a);
    }

    public static void c(l lVar, String str, String str2, String str3, Map map, int i12) {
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
        lVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2025173259")) {
            iSurgeon.surgeon$dispatch("2025173259", new Object[]{lVar, str, str2, str3, map, Boolean.valueOf(z12), "a1z65.skuselecting", "Page_SKUSelecting"});
            return;
        }
        GalaxySkuViewModel galaxySkuViewModel = lVar.f37967a;
        if (z12 && galaxySkuViewModel != null) {
            try {
                Set<String> setE3 = galaxySkuViewModel.e2();
                if (setE3 != null && setE3.contains(str)) {
                    return;
                }
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (galaxySkuViewModel != null && (mapE = i.f37962a.e(galaxySkuViewModel, false)) != null) {
            linkedHashMap.putAll(mapE);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ke.i.E("Page_SKUSelecting", str, "a1z65.skuselecting." + str2 + '.' + str3, linkedHashMap);
        if (!TextUtils.isEmpty(str) && galaxySkuViewModel != null && (setE2 = galaxySkuViewModel.e2()) != null) {
            setE2.add(str);
        }
        Result.m197constructorimpl(kotlin.l.f58020a);
    }

    public final void b(@NotNull String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468119101")) {
            iSurgeon.surgeon$dispatch("1468119101", new Object[]{this, str, map});
        } else {
            ke.i.t("Page_SKUSelecting", str, map);
        }
    }

    public l(GalaxySkuViewModel galaxySkuViewModel, int i12) {
        this.f37967a = (i12 & 2) != 0 ? null : galaxySkuViewModel;
    }
}
