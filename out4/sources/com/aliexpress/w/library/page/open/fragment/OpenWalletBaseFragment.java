package com.aliexpress.w.library.page.open.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d1;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.common.bean.H5Result;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletStartDataSource;
import com.aliexpress.w.library.page.open.vm.n;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.analysis.v3.FalcoSpanStatus;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletBaseFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenWalletBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletBaseFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenWalletBaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
public abstract class OpenWalletBaseFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();
    public n b;

    @NotNull
    public final kotlin.e c = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment$successTip$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "459420890")) {
                return (String) iSurgeon.surgeon$dispatch("459420890", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return context.getResources().getString(2131891573);
        }
    });

    @NotNull
    public final kotlin.e d = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment$errorTip$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "150992757")) {
                return (String) iSurgeon.surgeon$dispatch("150992757", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return context.getResources().getString(2131891581);
        }
    });

    @NotNull
    public final kotlin.e e = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment$okText$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "671151275")) {
                return (String) iSurgeon.surgeon$dispatch("671151275", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return context.getResources().getString(2131891586);
        }
    });

    @NotNull
    public final kotlin.e f = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment$gotIt$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-310436903")) {
                return (String) iSurgeon.surgeon$dispatch("-310436903", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.i.c(context);
            return context.getResources().getString(2131891582);
        }
    });
    public boolean g;

    @Nullable
    public String h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable FragmentManager fragmentManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-317120062")) {
                iSurgeon.surgeon$dispatch("-317120062", new Object[]{this, fragmentManager});
                return;
            }
            Fragment fragmentB = fragmentManager != null ? fragmentManager.B("tip_dialog") : null;
            if (fragmentB != null) {
                ResultDialog resultDialog = fragmentB instanceof ResultDialog ? (ResultDialog) fragmentB : null;
                if (resultDialog != null) {
                    resultDialog.dismissAllowingStateLoss();
                }
            }
        }

        @JvmStatic
        public final void b(@NotNull OpenWalletData openWalletData, @Nullable FragmentActivity fragmentActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-963198065")) {
                iSurgeon.surgeon$dispatch("-963198065", new Object[]{this, openWalletData, fragmentActivity});
                return;
            }
            kotlin.jvm.internal.i.f(openWalletData, "response");
            if (2 == openWalletData.getEvent() || 1 == openWalletData.getEvent()) {
                if (fragmentActivity != null) {
                    l2.a aVarB = l2.a.b(fragmentActivity);
                    Intent intent = new Intent(OpenWalletData.BROADCAST_PROCESS_SUCCESS);
                    Navigation navigation = openWalletData.getNavigation();
                    intent.putExtra("bizScene", navigation != null ? navigation.getRegisterBizScene() : null);
                    Uri data = fragmentActivity.getIntent().getData();
                    intent.putExtra("origUrl", data != null ? data.toString() : null);
                    aVarB.d(intent);
                }
                JSONObject jSONObject = new JSONObject();
                Navigation navigation2 = openWalletData.getNavigation();
                jSONObject.put("bizScene", navigation2 != null ? navigation2.getRegisterBizScene() : null);
                WVStandardEventCenter.postNotificationToJS(OpenWalletData.BROADCAST_PROCESS_SUCCESS, jSONObject.toJSONString());
            }
        }
    }

    public static final void I2(OpenWalletBaseFragment openWalletBaseFragment) {
        openWalletBaseFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784728981")) {
            iSurgeon.surgeon$dispatch("-784728981", new Object[]{openWalletBaseFragment});
        } else {
            Nav.d(openWalletBaseFragment.getContext()).z(OpenSourceData.INSTANCE.a(openWalletBaseFragment.h));
            openWalletBaseFragment.finishActivity();
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public void H2() {
        n nVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071045862")) {
            iSurgeon.surgeon$dispatch("1071045862", new Object[]{this});
            return;
        }
        if (getActivity() != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1408066989")) {
                nVar = (n) iSurgeon2.surgeon$dispatch("1408066989", new Object[]{this});
            } else {
                FragmentActivity activity = getActivity();
                kotlin.jvm.internal.i.c(activity);
                nVar = (n) d1.b(activity, new le1.c(new OpenWalletStartRepository(new OpenWalletStartDataSource()))).a(n.class);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1921918875")) {
                iSurgeon3.surgeon$dispatch("1921918875", new Object[]{this, nVar});
            } else {
                kotlin.jvm.internal.i.f(nVar, "<set-?>");
                this.b = nVar;
            }
        }
    }

    public final String J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "146432833") ? (String) iSurgeon.surgeon$dispatch("146432833", new Object[]{this}) : (String) this.f.getValue();
    }

    @NotNull
    public final n K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681041369")) {
            return (n) iSurgeon.surgeon$dispatch("-681041369", new Object[]{this});
        }
        n nVar = this.b;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.i.o("mOpenWalletModel");
        throw null;
    }

    public final void L2() {
        OpenSourceData openSourceDataD;
        String businessRedirectUrl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384539394")) {
            iSurgeon.surgeon$dispatch("-384539394", new Object[]{this});
            return;
        }
        if (this.g && (openSourceDataD = pe1.a.a.d()) != null && (businessRedirectUrl = openSourceDataD.getBusinessRedirectUrl()) != null) {
            Nav.d(getContext()).z(businessRedirectUrl);
        }
        finishActivity();
    }

    public final void M2(@NotNull OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636192718")) {
            iSurgeon.surgeon$dispatch("-1636192718", new Object[]{this, openWalletData});
        } else {
            kotlin.jvm.internal.i.f(openWalletData, "response");
            i.b(openWalletData, getActivity());
        }
    }

    public final void N2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705760867")) {
            iSurgeon.surgeon$dispatch("1705760867", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }

    public final void O2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202237639")) {
            iSurgeon.surgeon$dispatch("1202237639", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public void P2(@Nullable String str, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158889643")) {
            iSurgeon.surgeon$dispatch("158889643", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        this.g = true;
        ResultDialog resultDialog = new ResultDialog();
        ISurgeon iSurgeon2 = $surgeonFlag;
        resultDialog.j = InstrumentAPI.support(iSurgeon2, "-1833895260") ? (String) iSurgeon2.surgeon$dispatch("-1833895260", new Object[]{this}) : (String) this.c.getValue();
        resultDialog.h = str;
        resultDialog.i = J2();
        resultDialog.E2(ResultDialog.DialogStatus.SUCCESS);
        resultDialog.k = new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment$showActivateTip$1$1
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
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-728662972")) {
                    iSurgeon3.surgeon$dispatch("-728662972", new Object[]{this, dialogStatus});
                    return;
                }
                kotlin.jvm.internal.i.f(dialogStatus, "it");
                if (z) {
                    OpenWalletBaseFragment.I2(this);
                } else {
                    this.L2();
                }
            }
        };
        i.a(getFragmentManager());
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            resultDialog.show(fragmentManager, "tip_dialog");
        }
    }

    public final void Q2(@NotNull OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984814835")) {
            iSurgeon.surgeon$dispatch("984814835", new Object[]{this, openWalletData});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletData, "data");
        if (openWalletData.getDialogData() == null) {
            R2(openWalletData.getMessage(), openWalletData.getErrorCode());
            return;
        }
        OpenWalletData.DialogData dialogData = openWalletData.getDialogData();
        kotlin.jvm.internal.i.c(dialogData);
        ((OpenWalletCommonPageFragment) this).S2(dialogData, ResultDialog.DialogStatus.FALSE, null);
    }

    public final void R2(@Nullable String str, @Nullable final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98799108")) {
            iSurgeon.surgeon$dispatch("98799108", new Object[]{this, str, str2});
            return;
        }
        ResultDialog resultDialog = new ResultDialog();
        ISurgeon iSurgeon2 = $surgeonFlag;
        resultDialog.j = InstrumentAPI.support(iSurgeon2, "-841101505") ? (String) iSurgeon2.surgeon$dispatch("-841101505", new Object[]{this}) : (String) this.d.getValue();
        resultDialog.h = str;
        ISurgeon iSurgeon3 = $surgeonFlag;
        resultDialog.i = InstrumentAPI.support(iSurgeon3, "-419929035") ? (String) iSurgeon3.surgeon$dispatch("-419929035", new Object[]{this}) : (String) this.e.getValue();
        resultDialog.E2(ResultDialog.DialogStatus.FALSE);
        resultDialog.k = new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment$showErrorTip$1$1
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
                if (InstrumentAPI.support(iSurgeon4, "1323309567")) {
                    iSurgeon4.surgeon$dispatch("1323309567", new Object[]{this, dialogStatus});
                    return;
                }
                kotlin.jvm.internal.i.f(dialogStatus, "it");
                String str3 = str2;
                if (str3 == null || !kotlin.jvm.internal.i.a(str3, "portal_B_low_app_version")) {
                    return;
                }
                this.finishActivity();
            }
        };
        i.a(getFragmentManager());
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            resultDialog.show(fragmentManager, "tip_dialog");
        }
    }

    public final void S2(@Nullable OpenWalletData.DialogData dialogData, @NotNull ResultDialog.DialogStatus dialogStatus, @Nullable l<? super ResultDialog.DialogStatus, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134220498")) {
            iSurgeon.surgeon$dispatch("-134220498", new Object[]{this, dialogData, dialogStatus, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(dialogStatus, "isSuccess");
        if (dialogData != null) {
            ResultDialog resultDialog = new ResultDialog();
            resultDialog.j = dialogData.getTitle();
            resultDialog.h = dialogData.getText();
            resultDialog.i = dialogData.getConfirmBtnText();
            resultDialog.g = dialogStatus;
            resultDialog.k = lVar;
            i.a(getFragmentManager());
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                resultDialog.show(fragmentManager, "tip_dialog");
            }
        }
    }

    public void finishActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773668798")) {
            iSurgeon.surgeon$dispatch("773668798", new Object[]{this});
            return;
        }
        H5Result h5Result = new H5Result();
        if (this.g) {
            h5Result.setState("complete");
        } else {
            h5Result.setState(FalcoSpanStatus.CANCEL);
        }
        h5Result.setData(new LinkedHashMap());
        Bundle bundle = new Bundle();
        bundle.putSerializable("openObj", h5Result);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtras(bundle);
            kotlin.l lVar = kotlin.l.a;
            activity.setResult(-1, intent);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, h5Result.getState());
        WVStandardEventCenter.postNotificationToJS("walletProcess", jSONObject.toJSONString());
        super/*com.aliexpress.framework.base.BaseBusinessFragment*/.finishActivity();
    }
}
