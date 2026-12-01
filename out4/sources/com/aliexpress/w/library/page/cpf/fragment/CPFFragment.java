package com.aliexpress.w.library.page.cpf.fragment;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.a;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.m;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.aliexpress.w.library.page.setting.bean.SettingItemDTO;
import hd1.v;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/cpf/fragment/CPFFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CPFFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public v b;

    public static void I2(CPFFragment cPFFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460175407")) {
            iSurgeon.surgeon$dispatch("-1460175407", new Object[]{cPFFragment, view});
        } else {
            i.f(cPFFragment, "this$0");
            cPFFragment.finishActivity();
        }
    }

    public static void J2(CPFFragment cPFFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340055534")) {
            iSurgeon.surgeon$dispatch("-1340055534", new Object[]{cPFFragment, view});
        } else {
            i.f(cPFFragment, "this$0");
            cPFFragment.finishActivity();
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069941834")) {
            iSurgeon.surgeon$dispatch("-2069941834", new Object[]{this, view});
            return;
        }
        v vVarA = v.a(view);
        i.e(vVarA, "bind(root)");
        this.b = vVarA;
        vVarA.a.setOnClickListener(new a(this, 4));
        v vVar = this.b;
        if (vVar != null) {
            vVar.d.setOnClickListener(new m(this, 2));
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486605732")) {
            return ((Integer) iSurgeon.surgeon$dispatch("486605732", new Object[]{this})).intValue();
        }
        return 2131560053;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Serializable serializable;
        Spanned spannedFromHtml;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713640380")) {
            iSurgeon.surgeon$dispatch("-713640380", new Object[]{this});
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (serializable = arguments.getSerializable("bundle_data")) == null || !(serializable instanceof SettingItemDTO)) {
            return;
        }
        SettingItemDTO settingItemDTO = (SettingItemDTO) serializable;
        HashMap<String, String> extraMap = settingItemDTO.getExtraMap();
        v vVar = this.b;
        if (vVar == null) {
            i.o("mBinding");
            throw null;
        }
        vVar.e.setText(settingItemDTO.getTitle());
        String str = extraMap != null ? extraMap.get("desc") : null;
        v vVar2 = this.b;
        if (vVar2 == null) {
            i.o("mBinding");
            throw null;
        }
        if (str != null) {
            try {
                spannedFromHtml = Html.fromHtml(str);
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
        CharSequence charSequence = str;
        if (spanned != null) {
            charSequence = spanned;
        }
        vVar2.c.setText(charSequence);
        v vVar3 = this.b;
        if (vVar3 == null) {
            i.o("mBinding");
            throw null;
        }
        vVar3.c.setMovementMethod(LinkMovementMethod.getInstance());
        v vVar4 = this.b;
        if (vVar4 == null) {
            i.o("mBinding");
            throw null;
        }
        vVar4.b.setText(extraMap != null ? extraMap.get("cpf") : null);
        v vVar5 = this.b;
        if (vVar5 != null) {
            vVar5.d.setText(extraMap != null ? extraMap.get(UnifiedFailureActivity.BUTTON_TEXT) : null);
        } else {
            i.o("mBinding");
            throw null;
        }
    }
}
