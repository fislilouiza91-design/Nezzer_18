package com.alibaba.global.verifysdk.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import lj.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/verifysdk/base/a;", "Landroidx/fragment/app/Fragment;", "Lsk/b;", "<init>", "()V", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFragment.kt\ncom/alibaba/global/verifysdk/base/BaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public abstract class a extends Fragment implements sk.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f12523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public VerifyEntryActivity f12524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public InitData.RenderData f12525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f12526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public vk.b f12527e;

    public abstract void E2(@Nullable InitData.Navigation navigation);

    public abstract void F2(@NotNull View view);

    public final void G2() {
        vk.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272412692")) {
            iSurgeon.surgeon$dispatch("-1272412692", new Object[]{this});
            return;
        }
        if (getHost() == null || (bVar = this.f12527e) == null || !bVar.isShowing()) {
            return;
        }
        try {
            vk.b bVar2 = this.f12527e;
            i.c(bVar2);
            bVar2.dismiss();
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final String H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1593896777") ? (String) iSurgeon.surgeon$dispatch("-1593896777", new Object[]{this}) : this.f12526d;
    }

    public abstract int I2();

    @Nullable
    public final InitData.RenderData J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "520296596") ? (InitData.RenderData) iSurgeon.surgeon$dispatch("520296596", new Object[]{this}) : this.f12525c;
    }

    @NotNull
    public final com.alibaba.global.verifysdk.a.InterfaceC0101a K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031072421")) {
            return (com.alibaba.global.verifysdk.a.InterfaceC0101a) iSurgeon.surgeon$dispatch("-2031072421", new Object[]{this});
        }
        VerifyEntryActivity verifyEntryActivity = this.f12524b;
        if (verifyEntryActivity != null) {
            return verifyEntryActivity;
        }
        i.o("resultCallback");
        throw null;
    }

    public final void L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101311528")) {
            iSurgeon.surgeon$dispatch("-2101311528", new Object[]{this});
            return;
        }
        f fVar = sk.a.f15916b;
        if (fVar != null) {
            fVar.e(this, getPage());
        }
        f fVar2 = sk.a.f15916b;
        if (fVar2 != null) {
            fVar2.c(this, getPage());
        }
    }

    public abstract void M2(@NotNull JSONObject jSONObject);

    public final void N2(@NotNull VerifyEntryActivity verifyEntryActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185039644")) {
            iSurgeon.surgeon$dispatch("1185039644", new Object[]{this, verifyEntryActivity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1615113471")) {
            iSurgeon2.surgeon$dispatch("1615113471", new Object[]{this, verifyEntryActivity});
        } else {
            this.f12524b = verifyEntryActivity;
        }
    }

    public final void O2(@Nullable InitData.RenderData renderData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551894573")) {
            iSurgeon.surgeon$dispatch("-1551894573", new Object[]{this, renderData});
            return;
        }
        if (renderData != null) {
            this.f12525c = renderData;
            JSONObject pageData = renderData.getPageData();
            if (pageData != null) {
                M2(pageData);
            }
        }
    }

    public final void P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054029843")) {
            iSurgeon.surgeon$dispatch("-2054029843", new Object[]{this});
            return;
        }
        if (getHost() == null) {
            return;
        }
        if (this.f12527e == null) {
            Context context = getContext();
            String string = getString(2131889128);
            i.c(context);
            vk.b bVar = new vk.b(context, 2131952175);
            bVar.setContentView(2131559614);
            bVar.setCancelable(false);
            if (string != null && !string.equals(CodeInputView.EMPTY_TEXT)) {
                View viewFindViewById = bVar.findViewById(2131367556);
                i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewFindViewById;
                textView.setText(string);
                textView.setVisibility(0);
            }
            this.f12527e = bVar;
        }
        vk.b bVar2 = this.f12527e;
        i.c(bVar2);
        bVar2.show();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105018355")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2105018355", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void generateNewPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701135446")) {
            iSurgeon.surgeon$dispatch("1701135446", new Object[]{this});
        } else {
            this.f12523a = UUID.randomUUID().toString();
        }
    }

    @Nullable
    public final Activity getHostActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2022209014") ? (Activity) iSurgeon.surgeon$dispatch("-2022209014", new Object[]{this}) : getActivity();
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932054279")) {
            return (Map) iSurgeon.surgeon$dispatch("-1932054279", new Object[]{this});
        }
        InitData.RenderData renderData = this.f12525c;
        return i0.s(q.g(renderData != null ? renderData.getPageUt() : null, null));
    }

    @NotNull
    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502106805")) {
            return (String) iSurgeon.surgeon$dispatch("1502106805", new Object[]{this});
        }
        String str = this.f12523a;
        if (str == null || str.length() == 0) {
            generateNewPageId();
        }
        String str2 = this.f12523a;
        i.c(str2);
        return str2;
    }

    @Override // sk.b
    @Nullable
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447795166") ? (String) iSurgeon.surgeon$dispatch("447795166", new Object[]{this}) : sk.b.a.a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932136944")) {
            iSurgeon.surgeon$dispatch("-1932136944", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(VerifyEntryActivity.PAGE_DATA_KEY) : null;
        if (serializable != null && (serializable instanceof InitData.RenderData)) {
            O2((InitData.RenderData) serializable);
        }
        this.f12526d = arguments != null ? arguments.getString(VerifyEntryActivity.TOKEN_KEY) : null;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315336844")) {
            return (View) iSurgeon.surgeon$dispatch("-315336844", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(I2(), viewGroup, false);
        i.e(viewInflate, "view");
        F2(viewInflate);
        InitData.RenderData renderData = this.f12525c;
        q.f(renderData != null ? renderData.getPageUt() : null, null, i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
        InitData.RenderData renderData2 = this.f12525c;
        E2(renderData2 != null ? renderData2.getNavigation() : null);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131063052")) {
            iSurgeon.surgeon$dispatch("-2131063052", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.onHiddenChanged(z10);
        try {
            if (z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-220605027")) {
                    iSurgeon2.surgeon$dispatch("-220605027", new Object[]{this});
                } else {
                    f fVar = sk.a.f15916b;
                    if (fVar != null) {
                        fVar.d(this);
                    }
                }
            } else {
                L2();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157384940")) {
            iSurgeon.surgeon$dispatch("-1157384940", new Object[]{this});
            return;
        }
        super.onPause();
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-220605027")) {
                iSurgeon2.surgeon$dispatch("-220605027", new Object[]{this});
            } else {
                f fVar = sk.a.f15916b;
                if (fVar != null) {
                    fVar.d(this);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128591731")) {
            iSurgeon.surgeon$dispatch("128591731", new Object[]{this});
            return;
        }
        super.onResume();
        try {
            L2();
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
