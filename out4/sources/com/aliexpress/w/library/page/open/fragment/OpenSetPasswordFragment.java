package com.aliexpress.w.library.page.open.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.r;
import com.aliexpress.android.moduleaisku.ui.a2;
import com.aliexpress.android.moduleaisku.ui.b2;
import com.aliexpress.android.moduleaisku.ui.z1;
import com.aliexpress.module.widget.widget.AECoin2x2NormalWidget;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SetPasswordPageData;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.page.open.vm.v;
import com.aliexpress.w.library.widget.CodeInputView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenSetPasswordFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenSetPasswordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenSetPasswordFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenSetPasswordFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
public class OpenSetPasswordFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public hd1.b o;
    public SimpleViewModel p;

    @Nullable
    public SetPasswordPageData q;
    public final int n = 6;

    @NotNull
    public final io.reactivex.disposables.a r = new io.reactivex.disposables.a();

    public static void n3(OpenSetPasswordFragment openSetPasswordFragment, SimpleViewModel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251362487")) {
            iSurgeon.surgeon$dispatch("-251362487", new Object[]{openSetPasswordFragment, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(openSetPasswordFragment, "this$0");
        kotlin.jvm.internal.i.e(aVar, "error");
        openSetPasswordFragment.A3(aVar);
    }

    public static void o3(CodeInputView codeInputView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299701558")) {
            iSurgeon.surgeon$dispatch("-1299701558", new Object[]{codeInputView});
        } else {
            codeInputView.showSoftKeyboard();
        }
    }

    public static void p3(final OpenSetPasswordFragment openSetPasswordFragment, OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800632847")) {
            iSurgeon.surgeon$dispatch("800632847", new Object[]{openSetPasswordFragment, openWalletData});
            return;
        }
        kotlin.jvm.internal.i.f(openSetPasswordFragment, "this$0");
        kotlin.jvm.internal.i.e(openWalletData, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1860285686")) {
            iSurgeon2.surgeon$dispatch("1860285686", new Object[]{openSetPasswordFragment, openWalletData});
            return;
        }
        openSetPasswordFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status != 1) {
            if (status != 2) {
                openSetPasswordFragment.K2().O0().j(openWalletData);
                return;
            }
            openSetPasswordFragment.s3().a.clearCode();
            openSetPasswordFragment.s3().b.clearCode();
            openSetPasswordFragment.x3(openWalletData.getMessage());
            return;
        }
        if (openWalletData.getDialogData() != null) {
            openSetPasswordFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment$handleVerifyCode$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ResultDialog.DialogStatus) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-873589875")) {
                        iSurgeon3.surgeon$dispatch("-873589875", new Object[]{this, dialogStatus});
                    } else {
                        kotlin.jvm.internal.i.f(dialogStatus, "it");
                        this.this$0.finishActivity();
                    }
                }
            });
        } else {
            openSetPasswordFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
        }
        if (openSetPasswordFragment.getContext() != null) {
            Context context = openSetPasswordFragment.getContext();
            kotlin.jvm.internal.i.c(context);
            l2.a.b(context).d(new Intent("set_payment_password_done"));
        }
    }

    public static void q3(OpenSetPasswordFragment openSetPasswordFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249250784")) {
            iSurgeon.surgeon$dispatch("1249250784", new Object[]{openSetPasswordFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openSetPasswordFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        openSetPasswordFragment.m3(view);
        openSetPasswordFragment.s3().a.hideSoftKeyboard();
        String code = openSetPasswordFragment.s3().b.getCode();
        if (kotlin.jvm.internal.i.a(code, openSetPasswordFragment.s3().a.getCode()) && openSetPasswordFragment.C3(code)) {
            openSetPasswordFragment.u3().V0(openSetPasswordFragment.y3());
        } else {
            SetPasswordPageData setPasswordPageData = openSetPasswordFragment.q;
            kotlin.jvm.internal.i.c(setPasswordPageData);
            openSetPasswordFragment.x3(setPasswordPageData.getPasswordRegexErrorMsg());
            openSetPasswordFragment.z3();
        }
        openSetPasswordFragment.B3();
    }

    public static void r3(OpenSetPasswordFragment openSetPasswordFragment, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591568268")) {
            iSurgeon.surgeon$dispatch("1591568268", new Object[]{openSetPasswordFragment, num});
            return;
        }
        kotlin.jvm.internal.i.f(openSetPasswordFragment, "this$0");
        if (num != null && num.intValue() == 2) {
            openSetPasswordFragment.showLoading(true);
        } else {
            openSetPasswordFragment.showLoading(false);
        }
    }

    public void A3(@NotNull SimpleViewModel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604429637")) {
            iSurgeon.surgeon$dispatch("1604429637", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "error");
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_set_password_error", "Wallet_Set_Password_error_exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        Map<String, String> kvMap = getKvMap();
        kvMap.put("errorCode", aVar.a());
        kotlin.l lVar = kotlin.l.a;
        gd1.a.b(page, "error_exp", strJ, kvMap);
    }

    public void B3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1552463991")) {
            iSurgeon.surgeon$dispatch("1552463991", new Object[]{this});
        } else {
            gd1.a.a(getPage(), "next_click", ke.i.j(this, getSPM_B(), "page_wallet_set_password_next", "Wallet_Set_Password_next_click"), getKvMap());
        }
    }

    public final boolean C3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984701111")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1984701111", new Object[]{this, str})).booleanValue();
        }
        if (str == null || w.E(str)) {
            return false;
        }
        SetPasswordPageData setPasswordPageData = this.q;
        String passwordRegex = setPasswordPageData != null ? setPasswordPageData.getPasswordRegex() : null;
        if (passwordRegex == null || w.E(passwordRegex)) {
            return true;
        }
        SetPasswordPageData setPasswordPageData2 = this.q;
        kotlin.jvm.internal.i.c(setPasswordPageData2);
        String passwordRegex2 = setPasswordPageData2.getPasswordRegex();
        kotlin.jvm.internal.i.c(passwordRegex2);
        return new Regex(passwordRegex2).matches(str);
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281770291")) {
            iSurgeon.surgeon$dispatch("1281770291", new Object[]{this, view});
            return;
        }
        hd1.b bVarA = hd1.b.a(view);
        kotlin.jvm.internal.i.e(bVarA, "bind(root)");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-767872234")) {
            iSurgeon2.surgeon$dispatch("-767872234", new Object[]{this, bVarA});
        } else {
            this.o = bVarA;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2138263775")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2138263775", new Object[]{this})).intValue();
        }
        return 2131558652;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        CharSequence buttonText;
        String subTitle;
        String title;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691747303")) {
            iSurgeon.surgeon$dispatch("1691747303", new Object[]{this});
            return;
        }
        super.H2();
        if (this.q == null) {
            return;
        }
        SimpleViewModel simpleViewModelW3 = w3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1067163575")) {
            iSurgeon2.surgeon$dispatch("1067163575", new Object[]{this, simpleViewModelW3});
        } else {
            kotlin.jvm.internal.i.f(simpleViewModelW3, "<set-?>");
            this.p = simpleViewModelW3;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-958130312")) {
            iSurgeon3.surgeon$dispatch("-958130312", new Object[]{this});
        } else {
            SetPasswordPageData setPasswordPageData = this.q;
            if (setPasswordPageData != null && (title = setPasswordPageData.getTitle()) != null) {
                s3().h.setText(title);
            }
            SetPasswordPageData setPasswordPageData2 = this.q;
            if (setPasswordPageData2 != null && (subTitle = setPasswordPageData2.getSubTitle()) != null) {
                s3().g.setText(subTitle);
            }
            SetPasswordPageData setPasswordPageData3 = this.q;
            if (setPasswordPageData3 != null && (buttonText = setPasswordPageData3.getButtonText()) != null) {
                s3().f.setText(buttonText);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1894078793")) {
                iSurgeon4.surgeon$dispatch("1894078793", new Object[]{this});
            } else {
                final CodeInputView codeInputView = s3().a;
                Resources resources = getResources();
                FragmentActivity activity = getActivity();
                Drawable drawable = resources.getDrawable(2131230941, activity != null ? activity.getTheme() : null);
                Resources resources2 = getResources();
                FragmentActivity activity2 = getActivity();
                Drawable drawable2 = resources2.getDrawable(2131230943, activity2 != null ? activity2.getTheme() : null);
                Resources resources3 = getResources();
                FragmentActivity activity3 = getActivity();
                Drawable drawable3 = resources3.getDrawable(2131230942, activity3 != null ? activity3.getTheme() : null);
                kotlin.jvm.internal.i.e(drawable2, "inputBg");
                kotlin.jvm.internal.i.e(drawable, "normalBg");
                kotlin.jvm.internal.i.e(drawable3, "errorBg");
                codeInputView.setItemBg(drawable2, drawable, drawable3);
                int i2 = this.n;
                codeInputView.initCount(i2, true, 36.0f);
                final CodeInputView codeInputView2 = s3().b;
                codeInputView2.setItemBg(drawable2, drawable, drawable3);
                codeInputView2.initCount(i2, true, 36.0f);
                codeInputView.postDelayed(new Runnable() { // from class: com.aliexpress.w.library.page.open.fragment.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                OpenSetPasswordFragment.o3((CodeInputView) codeInputView);
                                break;
                            case 1:
                                ActivateSearchBarLayoutV2.c((ActivateSearchBarLayoutV2) codeInputView);
                                break;
                            default:
                                AECoin2x2NormalWidget.b((AECoin2x2NormalWidget) codeInputView);
                                break;
                        }
                    }
                }, 200L);
                codeInputView.setInputAction(new l<Integer, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment$bindCodeInput$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return kotlin.l.a;
                    }

                    public final void invoke(int i3) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-1882177884")) {
                            iSurgeon5.surgeon$dispatch("-1882177884", new Object[]{this, Integer.valueOf(i3)});
                            return;
                        }
                        if (this.this$0.v3() == i3) {
                            if (this.this$0.C3(this.this$0.s3().a.getCode())) {
                                this.this$0.x3(null);
                            } else {
                                OpenSetPasswordFragment openSetPasswordFragment = this.this$0;
                                SetPasswordPageData setPasswordPageDataT3 = openSetPasswordFragment.t3();
                                openSetPasswordFragment.x3(setPasswordPageDataT3 != null ? setPasswordPageDataT3.getPasswordRegexErrorMsg() : null);
                                codeInputView.clearCode();
                                this.this$0.z3();
                            }
                            codeInputView2.requestFocus();
                        }
                    }
                });
                codeInputView2.setBackspaceAction(new l<Integer, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment$bindCodeInput$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return kotlin.l.a;
                    }

                    public final void invoke(int i3) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "2119386405")) {
                            iSurgeon5.surgeon$dispatch("2119386405", new Object[]{this, Integer.valueOf(i3)});
                        } else if (codeInputView2.hasFocus() && i3 == 0) {
                            codeInputView.backspace();
                        }
                    }
                });
                codeInputView2.setInputAction(new l<Integer, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment$bindCodeInput$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return kotlin.l.a;
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    public final void invoke(int i3) {
                        boolean zA = false;
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "1825983398")) {
                            iSurgeon5.surgeon$dispatch("1825983398", new Object[]{this, Integer.valueOf(i3)});
                            return;
                        }
                        String code = codeInputView.getCode();
                        if (code == null || code.length() == 0 || this.v3() != i3) {
                            this.x3(null);
                        } else {
                            zA = kotlin.jvm.internal.i.a(codeInputView2.getCode(), code);
                            if (!zA) {
                                codeInputView.clearCode();
                                codeInputView2.clearCode();
                                OpenSetPasswordFragment openSetPasswordFragment = this;
                                openSetPasswordFragment.x3(openSetPasswordFragment.getResources().getString(2131886780));
                            }
                        }
                        this.s3().f.setEnabled(zA);
                    }
                });
            }
            s3().f.setEnabled(false);
        }
        s3().f.setOnClickListener(new r(this, 2));
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1965765435")) {
            iSurgeon5.surgeon$dispatch("1965765435", new Object[]{this});
            return;
        }
        u3().H0().f(this, new z1(this, 1));
        u3().T0().f(this, new a2(this, 2));
        u3().P0().f(this, new b2(this, 2));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562298683")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-1562298683", new Object[]{this});
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = s3().d;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729996696")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("729996696", new Object[]{this});
        }
        OpenWalletPageBar openWalletPageBar = s3().e;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-471414521") ? (String) iSurgeon.surgeon$dispatch("-471414521", new Object[]{this}) : "set_payment_password_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165845530")) {
            return (String) iSurgeon.surgeon$dispatch("-1165845530", new Object[]{this});
        }
        SetPasswordPageData setPasswordPageData = this.q;
        return (setPasswordPageData == null || (countryCode = setPasswordPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1149673436") ? (String) iSurgeon.surgeon$dispatch("1149673436", new Object[]{this}) : "Wallet_Set_Password";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "432212732") ? (String) iSurgeon.surgeon$dispatch("432212732", new Object[]{this}) : "wallet_set_password";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862756059")) {
            iSurgeon.surgeon$dispatch("862756059", new Object[]{this});
        } else {
            ke.i.D(getPage(), "Back_click");
            s3().b.hideSoftKeyboard();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51164048")) {
            iSurgeon.surgeon$dispatch("-51164048", new Object[]{this});
        } else {
            ke.i.D(getPage(), "Exit_click");
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507995788")) {
            iSurgeon.surgeon$dispatch("507995788", new Object[]{this, jSONObject});
            return;
        }
        try {
            SetPasswordPageData setPasswordPageData = (SetPasswordPageData) JSON.toJavaObject(jSONObject, SetPasswordPageData.class);
            if (setPasswordPageData != null) {
                this.q = setPasswordPageData;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334038280")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-334038280", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650623086")) {
            iSurgeon.surgeon$dispatch("1650623086", new Object[]{this});
        } else {
            super.onDestroy();
            this.r.d();
        }
    }

    @NotNull
    public final hd1.b s3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047513424")) {
            return (hd1.b) iSurgeon.surgeon$dispatch("2047513424", new Object[]{this});
        }
        hd1.b bVar = this.o;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.i.o("mBinding");
        throw null;
    }

    @Nullable
    public final SetPasswordPageData t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1441680491") ? (SetPasswordPageData) iSurgeon.surgeon$dispatch("1441680491", new Object[]{this}) : this.q;
    }

    @NotNull
    public final SimpleViewModel u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888865581")) {
            return (SimpleViewModel) iSurgeon.surgeon$dispatch("-1888865581", new Object[]{this});
        }
        SimpleViewModel simpleViewModel = this.p;
        if (simpleViewModel != null) {
            return simpleViewModel;
        }
        kotlin.jvm.internal.i.o("mViewModel");
        throw null;
    }

    public final int v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2121552000") ? ((Integer) iSurgeon.surgeon$dispatch("2121552000", new Object[]{this})).intValue() : this.n;
    }

    @NotNull
    public SimpleViewModel w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "342609037") ? (SimpleViewModel) iSurgeon.surgeon$dispatch("342609037", new Object[]{this}) : v.a(this, new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister"));
    }

    public final void x3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879800709")) {
            iSurgeon.surgeon$dispatch("1879800709", new Object[]{this, str});
        } else if (str == null || str.length() == 0) {
            s3().c.setVisibility(8);
        } else {
            s3().c.setVisibility(0);
            s3().c.setText(str);
        }
    }

    @NotNull
    public Map<String, String> y3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489757638")) {
            return (Map) iSurgeon.surgeon$dispatch("-1489757638", new Object[]{this});
        }
        SetPasswordPageData setPasswordPageData = this.q;
        String strB = null;
        String countryCode = setPasswordPageData != null ? setPasswordPageData.getCountryCode() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (countryCode != null) {
            linkedHashMap.put("walletCountry", countryCode);
        }
        linkedHashMap.put("currentPage", f3());
        String code = s3().b.getCode();
        SetPasswordPageData setPasswordPageData2 = this.q;
        String publicKey = setPasswordPageData2 != null ? setPasswordPageData2.getPublicKey() : null;
        if (publicKey != null && publicKey.length() != 0) {
            id1.c cVar = id1.c.a;
            kotlin.jvm.internal.i.c(code);
            SetPasswordPageData setPasswordPageData3 = this.q;
            kotlin.jvm.internal.i.c(setPasswordPageData3);
            String publicKey2 = setPasswordPageData3.getPublicKey();
            kotlin.jvm.internal.i.c(publicKey2);
            strB = cVar.b(code, publicKey2);
        }
        linkedHashMap.put("bizParams", new JSONObject(com.alibaba.global.payment.cards.d.a("encryptedPassword", strB)).toJSONString());
        String strY2 = Y2();
        if (strY2 == null) {
            strY2 = "";
        }
        linkedHashMap.put("extensions", strY2);
        return linkedHashMap;
    }

    public void z3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114980738")) {
            iSurgeon.surgeon$dispatch("-1114980738", new Object[]{this});
            return;
        }
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_set_password_client_error", "Wallet_Set_Password_client_error_exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        gd1.a.b(page, "client_error_exp", strJ, getKvMap());
    }
}
