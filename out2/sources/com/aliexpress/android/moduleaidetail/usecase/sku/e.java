package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final c60.c a(@Nullable String str, @Nullable String str2, @NotNull List list) {
        Object next;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852434699")) {
            return (c60.c) iSurgeon.surgeon$dispatch("-852434699", new Object[]{this, list, str, str2});
        }
        i.f(list, "skuInfoList");
        if (!list.isEmpty()) {
            if (str2 != null && str2.length() != 0) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!i.a(((c60.c) next2).f(), str2));
                c60.c cVar = (c60.c) next2;
                if (cVar != null) {
                    return cVar;
                }
            }
            if (str != null && str.length() != 0) {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!i.a(((c60.c) next).f(), str));
                c60.c cVar2 = (c60.c) next;
                if (cVar2 != null) {
                    return cVar2;
                }
            }
        }
        return null;
    }
}
