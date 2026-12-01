package com.aliexpress.android.aesearch.srp.share.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import z10.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz10/n;", "result", "Lkotlin/l;", "invoke", "(Lz10/n;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SearchListViewModel$dispatchRequest$1$started$1 extends Lambda implements l<n, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $positionOffset;
    final /* synthetic */ int $requestPage;
    final /* synthetic */ SearchListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchListViewModel$dispatchRequest$1$started$1(SearchListViewModel searchListViewModel, int i, boolean z, int i2) {
        super(1);
        this.this$0 = searchListViewModel;
        this.$positionOffset = i;
        this.$isRefresh = z;
        this.$requestPage = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m599invoke$lambda0(SearchListViewModel searchListViewModel, b20.c cVar, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23670812")) {
            iSurgeon.surgeon$dispatch("23670812", new Object[]{searchListViewModel, cVar, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        i.f(searchListViewModel, "this$0");
        i.f(cVar, "$parsed");
        SearchListViewModel.S0(searchListViewModel, cVar, z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-1, reason: not valid java name */
    public static final void m600invoke$lambda1(SearchListViewModel searchListViewModel, n nVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012451039")) {
            iSurgeon.surgeon$dispatch("-1012451039", new Object[]{searchListViewModel, nVar, Boolean.valueOf(z)});
            return;
        }
        i.f(searchListViewModel, "this$0");
        i.f(nVar, "$result");
        SearchListViewModel.P0(searchListViewModel, ((n.a) nVar).a(), z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((n) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538676744")) {
            iSurgeon.surgeon$dispatch("1538676744", new Object[]{this, nVar});
            return;
        }
        i.f(nVar, "result");
        if (!(nVar instanceof n.b)) {
            if (nVar instanceof n.a) {
                SearchListViewModel searchListViewModel = this.this$0;
                searchListViewModel.f.invoke(new d(searchListViewModel, nVar, this.$isRefresh));
                return;
            }
            return;
        }
        n.b bVar = (n.b) nVar;
        final b20.c cVarA = this.this$0.c.a(bVar.a(), bVar.c(), this.$positionOffset, this.this$0.d);
        final SearchListViewModel searchListViewModel2 = this.this$0;
        l<Runnable, kotlin.l> lVar = searchListViewModel2.f;
        final boolean z = this.$isRefresh;
        final int i = this.$requestPage;
        lVar.invoke(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.share.viewmodel.c
            @Override // java.lang.Runnable
            public final void run() {
                SearchListViewModel$dispatchRequest$1$started$1.m599invoke$lambda0(searchListViewModel2, cVarA, z, i);
            }
        });
    }
}
