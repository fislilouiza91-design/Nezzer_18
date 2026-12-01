package com.aliexpress.android.aesearch.srp.module.appbar.sortbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<b, SortBarHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus a;

    public a(@NotNull SearchEventBus searchEventBus) {
        i.f(searchEventBus, "eventBus");
        this.a = searchEventBus;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        SortBarHolder sortBarHolder = (SortBarHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721078350")) {
            iSurgeon.surgeon$dispatch("721078350", new Object[]{this, sortBarHolder, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(sortBarHolder, "holder");
        i.f(bVar, "item");
        sortBarHolder.T(bVar);
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarDelegate$onCreateViewHolder$1] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarDelegate$onCreateViewHolder$2] */
    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504987326")) {
            return (SortBarHolder) iSurgeon.surgeon$dispatch("1504987326", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131559281, viewGroup, false);
        i.e(viewInflate, "view");
        return new SortBarHolder(viewInflate, new q<String, String, String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarDelegate$onCreateViewHolder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, (String) obj2, (String) obj3);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2, @Nullable String str3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1803008349")) {
                    iSurgeon2.surgeon$dispatch("-1803008349", new Object[]{this, str, str2, str3});
                    return;
                }
                i.f(str, "sortType");
                i.f(str2, "sortOrder");
                z10.i iVar = new z10.i((Pair<String, String>[]) new Pair[]{new Pair("sortType", str), new Pair("sortOrder", str2)});
                iVar.d("pinPids");
                iVar.h(AHEWrapperView.MODULE_NAME, "ChangeFromSortBar");
                this.this$0.a.c(iVar, "event_page_refresh");
                this.this$0.a.c(null, "event_filter_applied");
            }
        }, new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarDelegate$onCreateViewHolder$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2033264466")) {
                    iSurgeon2.surgeon$dispatch("-2033264466", new Object[]{this, str});
                    return;
                }
                z10.i iVar = new z10.i();
                iVar.d("sortType", "sortOrder", "pinPids");
                iVar.h(AHEWrapperView.MODULE_NAME, "ChangeFromSortBar");
                this.this$0.a.c(iVar, "event_page_refresh");
                this.this$0.a.c(null, "event_filter_applied");
            }
        });
    }
}
