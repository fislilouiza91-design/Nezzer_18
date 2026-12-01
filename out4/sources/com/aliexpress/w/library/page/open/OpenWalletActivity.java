package com.aliexpress.w.library.page.open;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.t;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import androidx.lifecycle.d1;
import androidx.room.j;
import com.alibaba.aliexpress.android.search.activate.nav.activate.k;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.g1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.base.AEWBaseActivity;
import com.aliexpress.w.library.page.common.bean.H5Result;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.NameVerifyFragment;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment;
import com.aliexpress.w.library.page.open.fragment.OpenStepsFragment;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletValueFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletStartDataSource;
import com.aliexpress.w.library.page.open.vm.n;
import com.aliexpress.w.library.widget.CommonError;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.a;
import kv1.l;
import le1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 G2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\n\u0010\u0003J\u001b\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001dH\u0004¢\u0006\u0004\b \u0010!J;\u0010#\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001dH\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0004¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0003R#\u0010,\u001a\n '*\u0004\u0018\u00010\f0\f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R#\u0010/\u001a\n '*\u0004\u0018\u00010\f0\f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R#\u00102\u001a\n '*\u0004\u0018\u00010\f0\f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R#\u00105\u001a\n '*\u0004\u0018\u00010\f0\f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\"\u00107\u001a\u0002068\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010=\u001a\u00020\u001a8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010AR\"\u0010D\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u0015¨\u0006I"}, d2 = {"Lcom/aliexpress/w/library/page/open/OpenWalletActivity;", "Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "initData", "initObserver", "", "", "handleInitMap", "()Ljava/util/Map;", "msg", "onError", "(Ljava/lang/String;)V", "", LoadingAbility.API_SHOW, "showLoading", "(Z)V", "type", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "Lkotlin/Function1;", "Lcom/alibaba/aliexpress/res/widget/dialog/ResultDialog$DialogStatus;", "callback", "showActivateTip", "(Ljava/lang/String;Lkv1/l;)V", "errorCode", "showErrorTip", "(Ljava/lang/String;Ljava/lang/String;Lkv1/l;)V", "goToBusinessUrl", "onBackPressed", "kotlin.jvm.PlatformType", "b", "Lkotlin/e;", "getSuccessTip", "()Ljava/lang/String;", "successTip", "c", "getErrorTip", "errorTip", "d", "getOkText", "okText", "e", "getGotIt", "gotIt", "Lhd1/e;", "mBinding", "Lhd1/e;", "getMBinding", "()Lhd1/e;", "setMBinding", "(Lhd1/e;)V", "mOpenWalletModel", "Lcom/aliexpress/w/library/page/open/vm/n;", "getMOpenWalletModel", "setMOpenWalletModel", "(Lcom/aliexpress/w/library/page/open/vm/n;)V", "f", "Z", "isActivated", "()Z", "setActivated", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenWalletActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletActivity.kt\ncom/aliexpress/w/library/page/open/OpenWalletActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n1855#2,2:314\n1#3:316\n*S KotlinDebug\n*F\n+ 1 OpenWalletActivity.kt\ncom/aliexpress/w/library/page/open/OpenWalletActivity\n*L\n131#1:314,2\n*E\n"})
public class OpenWalletActivity extends AEWBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String KEY_AUTO_NEXT = "autoNext";

    @NotNull
    public static final String TAG = "OpenWalletContainerFragment";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final e successTip = f.b(new a<String>() { // from class: com.aliexpress.w.library.page.open.OpenWalletActivity$successTip$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1517067922") ? (String) iSurgeon.surgeon$dispatch("-1517067922", new Object[]{this}) : this.this$0.getResources().getString(2131891573);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final e errorTip = f.b(new a<String>() { // from class: com.aliexpress.w.library.page.open.OpenWalletActivity$errorTip$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1527039735") ? (String) iSurgeon.surgeon$dispatch("-1527039735", new Object[]{this}) : this.this$0.getResources().getString(2131891581);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final e okText = f.b(new a<String>() { // from class: com.aliexpress.w.library.page.open.OpenWalletActivity$okText$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2068286271") ? (String) iSurgeon.surgeon$dispatch("2068286271", new Object[]{this}) : this.this$0.getResources().getString(2131891586);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final e gotIt = f.b(new a<String>() { // from class: com.aliexpress.w.library.page.open.OpenWalletActivity$gotIt$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "981557957") ? (String) iSurgeon.surgeon$dispatch("981557957", new Object[]{this}) : this.this$0.getResources().getString(2131891582);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isActivated;
    protected hd1.e mBinding;
    protected n mOpenWalletModel;

    public static final void access$goToBindCardUrl(OpenWalletActivity openWalletActivity, String str) {
        openWalletActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682227871")) {
            iSurgeon.surgeon$dispatch("-1682227871", new Object[]{openWalletActivity, str});
        } else {
            Nav.d(openWalletActivity).z(OpenSourceData.INSTANCE.a(str));
            openWalletActivity.s();
        }
    }

    public static void o(OpenWalletActivity openWalletActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945589560")) {
            iSurgeon.surgeon$dispatch("1945589560", new Object[]{openWalletActivity, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "655308590")) {
            iSurgeon2.surgeon$dispatch("655308590", new Object[]{openWalletActivity});
        } else {
            openWalletActivity.getSupportFragmentManager().P();
        }
    }

    public static void p(final OpenWalletActivity openWalletActivity, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925476977")) {
            iSurgeon.surgeon$dispatch("-925476977", new Object[]{openWalletActivity, iVar});
            return;
        }
        boolean zA = iVar.a.a();
        String message = null;
        h hVar = iVar.a;
        if (zA) {
            String str = hVar.b;
            if (str == null) {
                Throwable th = hVar.c;
                if (th != null) {
                    message = th.getMessage();
                }
            } else {
                message = str;
            }
            openWalletActivity.onError(message);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, h.e)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1957427782")) {
                iSurgeon2.surgeon$dispatch("-1957427782", new Object[]{openWalletActivity});
                return;
            } else {
                CommonError.showError$default(openWalletActivity.getMBinding().c, false, null, 2, null);
                openWalletActivity.showLoading(true);
                return;
            }
        }
        final OpenWalletData openWalletData = (OpenWalletData) iVar.b;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1454437797")) {
            iSurgeon3.surgeon$dispatch("1454437797", new Object[]{openWalletActivity, openWalletData});
            return;
        }
        CommonError.showError$default(openWalletActivity.getMBinding().c, false, null, 2, null);
        openWalletActivity.showLoading(false);
        if (openWalletData != null) {
            if (openWalletData.getStatus() == 3) {
                openWalletActivity.t(openWalletData);
            } else if (openWalletData.getStatus() == 1) {
                openWalletActivity.showActivateTip(openWalletData.getMessage(), new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.OpenWalletActivity$handleData$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ResultDialog.DialogStatus) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1295749193")) {
                            iSurgeon4.surgeon$dispatch("1295749193", new Object[]{this, dialogStatus});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dialogStatus, "it");
                        if (openWalletData.getEvent() != 1) {
                            openWalletActivity.goToBusinessUrl();
                            return;
                        }
                        OpenWalletActivity openWalletActivity2 = openWalletActivity;
                        Navigation navigation = openWalletData.getNavigation();
                        OpenWalletActivity.access$goToBindCardUrl(openWalletActivity2, navigation != null ? navigation.getTitle() : null);
                    }
                });
            } else if (kotlin.jvm.internal.i.a(openWalletData.getErrorCode(), "portal_B_low_app_version")) {
                openWalletActivity.showErrorTip(openWalletData.getMessage(), openWalletData.getErrorCode(), new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.OpenWalletActivity$handleData$1$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ResultDialog.DialogStatus) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "724497960")) {
                            iSurgeon4.surgeon$dispatch("724497960", new Object[]{this, dialogStatus});
                        } else {
                            kotlin.jvm.internal.i.f(dialogStatus, "it");
                            this.this$0.s();
                        }
                    }
                });
            } else {
                openWalletActivity.onError(openWalletData.getMessage());
            }
            OpenWalletBaseFragment.i.b(openWalletData, openWalletActivity);
        }
    }

    public static void q(OpenWalletActivity openWalletActivity, OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763275568")) {
            iSurgeon.surgeon$dispatch("763275568", new Object[]{openWalletActivity, openWalletData});
        } else {
            kotlin.jvm.internal.i.e(openWalletData, "it");
            openWalletActivity.t(openWalletData);
        }
    }

    public static void r(OpenWalletActivity openWalletActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1088656741")) {
            iSurgeon.surgeon$dispatch("-1088656741", new Object[]{openWalletActivity, view});
        } else {
            openWalletActivity.getMOpenWalletModel().e();
        }
    }

    public static /* synthetic */ void showErrorTip$default(OpenWalletActivity openWalletActivity, String str, String str2, l lVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorTip");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        openWalletActivity.showErrorTip(str, str2, lVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public Fragment createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575525988")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-575525988", new Object[]{this, type});
        }
        if (type == null) {
            throw new RuntimeException("Invalid fragment  name: null!.");
        }
        switch (type.hashCode()) {
            case -1772248026:
                if (type.equals("set_name_page")) {
                    return NameVerifyFragment.t.a();
                }
                break;
            case -1303529925:
                if (type.equals("sms_code_page")) {
                    return OpenWalletVerifySMSCodeFragment.y.a();
                }
                break;
            case -1292553033:
                if (type.equals("set_address_page")) {
                    return OpenSetAddressFragment.t.a();
                }
                break;
            case -975044879:
                if (type.equals("password_verify_page")) {
                    return PasswordVerifyFragment.u.a();
                }
                break;
            case -410571494:
                if (type.equals("select_auto_pay_card_page")) {
                    return OpenBindCardFragment.t.a();
                }
                break;
            case -400461027:
                if (type.equals("set_payment_password_page")) {
                    return new OpenSetPasswordFragment();
                }
                break;
            case -248478498:
                if (type.equals("email_otp_verify_page")) {
                    return OpenVerifyEmailFragment.v.a();
                }
                break;
            case -2017041:
                if (type.equals("cpf_verify_page")) {
                    return OpenWalletCPFFragment.s.a();
                }
                break;
            case 956635477:
                if (type.equals("phone_input_page")) {
                    return OpenWalletBindPhoneFragment.u.a();
                }
                break;
            case 2043201693:
                if (type.equals("value_page")) {
                    return OpenWalletValueFragment.s.a();
                }
                break;
            case 2053446808:
                if (type.equals("pad_auth_success")) {
                    return OpenStepsFragment.r.a();
                }
                break;
            case 2070859394:
                if (type.equals("register_check_page")) {
                    return OpenWalletResultFragment.r.a();
                }
                break;
            case 2083848807:
                if (type.equals("email_input_page")) {
                    return OpenInputEmailFragment.r.a();
                }
                break;
        }
        throw new RuntimeException(j.c('.', "Invalid fragment  name: ", type));
    }

    public final String getErrorTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-780218413") ? (String) iSurgeon.surgeon$dispatch("-780218413", new Object[]{this}) : (String) this.errorTip.getValue();
    }

    public final String getGotIt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157149907") ? (String) iSurgeon.surgeon$dispatch("-1157149907", new Object[]{this}) : (String) this.gotIt.getValue();
    }

    @NotNull
    public final hd1.e getMBinding() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621597539")) {
            return (hd1.e) iSurgeon.surgeon$dispatch("1621597539", new Object[]{this});
        }
        hd1.e eVar = this.mBinding;
        if (eVar != null) {
            return eVar;
        }
        kotlin.jvm.internal.i.o("mBinding");
        throw null;
    }

    @NotNull
    public final n getMOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487222203")) {
            return (n) iSurgeon.surgeon$dispatch("487222203", new Object[]{this});
        }
        n nVar = this.mOpenWalletModel;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.i.o("mOpenWalletModel");
        throw null;
    }

    public final String getOkText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2118678985") ? (String) iSurgeon.surgeon$dispatch("2118678985", new Object[]{this}) : (String) this.okText.getValue();
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public final String getSuccessTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "840181304") ? (String) iSurgeon.surgeon$dispatch("840181304", new Object[]{this}) : (String) this.successTip.getValue();
    }

    public final void goToBusinessUrl() {
        OpenSourceData openSourceDataD;
        String businessRedirectUrl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819935722")) {
            iSurgeon.surgeon$dispatch("1819935722", new Object[]{this});
            return;
        }
        if (this.isActivated && (openSourceDataD = pe1.a.a.d()) != null && (businessRedirectUrl = openSourceDataD.getBusinessRedirectUrl()) != null) {
            Nav.d(this).z(businessRedirectUrl);
        }
        s();
    }

    @NotNull
    public Map<String, String> handleInitMap() {
        String stringExtra;
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389914361")) {
            return (Map) iSurgeon.surgeon$dispatch("-389914361", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            Bundle extras = getIntent().getExtras();
            if (extras != null && (setKeySet = extras.keySet()) != null) {
                for (String str : setKeySet) {
                    Bundle extras2 = getIntent().getExtras();
                    kotlin.jvm.internal.i.c(extras2);
                    jSONObject.put(str, extras2.get(str));
                }
            }
            if (!jSONObject.isEmpty()) {
                String jSONString = jSONObject.toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "bizData.toJSONString()");
                linkedHashMap.put("bizParams", jSONString);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("bizScene")) != null) {
            linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
        }
        linkedHashMap.put("showValuePage", String.valueOf(true ^ pe1.a.a.e()));
        return linkedHashMap;
    }

    public void initData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849233542")) {
            iSurgeon.surgeon$dispatch("-1849233542", new Object[]{this});
            return;
        }
        setMOpenWalletModel(providerOpenWalletModel());
        getMOpenWalletModel().T0().m(handleInitMap());
        getMBinding().c.getRefresh().setOnClickListener(new com.aliexpress.component.photopicker.a(this, 2));
        initObserver();
    }

    public final void initObserver() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1580851890")) {
            iSurgeon.surgeon$dispatch("-1580851890", new Object[]{this});
            return;
        }
        getMOpenWalletModel().P0().f(this, new g1(this, 2));
        getMOpenWalletModel().O0().f(this, new com.alibaba.aliexpress.android.search.activate.nav.activate.j(this, 3));
        getMOpenWalletModel().S0().f(this, new k(this, 4));
    }

    public final boolean isActivated() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1818008877") ? ((Boolean) iSurgeon.surgeon$dispatch("-1818008877", new Object[]{this})).booleanValue() : this.isActivated;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312092582")) {
            iSurgeon.surgeon$dispatch("-312092582", new Object[]{this});
            return;
        }
        OpenWalletCommonPageFragment openWalletCommonPageFragmentA = getSupportFragmentManager().A(2131363631);
        OpenWalletCommonPageFragment openWalletCommonPageFragment = openWalletCommonPageFragmentA instanceof OpenWalletCommonPageFragment ? openWalletCommonPageFragmentA : null;
        if (openWalletCommonPageFragment == null || openWalletCommonPageFragment.W2()) {
            super.onBackPressed();
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284350661")) {
            iSurgeon.surgeon$dispatch("-284350661", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        hd1.e eVarB = hd1.e.b(getLayoutInflater());
        kotlin.jvm.internal.i.e(eVarB, "inflate(layoutInflater)");
        setMBinding(eVarB);
        setContentView(getMBinding().a());
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        initData();
    }

    public void onError(@Nullable String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328759561")) {
            iSurgeon.surgeon$dispatch("-1328759561", new Object[]{this, msg});
        } else {
            showLoading(false);
            getMBinding().c.showError(true, msg);
        }
    }

    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90752321") ? (n) iSurgeon.surgeon$dispatch("90752321", new Object[]{this}) : (n) d1.b(this, new c(new OpenWalletStartRepository(new OpenWalletStartDataSource()))).a(n.class);
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290591570")) {
            iSurgeon.surgeon$dispatch("290591570", new Object[]{this});
            return;
        }
        H5Result h5Result = new H5Result();
        if (this.isActivated) {
            h5Result.setState("complete");
        } else {
            h5Result.setState(FalcoSpanStatus.CANCEL);
        }
        h5Result.setData(new LinkedHashMap());
        Bundle bundle = new Bundle();
        bundle.putSerializable("openObj", h5Result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        kotlin.l lVar = kotlin.l.a;
        setResult(-1, intent);
        finish();
    }

    public final void setActivated(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105819727")) {
            iSurgeon.surgeon$dispatch("2105819727", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isActivated = z;
        }
    }

    public final void setMBinding(@NotNull hd1.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340729583")) {
            iSurgeon.surgeon$dispatch("340729583", new Object[]{this, eVar});
        } else {
            kotlin.jvm.internal.i.f(eVar, "<set-?>");
            this.mBinding = eVar;
        }
    }

    public final void setMOpenWalletModel(@NotNull n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516616057")) {
            iSurgeon.surgeon$dispatch("-516616057", new Object[]{this, nVar});
        } else {
            kotlin.jvm.internal.i.f(nVar, "<set-?>");
            this.mOpenWalletModel = nVar;
        }
    }

    public final void showActivateTip(@Nullable String msg, @Nullable l<? super ResultDialog.DialogStatus, kotlin.l> callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843602693")) {
            iSurgeon.surgeon$dispatch("-1843602693", new Object[]{this, msg, callback});
            return;
        }
        this.isActivated = true;
        ResultDialog resultDialog = new ResultDialog();
        resultDialog.j = getSuccessTip();
        resultDialog.h = msg;
        resultDialog.i = getGotIt();
        resultDialog.E2(ResultDialog.DialogStatus.SUCCESS);
        resultDialog.k = callback;
        OpenWalletBaseFragment.i.a(getSupportFragmentManager());
        resultDialog.show(getSupportFragmentManager(), "tip_dialog");
    }

    public final void showErrorTip(@Nullable String msg, @Nullable String errorCode, @Nullable l<? super ResultDialog.DialogStatus, kotlin.l> callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864362590")) {
            iSurgeon.surgeon$dispatch("1864362590", new Object[]{this, msg, errorCode, callback});
            return;
        }
        ResultDialog resultDialog = new ResultDialog();
        resultDialog.j = getErrorTip();
        resultDialog.h = msg;
        resultDialog.i = getOkText();
        resultDialog.E2(ResultDialog.DialogStatus.FALSE);
        resultDialog.k = callback;
        OpenWalletBaseFragment.i.a(getSupportFragmentManager());
        resultDialog.show(getSupportFragmentManager(), "tip_dialog");
    }

    public final void showLoading(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910815133")) {
            iSurgeon.surgeon$dispatch("1910815133", new Object[]{this, Boolean.valueOf(show)});
        } else if (show) {
            getMBinding().d.setVisibility(0);
        } else {
            getMBinding().d.setVisibility(8);
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void t(OpenWalletData openWalletData) {
        String pageName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371098827")) {
            iSurgeon.surgeon$dispatch("-1371098827", new Object[]{this, openWalletData});
            return;
        }
        Navigation navigation = openWalletData.getNavigation();
        if (navigation == null || (pageName = navigation.getPageName()) == null) {
            return;
        }
        Fragment fragmentCreateFragment = createFragment(pageName);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        b bVarA = t.a(supportFragmentManager, supportFragmentManager);
        bVarA.k(2130772002, 2130772003, 0, 0);
        Bundle bundle = new Bundle();
        fragmentCreateFragment.setArguments(bundle);
        JSONObject nextPageData = openWalletData.getNextPageData();
        if (nextPageData != null) {
            bundle.putSerializable("pageData", nextPageData);
        }
        bundle.putSerializable("navigation", navigation);
        bundle.putString("extensions", openWalletData.getExtensions());
        kotlin.l lVar = kotlin.l.a;
        bVarA.j(2131363631, fragmentCreateFragment, pageName);
        if (getSupportFragmentManager().c.f().size() > 0) {
            bVarA.d((String) null);
        }
        bVarA.o(true);
    }
}
