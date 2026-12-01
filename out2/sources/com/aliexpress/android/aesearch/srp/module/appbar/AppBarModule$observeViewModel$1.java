package com.aliexpress.android.aesearch.srp.module.appbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.solution.AncAppBarLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$observeViewModel$1", f = "AppBarModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AppBarModule$observeViewModel$1 extends SuspendLambda implements p<l, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarModule$observeViewModel$1(b bVar, e<? super AppBarModule$observeViewModel$1> eVar) {
        super(2, eVar);
        this.this$0 = bVar;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-850025790") ? (e) iSurgeon.surgeon$dispatch("-850025790", new Object[]{this, obj, eVar}) : new AppBarModule$observeViewModel$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930189468")) {
            return iSurgeon.surgeon$dispatch("-930189468", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        b bVar = this.this$0;
        AncAppBarLayout ancAppBarLayout = bVar.f;
        if (ancAppBarLayout != null) {
            d dVar = bVar.d;
            if (dVar == null) {
                i.o("viewModel");
                throw null;
            }
            List<wx.a> listY0 = dVar.Y0();
            d dVar2 = this.this$0.d;
            if (dVar2 == null) {
                i.o("viewModel");
                throw null;
            }
            List<wx.a> listX0 = dVar2.X0();
            d dVar3 = this.this$0.d;
            if (dVar3 == null) {
                i.o("viewModel");
                throw null;
            }
            ancAppBarLayout.setData(listY0, listX0, dVar3.V0());
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull l lVar, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1771572525") ? iSurgeon.surgeon$dispatch("1771572525", new Object[]{this, lVar, eVar}) : create(lVar, eVar).invokeSuspend(l.a);
    }
}
