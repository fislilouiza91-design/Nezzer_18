package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.dataprocessor.GalaxyFirstScreenFloorDataProcessor;
import com.aliexpress.android.moduleaisku.util.z;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends com.aliexpress.aepageflash.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ CacheDataManager$startFindCache$1 c;
    public final /* synthetic */ h d;
    public final /* synthetic */ String e;

    public f(c cVar, Ref.BooleanRef booleanRef, CacheDataManager$startFindCache$1 cacheDataManager$startFindCache$1, h hVar, String str) {
        this.a = cVar;
        this.b = booleanRef;
        this.c = cacheDataManager$startFindCache$1;
        this.d = hVar;
        this.e = str;
    }

    @Override // com.aliexpress.aepageflash.a
    public final void a(boolean z, @Nullable List<? extends IDMComponent> list, @Nullable PageFlashExtParam pageFlashExtParam) {
        h hVar;
        List listA;
        HashMap<String, Object> customParam;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331800940")) {
            iSurgeon.surgeon$dispatch("1331800940", new Object[]{this, Boolean.valueOf(z), list, pageFlashExtParam});
        } else {
            if (this.b.element || (listA = h.a((hVar = this.d), z, list)) == null) {
                return;
            }
            hVar.a = kotlin.jvm.internal.i.a((pageFlashExtParam == null || (customParam = pageFlashExtParam.getCustomParam()) == null) ? null : customParam.get("default_template"), "true");
            invoke(listA);
            hVar.i();
        }
    }

    @Override // com.aliexpress.aepageflash.a
    public final void c(boolean z, @Nullable List<? extends IDMComponent> list, @Nullable PageFlashExtParam pageFlashExtParam) {
        HashMap<String, Object> customParam;
        Object obj;
        ArrayList arrayList;
        String strB;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57941616")) {
            iSurgeon.surgeon$dispatch("-57941616", new Object[]{this, Boolean.valueOf(z), list, pageFlashExtParam});
            return;
        }
        c cVar = this.a;
        if (!cVar.i() && z.a.h() && !z && (strB = cVar.b()) != null && strB.length() != 0) {
            z2 = true;
        }
        boolean zT1 = z.a.t1("forceDefaultFlash", z2);
        CacheDataManager$startFindCache$1 cacheDataManager$startFindCache$1 = this.c;
        Ref.BooleanRef booleanRef = this.b;
        Object obj2 = null;
        h hVar = this.d;
        if (zT1) {
            try {
                obj = Result.constructor-impl(GalaxyFirstScreenFloorDataProcessor.INSTANCE.generateDefaultEmptyData(this.e, pageFlashExtParam));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            List list2 = (List) obj;
            if (list2 != null) {
                arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    if (obj3 instanceof IGalaxyComponent) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                booleanRef.element = true;
                cacheDataManager$startFindCache$1.invoke(arrayList);
                hVar.i();
                return;
            }
        }
        List listA = h.a(hVar, z, list);
        if (listA != null) {
            booleanRef.element = true;
            if (pageFlashExtParam != null && (customParam = pageFlashExtParam.getCustomParam()) != null) {
                obj2 = customParam.get("default_template");
            }
            hVar.a = kotlin.jvm.internal.i.a(obj2, "true");
            cacheDataManager$startFindCache$1.invoke(listA);
            hVar.i();
        }
    }
}
