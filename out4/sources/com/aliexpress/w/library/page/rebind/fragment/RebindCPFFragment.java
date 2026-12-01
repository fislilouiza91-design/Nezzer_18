package com.aliexpress.w.library.page.rebind.fragment;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.d1;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletCPFPageData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletCPFRepository;
import com.aliexpress.w.library.page.open.vm.l;
import com.aliexpress.w.library.page.rebind.rep.RebindCPFDataSource;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/rebind/fragment/RebindCPFFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCPFFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RebindCPFFragment extends OpenWalletCPFFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void x3(RebindCPFFragment rebindCPFFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54329031")) {
            iSurgeon.surgeon$dispatch("-54329031", new Object[]{rebindCPFFragment});
        } else {
            i.f(rebindCPFFragment, "this$0");
            rebindCPFFragment.finishActivity();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2068301865") ? (String) iSurgeon.surgeon$dispatch("-2068301865", new Object[]{this}) : "refund_verify_cpf";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment
    public final void finishActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234886351")) {
            iSurgeon.surgeon$dispatch("234886351", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132334358")) {
            return (String) iSurgeon.surgeon$dispatch("2132334358", new Object[]{this});
        }
        OpenWalletCPFPageData openWalletCPFPageDataQ3 = q3();
        return (openWalletCPFPageDataQ3 == null || (countryCode = openWalletCPFPageDataQ3.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment
    public final void s3(@NotNull OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683221666")) {
            iSurgeon.surgeon$dispatch("683221666", new Object[]{this, openWalletData});
            return;
        }
        i.f(openWalletData, "data");
        M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status != 1) {
            if (status != 2) {
                K2().O0().j(openWalletData);
                return;
            } else {
                Q2(openWalletData);
                return;
            }
        }
        Serializable nextPageData = openWalletData.getNextPageData();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "700004195")) {
            iSurgeon2.surgeon$dispatch("700004195", new Object[]{this, nextPageData});
        } else {
            Intent intent = new Intent();
            intent.putExtra("data", nextPageData);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(-1, intent);
            }
        }
        S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, null);
        postDelayed(new com.aliexpress.module.global.wallet.ae.a(this, 2), 800L);
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment
    @NotNull
    public final l t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912755948") ? (l) iSurgeon.surgeon$dispatch("-912755948", new Object[]{this}) : (l) d1.a(this, new le1.b(new OpenWalletCPFRepository(new RebindCPFDataSource()))).a(l.class);
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment
    @Nullable
    public final Map<String, String> w3() {
        String areaCode;
        String phone;
        String sign;
        String countryCode;
        String registerBizScene;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1645318506")) {
            return (Map) iSurgeon.surgeon$dispatch("1645318506", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CharSequence realText = p3().a.getRealText();
        if (TextUtils.isEmpty(realText)) {
            return null;
        }
        Pair pair = new Pair("cpf", realText.toString());
        OpenWalletCPFPageData openWalletCPFPageDataQ3 = q3();
        String str = "";
        if (openWalletCPFPageDataQ3 == null || (areaCode = openWalletCPFPageDataQ3.getAreaCode()) == null) {
            areaCode = "";
        }
        Pair pair2 = new Pair("areaCode", areaCode);
        OpenWalletCPFPageData openWalletCPFPageDataQ4 = q3();
        if (openWalletCPFPageDataQ4 == null || (phone = openWalletCPFPageDataQ4.getPhone()) == null) {
            phone = "";
        }
        Pair pair3 = new Pair("phone", phone);
        OpenWalletCPFPageData openWalletCPFPageDataQ5 = q3();
        if (openWalletCPFPageDataQ5 == null || (sign = openWalletCPFPageDataQ5.getSign()) == null) {
            sign = "";
        }
        JSONObject jSONObject = new JSONObject(i0.i(new Pair[]{pair, pair2, pair3, new Pair("sign", sign)}));
        JSONObject jSONObjectB = pe1.a.a.b();
        if (jSONObjectB != null) {
            jSONObject.putAll(jSONObjectB);
        }
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "bizData.toJSONString()");
        linkedHashMap.put("bizParams", jSONString);
        Navigation navigationC3 = c3();
        if (navigationC3 != null && (registerBizScene = navigationC3.getRegisterBizScene()) != null) {
            linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, registerBizScene);
        }
        linkedHashMap.put("currentPage", f3());
        OpenWalletCPFPageData openWalletCPFPageDataQ6 = q3();
        if (openWalletCPFPageDataQ6 != null && (countryCode = openWalletCPFPageDataQ6.getCountryCode()) != null) {
            str = countryCode;
        }
        linkedHashMap.put(CommonConstant.KEY_COUNTRY_CODE, str);
        return linkedHashMap;
    }
}
