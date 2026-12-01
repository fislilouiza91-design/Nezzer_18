package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.srp.page.SearchPageViewModel$loadMore$1", f = "SearchPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SearchPageViewModel$loadMore$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ z10.i $effective;
    final /* synthetic */ int $nextPage;
    int label;
    final /* synthetic */ SearchPageViewModel this$0;

    public static final class a implements g.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SearchPageViewModel a;
        public final /* synthetic */ int b;

        public a(SearchPageViewModel searchPageViewModel, int i) {
            this.a = searchPageViewModel;
            this.b = i;
        }

        @Override // com.aliexpress.android.aesearch.srp.page.g.a
        public final void a(@NotNull a20.c cVar) {
            int i = this.b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2036465441")) {
                iSurgeon.surgeon$dispatch("-2036465441", new Object[]{this, cVar});
                return;
            }
            kotlin.jvm.internal.i.f(cVar, "result");
            SearchPageViewModel searchPageViewModel = this.a;
            SearchPageViewModel.S0(searchPageViewModel, cVar);
            SearchPageViewModel.T0(searchPageViewModel, cVar);
            try {
                k kVarN0 = SearchPageViewModel.N0(searchPageViewModel, searchPageViewModel.b.b(cVar, false, i), searchPageViewModel.d1());
                if (cVar.h() && !cVar.a().isEmpty()) {
                    searchPageViewModel.s = i;
                }
                searchPageViewModel.o1().j(kVarN0);
            } catch (Exception e) {
                SearchPageViewModel.P0(searchPageViewModel, e, "loadMore");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPageViewModel$loadMore$1(SearchPageViewModel searchPageViewModel, z10.i iVar, int i, kotlin.coroutines.e<? super SearchPageViewModel$loadMore$1> eVar) {
        super(2, eVar);
        this.this$0 = searchPageViewModel;
        this.$effective = iVar;
        this.$nextPage = i;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834469601") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-834469601", new Object[]{this, obj, eVar}) : new SearchPageViewModel$loadMore$1(this.this$0, this.$effective, this.$nextPage, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352478297")) {
            return iSurgeon.surgeon$dispatch("-352478297", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        SearchPageViewModel searchPageViewModel = this.this$0;
        searchPageViewModel.a.c(this.$effective, new a(searchPageViewModel, this.$nextPage));
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "329092726") ? iSurgeon.surgeon$dispatch("329092726", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
