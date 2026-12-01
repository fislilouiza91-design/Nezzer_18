package com.aliexpress.w.library.page.open.fragment;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.global.payment.ui.widgets.s0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.UnifiedFailurePageData;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import hd1.z;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/UnifiedFailureFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UnifiedFailureFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a q = new a();
    public z n;

    @Nullable
    public UnifiedFailurePageData o;

    @NotNull
    public final LinkedHashMap p = new LinkedHashMap();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UnifiedFailureFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1070818109") ? (UnifiedFailureFragment) iSurgeon.surgeon$dispatch("1070818109", new Object[]{this}) : new UnifiedFailureFragment();
        }
    }

    public static void n3(UnifiedFailureFragment unifiedFailureFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530891454")) {
            iSurgeon.surgeon$dispatch("1530891454", new Object[]{unifiedFailureFragment, view});
        } else {
            kotlin.jvm.internal.i.f(unifiedFailureFragment, "this$0");
            unifiedFailureFragment.finishActivity();
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84641560")) {
            iSurgeon.surgeon$dispatch("84641560", new Object[]{this, view});
            return;
        }
        z zVarA = z.a(view);
        kotlin.jvm.internal.i.e(zVarA, "bind(root)");
        this.n = zVarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63415034")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-63415034", new Object[]{this})).intValue();
        }
        return 2131560059;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        String errorMsg;
        String errorTitle;
        String icon;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918019618")) {
            iSurgeon.surgeon$dispatch("1918019618", new Object[]{this});
            return;
        }
        super.H2();
        if (this.o == null) {
            return;
        }
        z zVar = this.n;
        if (zVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        zVar.d.setVisibility(8);
        UnifiedFailurePageData unifiedFailurePageData = this.o;
        if (unifiedFailurePageData != null && (icon = unifiedFailurePageData.getIcon()) != null) {
            z zVar2 = this.n;
            if (zVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            zVar2.a.load(icon);
        }
        UnifiedFailurePageData unifiedFailurePageData2 = this.o;
        if (unifiedFailurePageData2 != null && (errorTitle = unifiedFailurePageData2.getErrorTitle()) != null) {
            z zVar3 = this.n;
            if (zVar3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            zVar3.e.setText(errorTitle);
        }
        UnifiedFailurePageData unifiedFailurePageData3 = this.o;
        if (unifiedFailurePageData3 != null && (errorMsg = unifiedFailurePageData3.getErrorMsg()) != null) {
            z zVar4 = this.n;
            if (zVar4 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            zVar4.f.setText(u1.b.a(errorMsg));
            z zVar5 = this.n;
            if (zVar5 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            id1.b.a(zVar5.f, null, 60);
        }
        UnifiedFailurePageData unifiedFailurePageData4 = this.o;
        String buttonText = unifiedFailurePageData4 != null ? unifiedFailurePageData4.getButtonText() : null;
        if (buttonText == null || w.E(buttonText)) {
            z zVar6 = this.n;
            if (zVar6 != null) {
                zVar6.g.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        z zVar7 = this.n;
        if (zVar7 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        zVar7.g.setVisibility(0);
        z zVar8 = this.n;
        if (zVar8 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        UnifiedFailurePageData unifiedFailurePageData5 = this.o;
        zVar8.g.setText(unifiedFailurePageData5 != null ? unifiedFailurePageData5.getButtonText() : null);
        z zVar9 = this.n;
        if (zVar9 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        zVar9.g.setBackground(getResources().getDrawable(2131233088));
        z zVar10 = this.n;
        if (zVar10 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        zVar10.g.setTextColor(-1);
        z zVar11 = this.n;
        if (zVar11 != null) {
            zVar11.g.setOnClickListener(new s0(this, 5));
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304764352")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("304764352", new Object[]{this});
        }
        z zVar = this.n;
        if (zVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = zVar.b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888858685")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("888858685", new Object[]{this});
        }
        z zVar = this.n;
        if (zVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = zVar.c;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-490629310") ? (String) iSurgeon.surgeon$dispatch("-490629310", new Object[]{this}) : "register_check_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "920428555") ? (String) iSurgeon.surgeon$dispatch("920428555", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380310486")) {
            iSurgeon.surgeon$dispatch("380310486", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122074923")) {
            iSurgeon.surgeon$dispatch("-2122074923", new Object[]{this});
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543295111")) {
            iSurgeon.surgeon$dispatch("543295111", new Object[]{this, jSONObject});
            return;
        }
        try {
            UnifiedFailurePageData unifiedFailurePageData = (UnifiedFailurePageData) JSON.toJavaObject(jSONObject, UnifiedFailurePageData.class);
            if (unifiedFailurePageData != null) {
                this.o = unifiedFailurePageData;
                String errorCode = unifiedFailurePageData.getErrorCode();
                if (errorCode != null) {
                    this.p.put("errorCode", errorCode);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
