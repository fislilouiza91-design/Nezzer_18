package com.aliexpress.w.library.page.open.fragment;

import android.view.View;
import android.widget.TextView;
import av0.k;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.aliexpresshd.home.manager.k0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.RegexItem;
import com.aliexpress.w.library.page.open.bean.SetNamePageData;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.page.open.vm.v;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.WalletNameTextInputLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/NameVerifyFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNameVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NameVerifyFragment.kt\ncom/aliexpress/w/library/page/open/fragment/NameVerifyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
public class NameVerifyFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final a f40626t = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public hd1.a f40627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SimpleViewModel f40628o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public SetNamePageData f40629p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f40630q = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public String f40631r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public String f40632s = "";

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final NameVerifyFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "854933669") ? (NameVerifyFragment) iSurgeon.surgeon$dispatch("854933669", new Object[]{this}) : new NameVerifyFragment();
        }
    }

    public static void n3(NameVerifyFragment$initObserver$1 nameVerifyFragment$initObserver$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137756098")) {
            iSurgeon.surgeon$dispatch("1137756098", new Object[]{nameVerifyFragment$initObserver$1, obj});
        } else {
            nameVerifyFragment$initObserver$1.invoke(obj);
        }
    }

    public static void o3(NameVerifyFragment$initObserver$3 nameVerifyFragment$initObserver$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765298355")) {
            iSurgeon.surgeon$dispatch("1765298355", new Object[]{nameVerifyFragment$initObserver$3, obj});
        } else {
            nameVerifyFragment$initObserver$3.invoke(obj);
        }
    }

    public static void p3(NameVerifyFragment$initObserver$2 nameVerifyFragment$initObserver$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327288852")) {
            iSurgeon.surgeon$dispatch("1327288852", new Object[]{nameVerifyFragment$initObserver$2, obj});
        } else {
            nameVerifyFragment$initObserver$2.invoke(obj);
        }
    }

    public static void q3(NameVerifyFragment this$0, View it) {
        Map<String, String> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019899602")) {
            iSurgeon.surgeon$dispatch("1019899602", new Object[]{this$0, it});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.e(it, "it");
        this$0.m3(it);
        SimpleViewModel simpleViewModelU3 = this$0.u3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1797132821")) {
            mapI = (Map) iSurgeon2.surgeon$dispatch("-1797132821", new Object[]{this$0});
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("firstName", this$0.t3().f54612a.getCurrentStr());
            jSONObject.put("lastName", this$0.t3().f54613b.getCurrentStr());
            mapI = i0.i(new Pair("currentPage", this$0.f3()), new Pair("bizParams", jSONObject.toJSONString()), new Pair("extensions", this$0.Y2()));
        }
        simpleViewModelU3.V0(mapI);
    }

    public static final void r3(final NameVerifyFragment nameVerifyFragment, OpenWalletData openWalletData) {
        nameVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916481509")) {
            iSurgeon.surgeon$dispatch("-916481509", new Object[]{nameVerifyFragment, openWalletData});
            return;
        }
        nameVerifyFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status == 1) {
            if (openWalletData.getDialogData() != null) {
                nameVerifyFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$handleSetNameResult$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(ResultDialog.DialogStatus dialogStatus) {
                        invoke2(dialogStatus);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ResultDialog.DialogStatus it) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "618148586")) {
                            iSurgeon2.surgeon$dispatch("618148586", new Object[]{this, it});
                        } else {
                            kotlin.jvm.internal.i.f(it, "it");
                            this.this$0.finishActivity();
                        }
                    }
                });
                return;
            } else {
                nameVerifyFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
                return;
            }
        }
        if (status != 2) {
            nameVerifyFragment.K2().O0().j(openWalletData);
            return;
        }
        nameVerifyFragment.t3().f54612a.clearCode();
        nameVerifyFragment.t3().f54613b.clearCode();
        nameVerifyFragment.v3(openWalletData.getMessage());
    }

    public static final void s3(NameVerifyFragment nameVerifyFragment) {
        boolean z12 = false;
        nameVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830606371")) {
            iSurgeon.surgeon$dispatch("830606371", new Object[]{nameVerifyFragment});
            return;
        }
        if (nameVerifyFragment.f40631r == null && nameVerifyFragment.f40632s == null) {
            z12 = true;
        }
        nameVerifyFragment.t3().f54618g.setEnabled(z12);
        nameVerifyFragment.t3().f54618g.setUse(z12);
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118885476")) {
            iSurgeon.surgeon$dispatch("1118885476", new Object[]{this, view});
            return;
        }
        hd1.a aVarA = hd1.a.a(view);
        kotlin.jvm.internal.i.e(aVarA, "bind(root)");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1995740858")) {
            iSurgeon2.surgeon$dispatch("-1995740858", new Object[]{this, aVarA});
        } else {
            this.f40627n = aVarA;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495123026")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1495123026", new Object[]{this})).intValue();
        }
        return 2131558651;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        List<RegexItem> lastNameRegexes;
        List<RegexItem> firstNameRegexes;
        String lastNameHint;
        String firstNameHint;
        String buttonText;
        String title;
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778082902")) {
            iSurgeon.surgeon$dispatch("1778082902", new Object[]{this});
            return;
        }
        super.H2();
        if (this.f40629p == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        SimpleViewModel simpleViewModelA = InstrumentAPI.support(iSurgeon2, "741022270") ? (SimpleViewModel) iSurgeon2.surgeon$dispatch("741022270", new Object[]{this}) : v.a(this, new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister"));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-328099930")) {
            iSurgeon3.surgeon$dispatch("-328099930", new Object[]{this, simpleViewModelA});
        } else {
            kotlin.jvm.internal.i.f(simpleViewModelA, "<set-?>");
            this.f40628o = simpleViewModelA;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "845770025")) {
            iSurgeon4.surgeon$dispatch("845770025", new Object[]{this});
        } else {
            OpenWalletPageBar openWalletPageBar = t3().f54617f;
            SetNamePageData setNamePageData = this.f40629p;
            if (setNamePageData != null && setNamePageData.getTitle() != null) {
                ((TextView) openWalletPageBar.findViewById(2131368062)).setTextSize(1, 20.0f);
            }
            SetNamePageData setNamePageData2 = this.f40629p;
            if (setNamePageData2 != null && (title = setNamePageData2.getTitle()) != null) {
                t3().f54619h.setText(title);
            }
            SetNamePageData setNamePageData3 = this.f40629p;
            if (setNamePageData3 != null && (buttonText = setNamePageData3.getButtonText()) != null) {
                t3().f54618g.setText(buttonText);
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "809186520")) {
                iSurgeon5.surgeon$dispatch("809186520", new Object[]{this});
            } else {
                SetNamePageData setNamePageData4 = this.f40629p;
                if (setNamePageData4 != null && (firstNameHint = setNamePageData4.getFirstNameHint()) != null) {
                    t3().f54612a.setTopHint(firstNameHint);
                }
                SetNamePageData setNamePageData5 = this.f40629p;
                if (setNamePageData5 != null && (lastNameHint = setNamePageData5.getLastNameHint()) != null) {
                    t3().f54613b.setTopHint(lastNameHint);
                }
                WalletNameTextInputLayout walletNameTextInputLayout = t3().f54612a;
                SetNamePageData setNamePageData6 = this.f40629p;
                ArrayList arrayListE = null;
                walletNameTextInputLayout.setValidator(com.aliexpress.w.library.widget.validator.e.a((setNamePageData6 == null || (firstNameRegexes = setNamePageData6.getFirstNameRegexes()) == null) ? null : y.E(firstNameRegexes)), new l<CharSequence, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$bindNameInput$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(CharSequence charSequence) {
                        invoke2(charSequence);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable CharSequence charSequence) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-166819697")) {
                            iSurgeon6.surgeon$dispatch("-166819697", new Object[]{this, charSequence});
                            return;
                        }
                        if (charSequence == null) {
                            this.this$0.w3(null);
                            this.this$0.v3(null);
                        } else {
                            this.this$0.w3(charSequence.toString());
                            this.this$0.v3(charSequence.toString());
                        }
                        NameVerifyFragment.s3(this.this$0);
                    }
                });
                WalletNameTextInputLayout walletNameTextInputLayout2 = t3().f54613b;
                SetNamePageData setNamePageData7 = this.f40629p;
                if (setNamePageData7 != null && (lastNameRegexes = setNamePageData7.getLastNameRegexes()) != null) {
                    arrayListE = y.E(lastNameRegexes);
                }
                walletNameTextInputLayout2.setValidator(com.aliexpress.w.library.widget.validator.e.a(arrayListE), new l<CharSequence, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$bindNameInput$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(CharSequence charSequence) {
                        invoke2(charSequence);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable CharSequence charSequence) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "1783480558")) {
                            iSurgeon6.surgeon$dispatch("1783480558", new Object[]{this, charSequence});
                            return;
                        }
                        if (charSequence == null) {
                            this.this$0.x3(null);
                            this.this$0.v3(null);
                        } else {
                            this.this$0.x3(charSequence.toString());
                            this.this$0.v3(charSequence.toString());
                        }
                        NameVerifyFragment.s3(this.this$0);
                    }
                });
            }
            t3().f54618g.setEnabled(false);
            t3().f54618g.setOnClickListener(new k(this, 5));
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1363360726")) {
            iSurgeon6.surgeon$dispatch("-1363360726", new Object[]{this});
            return;
        }
        u3().S0().f(this, new com.alibaba.global.verifysdk.sms.d(new l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$initObserver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                invoke2(bool);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "553719460")) {
                    iSurgeon7.surgeon$dispatch("553719460", new Object[]{this, it});
                    return;
                }
                NameVerifyFragment nameVerifyFragment = this.this$0;
                kotlin.jvm.internal.i.e(it, "it");
                nameVerifyFragment.showLoading(it.booleanValue());
            }
        }, 3));
        u3().T0().f(this, new com.alibaba.global.verifysdk.sms.e(new l<OpenWalletData, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$initObserver$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(OpenWalletData openWalletData) {
                invoke2(openWalletData);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OpenWalletData it) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1323768981")) {
                    iSurgeon7.surgeon$dispatch("-1323768981", new Object[]{this, it});
                    return;
                }
                NameVerifyFragment nameVerifyFragment = this.this$0;
                kotlin.jvm.internal.i.e(it, "it");
                NameVerifyFragment.r3(nameVerifyFragment, it);
            }
        }, i12));
        u3().P0().f(this, new k0(new l<SimpleViewModel.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.NameVerifyFragment$initObserver$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(SimpleViewModel.a aVar) {
                invoke2(aVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SimpleViewModel.a aVar) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1703222653")) {
                    iSurgeon7.surgeon$dispatch("-1703222653", new Object[]{this, aVar});
                } else {
                    this.this$0.R2(aVar.c(), null);
                    this.this$0.y3(aVar);
                }
            }
        }, i12));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914236660")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("1914236660", new Object[]{this});
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = t3().f54615d;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887448713")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("887448713", new Object[]{this});
        }
        OpenWalletPageBar openWalletPageBar = t3().f54617f;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1410110602") ? (String) iSurgeon.surgeon$dispatch("-1410110602", new Object[]{this}) : "set_name_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520155049")) {
            return (String) iSurgeon.surgeon$dispatch("-1520155049", new Object[]{this});
        }
        SetNamePageData setNamePageData = this.f40629p;
        return (setNamePageData == null || (countryCode = setNamePageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // tf0.b, ke.e
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210977355") ? (String) iSurgeon.surgeon$dispatch("210977355", new Object[]{this}) : "Wallet_Set_Name";
    }

    @Override // tf0.b, ke.f
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1397405293") ? (String) iSurgeon.surgeon$dispatch("1397405293", new Object[]{this}) : "wallet_set_name";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711452918")) {
            iSurgeon.surgeon$dispatch("-1711452918", new Object[]{this});
            return;
        }
        ke.i.D(getPage(), "Back_click");
        t3().f54612a.hideSoftKeyboard();
        t3().f54613b.hideSoftKeyboard();
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752736289")) {
            iSurgeon.surgeon$dispatch("1752736289", new Object[]{this});
        } else {
            ke.i.D(getPage(), "Exit_click");
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546650693")) {
            iSurgeon.surgeon$dispatch("-1546650693", new Object[]{this, jSONObject});
            return;
        }
        try {
            SetNamePageData setNamePageData = (SetNamePageData) JSON.toJavaObject(jSONObject, SetNamePageData.class);
            if (setNamePageData != null) {
                this.f40629p = setNamePageData;
            }
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl == null) {
            return;
        }
        com.aliexpress.service.utils.l.d("set_name_page", thM200exceptionOrNullimpl, new Object[0]);
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment, tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952602007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1952602007", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32059359")) {
            iSurgeon.surgeon$dispatch("32059359", new Object[]{this});
            return;
        }
        super.onDestroy();
        this.f40630q.d();
        t3().f54612a.hideSoftKeyboard();
        t3().f54613b.hideSoftKeyboard();
    }

    @NotNull
    public final hd1.a t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553550256")) {
            return (hd1.a) iSurgeon.surgeon$dispatch("-1553550256", new Object[]{this});
        }
        hd1.a aVar = this.f40627n;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.i.o("mBinding");
        throw null;
    }

    @NotNull
    public final SimpleViewModel u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686948092")) {
            return (SimpleViewModel) iSurgeon.surgeon$dispatch("-686948092", new Object[]{this});
        }
        SimpleViewModel simpleViewModel = this.f40628o;
        if (simpleViewModel != null) {
            return simpleViewModel;
        }
        kotlin.jvm.internal.i.o("mViewModel");
        throw null;
    }

    public final void v3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735999028")) {
            iSurgeon.surgeon$dispatch("1735999028", new Object[]{this, str});
            return;
        }
        if (str != null && str.length() != 0) {
            t3().f54614c.setVisibility(0);
            t3().f54614c.setText(str);
        } else {
            if (this.f40631r == null && this.f40632s == null) {
                t3().f54614c.setVisibility(8);
                return;
            }
            t3().f54614c.setVisibility(0);
            TextView textView = t3().f54614c;
            if (str == null && (str = this.f40631r) == null) {
                str = this.f40632s;
            }
            textView.setText(str);
        }
    }

    public final void w3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29744571")) {
            iSurgeon.surgeon$dispatch("-29744571", new Object[]{this, str});
        } else {
            this.f40631r = str;
        }
    }

    public final void x3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247285253")) {
            iSurgeon.surgeon$dispatch("1247285253", new Object[]{this, str});
        } else {
            this.f40632s = str;
        }
    }

    public final void y3(@NotNull SimpleViewModel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628746742")) {
            iSurgeon.surgeon$dispatch("1628746742", new Object[]{this, aVar});
            return;
        }
        String spm = ke.i.j(this, getSPM_B(), "page_wallet_set_name_error", "Wallet_Set_Name_error_exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(spm, "spm");
        Map<String, String> kvMap = getKvMap();
        kvMap.put("errorCode", aVar.a());
        kotlin.l lVar = kotlin.l.f58020a;
        gd1.a.b(page, "error_exp", spm, kvMap);
    }
}
