package com.aliexpress.aepageflash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.cache.CacheItem;
import d61.f;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d<T> implements f.a<Result<? extends l>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Ref.ObjectRef a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public d(Ref.ObjectRef objectRef, String str, Object obj) {
        this.a = objectRef;
        this.b = str;
        this.c = obj;
    }

    public final Object run(f.b bVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777193560")) {
            return (Result) iSurgeon.surgeon$dispatch("-777193560", new Object[]{this, bVar});
        }
        try {
            ((com.aliexpress.aepageflash.cache.d) this.a.element).d(this.b, new CacheItem(this.c, System.currentTimeMillis()));
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("PFSaveDataErr", th2.getMessage(), new Object[0]);
        }
        return Result.box-impl(obj);
    }
}
