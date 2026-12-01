package com.aliexpress.w.library.page.open.fragment;

import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.z0;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.a0;
import com.aliexpress.android.aeaicart.ui.dialog.z;
import com.aliexpress.android.moduleaidetail.ui.e0;
import com.aliexpress.w.library.page.open.bean.OpenVerifyEmailPageData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import com.aliexpress.w.library.page.open.vm.OpenPadVerifyEmailModel;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import hd1.f0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenVerifyEmailFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OpenVerifyEmailFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a v = new a();
    public f0 o;

    @Nullable
    public OpenVerifyEmailPageData p;
    public OpenPadVerifyEmailModel q;

    @Nullable
    public d u;
    public final int n = 4;

    @NotNull
    public final kotlin.e r = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment$resendCodeText$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1159548462") ? (String) iSurgeon.surgeon$dispatch("-1159548462", new Object[]{this}) : com.aidc.immortal.a.a.getResources().getString(2131891575);
        }
    });

    @NotNull
    public final kotlin.e s = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment$tickColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m15invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "354288378") ? (Integer) iSurgeon.surgeon$dispatch("354288378", new Object[]{this}) : Integer.valueOf(androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100719, (Resources.Theme) null));
        }
    });

    @NotNull
    public final kotlin.e t = kotlin.f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment$resendColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m14invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "942326744") ? (Integer) iSurgeon.surgeon$dispatch("942326744", new Object[]{this}) : Integer.valueOf(androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100720, (Resources.Theme) null));
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenVerifyEmailFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1232985335") ? (OpenVerifyEmailFragment) iSurgeon.surgeon$dispatch("-1232985335", new Object[]{this}) : new OpenVerifyEmailFragment();
        }
    }

    public static void n3(OpenVerifyEmailFragment openVerifyEmailFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886863380")) {
            iSurgeon.surgeon$dispatch("-886863380", new Object[]{openVerifyEmailFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openVerifyEmailFragment, "this$0");
        f0 f0Var = openVerifyEmailFragment.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        if (f0Var.e.correct()) {
            kotlin.jvm.internal.i.e(view, "it");
            openVerifyEmailFragment.m3(view);
            OpenPadVerifyEmailModel openPadVerifyEmailModel = openVerifyEmailFragment.q;
            if (openPadVerifyEmailModel == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            openPadVerifyEmailModel.W0().m(openVerifyEmailFragment.z3());
            openVerifyEmailFragment.A3();
        }
    }

    public static void o3(OpenVerifyEmailFragment$initData$4 openVerifyEmailFragment$initData$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386268751")) {
            iSurgeon.surgeon$dispatch("-1386268751", new Object[]{openVerifyEmailFragment$initData$4, obj});
        } else {
            openVerifyEmailFragment$initData$4.invoke(obj);
        }
    }

    public static void p3(final OpenVerifyEmailFragment openVerifyEmailFragment, com.alibaba.arch.i iVar) {
        OpenWalletData openWalletData;
        String errorCode;
        String errorCode2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969139985")) {
            iSurgeon.surgeon$dispatch("969139985", new Object[]{openVerifyEmailFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openVerifyEmailFragment, "this$0");
        boolean zA = iVar.a.a();
        com.alibaba.arch.h hVar = iVar.a;
        Object obj = iVar.b;
        if (zA) {
            String message = hVar.b;
            if (message == null) {
                Throwable th = hVar.c;
                message = th != null ? th.getMessage() : null;
            }
            openVerifyEmailFragment.R2(message, null);
            String strJ = ke.i.j(openVerifyEmailFragment, openVerifyEmailFragment.getSPM_B(), "page_wallet_email_otp_error", "Wallet_email_OTP_Error_Exp");
            String page = openVerifyEmailFragment.getPage();
            kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
            LinkedHashMap linkedHashMapS = i0.s(openVerifyEmailFragment.getKvMap());
            OpenWalletData openWalletData2 = (OpenWalletData) obj;
            String str = "";
            if (openWalletData2 == null || (errorCode = openWalletData2.getErrorCode()) == null) {
                errorCode = "";
            }
            linkedHashMapS.put("errorCode", errorCode);
            l lVar = l.a;
            gd1.a.b(page, "Error_Exp", strJ, linkedHashMapS);
            if (openWalletData2 != null && (errorCode2 = openWalletData2.getErrorCode()) != null) {
                str = errorCode2;
            }
            openVerifyEmailFragment.B3(str);
            return;
        }
        if (!kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d) || (openWalletData = (OpenWalletData) obj) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-187691622")) {
            iSurgeon2.surgeon$dispatch("-187691622", new Object[]{openVerifyEmailFragment, openWalletData});
            return;
        }
        openVerifyEmailFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status == 1) {
            if (openWalletData.getDialogData() != null) {
                openVerifyEmailFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new kv1.l<ResultDialog.DialogStatus, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment$handleVerifyEmailResult$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((ResultDialog.DialogStatus) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-629678881")) {
                            iSurgeon3.surgeon$dispatch("-629678881", new Object[]{this, dialogStatus});
                        } else {
                            kotlin.jvm.internal.i.f(dialogStatus, "it");
                            this.this$0.finishActivity();
                        }
                    }
                });
                return;
            } else {
                openVerifyEmailFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
                return;
            }
        }
        if (status != 2) {
            openVerifyEmailFragment.K2().O0().j(openWalletData);
            return;
        }
        f0 f0Var = openVerifyEmailFragment.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var.c.clearSmsCode();
        f0 f0Var2 = openVerifyEmailFragment.o;
        if (f0Var2 != null) {
            f0Var2.c.setError(openWalletData.getMessage());
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static void q3(OpenVerifyEmailFragment openVerifyEmailFragment, com.alibaba.arch.i iVar) {
        SmsResp smsResp;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428330545")) {
            iSurgeon.surgeon$dispatch("-1428330545", new Object[]{openVerifyEmailFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openVerifyEmailFragment, "this$0");
        boolean zA = iVar.a.a();
        String message = null;
        com.alibaba.arch.h hVar = iVar.a;
        if (zA) {
            String message2 = hVar.b;
            Throwable th = hVar.c;
            if (message2 == null) {
                message2 = th != null ? th.getMessage() : null;
            }
            openVerifyEmailFragment.R2(message2, null);
            f0 f0Var = openVerifyEmailFragment.o;
            if (f0Var == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            String str = hVar.b;
            if (str != null) {
                message = str;
            } else if (th != null) {
                message = th.getMessage();
            }
            f0Var.c.setError(message);
            return;
        }
        if (!kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d) || (smsResp = (SmsResp) iVar.b) == null) {
            return;
        }
        long cdTime = smsResp.getCdTime() > 0 ? smsResp.getCdTime() : 60L;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1872678408")) {
            iSurgeon2.surgeon$dispatch("-1872678408", new Object[]{openVerifyEmailFragment, Long.valueOf(cdTime)});
        } else {
            d dVar = openVerifyEmailFragment.u;
            if (dVar != null) {
                dVar.cancel();
            }
            f0 f0Var2 = openVerifyEmailFragment.o;
            if (f0Var2 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            f0Var2.b.setEnabled(false);
            d dVar2 = new d(openVerifyEmailFragment, cdTime * ((long) 1000));
            openVerifyEmailFragment.u = dVar2;
            dVar2.start();
        }
        Integer otpLength = smsResp.getOtpLength();
        if (otpLength != null) {
            int iIntValue = otpLength.intValue();
            f0 f0Var3 = openVerifyEmailFragment.o;
            if (f0Var3 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            f0Var3.c.clearSmsCode();
            f0 f0Var4 = openVerifyEmailFragment.o;
            if (f0Var4 != null) {
                f0Var4.c.initCount(iIntValue);
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
    }

    public static void r3(OpenVerifyEmailFragment openVerifyEmailFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-901113525")) {
            iSurgeon.surgeon$dispatch("-901113525", new Object[]{openVerifyEmailFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openVerifyEmailFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        openVerifyEmailFragment.m3(view);
        openVerifyEmailFragment.x3();
        openVerifyEmailFragment.C3();
        f0 f0Var = openVerifyEmailFragment.o;
        if (f0Var != null) {
            f0Var.c.clearSmsCode();
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static final int s3(OpenVerifyEmailFragment openVerifyEmailFragment) {
        openVerifyEmailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "14120124") ? ((Integer) iSurgeon.surgeon$dispatch("14120124", new Object[]{openVerifyEmailFragment})).intValue() : ((Number) openVerifyEmailFragment.t.getValue()).intValue();
    }

    public static final String t3(OpenVerifyEmailFragment openVerifyEmailFragment, int i) {
        openVerifyEmailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394951554")) {
            return (String) iSurgeon.surgeon$dispatch("394951554", new Object[]{openVerifyEmailFragment, Integer.valueOf(i)});
        }
        return "（" + i + (char) 65289 + openVerifyEmailFragment.v3();
    }

    public static final int u3(OpenVerifyEmailFragment openVerifyEmailFragment) {
        openVerifyEmailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2035738850") ? ((Integer) iSurgeon.surgeon$dispatch("-2035738850", new Object[]{openVerifyEmailFragment})).intValue() : ((Number) openVerifyEmailFragment.s.getValue()).intValue();
    }

    public void A3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370041009")) {
            iSurgeon.surgeon$dispatch("370041009", new Object[]{this});
        } else {
            gd1.a.a(getPage(), "next_click", ke.i.j(this, getSPM_B(), "page_wallet_email_otp_next", "Wallet_email_OTP_next_click"), getKvMap());
        }
    }

    public void B3(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1124356071")) {
            iSurgeon.surgeon$dispatch("-1124356071", new Object[]{this, str});
            return;
        }
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_email_otp_error", "Wallet_email_OTP_Error_Exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        LinkedHashMap linkedHashMapS = i0.s(getKvMap());
        linkedHashMapS.put("errorCode", str);
        l lVar = l.a;
        gd1.a.b(page, "Error_Exp", strJ, linkedHashMapS);
    }

    public void C3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468069831")) {
            iSurgeon.surgeon$dispatch("-1468069831", new Object[]{this});
        } else {
            gd1.a.a(getPage(), "Resend_click", ke.i.j(this, getSPM_B(), "page_wallet_email_otp_resend", "Wallet_email_OTP_Resend_click"), getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817337159")) {
            iSurgeon.surgeon$dispatch("-1817337159", new Object[]{this, view});
            return;
        }
        f0 f0VarA = f0.a(view);
        kotlin.jvm.internal.i.e(f0VarA, "bind(root)");
        this.o = f0VarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935680857")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1935680857", new Object[]{this})).intValue();
        }
        return 2131560065;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648358945")) {
            iSurgeon.surgeon$dispatch("1648358945", new Object[]{this});
            return;
        }
        super.H2();
        if (this.p == null) {
            return;
        }
        this.q = w3();
        x3();
        f0 f0Var = this.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenVerifyEmailPageData openVerifyEmailPageData = this.p;
        kotlin.jvm.internal.i.c(openVerifyEmailPageData);
        f0Var.f.setText(openVerifyEmailPageData.getTitle());
        f0 f0Var2 = this.o;
        if (f0Var2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenVerifyEmailPageData openVerifyEmailPageData2 = this.p;
        kotlin.jvm.internal.i.c(openVerifyEmailPageData2);
        String subTitle = openVerifyEmailPageData2.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        f0Var2.g.setText(u1.b.a(subTitle));
        f0 f0Var3 = this.o;
        if (f0Var3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        id1.b.a(f0Var3.g, null, 60);
        f0 f0Var4 = this.o;
        if (f0Var4 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenVerifyEmailPageData openVerifyEmailPageData3 = this.p;
        kotlin.jvm.internal.i.c(openVerifyEmailPageData3);
        Integer emailOtpLength = openVerifyEmailPageData3.getEmailOtpLength();
        f0Var4.c.initCount(emailOtpLength != null ? emailOtpLength.intValue() : this.n);
        f0 f0Var5 = this.o;
        if (f0Var5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenVerifyEmailPageData openVerifyEmailPageData4 = this.p;
        kotlin.jvm.internal.i.c(openVerifyEmailPageData4);
        f0Var5.e.setText(openVerifyEmailPageData4.getButtonText());
        f0 f0Var6 = this.o;
        if (f0Var6 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var6.e.setUse(false);
        f0 f0Var7 = this.o;
        if (f0Var7 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var7.c.setErrorAction(new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment$initData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-360551478")) {
                    iSurgeon2.surgeon$dispatch("-360551478", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                f0 f0Var8 = this.this$0.o;
                if (f0Var8 != null) {
                    f0Var8.e.setUse(z);
                } else {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
            }
        });
        f0 f0Var8 = this.o;
        if (f0Var8 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var8.e.setOnClickListener(new z(this, 3));
        y3(false);
        f0 f0Var9 = this.o;
        if (f0Var9 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        f0Var9.b.setOnClickListener(new a0(this, 5));
        OpenPadVerifyEmailModel openPadVerifyEmailModel = this.q;
        if (openPadVerifyEmailModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        openPadVerifyEmailModel.T0().f(this, new e0(new kv1.l<com.alibaba.arch.h, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment$initData$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.h) obj);
                return l.a;
            }

            public final void invoke(com.alibaba.arch.h hVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1003924065")) {
                    iSurgeon2.surgeon$dispatch("-1003924065", new Object[]{this, hVar});
                    return;
                }
                com.alibaba.arch.h hVar2 = com.alibaba.arch.h.d;
                if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
                    this.this$0.showLoading(true);
                } else {
                    this.this$0.y3(true);
                    this.this$0.showLoading(false);
                }
            }
        }, 4));
        OpenPadVerifyEmailModel openPadVerifyEmailModel2 = this.q;
        if (openPadVerifyEmailModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        openPadVerifyEmailModel2.X0().f(this, new com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy.a(this, 1));
        OpenPadVerifyEmailModel openPadVerifyEmailModel3 = this.q;
        if (openPadVerifyEmailModel3 != null) {
            openPadVerifyEmailModel3.U0().f(this, new com.aliexpress.android.moduleaidetail.ui.f0(this, 1));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132931713")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-132931713", new Object[]{this});
        }
        f0 f0Var = this.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = f0Var.a;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "binding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "631692190")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("631692190", new Object[]{this});
        }
        f0 f0Var = this.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = f0Var.d;
        kotlin.jvm.internal.i.e(openWalletPageBar, "binding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-911669439") ? (String) iSurgeon.surgeon$dispatch("-911669439", new Object[]{this}) : "email_otp_verify_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359593196")) {
            return (String) iSurgeon.surgeon$dispatch("1359593196", new Object[]{this});
        }
        OpenVerifyEmailPageData openVerifyEmailPageData = this.p;
        return (openVerifyEmailPageData == null || (countryCode = openVerifyEmailPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        String emailAddress;
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233026901")) {
            return (Map) iSurgeon.surgeon$dispatch("1233026901", new Object[]{this});
        }
        LinkedHashMap linkedHashMapS = i0.s(X2());
        OpenVerifyEmailPageData openVerifyEmailPageData = this.p;
        String str = "";
        if (openVerifyEmailPageData == null || (emailAddress = openVerifyEmailPageData.getEmailAddress()) == null) {
            emailAddress = "";
        }
        linkedHashMapS.put("Email", emailAddress);
        OpenVerifyEmailPageData openVerifyEmailPageData2 = this.p;
        if (openVerifyEmailPageData2 != null && (countryCode = openVerifyEmailPageData2.getCountryCode()) != null) {
            str = countryCode;
        }
        linkedHashMapS.put("country", str);
        linkedHashMapS.putAll(super.getKvMap());
        return linkedHashMapS;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "709418518") ? (String) iSurgeon.surgeon$dispatch("709418518", new Object[]{this}) : "Wallet_email_OTP";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-330787838") ? (String) iSurgeon.surgeon$dispatch("-330787838", new Object[]{this}) : "wallet_email_otp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363269013")) {
            iSurgeon.surgeon$dispatch("1363269013", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Back_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715131658")) {
            iSurgeon.surgeon$dispatch("-1715131658", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Exit_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954457414")) {
            iSurgeon.surgeon$dispatch("954457414", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenVerifyEmailPageData openVerifyEmailPageData = (OpenVerifyEmailPageData) JSON.toJavaObject(jSONObject, OpenVerifyEmailPageData.class);
            if (openVerifyEmailPageData != null) {
                this.p = openVerifyEmailPageData;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1679077378")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1679077378", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final String v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1063006308") ? (String) iSurgeon.surgeon$dispatch("-1063006308", new Object[]{this}) : (String) this.r.getValue();
    }

    @NotNull
    public OpenPadVerifyEmailModel w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-860508245") ? (OpenPadVerifyEmailModel) iSurgeon.surgeon$dispatch("-860508245", new Object[]{this}) : (OpenPadVerifyEmailModel) new z0(this, new com.aliexpress.w.library.page.open.vm.h(new OpenWalletVerifyEmailRepository())).a(OpenPadVerifyEmailModel.class);
    }

    public final void x3() {
        String emailAddress;
        String countryCode;
        String extendInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210120004")) {
            iSurgeon.surgeon$dispatch("210120004", new Object[]{this});
            return;
        }
        OpenPadVerifyEmailModel openPadVerifyEmailModel = this.q;
        if (openPadVerifyEmailModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        androidx.lifecycle.e0<Map<String, String>> e0VarV0 = openPadVerifyEmailModel.V0();
        Pair pair = new Pair("currentPage", f3());
        OpenVerifyEmailPageData openVerifyEmailPageData = this.p;
        String str = "";
        if (openVerifyEmailPageData == null || (emailAddress = openVerifyEmailPageData.getEmailAddress()) == null) {
            emailAddress = "";
        }
        Pair pair2 = new Pair("emailAddress", emailAddress);
        OpenVerifyEmailPageData openVerifyEmailPageData2 = this.p;
        if (openVerifyEmailPageData2 == null || (countryCode = openVerifyEmailPageData2.getCountryCode()) == null) {
            countryCode = "";
        }
        Pair pair3 = new Pair("walletCountry", countryCode);
        OpenVerifyEmailPageData openVerifyEmailPageData3 = this.p;
        if (openVerifyEmailPageData3 != null && (extendInfo = openVerifyEmailPageData3.getExtendInfo()) != null) {
            str = extendInfo;
        }
        e0VarV0.m(i0.i(new Pair[]{pair, pair2, pair3, new Pair("extendInfo", str)}));
    }

    public final void y3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202123094")) {
            iSurgeon.surgeon$dispatch("202123094", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            f0 f0Var = this.o;
            if (f0Var != null) {
                f0Var.b.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
        f0 f0Var2 = this.o;
        if (f0Var2 != null) {
            f0Var2.b.setVisibility(4);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    @NotNull
    public Map<String, String> z3() {
        String countryCode;
        String emailAddress;
        String extendInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158608576")) {
            return (Map) iSurgeon.surgeon$dispatch("158608576", new Object[]{this});
        }
        Pair pair = new Pair("currentPage", f3());
        OpenVerifyEmailPageData openVerifyEmailPageData = this.p;
        if (openVerifyEmailPageData == null || (countryCode = openVerifyEmailPageData.getCountryCode()) == null) {
            countryCode = "";
        }
        Pair pair2 = new Pair("walletCountry", countryCode);
        OpenVerifyEmailPageData openVerifyEmailPageData2 = this.p;
        if (openVerifyEmailPageData2 == null || (emailAddress = openVerifyEmailPageData2.getEmailAddress()) == null) {
            emailAddress = "";
        }
        Pair pair3 = new Pair("emailAddress", emailAddress);
        f0 f0Var = this.o;
        if (f0Var == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        Pair pair4 = new Pair("emailOtpCode", f0Var.c.getCode());
        OpenVerifyEmailPageData openVerifyEmailPageData3 = this.p;
        if (openVerifyEmailPageData3 == null || (extendInfo = openVerifyEmailPageData3.getExtendInfo()) == null) {
            extendInfo = "";
        }
        Pair pair5 = new Pair("bizParams", new JSONObject(i0.i(new Pair[]{pair3, pair4, new Pair("extendInfo", extendInfo)})).toJSONString());
        String strY2 = Y2();
        return i0.i(new Pair[]{pair, pair2, pair5, new Pair("extensions", strY2 != null ? strY2 : "")});
    }
}
