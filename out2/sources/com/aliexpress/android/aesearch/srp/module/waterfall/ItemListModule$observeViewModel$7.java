package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls10/a;", "state", "Lkotlin/l;", "<anonymous>", "(Ls10/a;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$7", f = "ItemListModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ItemListModule$observeViewModel$7 extends SuspendLambda implements p<s10.a, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ItemListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemListModule$observeViewModel$7(ItemListModule itemListModule, kotlin.coroutines.e<? super ItemListModule$observeViewModel$7> eVar) {
        super(2, eVar);
        this.this$0 = itemListModule;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647889799")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1647889799", new Object[]{this, obj, eVar});
        }
        ItemListModule$observeViewModel$7 itemListModule$observeViewModel$7 = new ItemListModule$observeViewModel$7(this.this$0, eVar);
        itemListModule$observeViewModel$7.L$0 = obj;
        return itemListModule$observeViewModel$7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926929983")) {
            return iSurgeon.surgeon$dispatch("926929983", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        ItemListModule.s(this.this$0, ((s10.a) this.L$0).b());
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull s10.a aVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1095393474") ? iSurgeon.surgeon$dispatch("1095393474", new Object[]{this, aVar, eVar}) : create(aVar, eVar).invokeSuspend(l.a);
    }
}
