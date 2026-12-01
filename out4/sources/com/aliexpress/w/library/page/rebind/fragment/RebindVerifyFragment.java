package com.aliexpress.w.library.page.rebind.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.q;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.d1;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.i0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.k0;
import com.aliexpress.module.placeorder.biz.ui.y;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment;
import com.aliexpress.w.library.page.rebind.data.RebindWallet;
import com.aliexpress.w.library.page.rebind.vm.RebindVerifyViewModel;
import com.aliexpress.w.library.widget.CountrySelectView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.huawei.hms.support.feature.result.CommonConstant;
import hd1.d0;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/rebind/fragment/RebindVerifyFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RebindVerifyFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RebindVerifyViewModel n;
    public d0 o;

    @Nullable
    public ud1.b p;

    @Nullable
    public d q;

    @Nullable
    public RebindWallet s;

    @NotNull
    public final LinkedHashMap r = new LinkedHashMap();

    @NotNull
    public final e t = f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$tickColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m28invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1872254012")) {
                return (Integer) iSurgeon.surgeon$dispatch("-1872254012", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            i.c(context);
            return Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100719, (Resources.Theme) null));
        }
    });

    @NotNull
    public final e u = f.b(new kv1.a<Integer>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$resendColor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m27invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "128803362")) {
                return (Integer) iSurgeon.surgeon$dispatch("128803362", new Object[]{this});
            }
            Context context = this.this$0.getContext();
            i.c(context);
            return Integer.valueOf(androidx.core.content.res.a.b(context.getResources(), 2131100720, (Resources.Theme) null));
        }
    });

    public static void n3(RebindVerifyFragment rebindVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576082142")) {
            iSurgeon.surgeon$dispatch("1576082142", new Object[]{rebindVerifyFragment, view});
        } else {
            i.f(rebindVerifyFragment, "this$0");
            rebindVerifyFragment.v3(false);
        }
    }

    public static void o3(RebindVerifyFragment rebindVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378087167")) {
            iSurgeon.surgeon$dispatch("378087167", new Object[]{rebindVerifyFragment, view});
            return;
        }
        i.f(rebindVerifyFragment, "this$0");
        i.e(view, "it");
        rebindVerifyFragment.m3(view);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1351669955")) {
            iSurgeon2.surgeon$dispatch("-1351669955", new Object[]{rebindVerifyFragment});
        } else {
            d0 d0Var = rebindVerifyFragment.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var.b.clear();
            RebindVerifyViewModel rebindVerifyViewModel = rebindVerifyFragment.n;
            if (rebindVerifyViewModel == null) {
                i.o("mViewModel");
                throw null;
            }
            rebindVerifyViewModel.U0(rebindVerifyFragment.z3());
        }
        ke.i.F(rebindVerifyFragment.getPage(), rebindVerifyFragment.q == null ? "send_otp_click" : "otp_resend_click", rebindVerifyFragment.getKvMap());
    }

    public static void p3(RebindVerifyFragment rebindVerifyFragment, View view) {
        Map<String, String> mapZ3;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1748594147")) {
            iSurgeon.surgeon$dispatch("-1748594147", new Object[]{rebindVerifyFragment, view});
            return;
        }
        i.f(rebindVerifyFragment, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "716482345")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("716482345", new Object[]{rebindVerifyFragment})).booleanValue();
        } else {
            d0 d0Var = rebindVerifyFragment.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            if (d0Var.h.correct()) {
                zBooleanValue = false;
            } else {
                RebindWallet rebindWallet = rebindVerifyFragment.s;
                rebindVerifyFragment.B3(rebindWallet != null ? rebindWallet.getPhoneInvalidText() : null, true);
            }
        }
        if (zBooleanValue || (mapZ3 = rebindVerifyFragment.z3()) == null) {
            return;
        }
        d0 d0Var2 = rebindVerifyFragment.o;
        if (d0Var2 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var2.a.clearFocus();
        RebindVerifyViewModel rebindVerifyViewModel = rebindVerifyFragment.n;
        if (rebindVerifyViewModel == null) {
            i.o("mViewModel");
            throw null;
        }
        rebindVerifyViewModel.P0().m(mapZ3);
        i.e(view, "it");
        rebindVerifyFragment.m3(view);
        ke.i.F(rebindVerifyFragment.getPage(), "confirm_otp_click", rebindVerifyFragment.getKvMap());
    }

    public static void q3(final RebindVerifyFragment rebindVerifyFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456284323")) {
            iSurgeon.surgeon$dispatch("-1456284323", new Object[]{rebindVerifyFragment, iVar});
            return;
        }
        i.f(rebindVerifyFragment, "this$0");
        boolean zA = iVar.a.a();
        h hVar = iVar.a;
        if (zA) {
            String message = hVar.b;
            if (message == null) {
                Throwable th = hVar.c;
                message = th != null ? th.getMessage() : null;
            }
            rebindVerifyFragment.R2(message, null);
            rebindVerifyFragment.showLoading(false);
            return;
        }
        if (i.a(hVar, h.e)) {
            rebindVerifyFragment.showLoading(true);
            return;
        }
        if (i.a(hVar, h.d)) {
            rebindVerifyFragment.showLoading(false);
            OpenWalletData openWalletData = (OpenWalletData) iVar.b;
            if (openWalletData != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "497043906")) {
                    iSurgeon2.surgeon$dispatch("497043906", new Object[]{rebindVerifyFragment, openWalletData});
                    return;
                }
                rebindVerifyFragment.M2(openWalletData);
                int status = openWalletData.getStatus();
                if (status == 2) {
                    rebindVerifyFragment.Q2(openWalletData);
                    Map<String, String> kvMap = rebindVerifyFragment.getKvMap();
                    String errorCode = openWalletData.getErrorCode();
                    if (errorCode != null) {
                        kvMap.put("errorCode", errorCode);
                    }
                    ke.i.g("otp_failed_exp", kvMap);
                    return;
                }
                if (status == 3) {
                    rebindVerifyFragment.K2().O0().j(openWalletData);
                    return;
                }
                Serializable nextPageData = openWalletData.getNextPageData();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "714506159")) {
                    iSurgeon3.surgeon$dispatch("714506159", new Object[]{rebindVerifyFragment, nextPageData});
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("data", nextPageData);
                    FragmentActivity activity = rebindVerifyFragment.getActivity();
                    if (activity != null) {
                        activity.setResult(-1, intent);
                    }
                }
                rebindVerifyFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$handleBindPhoneResult$2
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
                        if (InstrumentAPI.support(iSurgeon4, "-205976966")) {
                            iSurgeon4.surgeon$dispatch("-205976966", new Object[]{this, dialogStatus});
                        } else {
                            i.f(dialogStatus, "it");
                            ke.i.F(this.this$0.getPage(), "success_click", this.this$0.getKvMap());
                        }
                    }
                });
                ke.i.g("success_exp", rebindVerifyFragment.getKvMap());
                rebindVerifyFragment.postDelayed(new com.aliexpress.anc.core.container.f(rebindVerifyFragment, 5), 800L);
            }
        }
    }

    public static void r3(RebindVerifyFragment rebindVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021216663")) {
            iSurgeon.surgeon$dispatch("2021216663", new Object[]{rebindVerifyFragment});
        } else {
            i.f(rebindVerifyFragment, "this$0");
            rebindVerifyFragment.finishActivity();
        }
    }

    public static void s3(RebindVerifyFragment rebindVerifyFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940763874")) {
            iSurgeon.surgeon$dispatch("-940763874", new Object[]{rebindVerifyFragment, iVar});
            return;
        }
        i.f(rebindVerifyFragment, "this$0");
        if (!i.a(iVar.a, h.d)) {
            h hVar = h.e;
            h hVar2 = iVar.a;
            if (i.a(hVar2, hVar)) {
                rebindVerifyFragment.showLoading(true);
                return;
            }
            if (hVar2.a()) {
                rebindVerifyFragment.showLoading(false);
                String message = hVar2.b;
                if (message == null) {
                    Throwable th = hVar2.c;
                    message = th != null ? th.getMessage() : null;
                }
                rebindVerifyFragment.R2(message, null);
                return;
            }
            return;
        }
        OpenWalletData openWalletData = (OpenWalletData) iVar.b;
        long cdTime = openWalletData != null ? openWalletData.getCdTime() : 60L;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1854693102")) {
            iSurgeon2.surgeon$dispatch("1854693102", new Object[]{rebindVerifyFragment, Long.valueOf(cdTime)});
        } else {
            d dVar = rebindVerifyFragment.q;
            if (dVar != null) {
                dVar.cancel();
            }
            d0 d0Var = rebindVerifyFragment.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var.e.setEnabled(false);
            d0 d0Var2 = rebindVerifyFragment.o;
            if (d0Var2 == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var2.e.setTextColor(rebindVerifyFragment.y3());
            d dVar2 = new d(rebindVerifyFragment, cdTime * ((long) 1000));
            rebindVerifyFragment.q = dVar2;
            dVar2.start();
        }
        rebindVerifyFragment.showLoading(false);
    }

    public static final String t3(RebindVerifyFragment rebindVerifyFragment, int i) {
        rebindVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002707080")) {
            return (String) iSurgeon.surgeon$dispatch("-1002707080", new Object[]{rebindVerifyFragment, Integer.valueOf(i)});
        }
        StringBuilder sbA = q.a(i, "（", "s）");
        RebindWallet rebindWallet = rebindVerifyFragment.s;
        sbA.append(rebindWallet != null ? rebindWallet.getResendCodeBtnName() : null);
        return sbA.toString();
    }

    public static final void u3(RebindVerifyFragment rebindVerifyFragment) {
        rebindVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930908236")) {
            iSurgeon.surgeon$dispatch("-930908236", new Object[]{rebindVerifyFragment});
            return;
        }
        d0 d0Var = rebindVerifyFragment.o;
        if (d0Var != null) {
            d0Var.a.hideSoftKeyboard();
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final void A3(String str, String str2, Map<String, AreaCodeConfig> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088130485")) {
            iSurgeon.surgeon$dispatch("1088130485", new Object[]{this, str, str2, map});
            return;
        }
        AreaCodeConfig areaCodeConfig = map.get(str2);
        if (areaCodeConfig != null) {
            this.p = new ud1.b(areaCodeConfig.getMaxLen(), areaCodeConfig.getMinLen());
        }
        d0 d0Var = this.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        RebindWallet rebindWallet = this.s;
        d0Var.a.setTopHint(rebindWallet != null ? rebindWallet.getPhoneName() : null);
        d0 d0Var2 = this.o;
        if (d0Var2 != null) {
            d0Var2.a.setMask(str, areaCodeConfig != null ? areaCodeConfig.getSeparatorMap() : null, areaCodeConfig != null ? areaCodeConfig.getPhonePlaceHolder() : null, this.p);
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final void B3(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543379828")) {
            iSurgeon.surgeon$dispatch("1543379828", new Object[]{this, Boolean.valueOf(z), str});
            return;
        }
        if (!z) {
            d0 d0Var = this.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var.k.setText("");
            d0 d0Var2 = this.o;
            if (d0Var2 == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var2.k.setVisibility(8);
            d0 d0Var3 = this.o;
            if (d0Var3 != null) {
                d0Var3.a.showError(false);
                return;
            } else {
                i.o("mBinding");
                throw null;
            }
        }
        d0 d0Var4 = this.o;
        if (d0Var4 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var4.h.setUse(false);
        d0 d0Var5 = this.o;
        if (d0Var5 == null) {
            i.o("mBinding");
            throw null;
        }
        if (TextUtils.isEmpty(d0Var5.k.getText().toString())) {
            if (str != null) {
                d0 d0Var6 = this.o;
                if (d0Var6 == null) {
                    i.o("mBinding");
                    throw null;
                }
                d0Var6.k.setText(str);
            } else {
                d0 d0Var7 = this.o;
                if (d0Var7 == null) {
                    i.o("mBinding");
                    throw null;
                }
                d0Var7.k.setText(getResources().getString(2131886700));
            }
        }
        d0 d0Var8 = this.o;
        if (d0Var8 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var8.k.setVisibility(0);
        d0 d0Var9 = this.o;
        if (d0Var9 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var9.a.showError(true);
        ke.i.g("phonenumber_invalid_exp", getKvMap());
    }

    public final void C3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365472692")) {
            iSurgeon.surgeon$dispatch("-365472692", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            d0 d0Var = this.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var.e.setEnabled(true);
            d0 d0Var2 = this.o;
            if (d0Var2 != null) {
                d0Var2.e.setTextColor(x3());
                return;
            } else {
                i.o("mBinding");
                throw null;
            }
        }
        d0 d0Var3 = this.o;
        if (d0Var3 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var3.e.setEnabled(false);
        d0 d0Var4 = this.o;
        if (d0Var4 != null) {
            d0Var4.e.setTextColor(y3());
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079971503")) {
            iSurgeon.surgeon$dispatch("1079971503", new Object[]{this, view});
            return;
        }
        d0 d0VarA = d0.a(view);
        i.e(d0VarA, "bind(root)");
        this.o = d0VarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81530211")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-81530211", new Object[]{this})).intValue();
        }
        return 2131560063;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ud1.b bVar;
        CharSequence confirmBtnName;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712650261")) {
            iSurgeon.surgeon$dispatch("-712650261", new Object[]{this});
            return;
        }
        super.H2();
        if (this.s == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.n = InstrumentAPI.support(iSurgeon2, "1446171526") ? (RebindVerifyViewModel) iSurgeon2.surgeon$dispatch("1446171526", new Object[]{this}) : (RebindVerifyViewModel) d1.a(this, new c()).a(RebindVerifyViewModel.class);
        RebindWallet rebindWallet = this.s;
        i.c(rebindWallet);
        String title = rebindWallet.getTitle();
        RebindWallet rebindWallet2 = this.s;
        i.c(rebindWallet2);
        String description = rebindWallet2.getDescription();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1786855485")) {
            iSurgeon3.surgeon$dispatch("-1786855485", new Object[]{this, title, description});
        } else {
            d0 d0Var = this.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var.l.setText(title);
            d0 d0Var2 = this.o;
            if (d0Var2 == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var2.i.setText(description);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1696142878")) {
            iSurgeon4.surgeon$dispatch("1696142878", new Object[]{this});
        } else {
            RebindWallet rebindWallet3 = this.s;
            if (rebindWallet3 != null) {
                List<CountryConfig> countryConfigList = rebindWallet3.getCountryConfigList();
                RebindWallet rebindWallet4 = this.s;
                i.c(rebindWallet4);
                Map<String, AreaCodeConfig> phoneConfigMap = rebindWallet4.getPhoneConfigMap();
                RebindWallet rebindWallet5 = this.s;
                i.c(rebindWallet5);
                String country = rebindWallet5.getCountry();
                RebindWallet rebindWallet6 = this.s;
                i.c(rebindWallet6);
                String phonePrefixCode = rebindWallet6.getPhonePrefixCode();
                RebindWallet rebindWallet7 = this.s;
                i.c(rebindWallet7);
                String phone = rebindWallet7.getPhone();
                if (countryConfigList != null && !countryConfigList.isEmpty() && phoneConfigMap != null && !phoneConfigMap.isEmpty()) {
                    CountryConfig countryConfigW3 = w3(country, countryConfigList);
                    if ((countryConfigW3 != null ? countryConfigW3.getAreaCodes() : null) != null) {
                        List<String> areaCodes = countryConfigW3.getAreaCodes();
                        i.c(areaCodes);
                        if (!areaCodes.isEmpty()) {
                            if (phonePrefixCode == null) {
                                List<String> areaCodes2 = countryConfigW3.getAreaCodes();
                                i.c(areaCodes2);
                                str = areaCodes2.get(0);
                            } else {
                                str = phonePrefixCode;
                            }
                            A3(phone, str, phoneConfigMap);
                        }
                    }
                    d0 d0Var3 = this.o;
                    if (d0Var3 == null) {
                        i.o("mBinding");
                        throw null;
                    }
                    d0Var3.c.setData(countryConfigList, country);
                    d0 d0Var4 = this.o;
                    if (d0Var4 == null) {
                        i.o("mBinding");
                        throw null;
                    }
                    d0Var4.f.setData(countryConfigW3 != null ? countryConfigW3.getAreaCodes() : null, phonePrefixCode);
                    d0 d0Var5 = this.o;
                    if (d0Var5 == null) {
                        i.o("mBinding");
                        throw null;
                    }
                    d0Var5.c.setOnItemAction(new a(this, countryConfigList, phoneConfigMap));
                    d0 d0Var6 = this.o;
                    if (d0Var6 == null) {
                        i.o("mBinding");
                        throw null;
                    }
                    d0Var6.f.setOnItemClick(new b(this, phoneConfigMap));
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "685706973")) {
                        iSurgeon5.surgeon$dispatch("685706973", new Object[]{this});
                    } else {
                        RebindWallet rebindWallet8 = this.s;
                        if ((rebindWallet8 != null ? rebindWallet8.getOtpLength() : null) != null) {
                            RebindWallet rebindWallet9 = this.s;
                            Integer otpLength = rebindWallet9 != null ? rebindWallet9.getOtpLength() : null;
                            i.c(otpLength);
                            bVar = new ud1.b(otpLength.intValue(), 1);
                        } else {
                            bVar = null;
                        }
                        d0 d0Var7 = this.o;
                        if (d0Var7 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        RebindWallet rebindWallet10 = this.s;
                        d0Var7.b.setTopHint(rebindWallet10 != null ? rebindWallet10.getVerificationCodePlaceholder() : null);
                        d0 d0Var8 = this.o;
                        if (d0Var8 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        d0Var8.b.setMask(null, null, null, bVar);
                        d0 d0Var9 = this.o;
                        if (d0Var9 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        RebindWallet rebindWallet11 = this.s;
                        d0Var9.e.setText(rebindWallet11 != null ? rebindWallet11.getGetCodeBtnName() : null);
                        d0 d0Var10 = this.o;
                        if (d0Var10 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        d0Var10.e.setOnClickListener(new k0(this, 6));
                    }
                    RebindWallet rebindWallet12 = this.s;
                    if (rebindWallet12 != null && (confirmBtnName = rebindWallet12.getConfirmBtnName()) != null) {
                        d0 d0Var11 = this.o;
                        if (d0Var11 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        d0Var11.h.setText(confirmBtnName);
                    }
                    if (TextUtils.isEmpty(phone)) {
                        C3(false);
                        d0 d0Var12 = this.o;
                        if (d0Var12 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        d0Var12.h.setUse(false);
                    } else {
                        v3(true);
                        C3(true);
                        d0 d0Var13 = this.o;
                        if (d0Var13 == null) {
                            i.o("mBinding");
                            throw null;
                        }
                        d0Var13.h.setUse(true);
                    }
                }
            }
        }
        d0 d0Var14 = this.o;
        if (d0Var14 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var14.h.setOnClickListener(new be1.q(this, 6));
        d0 d0Var15 = this.o;
        if (d0Var15 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var15.a.setErrorAction(new l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$initData$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-613770859")) {
                    iSurgeon6.surgeon$dispatch("-613770859", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                d0 d0Var16 = this.this$0.o;
                if (d0Var16 == null) {
                    i.o("mBinding");
                    throw null;
                }
                d0Var16.h.setUse(z);
                this.this$0.C3(z);
                this.this$0.B3(null, false);
            }
        });
        d0 d0Var16 = this.o;
        if (d0Var16 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var16.b.setErrorAction(new l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$initData$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-907173866")) {
                    iSurgeon6.surgeon$dispatch("-907173866", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    ke.i.g("otp_invalid_exp", this.this$0.getKvMap());
                }
            }
        });
        d0 d0Var17 = this.o;
        if (d0Var17 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var17.j.setOnClickListener(new i0(this, 3));
        d0 d0Var18 = this.o;
        if (d0Var18 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var18.c.setOnClick(new kv1.a<kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$initData$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m25invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m25invoke() {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "90352956")) {
                    iSurgeon6.surgeon$dispatch("90352956", new Object[]{this});
                } else {
                    RebindVerifyFragment.u3(this.this$0);
                }
            }
        });
        d0 d0Var19 = this.o;
        if (d0Var19 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var19.f.setOnClick(new kv1.a<kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment$initData$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m26invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m26invoke() {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "219435675")) {
                    iSurgeon6.surgeon$dispatch("219435675", new Object[]{this});
                } else {
                    RebindVerifyFragment.u3(this.this$0);
                }
            }
        });
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1299996479")) {
            iSurgeon6.surgeon$dispatch("1299996479", new Object[]{this});
            return;
        }
        RebindVerifyViewModel rebindVerifyViewModel = this.n;
        if (rebindVerifyViewModel == null) {
            i.o("mViewModel");
            throw null;
        }
        rebindVerifyViewModel.O0().f(this, new com.aliexpress.anc.core.container.c(this, 5));
        RebindVerifyViewModel rebindVerifyViewModel2 = this.n;
        if (rebindVerifyViewModel2 != null) {
            rebindVerifyViewModel2.T0().f(this, new y(this, 2));
        } else {
            i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721879383") ? (Map) iSurgeon.surgeon$dispatch("721879383", new Object[]{this}) : this.r;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "111830322") ? (String) iSurgeon.surgeon$dispatch("111830322", new Object[]{this}) : "Wallet_Activation_MobileNO_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973433399")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-973433399", new Object[]{this});
        }
        d0 d0Var = this.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = d0Var.d;
        i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762983916")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-762983916", new Object[]{this});
        }
        d0 d0Var = this.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = d0Var.g;
        i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "165809931") ? (String) iSurgeon.surgeon$dispatch("165809931", new Object[]{this}) : "refund_verify_sms";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment
    public final void finishActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468031741")) {
            iSurgeon.surgeon$dispatch("-1468031741", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String country;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83614306")) {
            return (String) iSurgeon.surgeon$dispatch("83614306", new Object[]{this});
        }
        RebindWallet rebindWallet = this.s;
        return (rebindWallet == null || (country = rebindWallet.getCountry()) == null) ? "" : country;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156910689")) {
            return (Map) iSurgeon.surgeon$dispatch("-1156910689", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(z3());
        linkedHashMap.putAll(h3(this.r));
        return linkedHashMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1786897888") ? (String) iSurgeon.surgeon$dispatch("1786897888", new Object[]{this}) : "Instant_Refund_Validate_Phonenumber";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676359636")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1676359636", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989862879")) {
            iSurgeon.surgeon$dispatch("989862879", new Object[]{this});
            return;
        }
        d0 d0Var = this.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var.a.hideSoftKeyboard();
        ke.i.F(getPage(), "otp_exit_click", getKvMap());
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405819924")) {
            iSurgeon.surgeon$dispatch("-405819924", new Object[]{this});
        } else {
            j3();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        String country;
        String phonePrefixCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125500816")) {
            iSurgeon.surgeon$dispatch("2125500816", new Object[]{this, jSONObject});
            return;
        }
        try {
            RebindWallet rebindWallet = (RebindWallet) JSON.toJavaObject(jSONObject, RebindWallet.class);
            if (rebindWallet != null) {
                this.s = rebindWallet;
                String phone = rebindWallet.getPhone();
                LinkedHashMap linkedHashMap = this.r;
                if (phone != null) {
                    linkedHashMap.put("defaultPhoneNum", phone);
                }
                RebindWallet rebindWallet2 = this.s;
                if (rebindWallet2 != null && (phonePrefixCode = rebindWallet2.getPhonePrefixCode()) != null) {
                    linkedHashMap.put("defaultAreaCode", phonePrefixCode);
                }
                RebindWallet rebindWallet3 = this.s;
                if (rebindWallet3 != null && (country = rebindWallet3.getCountry()) != null) {
                    linkedHashMap.put("defaultCountry", country);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855918732")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1855918732", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128742634")) {
            iSurgeon.surgeon$dispatch("128742634", new Object[]{this});
            return;
        }
        super.onDestroy();
        d dVar = this.q;
        if (dVar != null) {
            dVar.cancel();
        }
        this.q = null;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030790503")) {
            iSurgeon.surgeon$dispatch("-1030790503", new Object[]{this});
            return;
        }
        super.onResume();
        d0 d0Var = this.o;
        if (d0Var != null) {
            d0Var.m.requestFocus();
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final void v3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737806329")) {
            iSurgeon.surgeon$dispatch("1737806329", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            d0 d0Var = this.o;
            if (d0Var == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var.j.setVisibility(0);
        } else {
            d0 d0Var2 = this.o;
            if (d0Var2 == null) {
                i.o("mBinding");
                throw null;
            }
            d0Var2.j.setVisibility(8);
        }
        d0 d0Var3 = this.o;
        if (d0Var3 == null) {
            i.o("mBinding");
            throw null;
        }
        boolean z2 = !z;
        d0Var3.f.setEnable(z2);
        d0 d0Var4 = this.o;
        if (d0Var4 == null) {
            i.o("mBinding");
            throw null;
        }
        d0Var4.a.setEnable(z2);
        d0 d0Var5 = this.o;
        if (d0Var5 != null) {
            CountrySelectView.setEnable$default(d0Var5.c, z2, false, 2, null);
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final CountryConfig w3(String str, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421169870")) {
            return (CountryConfig) iSurgeon.surgeon$dispatch("-1421169870", new Object[]{this, list, str});
        }
        if (str == null) {
            return (CountryConfig) list.get(0);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CountryConfig countryConfig = (CountryConfig) it.next();
            if (i.a(countryConfig.getCountryCode(), str)) {
                return countryConfig;
            }
        }
        return null;
    }

    public final int x3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558378746") ? ((Integer) iSurgeon.surgeon$dispatch("-558378746", new Object[]{this})).intValue() : ((Number) this.u.getValue()).intValue();
    }

    public final int y3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391643672") ? ((Integer) iSurgeon.surgeon$dispatch("-391643672", new Object[]{this})).intValue() : ((Number) this.t.getValue()).intValue();
    }

    public final Map<String, String> z3() {
        String registerBizScene;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816693190")) {
            return (Map) iSurgeon.surgeon$dispatch("1816693190", new Object[]{this});
        }
        d0 d0Var = this.o;
        if (d0Var == null) {
            i.o("mBinding");
            throw null;
        }
        String text = d0Var.f.getText();
        d0 d0Var2 = this.o;
        if (d0Var2 == null) {
            i.o("mBinding");
            throw null;
        }
        CharSequence realText = d0Var2.a.getRealText();
        d0 d0Var3 = this.o;
        if (d0Var3 == null) {
            i.o("mBinding");
            throw null;
        }
        String country = d0Var3.c.getCountry();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d0 d0Var4 = this.o;
        if (d0Var4 == null) {
            i.o("mBinding");
            throw null;
        }
        linkedHashMap.put("verificationCode", d0Var4.b.getRealText().toString());
        linkedHashMap.put("phone", realText.toString());
        linkedHashMap.put("areaCode", text);
        d0 d0Var5 = this.o;
        if (d0Var5 == null) {
            i.o("mBinding");
            throw null;
        }
        JSONObject jSONObject = new JSONObject(kotlin.collections.i0.i(new Pair[]{new Pair("verificationCode", d0Var5.b.getRealText().toString()), new Pair("phone", realText.toString()), new Pair("areaCode", text)}));
        JSONObject jSONObjectB = pe1.a.a.b();
        if (jSONObjectB != null) {
            jSONObject.putAll(jSONObjectB);
        }
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "bizData.toJSONString()");
        linkedHashMap.put("bizParams", jSONString);
        linkedHashMap.put(CommonConstant.KEY_COUNTRY_CODE, country);
        linkedHashMap.put("currentPage", f3());
        Navigation navigationC3 = c3();
        if (navigationC3 != null && (registerBizScene = navigationC3.getRegisterBizScene()) != null) {
            linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, registerBizScene);
        }
        String strY2 = Y2();
        if (strY2 == null) {
            strY2 = "";
        }
        linkedHashMap.put("extensions", strY2);
        return linkedHashMap;
    }
}
