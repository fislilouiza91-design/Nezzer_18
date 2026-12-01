package com.aliexpress.adc.sdk.pullrefresh;

import android.view.View;
import android.view.ViewGroup;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.global.payment.paypal.c;
import com.alibaba.global.payment.ui.widgets.n0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$pullRefreshListener$2;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements IPullRefreshLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public SwipeRefreshLayout a;

    public static boolean d(PullRefreshDelegate$pullRefreshListener$2.a aVar, SwipeRefreshLayout swipeRefreshLayout, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601984141")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-601984141", new Object[]{aVar, swipeRefreshLayout, view})).booleanValue();
        }
        i.f(aVar, "$listener");
        return aVar.a();
    }

    public static void e(PullRefreshDelegate$pullRefreshListener$2.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640603175")) {
            iSurgeon.surgeon$dispatch("640603175", new Object[]{aVar});
            return;
        }
        i.f(aVar, "$listener");
        aVar.b();
        EventCenter.b().d(EventBean.build(EventType.build("adc_refresh_event", 267390992), (Object) null));
    }

    @Override // com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout
    public final void a(@NotNull IPullRefreshLayout.ColorScheme colorScheme) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1167135228")) {
            iSurgeon.surgeon$dispatch("-1167135228", new Object[]{this, colorScheme});
        } else {
            i.f(colorScheme, "colorScheme");
        }
    }

    @Override // com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout
    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485580049")) {
            iSurgeon.surgeon$dispatch("-1485580049", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.setRefreshing(z);
        }
    }

    @Override // com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout
    public final void c(@NotNull PullRefreshDelegate$pullRefreshListener$2.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074555963")) {
            iSurgeon.surgeon$dispatch("-2074555963", new Object[]{this, aVar});
            return;
        }
        i.f(aVar, "listener");
        SwipeRefreshLayout swipeRefreshLayout = this.a;
        swipeRefreshLayout.setOnRefreshListener(new c(aVar));
        swipeRefreshLayout.setOnChildScrollUpCallback(new n0(aVar));
    }

    @Override // com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout
    @NotNull
    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362240674")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("362240674", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-795198502") ? (ViewGroup) iSurgeon2.surgeon$dispatch("-795198502", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout
    public final void setBackgroundColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905675994")) {
            iSurgeon.surgeon$dispatch("905675994", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a.setBackgroundColor(i);
        }
    }

    @Override // com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout
    public final void setEnabled(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894793193")) {
            iSurgeon.surgeon$dispatch("-894793193", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.setEnabled(z);
        }
    }
}
