package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends com.aliexpress.aepageflash.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ CacheDataManager$startFindCache$2 c;

    public g(h hVar, Ref.BooleanRef booleanRef, CacheDataManager$startFindCache$2 cacheDataManager$startFindCache$2) {
        this.a = hVar;
        this.b = booleanRef;
        this.c = cacheDataManager$startFindCache$2;
    }

    @Override // com.aliexpress.aepageflash.a
    public final void a(boolean z, @Nullable List<? extends IDMComponent> list, @Nullable PageFlashExtParam pageFlashExtParam) {
        List listA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308234731")) {
            iSurgeon.surgeon$dispatch("1308234731", new Object[]{this, Boolean.valueOf(z), list, pageFlashExtParam});
        } else {
            if (this.b.element || (listA = h.a(this.a, z, list)) == null) {
                return;
            }
            invoke(listA);
        }
    }

    @Override // com.aliexpress.aepageflash.a
    public final void c(boolean z, @Nullable List<? extends IDMComponent> list, @Nullable PageFlashExtParam pageFlashExtParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230231985")) {
            iSurgeon.surgeon$dispatch("-1230231985", new Object[]{this, Boolean.valueOf(z), list, pageFlashExtParam});
            return;
        }
        List listA = h.a(this.a, z, list);
        if (listA != null) {
            this.b.element = true;
            invoke(listA);
        }
    }
}
