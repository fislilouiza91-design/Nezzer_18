package com.aliexpress.aepageflash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.cache.CacheItem;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/taobao/android/ultron/common/model/IDMComponent;", "T", "Lkotlinx/coroutines/e0;", "Lkotlin/l;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "com/aliexpress/aepageflash/PageFlashCenter$$special$$inlined$let$lambda$1", "<anonymous>"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(c = "com.aliexpress.aepageflash.PageFlashCenter$getLocalViewModelFromMemoryOrDisk$1$1$1", f = "PageFlashCenter.kt", i = {}, l = {359}, m = "invokeSuspend", n = {}, s = {})
public final class PageFlashCenter$getLocalViewModelFromMemoryOrDisk$$inlined$runCatching$lambda$1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ boolean $asyncHitTrack;
    final /* synthetic */ String $bizCode$inlined;
    final /* synthetic */ a $callBack$inlined;
    final /* synthetic */ Ref.BooleanRef $diskHit;
    final /* synthetic */ PageFlashExtParam $extParam$inlined;
    final /* synthetic */ IPageFlash $it;
    final /* synthetic */ String $key$inlined;
    final /* synthetic */ Ref.BooleanRef $memoryHit;
    int label;
    final /* synthetic */ PageFlashCenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFlashCenter$getLocalViewModelFromMemoryOrDisk$$inlined$runCatching$lambda$1(IPageFlash iPageFlash, Ref.BooleanRef booleanRef, boolean z, Ref.BooleanRef booleanRef2, e eVar, PageFlashCenter pageFlashCenter, a aVar, PageFlashExtParam pageFlashExtParam, String str, String str2) {
        super(2, eVar);
        this.$it = iPageFlash;
        this.$diskHit = booleanRef;
        this.$asyncHitTrack = z;
        this.$memoryHit = booleanRef2;
        this.this$0 = pageFlashCenter;
        this.$callBack$inlined = aVar;
        this.$extParam$inlined = pageFlashExtParam;
        this.$bizCode$inlined = str;
        this.$key$inlined = str2;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687311395")) {
            return (e) iSurgeon.surgeon$dispatch("-1687311395", new Object[]{this, obj, eVar});
        }
        i.f(eVar, "completion");
        return new PageFlashCenter$getLocalViewModelFromMemoryOrDisk$$inlined$runCatching$lambda$1(this.$it, this.$diskHit, this.$asyncHitTrack, this.$memoryHit, eVar, this.this$0, this.$callBack$inlined, this.$extParam$inlined, this.$bizCode$inlined, this.$key$inlined);
    }

    public final Object invoke(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "822553945") ? iSurgeon.surgeon$dispatch("822553945", new Object[]{this, obj, obj2}) : create(obj, (e) obj2).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List listProcessLocalData;
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279980201")) {
            return iSurgeon.surgeon$dispatch("1279980201", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            g.b(obj);
            PageFlashCenter pageFlashCenter = this.this$0;
            String str = this.$key$inlined;
            IPageFlash iPageFlash = this.$it;
            this.label = 1;
            pageFlashCenter.getClass();
            obj = f.c(q0.b, new PageFlashCenter$getLocalDiskDataByShareCache$2(pageFlashCenter, iPageFlash, str, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        CacheItem cacheItem = (CacheItem) obj;
        if (is.a.m.c()) {
            PageFlashCenter pageFlashCenter2 = this.this$0;
            Object data = cacheItem != null ? cacheItem.getData() : null;
            IPageFlash iPageFlash2 = this.$it;
            PageFlashExtParam pageFlashExtParam = this.$extParam$inlined;
            Object obj2 = PageFlashCenter.i;
            listProcessLocalData = pageFlashCenter2.d(data, iPageFlash2, pageFlashExtParam);
        } else {
            listProcessLocalData = this.$it.processLocalData(cacheItem != null ? cacheItem.getData() : null);
        }
        Ref.BooleanRef booleanRef = this.$diskHit;
        boolean z = listProcessLocalData != null;
        booleanRef.element = z;
        if (z) {
            a aVar2 = this.$callBack$inlined;
            if (aVar2 != null) {
                aVar2.a(true, listProcessLocalData, this.$extParam$inlined);
            }
        } else {
            a aVar3 = this.$callBack$inlined;
            if (aVar3 != null) {
                aVar3.a(false, null, this.$extParam$inlined);
            }
        }
        if (this.$asyncHitTrack) {
            PageFlashCenter pageFlashCenter3 = this.this$0;
            boolean z2 = this.$memoryHit.element;
            boolean z3 = this.$diskHit.element;
            String str2 = this.$bizCode$inlined;
            Object obj3 = PageFlashCenter.i;
            pageFlashCenter3.x(str2, z2, z3);
            if (!this.$memoryHit.element && !this.$diskHit.element && (aVar = this.$callBack$inlined) != null) {
                aVar.b("not Found", this.$extParam$inlined);
            }
        }
        return l.a;
    }
}
