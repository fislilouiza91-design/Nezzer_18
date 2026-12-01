package com.aliexpress.w.library.page.setting;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d1;
import androidx.lifecycle.z0;
import androidx.room.j;
import com.alibaba.arch.d;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SetPasswordPageData;
import com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.source.SimpleWalletStartDataSource;
import com.aliexpress.w.library.page.open.vm.OpenPadVerifyEmailModel;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.page.open.vm.h;
import com.aliexpress.w.library.page.open.vm.n;
import com.aliexpress.w.library.page.open.vm.v;
import com.aliexpress.w.library.page.setting.source.UpdatePwdOtpDataSource;
import com.etao.feimagesearch.model.ModelConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.feature.result.CommonConstant;
import id1.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import le1.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/w/library/page/setting/UpdatePwdActivity;", "Lcom/aliexpress/w/library/page/open/OpenWalletActivity;", "<init>", "()V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Lkotlin/l;", "onNewIntent", "(Landroid/content/Intent;)V", "initData", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "", "type", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "", "handleInitMap", "()Ljava/util/Map;", "a", "UpdatePwdFragment", "UpdatePwdOtpFragment", "UpdatePwdVerifyEmailFragment", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpdatePwdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdActivity.kt\ncom/aliexpress/w/library/page/setting/UpdatePwdActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,384:1\n1#2:385\n*E\n"})
public final class UpdatePwdActivity extends OpenWalletActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenSetPasswordFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUpdatePwdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdActivity.kt\ncom/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,384:1\n1#2:385\n*E\n"})
    public static final class UpdatePwdFragment extends OpenSetPasswordFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        public final void A3(@NotNull SimpleViewModel.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-821515711")) {
                iSurgeon.surgeon$dispatch("-821515711", new Object[]{this, aVar});
                return;
            }
            i.f(aVar, "error");
            String strJ = ke.i.j(this, getSPM_B(), "page_changepw_new_password_error", "ChangePW_New_Password_error_exp");
            String page = getPage();
            i.e(strJ, ModelConstant.SPM);
            Map<String, String> kvMap = getKvMap();
            kvMap.put("errorCode", aVar.a());
            l lVar = l.a;
            gd1.a.b(page, "error_exp", strJ, kvMap);
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        public final void B3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "824542715")) {
                iSurgeon.surgeon$dispatch("824542715", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "next_click", ke.i.j(this, getSPM_B(), "page_changepw_new_password_next", "ChangePW_New_Password_Next_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        @NotNull
        public final String f3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1902935669") ? (String) iSurgeon.surgeon$dispatch("-1902935669", new Object[]{this}) : "new_password_set_page";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        @NotNull
        public final String getPage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-281847712") ? (String) iSurgeon.surgeon$dispatch("-281847712", new Object[]{this}) : "ChangePW_New_Password";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        @NotNull
        public final String getSPM_B() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-995269896") ? (String) iSurgeon.surgeon$dispatch("-995269896", new Object[]{this}) : "changepw_new_password";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        public final void k3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-116331668")) {
                iSurgeon.surgeon$dispatch("-116331668", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Exit_click", ke.i.j(this, getSPM_B(), "page_changepw_new_password_exit", "ChangePW_New_Password_Exit_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        @NotNull
        public final SimpleViewModel w3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1561561993") ? (SimpleViewModel) iSurgeon.surgeon$dispatch("1561561993", new Object[]{this}) : v.a(this, new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister"));
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        @NotNull
        public final Map<String, String> y3() {
            String strB;
            Intent intent;
            Intent intent2;
            String stringExtra;
            String token;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "126632246")) {
                return (Map) iSurgeon.surgeon$dispatch("126632246", new Object[]{this});
            }
            SetPasswordPageData setPasswordPageDataT3 = t3();
            String stringExtra2 = null;
            String countryCode = setPasswordPageDataT3 != null ? setPasswordPageDataT3.getCountryCode() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (countryCode != null) {
                linkedHashMap.put("walletCountry", countryCode);
            }
            linkedHashMap.put("currentPage", f3());
            String code = s3().b.getCode();
            SetPasswordPageData setPasswordPageDataT4 = t3();
            String publicKey = setPasswordPageDataT4 != null ? setPasswordPageDataT4.getPublicKey() : null;
            if (publicKey == null || publicKey.length() == 0) {
                strB = null;
            } else {
                c cVar = c.a;
                i.c(code);
                SetPasswordPageData setPasswordPageDataT5 = t3();
                i.c(setPasswordPageDataT5);
                String publicKey2 = setPasswordPageDataT5.getPublicKey();
                i.c(publicKey2);
                strB = cVar.b(code, publicKey2);
            }
            SetPasswordPageData setPasswordPageDataT6 = t3();
            a aVar = a.a;
            if (setPasswordPageDataT6 == null || (token = setPasswordPageDataT6.getToken()) == null) {
                FragmentActivity activity = getActivity();
                if (activity != null && (intent = activity.getIntent()) != null) {
                    stringExtra2 = intent.getStringExtra(aVar.d());
                }
            } else {
                stringExtra2 = token;
            }
            linkedHashMap.put("bizParams", new JSONObject(i0.i(new Pair[]{new Pair("encryptedPassword", strB), new Pair(aVar.d(), stringExtra2)})).toJSONString());
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (intent2 = activity2.getIntent()) != null && (stringExtra = intent2.getStringExtra("bizScene")) != null) {
                linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
            }
            String strY2 = Y2();
            if (strY2 == null) {
                strY2 = "";
            }
            linkedHashMap.put("extensions", strY2);
            return linkedHashMap;
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment
        public final void z3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "489014138")) {
                iSurgeon.surgeon$dispatch("489014138", new Object[]{this});
                return;
            }
            String strJ = ke.i.j(this, getSPM_B(), "page_changepw_new_password_client_error", "ChangePW_New_Password_client_error_exp");
            String page = getPage();
            i.e(strJ, ModelConstant.SPM);
            gd1.a.b(page, "client_error_exp", strJ, getKvMap());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdOtpFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletVerifySMSCodeFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUpdatePwdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdActivity.kt\ncom/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdOtpFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,384:1\n1#2:385\n*E\n"})
    public static final class UpdatePwdOtpFragment extends OpenWalletVerifySMSCodeFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        @NotNull
        public final Map<String, String> A3() {
            Intent intent;
            String stringExtra;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-228665789")) {
                return (Map) iSurgeon.surgeon$dispatch("-228665789", new Object[]{this});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("bizScene")) != null) {
                linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
            }
            linkedHashMap.putAll(super.A3());
            return linkedHashMap;
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        public final void B3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-411113721")) {
                iSurgeon.surgeon$dispatch("-411113721", new Object[]{this});
                return;
            }
            String strJ = ke.i.j(this, getSPM_B(), "page_changepw_phone_otp_client_error", "ChangePW_Phone_OTP_client_error_exp");
            String page = getPage();
            i.e(strJ, ModelConstant.SPM);
            Map<String, String> kvMap = getKvMap();
            kvMap.put("errorCode", "RETRY_LIMIT");
            l lVar = l.a;
            gd1.a.b(page, "client_error_exp", strJ, kvMap);
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        public final void C3(@NotNull LinkedHashMap linkedHashMap, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2119030423")) {
                iSurgeon.surgeon$dispatch("-2119030423", new Object[]{this, str, linkedHashMap});
                return;
            }
            String strJ = ke.i.j(this, getSPM_B(), "page_changepw_phone_otp_error", "ChangePW_Phone_OTP_error_exp");
            String page = getPage();
            i.e(strJ, ModelConstant.SPM);
            Map<String, String> kvMap = getKvMap();
            if (str == null) {
                str = "";
            }
            kvMap.put("errorCode", str);
            l lVar = l.a;
            gd1.a.b(page, "error_exp", strJ, kvMap);
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        public final void D3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "381965238")) {
                iSurgeon.surgeon$dispatch("381965238", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "phone_numer_disable_click", ke.i.j(this, getSPM_B(), "page_changepw_phone_otp_phone_numer_disable", "ChangePW_Phone_OTP_phone_numer_disable_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        public final void E3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-851919850")) {
                iSurgeon.surgeon$dispatch("-851919850", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Next_click", ke.i.j(this, getSPM_B(), "page_changepw_phone_otp_resend", "ChangePW_Phone_OTP_Resend_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        public final void F3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "980959987")) {
                iSurgeon.surgeon$dispatch("980959987", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Next_click", ke.i.j(this, getSPM_B(), "page_changepw_phone_otp_next", "ChangePW_Phone_OTP_Next_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        @NotNull
        public final String a3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "771825989") ? (String) iSurgeon.surgeon$dispatch("771825989", new Object[]{this}) : "ChangePW_Phone_OTP_exp";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        @NotNull
        public final String d3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1649236442") ? (String) iSurgeon.surgeon$dispatch("-1649236442", new Object[]{this}) : "page_changepw_phone_otp";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        @NotNull
        public final String f3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-32272866") ? (String) iSurgeon.surgeon$dispatch("-32272866", new Object[]{this}) : "phone_kyc_verify_page";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        @NotNull
        public final String getPage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1588815091") ? (String) iSurgeon.surgeon$dispatch("1588815091", new Object[]{this}) : "ChangePW_Phone_OTP";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        @NotNull
        public final String getSPM_B() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1160702149") ? (String) iSurgeon.surgeon$dispatch("1160702149", new Object[]{this}) : "changepw_phone_otp";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        public final void k3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1077855623")) {
                iSurgeon.surgeon$dispatch("-1077855623", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Exit_click", ke.i.j(this, getSPM_B(), "page_changepw_phone_otp_back", "ChangePW_Phone_OTP_Exit_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment
        @NotNull
        public final OpenWalletVerifyCodeModel x3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1690455415") ? (OpenWalletVerifyCodeModel) iSurgeon.surgeon$dispatch("-1690455415", new Object[]{this}) : (OpenWalletVerifyCodeModel) d1.a(this, new f(new OpenWalletVerifyCodeRepository(new UpdatePwdOtpDataSource()))).a(OpenWalletVerifyCodeModel.class);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdVerifyEmailFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenVerifyEmailFragment;", "<init>", "()V", "UpdatePwdVerifyEmailRepository", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUpdatePwdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePwdActivity.kt\ncom/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdVerifyEmailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,384:1\n1#2:385\n*E\n"})
    public static final class UpdatePwdVerifyEmailFragment extends OpenVerifyEmailFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class UpdatePwdVerifyEmailRepository extends OpenWalletVerifyEmailRepository {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository
            @NotNull
            public final LiveData<com.alibaba.arch.c<OpenWalletData>> j(@NotNull final Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "877263024")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("877263024", new Object[]{this, map});
                }
                i.f(map, "params");
                return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<OpenWalletData>, ? extends l>, l>() { // from class: com.aliexpress.w.library.page.setting.UpdatePwdActivity$UpdatePwdVerifyEmailFragment$UpdatePwdVerifyEmailRepository$verifyCode$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/w/library/page/setting/UpdatePwdActivity$UpdatePwdVerifyEmailFragment$UpdatePwdVerifyEmailRepository$verifyCode$1$a", "Lje1/b;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$1\n*L\n1#1,88:1\n*E\n"})
                    public static final class a extends je1.b<OpenWalletData> {
                    }

                    @SourceDebugExtension({"SMAP\nOpenWalletVerifyEmailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,88:1\n11#2,4:89\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyEmailRepository.kt\ncom/aliexpress/w/library/page/open/rep/OpenWalletVerifyEmailRepository$requestData$3\n*L\n84#1:89,4\n*E\n"})
                    public static final class b implements b61.b {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        public final /* synthetic */ kv1.l a;

                        public b(kv1.l lVar) {
                            this.a = lVar;
                        }

                        public final void onBusinessResult(BusinessResult businessResult) {
                            com.alibaba.arch.b dVar;
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-135380221")) {
                                iSurgeon.surgeon$dispatch("-135380221", new Object[]{this, businessResult});
                                return;
                            }
                            i.e(businessResult, "it");
                            int i = businessResult.mResultCode;
                            if (i != 0) {
                                dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
                            } else {
                                Object data = businessResult.getData();
                                if (!(data instanceof OpenWalletData)) {
                                    data = null;
                                }
                                OpenWalletData openWalletData = (OpenWalletData) data;
                                dVar = openWalletData != null ? new d(businessResult, openWalletData) : new com.alibaba.arch.a(businessResult);
                            }
                            this.a.invoke(dVar);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((kv1.l<? super com.alibaba.arch.c<OpenWalletData>, l>) obj);
                        return l.a;
                    }

                    public final void invoke(@NotNull kv1.l<? super com.alibaba.arch.c<OpenWalletData>, l> lVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1616643412")) {
                            iSurgeon2.surgeon$dispatch("1616643412", new Object[]{this, lVar});
                            return;
                        }
                        i.f(lVar, "setter");
                        UpdatePwdActivity.UpdatePwdVerifyEmailFragment.UpdatePwdVerifyEmailRepository updatePwdVerifyEmailRepository = this.this$0;
                        Map<String, String> map2 = map;
                        a aVar = new a("mtop.aliexpress.wallet.portal.asyncRegister", "mtop.aliexpress.wallet.portal.asyncRegister", "1.0", 8);
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            aVar.putRequest(entry.getKey(), entry.getValue());
                        }
                        l lVar2 = l.a;
                        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b(lVar), true).d(updatePwdVerifyEmailRepository.a);
                    }
                });
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        public final void A3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1350124586")) {
                iSurgeon.surgeon$dispatch("-1350124586", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Next_click", ke.i.j(this, getSPM_B(), "page_changepw_email_otp_next", "ChangePW_Email_OTP_Next_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        public final void B3(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1036166892")) {
                iSurgeon.surgeon$dispatch("-1036166892", new Object[]{this, str});
                return;
            }
            String strJ = ke.i.j(this, getSPM_B(), "page_changepw_email_otp_error", "ChangePW_Email_OTP_error_exp");
            String page = getPage();
            i.e(strJ, ModelConstant.SPM);
            LinkedHashMap linkedHashMapS = i0.s(getKvMap());
            linkedHashMapS.put("errorCode", str);
            l lVar = l.a;
            gd1.a.b(page, "Error_Exp", strJ, linkedHashMapS);
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        public final void C3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-231872354")) {
                iSurgeon.surgeon$dispatch("-231872354", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Resend_click", ke.i.j(this, getSPM_B(), "page_changepw_email_otp_resend", "ChangePW_Email_OTP_Resend_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        @NotNull
        public final String f3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-445140314") ? (String) iSurgeon.surgeon$dispatch("-445140314", new Object[]{this}) : "email_kyc_verify_page";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        @NotNull
        public final String getPage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1175947643") ? (String) iSurgeon.surgeon$dispatch("1175947643", new Object[]{this}) : "ChangePW_Email_OTP";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        @NotNull
        public final String getSPM_B() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1246713149") ? (String) iSurgeon.surgeon$dispatch("1246713149", new Object[]{this}) : "changepw_phone_otp";
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
        public final void k3() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1437182735")) {
                iSurgeon.surgeon$dispatch("-1437182735", new Object[]{this});
            } else {
                gd1.a.a(getPage(), "Exit_click", ke.i.j(this, getSPM_B(), "page_changepw_email_otp_exit", "ChangePW_Email_OTP_Exit_click"), getKvMap());
            }
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        @NotNull
        public final OpenPadVerifyEmailModel w3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1564998810") ? (OpenPadVerifyEmailModel) iSurgeon.surgeon$dispatch("-1564998810", new Object[]{this}) : (OpenPadVerifyEmailModel) new z0(this, new h(new UpdatePwdVerifyEmailRepository())).a(OpenPadVerifyEmailModel.class);
        }

        @Override // com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment
        @NotNull
        public final Map<String, String> z3() {
            Intent intent;
            String stringExtra;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "589299899")) {
                return (Map) iSurgeon.surgeon$dispatch("589299899", new Object[]{this});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("bizScene")) != null) {
                linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
            }
            linkedHashMap.putAll(super.z3());
            return linkedHashMap;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a a = new a();

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1577440672") ? (String) iSurgeon.surgeon$dispatch("1577440672", new Object[]{this}) : CommonConstant.KEY_COUNTRY_CODE;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1849017407") ? (String) iSurgeon.surgeon$dispatch("-1849017407", new Object[]{this}) : "isForgot";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-545166323") ? (String) iSurgeon.surgeon$dispatch("-545166323", new Object[]{this}) : "publicKey";
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "101377743") ? (String) iSurgeon.surgeon$dispatch("101377743", new Object[]{this}) : "token";
        }
    }

    public static final class b implements we1.a.InterfaceC0138a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // we1.a.InterfaceC0138a
        public final void onResult(int i, @Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-301117666")) {
                iSurgeon.surgeon$dispatch("-301117666", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            AlgBaseActivity algBaseActivity = UpdatePwdActivity.this;
            if (101 != i) {
                if (i == 0) {
                    algBaseActivity.finish();
                }
            } else {
                Intent intent = algBaseActivity.getIntent();
                a aVar = a.a;
                intent.putExtra(aVar.d(), map != null ? map.get(aVar.d()) : null);
                algBaseActivity.v();
            }
        }
    }

    public static void u(UpdatePwdActivity updatePwdActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021888171")) {
            iSurgeon.surgeon$dispatch("-2021888171", new Object[]{updatePwdActivity, view});
        } else {
            i.f(updatePwdActivity, "this$0");
            updatePwdActivity.getMOpenWalletModel().e();
        }
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Fragment createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975182613")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-975182613", new Object[]{this, type});
        }
        if (type == null) {
            throw new RuntimeException("Invalid fragment  name: null!.");
        }
        int iHashCode = type.hashCode();
        if (iHashCode != -1134590662) {
            if (iHashCode != -697272472) {
                if (iHashCode == 954952849 && type.equals("new_password_set_page")) {
                    return new UpdatePwdFragment();
                }
            } else if (type.equals("email_kyc_verify_page")) {
                return new UpdatePwdVerifyEmailFragment();
            }
        } else if (type.equals("phone_kyc_verify_page")) {
            return new UpdatePwdOtpFragment();
        }
        throw new RuntimeException(j.c('.', "Invalid fragment  name: ", type));
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Map<String, String> handleInitMap() {
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861872170")) {
            return (Map) iSurgeon.surgeon$dispatch("-1861872170", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("bizScene")) != null) {
            linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
        }
        linkedHashMap.putAll(super.handleInitMap());
        return linkedHashMap;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    public void initData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852327691")) {
            iSurgeon.surgeon$dispatch("1852327691", new Object[]{this});
            return;
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("source") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        a aVar = a.a;
        String stringExtra2 = intent2 != null ? intent2.getStringExtra(aVar.c()) : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        Intent intent3 = getIntent();
        String stringExtra3 = intent3 != null ? intent3.getStringExtra(aVar.a()) : null;
        String str = stringExtra3 != null ? stringExtra3 : "";
        Intent intent4 = getIntent();
        if (i.a(intent4 != null ? intent4.getStringExtra(aVar.b()) : null, "true")) {
            v();
        } else {
            we1.a.a.a(this, i0.i(new Pair[]{new Pair("source", stringExtra), new Pair(CommonConstant.KEY_COUNTRY_CODE, str), new Pair("extendInfo", "{\"kycScene\":\"modify_payment_pwd\"}"), new Pair("publicKey", stringExtra2)}), new b());
        }
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onNewIntent(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305125925")) {
            iSurgeon.surgeon$dispatch("1305125925", new Object[]{this, intent});
            return;
        }
        super.onNewIntent(intent);
        for (Fragment fragment : getSupportFragmentManager().c.f()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            i.c(fragment);
            bVar.i(fragment);
            bVar.o(true);
        }
        setIntent(intent);
        parseURLParams();
        initData();
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "525730578") ? (n) iSurgeon.surgeon$dispatch("525730578", new Object[]{this}) : (n) d1.b(this, new le1.c(new OpenWalletStartRepository(new SimpleWalletStartDataSource()))).a(n.class);
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349996724")) {
            iSurgeon.surgeon$dispatch("-349996724", new Object[]{this});
            return;
        }
        setMOpenWalletModel(providerOpenWalletModel());
        getMOpenWalletModel().T0().m(handleInitMap());
        getMBinding().c.getRefresh().setOnClickListener(new com.aliexpress.android.placeorder.ui.floors.productitem.f(this, 1));
        initObserver();
    }
}
