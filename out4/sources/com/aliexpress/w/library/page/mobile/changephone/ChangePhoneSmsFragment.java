package com.aliexpress.w.library.page.mobile.changephone;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d1;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import le1.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/mobile/changephone/ChangePhoneSmsFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletVerifySMSCodeFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangePhoneSmsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangePhoneSmsFragment.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneSmsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class ChangePhoneSmsFragment extends OpenWalletVerifySMSCodeFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
    @NotNull
    public final Map<String, String> A3() {
        String stringExtra;
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996733352")) {
            return (Map) iSurgeon.surgeon$dispatch("-1996733352", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Navigation navigationC3 = c3();
        if (navigationC3 == null || (stringExtra = navigationC3.getRegisterBizScene()) == null) {
            FragmentActivity activity = getActivity();
            stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("bizScene");
        }
        if (stringExtra == null) {
            stringExtra = "";
        }
        linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
        linkedHashMap.putAll(super.A3());
        return linkedHashMap;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
    public final void F3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256149630")) {
            iSurgeon.surgeon$dispatch("1256149630", new Object[]{this});
        } else {
            gd1.a.a("Page_changepw_phone_otp", "changepw_phone_otp_modify_mobileno_click", i.j(this, "changepw_phone_otp", "changepw_phone_otp_modify_mobileno", "changepw_phone_otp_modify_mobileno_click"), new LinkedHashMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment
    public final void P2(@Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767616398")) {
            iSurgeon.surgeon$dispatch("767616398", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        N2(true);
        ResultDialog resultDialog = new ResultDialog();
        resultDialog.j = str;
        resultDialog.i = J2();
        resultDialog.E2(ResultDialog.DialogStatus.SUCCESS);
        resultDialog.k = new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.mobile.changephone.ChangePhoneSmsFragment$showActivateTip$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ResultDialog.DialogStatus) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-31572825")) {
                    iSurgeon2.surgeon$dispatch("-31572825", new Object[]{this, dialogStatus});
                    return;
                }
                kotlin.jvm.internal.i.f(dialogStatus, "it");
                Context context = this.this$0.getContext();
                if (context != null) {
                    l2.a.b(context).d(new Intent("wallet_change_phone_success"));
                }
                this.this$0.finishActivity();
            }
        };
        OpenWalletBaseFragment.i.a(getFragmentManager());
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            resultDialog.show(fragmentManager, "tip_dialog");
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2048900401") ? (String) iSurgeon.surgeon$dispatch("2048900401", new Object[]{this}) : "changepw_phone_otp_modify_mobileno";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "992207529") ? (String) iSurgeon.surgeon$dispatch("992207529", new Object[]{this}) : "phone_kyc_verify_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        String registerBizScene;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55121085")) {
            return (Map) iSurgeon.surgeon$dispatch("55121085", new Object[]{this});
        }
        Navigation navigationC3 = c3();
        if (navigationC3 == null || (registerBizScene = navigationC3.getRegisterBizScene()) == null) {
            registerBizScene = "";
        }
        return i0.k(new Pair[]{new Pair("bizScene", registerBizScene)});
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1681671810") ? (String) iSurgeon.surgeon$dispatch("-1681671810", new Object[]{this}) : "changepw_phone_otp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1440143974") ? (String) iSurgeon.surgeon$dispatch("-1440143974", new Object[]{this}) : "changepw_phone_otp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
    @NotNull
    public final OpenWalletVerifyCodeModel x3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881143454") ? (OpenWalletVerifyCodeModel) iSurgeon.surgeon$dispatch("1881143454", new Object[]{this}) : (OpenWalletVerifyCodeModel) d1.a(this, new f(new OpenWalletVerifyCodeRepository(new ChangePhoneSMSDataSource()))).a(OpenWalletVerifyCodeModel.class);
    }
}
