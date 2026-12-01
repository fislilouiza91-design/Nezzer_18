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
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$5", f = "ItemListModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ItemListModule$observeViewModel$5 extends SuspendLambda implements p<l, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ ItemListModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemListModule$observeViewModel$5(ItemListModule itemListModule, kotlin.coroutines.e<? super ItemListModule$observeViewModel$5> eVar) {
        super(2, eVar);
        this.this$0 = itemListModule;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1763568507") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1763568507", new Object[]{this, obj, eVar}) : new ItemListModule$observeViewModel$5(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50910977")) {
            return iSurgeon.surgeon$dispatch("50910977", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        this.this$0.q.A(false);
        ItemListModule.A(this.this$0);
        ItemListModule itemListModule = this.this$0;
        itemListModule.q.D(ItemListModule.t(itemListModule));
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull l lVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-408452022") ? iSurgeon.surgeon$dispatch("-408452022", new Object[]{this, lVar, eVar}) : create(lVar, eVar).invokeSuspend(l.a);
    }
}
