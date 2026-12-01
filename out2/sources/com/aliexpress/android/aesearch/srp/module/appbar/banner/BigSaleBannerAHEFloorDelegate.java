package com.aliexpress.android.aesearch.srp.module.appbar.banner;

import am1.d;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ax1.b;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xz.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BigSaleBannerAHEFloorDelegate extends sz.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus d;

    @NotNull
    public final Context e;

    @NotNull
    public final e f;

    @NotNull
    public final f g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigSaleBannerAHEFloorDelegate(@Nullable final x0 x0Var, @NotNull SearchEventBus searchEventBus, @NotNull Context context, @Nullable l<? super String, kotlin.l> lVar, @Nullable l<? super JSONObject, kotlin.l> lVar2) {
        super(x0Var, lVar, lVar2);
        i.f(searchEventBus, "eventBus");
        this.d = searchEventBus;
        this.e = context;
        this.f = new e();
        a2 a2VarA = d.a();
        b bVar = q0.a;
        f fVarA = f0.a(h.a.a.b(u.a.m0(), a2VarA));
        this.g = fVarA;
        searchEventBus.d("event_banner_preload_trigger", this, fVarA, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.banner.BigSaleBannerAHEFloorDelegate.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m495invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m495invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-818139792")) {
                    iSurgeon.surgeon$dispatch("-818139792", new Object[]{this});
                    return;
                }
                x0 x0Var2 = x0Var;
                if (x0Var2 == null) {
                    return;
                }
                BigSaleBannerAHEFloorDelegate bigSaleBannerAHEFloorDelegate = this;
                bigSaleBannerAHEFloorDelegate.f.f(bigSaleBannerAHEFloorDelegate.e, x0Var2);
            }
        });
    }

    @Override // sz.a, st.a
    @NotNull
    public final ANCHolder<sz.b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1158326894")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1158326894", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        frameLayout.setClickable(true);
        return new BigSaleBannerAHEFloorHolder(frameLayout, this.f, s(), u(), t());
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389014309")) {
            iSurgeon.surgeon$dispatch("-389014309", new Object[]{this});
            return;
        }
        this.f.d();
        this.d.h(this);
        f0.b(this.g);
    }
}
