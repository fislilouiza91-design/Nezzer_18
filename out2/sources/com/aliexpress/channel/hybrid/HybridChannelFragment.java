package com.aliexpress.channel.hybrid;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.base.AbstractHybridChannelFragment;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Metadata;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import na0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/channel/hybrid/HybridChannelFragment;", "Lcom/aliexpress/channel/hybrid/base/AbstractHybridChannelFragment;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class HybridChannelFragment extends AbstractHybridChannelFragment implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();
    public final e f = f.b(new kv1.a<na0.a>() { // from class: com.aliexpress.channel.hybrid.HybridChannelFragment$decorationManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        public final a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "873532645") ? (a) iSurgeon.surgeon$dispatch("873532645", new Object[]{this}) : new a(this.this$0);
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HybridChannelFragment a(@NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1363908206")) {
                return (HybridChannelFragment) iSurgeon.surgeon$dispatch("1363908206", new Object[]{this, bundle});
            }
            HybridChannelFragment hybridChannelFragment = new HybridChannelFragment();
            hybridChannelFragment.setArguments(bundle);
            return hybridChannelFragment;
        }
    }

    @NotNull
    public final BaseChannelGopPresenter E2(@NotNull com.aliexpress.component.ahe.ext.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594688646")) {
            return (BaseChannelGopPresenter) iSurgeon.surgeon$dispatch("-594688646", new Object[]{this, aVar});
        }
        i.f(aVar, "extEngine");
        return new oa0.a(aVar);
    }

    @NotNull
    public final String F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1358876722") ? (String) iSurgeon.surgeon$dispatch("1358876722", new Object[]{this}) : "hybrid";
    }

    public final na0.a J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return (na0.a) (InstrumentAPI.support(iSurgeon, "-1333310067") ? iSurgeon.surgeon$dispatch("-1333310067", new Object[]{this}) : this.f.getValue());
    }

    public final void K2(String str) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1840223637")) {
            iSurgeon.surgeon$dispatch("-1840223637", new Object[]{this, str});
            return;
        }
        c cVarB = c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null) {
            return;
        }
        iAppConfigA.isDebug();
    }

    @Override // com.aliexpress.channel.hybrid.base.AbstractHybridChannelFragment
    public final void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191468230")) {
            iSurgeon.surgeon$dispatch("1191468230", new Object[]{this});
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1501065504") ? (String) iSurgeon.surgeon$dispatch("1501065504", new Object[]{this}) : "HybridChannel";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1559535048") ? (String) iSurgeon.surgeon$dispatch("-1559535048", new Object[]{this}) : "kvenue";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837989836")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-837989836", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758810602")) {
            iSurgeon.surgeon$dispatch("1758810602", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        J2().a(H2());
        H2().d().x();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575110822")) {
            return (View) iSurgeon.surgeon$dispatch("-1575110822", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559381, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(2131366105);
        i.e(viewFindViewById, "view.findViewById(R.id.root_container)");
        J2().b((ViewGroup) viewFindViewById);
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146671530")) {
            iSurgeon.surgeon$dispatch("1146671530", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.base.AEBasicFragment*/.onDestroy();
            J2().c();
        }
    }

    @Override // com.aliexpress.channel.hybrid.base.AbstractHybridChannelFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763179451")) {
            iSurgeon.surgeon$dispatch("-763179451", new Object[]{this});
            return;
        }
        super.onDestroyView();
        EventCenter.b().f(this);
        _$_clearFindViewByIdCache();
    }

    public void onEventHandler(@Nullable EventBean event) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587052292")) {
            iSurgeon.surgeon$dispatch("587052292", new Object[]{this, event});
            return;
        }
        if (event == null) {
            return;
        }
        c cVarB = c.b();
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
            K2("onEventHandler: " + event.getEventName());
        }
        if (i.a(event.getEventName(), "adc_refresh_event") && event.getEventId() == 267390992) {
            H2().r();
        }
    }

    public final void onHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921839270")) {
            iSurgeon.surgeon$dispatch("-1921839270", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super/*tf0.b*/.onHiddenChanged(z);
            J2().d(z);
        }
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457332088")) {
            iSurgeon.surgeon$dispatch("1457332088", new Object[]{this, aVar});
            return;
        }
        super/*com.aliexpress.framework.base.AEBasicFragment*/.onInVisible(aVar);
        EventCenter.b().f(this);
        K2("onEventHandler unregister onInvisible");
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702881539")) {
            iSurgeon.surgeon$dispatch("702881539", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super.onViewCreated(view, bundle);
        J2().e(G2(), I2());
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208484979")) {
            iSurgeon.surgeon$dispatch("208484979", new Object[]{this, aVar});
            return;
        }
        super/*com.aliexpress.framework.base.AEBasicFragment*/.onVisible(aVar);
        EventCenter.b().e(this, new EventType[]{EventType.build("adc_refresh_event", 267390992)});
        K2("EventHandler register visible");
    }
}
