package com.aliexpress.aepageflash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.cache.CacheItem;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/aliexpress/aepageflash/cache/CacheItem;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(c = "com.aliexpress.aepageflash.PageFlashCenter$getLocalDiskDataByShareCache$2", f = "PageFlashCenter.kt", i = {0, 0, 1}, l = {443, 449}, m = "invokeSuspend", n = {"it", "oriData", "oriData"}, s = {"L$0", "L$1", "L$0"})
public final class PageFlashCenter$getLocalDiskDataByShareCache$2 extends SuspendLambda implements p<e0, e<? super CacheItem>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $key;
    final /* synthetic */ IPageFlash $pageFlash;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PageFlashCenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFlashCenter$getLocalDiskDataByShareCache$2(PageFlashCenter pageFlashCenter, IPageFlash iPageFlash, String str, e eVar) {
        super(2, eVar);
        this.this$0 = pageFlashCenter;
        this.$pageFlash = iPageFlash;
        this.$key = str;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079072028")) {
            return (e) iSurgeon.surgeon$dispatch("-2079072028", new Object[]{this, obj, eVar});
        }
        i.f(eVar, "completion");
        return new PageFlashCenter$getLocalDiskDataByShareCache$2(this.this$0, this.$pageFlash, this.$key, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1824693536") ? iSurgeon.surgeon$dispatch("-1824693536", new Object[]{this, obj, obj2}) : create(obj, (e) obj2).invokeSuspend(l.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:11:0x0031, B:39:0x00c7, B:34:0x0099, B:36:0x009f, B:43:0x00ce, B:45:0x00d4, B:41:0x00cb, B:18:0x004e, B:27:0x007b, B:29:0x0085, B:31:0x008d, B:33:0x0093, B:21:0x0055, B:23:0x0059), top: B:53:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c4, code lost:
    
        if (r11 == r2) goto L38;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c4 -> B:39:0x00c7). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aepageflash.PageFlashCenter$getLocalDiskDataByShareCache$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
