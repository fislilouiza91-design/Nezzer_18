package com.aliexpress.w.library.page.open.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenStepsPageData;
import com.aliexpress.w.library.page.open.bean.ProcessItem;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import hd1.j;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenStepsFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenStepsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenStepsFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenStepsFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1864#2,3:160\n*S KotlinDebug\n*F\n+ 1 OpenStepsFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenStepsFragment\n*L\n85#1:160,3\n*E\n"})
public final class OpenStepsFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a r = new a();
    public hd1.i n;

    @Nullable
    public OpenStepsPageData o;
    public final int p = androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100717, (Resources.Theme) null);
    public final int q = androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100721, (Resources.Theme) null);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenStepsFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "660573385") ? (OpenStepsFragment) iSurgeon.surgeon$dispatch("660573385", new Object[]{this}) : new OpenStepsFragment();
        }
    }

    public static void n3(OpenStepsFragment openStepsFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658459060")) {
            iSurgeon.surgeon$dispatch("1658459060", new Object[]{openStepsFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openStepsFragment, "this$0");
        FragmentActivity activity = openStepsFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349013059")) {
            iSurgeon.surgeon$dispatch("-349013059", new Object[]{this, view});
            return;
        }
        hd1.i iVarA = hd1.i.a(view);
        kotlin.jvm.internal.i.e(iVarA, "bind(root)");
        this.n = iVarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570817109")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1570817109", new Object[]{this})).intValue();
        }
        return 2131560040;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1295002723")) {
            iSurgeon.surgeon$dispatch("-1295002723", new Object[]{this});
            return;
        }
        super.H2();
        OpenStepsPageData openStepsPageData = this.o;
        if (openStepsPageData == null) {
            return;
        }
        hd1.i iVar = this.n;
        if (iVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        iVar.e.setText(openStepsPageData.getTitle());
        hd1.i iVar2 = this.n;
        if (iVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenStepsPageData openStepsPageData2 = this.o;
        kotlin.jvm.internal.i.c(openStepsPageData2);
        iVar2.f.setText(openStepsPageData2.getSubTitle());
        hd1.i iVar3 = this.n;
        if (iVar3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenStepsPageData openStepsPageData3 = this.o;
        kotlin.jvm.internal.i.c(openStepsPageData3);
        iVar3.d.setText(openStepsPageData3.getButton());
        hd1.i iVar4 = this.n;
        if (iVar4 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        iVar4.d.setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, 7));
        hd1.i iVar5 = this.n;
        if (iVar5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        iVar5.a.removeAllViews();
        Context context = getContext();
        if (context != null) {
            l2.a.b(context).d(new Intent("refresh_pad_home"));
        }
        OpenStepsPageData openStepsPageData4 = this.o;
        kotlin.jvm.internal.i.c(openStepsPageData4);
        List<ProcessItem> processItems = openStepsPageData4.getProcessItems();
        if (processItems != null) {
            int i = 0;
            for (Object obj : processItems) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                ProcessItem processItem = (ProcessItem) obj;
                j jVarB = j.b(LayoutInflater.from(getContext()));
                kotlin.jvm.internal.i.e(jVarB, "inflate(\n               …is.context)\n            )");
                jVarB.c.setText(processItem.getText());
                hd1.i iVar6 = this.n;
                if (iVar6 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                iVar6.a.addView(jVarB.a());
                te.g gVarN = te.g.n();
                RequestParams requestParamsO0 = RequestParams.p().O0(processItem.getIcon());
                ImageView imageView = jVarB.b;
                gVarN.q(imageView, requestParamsO0);
                OpenStepsPageData openStepsPageData5 = this.o;
                kotlin.jvm.internal.i.c(openStepsPageData5);
                List<ProcessItem> processItems2 = openStepsPageData5.getProcessItems();
                if (i != (processItems2 != null ? processItems2.size() - 1 : 0)) {
                    View view = new View(getContext());
                    OpenStepsPageData openStepsPageData6 = this.o;
                    kotlin.jvm.internal.i.c(openStepsPageData6);
                    String doneStep = openStepsPageData6.getDoneStep();
                    if (i < (doneStep != null ? Integer.parseInt(doneStep) - 1 : 0)) {
                        view.setBackgroundColor(this.p);
                    } else {
                        view.setBackgroundColor(this.q);
                    }
                    hd1.i iVar7 = this.n;
                    if (iVar7 == null) {
                        kotlin.jvm.internal.i.o("binding");
                        throw null;
                    }
                    iVar7.a.addView(view);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.width = com.aliexpress.service.utils.a.a(getContext(), 0.5f);
                        marginLayoutParams.height = com.aliexpress.service.utils.a.a(getContext(), 22.5f);
                        marginLayoutParams.setMarginStart(imageView.getLayoutParams().width / 2);
                    }
                }
                i = i2;
            }
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118672379")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("118672379", new Object[]{this});
        }
        hd1.i iVar = this.n;
        if (iVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = iVar.b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "binding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233278558")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-233278558", new Object[]{this});
        }
        hd1.i iVar = this.n;
        if (iVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = iVar.c;
        kotlin.jvm.internal.i.e(openWalletPageBar, "binding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-752456515") ? (String) iSurgeon.surgeon$dispatch("-752456515", new Object[]{this}) : "pad_auth_success";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-245316368") ? (String) iSurgeon.surgeon$dispatch("-245316368", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456191023")) {
            return (Map) iSurgeon.surgeon$dispatch("-456191023", new Object[]{this});
        }
        Map<String, String> mapX2 = X2();
        mapX2.putAll(super.getKvMap());
        OpenStepsPageData openStepsPageData = this.o;
        if ((openStepsPageData != null ? openStepsPageData.getUtMap() : null) != null) {
            OpenStepsPageData openStepsPageData2 = this.o;
            kotlin.jvm.internal.i.c(openStepsPageData2);
            Map<String, String> utMap = openStepsPageData2.getUtMap();
            kotlin.jvm.internal.i.c(utMap);
            mapX2.putAll(utMap);
        }
        return mapX2;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "868631442") ? (String) iSurgeon.surgeon$dispatch("868631442", new Object[]{this}) : "Wallet_PaD_activation_success";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "309845510") ? (String) iSurgeon.surgeon$dispatch("309845510", new Object[]{this}) : "page_wallet_pad_activation_success";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172496913")) {
            iSurgeon.surgeon$dispatch("1172496913", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Back_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960867834")) {
            iSurgeon.surgeon$dispatch("960867834", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Exit_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669139518")) {
            iSurgeon.surgeon$dispatch("-669139518", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenStepsPageData openStepsPageData = (OpenStepsPageData) JSON.toJavaObject(jSONObject, OpenStepsPageData.class);
            if (openStepsPageData != null) {
                this.o = openStepsPageData;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565991426")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1565991426", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
