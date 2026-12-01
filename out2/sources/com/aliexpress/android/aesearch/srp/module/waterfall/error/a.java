package com.aliexpress.android.aesearch.srp.module.waterfall.error;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.framework.databusiness.CommonLoadingView;
import com.taobao.monitor.procedure.ViewToken;
import j00.c;
import j00.d;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "pageError";

    @Nullable
    public ViewGroup d;

    @Nullable
    public CommonLoadingView e;

    @Nullable
    public SearchPageViewModel f;

    public static void p(a aVar, View view) {
        String strD1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557580835")) {
            iSurgeon.surgeon$dispatch("-1557580835", new Object[]{aVar, view});
            return;
        }
        i.f(aVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "786787994")) {
            iSurgeon2.surgeon$dispatch("786787994", new Object[]{aVar});
        } else {
            HashMap map = new HashMap();
            SearchPageViewModel searchPageViewModel = aVar.f;
            if (searchPageViewModel != null && (strD1 = searchPageViewModel.d1()) != null && strD1.length() > 0) {
                map.put("keyword", strD1);
            }
            ke.i.F((String) null, "search_cant_load_refresh", map);
        }
        aVar.k(null, "event_page_retry");
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-708682088") ? (String) iSurgeon.surgeon$dispatch("-708682088", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1303278316")) {
            iSurgeon.surgeon$dispatch("-1303278316", new Object[]{this, dVar});
            return;
        }
        this.d = (ViewGroup) dVar.d().findViewById(2131363489);
        this.f = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1909159083")) {
            iSurgeon2.surgeon$dispatch("-1909159083", new Object[]{this});
        } else {
            n("event_direct_jump_fallback", new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.error.PageErrorModule$subscribeEvents$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m560invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m560invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1254651054")) {
                        iSurgeon3.surgeon$dispatch("1254651054", new Object[]{this});
                    } else {
                        this.this$0.r();
                    }
                }
            });
        }
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526961027")) {
            iSurgeon.surgeon$dispatch("-1526961027", new Object[]{this});
            return;
        }
        q();
        this.d = null;
        this.e = null;
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816523828")) {
            iSurgeon.surgeon$dispatch("816523828", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            return;
        }
        try {
            CommonLoadingView commonLoadingView = this.e;
            if (commonLoadingView != null) {
                commonLoadingView.dismiss(viewGroup);
            }
        } catch (Exception unused) {
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480705179")) {
            iSurgeon.surgeon$dispatch("480705179", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1861982196")) {
            iSurgeon2.surgeon$dispatch("1861982196", new Object[]{this, viewGroup});
        } else if (this.e == null) {
            CommonLoadingView commonLoadingView = new CommonLoadingView(viewGroup.getContext());
            commonLoadingView.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
            commonLoadingView.setReloadClickListener(new com.alibaba.aliexpress.android.search.widget.a(this, 2));
            this.e = commonLoadingView;
        }
        CommonLoadingView commonLoadingView2 = this.e;
        if (commonLoadingView2 != null) {
            commonLoadingView2.showInParent(viewGroup);
            commonLoadingView2.switchTo(CommonLoadingView.DIALOG_STATE.NETWORK_ERROR, (String) null);
        }
    }
}
