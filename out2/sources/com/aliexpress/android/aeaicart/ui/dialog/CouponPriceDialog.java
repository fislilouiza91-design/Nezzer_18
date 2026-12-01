package com.aliexpress.android.aeaicart.ui.dialog;

import android.R;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.widget.PlusMinusEditText;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH;
import com.aliexpress.w.library.page.home.fragment.RemoveCardDialogFragment;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/CouponPriceDialog;", "Lcom/aliexpress/android/aeaicart/ui/dialog/base/CartBaseDialogFragment;", "<init>", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CouponPriceDialog extends CartBaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONArray j;

    @Nullable
    public String g = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String h = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String i = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String k = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String l = InitSecurityBridge.BLANK_STRING;
    public final int m = Color.parseColor("#FEEBEF");

    public static void E2(CouponPriceDialog couponPriceDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175364547")) {
            iSurgeon.surgeon$dispatch("-175364547", new Object[]{couponPriceDialog, view});
        } else {
            couponPriceDialog.dismissAllowingStateLoss();
        }
    }

    public static void F2(CouponPriceDialog couponPriceDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032553628")) {
            iSurgeon.surgeon$dispatch("1032553628", new Object[]{couponPriceDialog, view});
        } else {
            couponPriceDialog.dismissAllowingStateLoss();
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1020263276") ? (String) iSurgeon.surgeon$dispatch("-1020263276", new Object[]{this}) : "Cart";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1883651396") ? (String) iSurgeon.surgeon$dispatch("1883651396", new Object[]{this}) : "cart";
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758801930")) {
            iSurgeon.surgeon$dispatch("-758801930", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131952020);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                obj = Result.constructor-impl(JSON.parseObject(arguments.getString("priceExplanationPop")));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            this.g = jSONObject != null ? jSONObject.getString("title") : null;
            this.l = jSONObject != null ? jSONObject.getString("tips") : null;
            this.h = jSONObject != null ? jSONObject.getString("content") : null;
            this.i = jSONObject != null ? jSONObject.getString("contentBgColor") : null;
            this.j = jSONObject != null ? jSONObject.getJSONArray("priceLines") : null;
            this.k = jSONObject != null ? jSONObject.getString("linesBgColor") : null;
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111316401")) {
            return (Dialog) iSurgeon.surgeon$dispatch("111316401", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.n*/.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(2131952012);
        }
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073311794")) {
            return (View) iSurgeon.surgeon$dispatch("-1073311794", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559454, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(2131367294);
        String str = this.g;
        textView.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView, str) : null);
        TextView textView2 = (TextView) viewInflate.findViewById(2131367211);
        String str2 = this.h;
        textView2.setText(str2 != null ? com.aliexpress.htmlspannable.a.a(textView2, str2) : null);
        textView2.setBackgroundColor(wu.f.a.f(this.m, this.i));
        viewInflate.findViewById(2131362576).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        CouponPriceDialog.E2((CouponPriceDialog) this, view);
                        break;
                    case 1:
                        PlusMinusEditText plusMinusEditText = (PlusMinusEditText) this;
                        RelativeLayout relativeLayout = (RelativeLayout) View.inflate(plusMinusEditText.e, 2131560598, null);
                        EditText editText = (EditText) relativeLayout.findViewById(2131363278);
                        editText.addTextChangedListener(new com.aliexpress.framework.widget.g(plusMinusEditText, editText));
                        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(plusMinusEditText.e);
                        MaterialDialog.b bVar2 = bVar.a;
                        bVar2.h(2131888819);
                        bVar2.I = new com.aliexpress.framework.widget.i(plusMinusEditText, editText);
                        bVar.h(relativeLayout);
                        bVar.f(R.string.ok, new com.aliexpress.framework.widget.h(plusMinusEditText, editText));
                        com.aliexpress.service.utils.a.w(bVar.i());
                        String str3 = plusMinusEditText.f;
                        if (str3 != null) {
                            ke.i.F(str3, "QuantityDialog", new HashMap());
                        }
                        break;
                    case 2:
                        SummaryLineItemVH.create.1.W((SummaryLineItemVH.create.1.bindExpand.onClick.1) this, view);
                        break;
                    case 3:
                        OpenVerifyEmailFragment.n3((OpenVerifyEmailFragment) this, view);
                        break;
                    default:
                        RemoveCardDialogFragment.H2((RemoveCardDialogFragment) this, view);
                        break;
                }
            }
        });
        TextView textView3 = (TextView) viewInflate.findViewById(2131367106);
        String str3 = this.l;
        textView3.setText(str3 != null ? com.aliexpress.htmlspannable.a.a(textView3, str3) : null);
        viewInflate.findViewById(2131365268).setOnClickListener(new a0(this, 0));
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131363077);
        recyclerViewFindViewById.setAdapter(new i0(this.j, this.k));
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        return viewInflate;
    }
}
