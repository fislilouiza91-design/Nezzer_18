package com.aliexpress.w.library.page.mobile.fragment;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.alibaba.global.payment.ui.viewholder2.b0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.aliexpress.w.library.page.setting.bean.SettingItemDTO;
import com.etao.feimagesearch.model.ModelConstant;
import gd1.a;
import hd1.c0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/mobile/fragment/MobileNumberFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MobileNumberFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public c0 b;

    public static void I2(HashMap map, MobileNumberFragment mobileNumberFragment, View view) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137135591")) {
            iSurgeon.surgeon$dispatch("-1137135591", new Object[]{map, mobileNumberFragment, view});
            return;
        }
        i.f(mobileNumberFragment, "this$0");
        if (map == null || (str = (String) map.get("buttonUrl")) == null) {
            str = "";
        }
        if (str.length() <= 0) {
            mobileNumberFragment.finishActivity();
        } else {
            a.a("Page_Wallet_seting", "setting_modify_mobileno_click", ke.i.j(mobileNumberFragment, "setting", "setting_modify_mobileno", "setting_modify_mobileno_click"), i0.k(new Pair[]{new Pair("buttonUrl", str)}));
            Nav.d(mobileNumberFragment.getContext()).z(str);
        }
    }

    public static void J2(MobileNumberFragment mobileNumberFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423456271")) {
            iSurgeon.surgeon$dispatch("-1423456271", new Object[]{mobileNumberFragment, view});
        } else {
            i.f(mobileNumberFragment, "this$0");
            mobileNumberFragment.finishActivity();
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775222243")) {
            iSurgeon.surgeon$dispatch("1775222243", new Object[]{this, view});
            return;
        }
        c0 c0VarA = c0.a(view);
        i.e(c0VarA, "bind(root)");
        this.b = c0VarA;
        c0VarA.a.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.bottombar.i0(this, 4));
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706841041")) {
            return ((Integer) iSurgeon.surgeon$dispatch("706841041", new Object[]{this})).intValue();
        }
        return 2131560062;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Serializable serializable;
        Spanned spannedFromHtml;
        Object obj;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75409207")) {
            iSurgeon.surgeon$dispatch("75409207", new Object[]{this});
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (serializable = arguments.getSerializable("bundle_data")) == null || !(serializable instanceof SettingItemDTO)) {
            return;
        }
        SettingItemDTO settingItemDTO = (SettingItemDTO) serializable;
        HashMap<String, String> extraMap = settingItemDTO.getExtraMap();
        c0 c0Var = this.b;
        if (c0Var == null) {
            i.o("mBinding");
            throw null;
        }
        c0Var.f.setText(settingItemDTO.getTitle());
        String str2 = extraMap != null ? extraMap.get("desc") : null;
        c0 c0Var2 = this.b;
        if (c0Var2 == null) {
            i.o("mBinding");
            throw null;
        }
        if (str2 != null) {
            try {
                spannedFromHtml = Html.fromHtml(str2);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            spannedFromHtml = null;
        }
        obj = Result.constructor-impl(spannedFromHtml);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Spanned spanned = (Spanned) obj;
        CharSequence charSequence = str2;
        if (spanned != null) {
            charSequence = spanned;
        }
        c0Var2.b.setText(charSequence);
        c0 c0Var3 = this.b;
        if (c0Var3 == null) {
            i.o("mBinding");
            throw null;
        }
        c0Var3.b.setMovementMethod(LinkMovementMethod.getInstance());
        c0 c0Var4 = this.b;
        if (c0Var4 == null) {
            i.o("mBinding");
            throw null;
        }
        c0Var4.c.setText(extraMap != null ? extraMap.get("phoneAreaCode") : null);
        c0 c0Var5 = this.b;
        if (c0Var5 == null) {
            i.o("mBinding");
            throw null;
        }
        c0Var5.d.setText(extraMap != null ? extraMap.get("phone") : null);
        if (extraMap != null && (str = extraMap.get(UnifiedFailureActivity.BUTTON_TEXT)) != null) {
            c0 c0Var6 = this.b;
            if (c0Var6 == null) {
                i.o("mBinding");
                throw null;
            }
            c0Var6.e.setText(str);
        }
        String strJ = ke.i.j(this, "setting", "setting_modify_mobileno", "setting_modify_mobileno_exp");
        i.e(strJ, ModelConstant.SPM);
        a.b("Page_Wallet_seting", "setting_modify_mobileno_exp", strJ, new LinkedHashMap());
        c0 c0Var7 = this.b;
        if (c0Var7 != null) {
            c0Var7.e.setOnClickListener(new b0(extraMap, this, 2));
        } else {
            i.o("mBinding");
            throw null;
        }
    }
}
