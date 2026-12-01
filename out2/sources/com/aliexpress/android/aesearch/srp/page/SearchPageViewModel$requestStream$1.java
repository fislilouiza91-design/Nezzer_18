package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.srp.page.SearchPageViewModel$requestStream$1", f = "SearchPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SearchPageViewModel$requestStream$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ z10.i $effective;
    int label;
    final /* synthetic */ SearchPageViewModel this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.page.SearchPageViewModel$requestStream$1$1, reason: invalid class name */
    public static final class AnonymousClass1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SearchPageViewModel a;

        public AnonymousClass1(SearchPageViewModel searchPageViewModel) {
            this.a = searchPageViewModel;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1022496898")) {
                iSurgeon.surgeon$dispatch("-1022496898", new Object[]{this});
                return;
            }
            SearchPageViewModel searchPageViewModel = this.a;
            kotlinx.coroutines.internal.f fVar = searchPageViewModel.k;
            ax1.b bVar = q0.a;
            kotlinx.coroutines.f.a(fVar, u.a.m0(), (CoroutineStart) null, new SearchPageViewModel$requestStream$1$1$onCompleted$1(searchPageViewModel, null), 2);
        }

        public final void b(@NotNull z10.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1034755468")) {
                iSurgeon.surgeon$dispatch("-1034755468", new Object[]{this, bVar});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "errorInfo");
            SearchPageViewModel searchPageViewModel = this.a;
            searchPageViewModel.F1();
            searchPageViewModel.E1();
            ax1.b bVar2 = q0.a;
            kotlinx.coroutines.f.a(searchPageViewModel.k, u.a.m0(), (CoroutineStart) null, new SearchPageViewModel$requestStream$1$1$onError$1(searchPageViewModel, bVar, null), 2);
        }

        public final void c(@NotNull a20.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "593526709")) {
                iSurgeon.surgeon$dispatch("593526709", new Object[]{this, cVar});
                return;
            }
            SearchPageViewModel searchPageViewModel = this.a;
            SearchPageViewModel.S0(searchPageViewModel, cVar);
            SearchPageViewModel.T0(searchPageViewModel, cVar);
            try {
                k kVarO0 = SearchPageViewModel.O0(searchPageViewModel, SearchPageViewModel.N0(searchPageViewModel, searchPageViewModel.b.b(cVar, true, 1), searchPageViewModel.d1()));
                ax1.b bVar = q0.a;
                kotlinx.coroutines.f.a(searchPageViewModel.k, u.a.m0(), (CoroutineStart) null, new SearchPageViewModel$requestStream$1$1$onFirstChunk$1(searchPageViewModel, kVarO0, null), 2);
            } catch (Exception e) {
                SearchPageViewModel.P0(searchPageViewModel, e, "refresh");
            }
        }

        public final void d(@NotNull List<? extends wx.a> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1472977790")) {
                iSurgeon.surgeon$dispatch("-1472977790", new Object[]{this, list});
            } else {
                if (list.isEmpty()) {
                    return;
                }
                SearchPageViewModel searchPageViewModel = this.a;
                kotlinx.coroutines.internal.f fVar = searchPageViewModel.k;
                ax1.b bVar = q0.a;
                kotlinx.coroutines.f.a(fVar, u.a.m0(), (CoroutineStart) null, new SearchPageViewModel$requestStream$1$1$onSupplementCells$1(searchPageViewModel, list, null), 2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPageViewModel$requestStream$1(SearchPageViewModel searchPageViewModel, z10.i iVar, kotlin.coroutines.e<? super SearchPageViewModel$requestStream$1> eVar) {
        super(2, eVar);
        this.this$0 = searchPageViewModel;
        this.$effective = iVar;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1659228151") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1659228151", new Object[]{this, obj, eVar}) : new SearchPageViewModel$requestStream$1(this.this$0, this.$effective, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886450179")) {
            return iSurgeon.surgeon$dispatch("-886450179", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        SearchPageViewModel searchPageViewModel = this.this$0;
        searchPageViewModel.a.d(this.$effective, new AnonymousClass1(searchPageViewModel));
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1455030092") ? iSurgeon.surgeon$dispatch("1455030092", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
