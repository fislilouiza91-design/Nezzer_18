package com.aliexpress.channel.hybrid.multitab;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.channel.hybrid.base.AbstractHybridChannelFragment;
import com.aliexpress.channel.hybrid.multitab.model.HybridTabUrlBean;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pa0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/MultiTabFragment;", "Lcom/aliexpress/channel/hybrid/base/AbstractHybridChannelFragment;", "<init>", "()V", "a", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class MultiTabFragment extends AbstractHybridChannelFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();
    public HybridTabUrlBean f;
    public final qa0.a g = new qa0.a(this);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final MultiTabFragment a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "642050643")) {
                return (MultiTabFragment) iSurgeon.surgeon$dispatch("642050643", new Object[]{this, str});
            }
            MultiTabFragment multiTabFragment = new MultiTabFragment();
            Bundle bundleA = c.a(DialogData.ActionBtn.ACTION_URL, str);
            l lVar = l.a;
            multiTabFragment.setArguments(bundleA);
            return multiTabFragment;
        }
    }

    @NotNull
    public final BaseChannelGopPresenter E2(@NotNull com.aliexpress.component.ahe.ext.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918391457")) {
            return (BaseChannelGopPresenter) iSurgeon.surgeon$dispatch("918391457", new Object[]{this, aVar});
        }
        i.f(aVar, "extEngine");
        J2();
        return new b(this.f, getPage(), aVar);
    }

    @NotNull
    public final String F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "836762521") ? (String) iSurgeon.surgeon$dispatch("836762521", new Object[]{this}) : "hybridTab";
    }

    public final void J2() {
        Bundle arguments;
        Object obj;
        String selectTabUrl;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552072384")) {
            iSurgeon.surgeon$dispatch("552072384", new Object[]{this});
            return;
        }
        if (this.f == null && (arguments = getArguments()) != null) {
            try {
                String string = arguments.getString(DialogData.ActionBtn.ACTION_URL);
                if (string != null && !TextUtils.isEmpty(string)) {
                    this.f = new HybridTabUrlBean(string);
                }
                HybridTabUrlBean hybridTabUrlBean = this.f;
                l lVar = null;
                if (hybridTabUrlBean != null && (selectTabUrl = hybridTabUrlBean.getSelectTabUrl()) != null) {
                    try {
                        IAdcService iAdcService = (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
                        if (iAdcService != null) {
                            IAdcService.dataPrefetchStart$default(iAdcService, selectTabUrl, null, 2, null);
                            lVar = l.a;
                        }
                        obj2 = Result.constructor-impl(lVar);
                    } catch (Throwable th) {
                        obj2 = Result.constructor-impl(g.a(th));
                    }
                    lVar = Result.box-impl(obj2);
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Result.box-impl(obj);
        }
    }

    @Override // com.aliexpress.channel.hybrid.base.AbstractHybridChannelFragment
    public final void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382257683")) {
            iSurgeon.surgeon$dispatch("-382257683", new Object[]{this});
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1736288487") ? (String) iSurgeon.surgeon$dispatch("-1736288487", new Object[]{this}) : "HybridMultiTabChannel";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1161706335") ? (String) iSurgeon.surgeon$dispatch("1161706335", new Object[]{this}) : "HybridMultiTabChannel";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21844315")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("21844315", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236696401")) {
            iSurgeon.surgeon$dispatch("1236696401", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        this.g.a(H2());
        J2();
        H2().d().x();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512683411")) {
            return (View) iSurgeon.surgeon$dispatch("512683411", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559388, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(2131366105);
        i.e(viewFindViewById, "view.findViewById(R.id.root_container)");
        this.g.b((ViewGroup) viewFindViewById);
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006505681")) {
            iSurgeon.surgeon$dispatch("2006505681", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.base.AEBasicFragment*/.onDestroy();
            this.g.c();
        }
    }

    @Override // com.aliexpress.channel.hybrid.base.AbstractHybridChannelFragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void onHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767229523")) {
            iSurgeon.surgeon$dispatch("767229523", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super/*tf0.b*/.onHiddenChanged(z);
            this.g.d(z);
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69485930")) {
            iSurgeon.surgeon$dispatch("69485930", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super.onViewCreated(view, bundle);
        this.g.e(G2(), I2());
    }
}
