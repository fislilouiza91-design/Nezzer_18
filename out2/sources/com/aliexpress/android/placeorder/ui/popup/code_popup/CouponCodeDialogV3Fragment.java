package com.aliexpress.android.placeorder.ui.popup.code_popup;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.d;
import c90.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.n;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.placeorder.types.promocode.CouponCodePromotionV3Info;
import com.aliexpress.android.placeorder.types.summary.SummaryData;
import com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import e80.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w80.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/code_popup/CouponCodeDialogV3Fragment;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CouponCodeDialogV3Fragment extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String l;

    @Nullable
    public String m;
    public TextView n;
    public View o;
    public EditText p;
    public TextView q;
    public TextView r;
    public TextView s;
    public View t;

    @Nullable
    public CouponCodePromotionV3Info u;
    public int v;

    public static void Q2(CouponCodeDialogV3Fragment couponCodeDialogV3Fragment, View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772506850")) {
            iSurgeon.surgeon$dispatch("1772506850", new Object[]{couponCodeDialogV3Fragment, view, Boolean.valueOf(z)});
            return;
        }
        i.f(couponCodeDialogV3Fragment, "this$0");
        EditText editText = couponCodeDialogV3Fragment.p;
        if (editText != null) {
            editText.setBackgroundResource(z ? 2131233729 : 2131233730);
        } else {
            i.o("et_coupon_code_input_view");
            throw null;
        }
    }

    public static void R2(CouponCodeDialogV3Fragment couponCodeDialogV3Fragment, View view) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307129525")) {
            iSurgeon.surgeon$dispatch("1307129525", new Object[]{couponCodeDialogV3Fragment, view});
            return;
        }
        i.f(couponCodeDialogV3Fragment, "this$0");
        EditText editText = couponCodeDialogV3Fragment.p;
        if (editText == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        Editable text = editText.getText();
        if (text == null || (string2 = text.toString()) == null || (string = w.X(string2).toString()) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (w.E(string)) {
            return;
        }
        if (x.f(couponCodeDialogV3Fragment.l) && i.a(couponCodeDialogV3Fragment.l, string)) {
            couponCodeDialogV3Fragment.dismissAllowingStateLoss();
            return;
        }
        if (couponCodeDialogV3Fragment.u != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "798699243")) {
                iSurgeon2.surgeon$dispatch("798699243", new Object[]{couponCodeDialogV3Fragment, string});
            } else {
                ke.i.F(couponCodeDialogV3Fragment.getPage(), "EnterPromoCodeConfirm", (Map) null);
                couponCodeDialogV3Fragment.H2(10094, "promo_code_v3_change", i0.i(new Pair[]{new Pair(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, string), new Pair("action", "useCoupon")}));
            }
        }
    }

    public static void S2(CouponCodeDialogV3Fragment couponCodeDialogV3Fragment) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223632478")) {
            iSurgeon.surgeon$dispatch("223632478", new Object[]{couponCodeDialogV3Fragment});
            return;
        }
        i.f(couponCodeDialogV3Fragment, "this$0");
        EditText editText = couponCodeDialogV3Fragment.p;
        if (editText == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        editText.setFocusableInTouchMode(true);
        EditText editText2 = couponCodeDialogV3Fragment.p;
        if (editText2 == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1176366340")) {
            iSurgeon2.surgeon$dispatch("-1176366340", new Object[]{couponCodeDialogV3Fragment, editText2});
            return;
        }
        try {
            editText2.requestFocus();
            Object systemService = couponCodeDialogV3Fragment.requireActivity().getSystemService("input_method");
            i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            obj = Result.constructor-impl(Boolean.valueOf(((InputMethodManager) systemService).showSoftInput(editText2, 1)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            l.d(InitSecurityBridge.BLANK_STRING, th2, new Object[0]);
        }
    }

    public static void T2(CouponCodeDialogV3Fragment couponCodeDialogV3Fragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472972954")) {
            iSurgeon.surgeon$dispatch("1472972954", new Object[]{couponCodeDialogV3Fragment, view});
            return;
        }
        i.f(couponCodeDialogV3Fragment, "this$0");
        EditText editText = couponCodeDialogV3Fragment.p;
        if (editText == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        editText.setText(InitSecurityBridge.BLANK_STRING);
        EditText editText2 = couponCodeDialogV3Fragment.p;
        if (editText2 != null) {
            editText2.requestFocus();
        } else {
            i.o("et_coupon_code_input_view");
            throw null;
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final boolean I2(@NotNull a aVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606676929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1606676929", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        if (!(aVar instanceof a.j)) {
            return false;
        }
        a.j jVar = (a.j) aVar;
        if (!i.a(jVar.c(), "code_dialog_event_v3")) {
            return false;
        }
        Object objA = jVar.a();
        SummaryData.PromoCodeApplyRet promoCodeApplyRet = objA instanceof SummaryData.PromoCodeApplyRet ? (SummaryData.PromoCodeApplyRet) objA : null;
        if (promoCodeApplyRet != null && (str = promoCodeApplyRet.usePromoCodeStatus) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -202516509) {
                if (iHashCode == 2096857181 && str.equals("Failed")) {
                    U2(promoCodeApplyRet.promoTip, true);
                    CouponCodePromotionV3Info couponCodePromotionV3Info = this.u;
                    if (couponCodePromotionV3Info != null) {
                        int i = couponCodePromotionV3Info.maxCouponInputAttempts;
                        int i2 = this.v + 1;
                        this.v = i2;
                        if (i2 > i) {
                            EditText editText = this.p;
                            if (editText == null) {
                                i.o("et_coupon_code_input_view");
                                throw null;
                            }
                            editText.setText(InitSecurityBridge.BLANK_STRING);
                        }
                    }
                }
            } else if (str.equals("Success")) {
                M2();
                String str2 = promoCodeApplyRet.promoTip;
                if (str2 != null) {
                    String str3 = w.E(str2) ? null : str2;
                    if (str3 != null) {
                        c.a aVarB = new c.a().b(getContext());
                        String string = getString(2131890329);
                        i.e(string, "getString(R.string.po_promocode_use_success)");
                        Toast toastA = aVarB.d(string).c(str3).a();
                        if (toastA != null) {
                            toastA.show();
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    public final void M2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362616470")) {
            iSurgeon.surgeon$dispatch("362616470", new Object[]{this});
            return;
        }
        this.v = 0;
        EditText editText = this.p;
        if (editText == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2133332719")) {
            iSurgeon2.surgeon$dispatch("2133332719", new Object[]{this, editText});
        } else {
            try {
                editText.clearFocus();
                Object systemService = requireActivity().getSystemService("input_method");
                i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                obj = Result.constructor-impl(Boolean.valueOf(((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 2)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                l.d(InitSecurityBridge.BLANK_STRING, th2, new Object[0]);
            }
        }
        super.M2();
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        String string;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225134927")) {
            return (View) iSurgeon.surgeon$dispatch("-1225134927", new Object[]{this, layoutInflater});
        }
        i.f(layoutInflater, "mInflater");
        View viewInflate = View.inflate(getActivity(), 2131559494, null);
        i.e(viewInflate, "inflate(activity, R.layo…oupon_code_v3_view, null)");
        this.o = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131367320);
        i.e(viewFindViewById, "rl_coupon_code_edit_cont…edit_coupon_code_message)");
        this.n = (TextView) viewFindViewById;
        View view = this.o;
        if (view == null) {
            i.o("rl_coupon_code_edit_container");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(2131364462);
        i.e(viewFindViewById2, "rl_coupon_code_edit_cont…yId(R.id.iv_warning_icon)");
        this.s = (TextView) viewFindViewById2;
        View view2 = this.o;
        if (view2 == null) {
            i.o("rl_coupon_code_edit_container");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(2131363277);
        i.e(viewFindViewById3, "rl_coupon_code_edit_cont…t_coupon_code_input_view)");
        this.p = (EditText) viewFindViewById3;
        View view3 = this.o;
        if (view3 == null) {
            i.o("rl_coupon_code_edit_container");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(2131362464);
        i.e(viewFindViewById4, "rl_coupon_code_edit_cont…bt_update_coupon_code_ok)");
        this.q = (TextView) viewFindViewById4;
        View view4 = this.o;
        if (view4 == null) {
            i.o("rl_coupon_code_edit_container");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(2131367236);
        i.e(viewFindViewById5, "rl_coupon_code_edit_cont…pon_code_validation_tips)");
        this.r = (TextView) viewFindViewById5;
        View view5 = this.o;
        if (view5 == null) {
            i.o("rl_coupon_code_edit_container");
            throw null;
        }
        View viewFindViewById6 = view5.findViewById(2131363493);
        i.e(viewFindViewById6, "rl_coupon_code_edit_cont…l_coupon_code_clear_icon)");
        this.t = viewFindViewById6;
        TextView textView = this.r;
        if (textView == null) {
            i.o("tv_coupon_code_validation_tips");
            throw null;
        }
        textView.setVisibility(8);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1883435020")) {
            iSurgeon2.surgeon$dispatch("1883435020", new Object[]{this});
        } else {
            EditText editText = this.p;
            if (editText == null) {
                i.o("et_coupon_code_input_view");
                throw null;
            }
            editText.addTextChangedListener(new b(this));
            EditText editText2 = this.p;
            if (editText2 == null) {
                i.o("et_coupon_code_input_view");
                throw null;
            }
            editText2.setBackgroundResource(2131233730);
            EditText editText3 = this.p;
            if (editText3 == null) {
                i.o("et_coupon_code_input_view");
                throw null;
            }
            editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: w80.a
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view6, boolean z) {
                    CouponCodeDialogV3Fragment.Q2(this.a, view6, z);
                }
            });
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2128777293")) {
            iSurgeon3.surgeon$dispatch("-2128777293", new Object[]{this});
        } else {
            View view6 = this.t;
            if (view6 == null) {
                i.o("fl_coupon_code_clear_icon");
                throw null;
            }
            view6.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.aipanel.a(this, 2));
        }
        String str2 = this.l;
        if (str2 == null || w.E(str2)) {
            EditText editText4 = this.p;
            if (editText4 == null) {
                i.o("et_coupon_code_input_view");
                throw null;
            }
            editText4.setText(InitSecurityBridge.BLANK_STRING);
            CouponCodePromotionV3Info couponCodePromotionV3Info = this.u;
            U2(couponCodePromotionV3Info != null ? couponCodePromotionV3Info.defaultTips : null, false);
            TextView textView2 = this.q;
            if (textView2 == null) {
                i.o("bt_update_coupon_code_ok");
                throw null;
            }
            textView2.setEnabled(false);
            TextView textView3 = this.q;
            if (textView3 == null) {
                i.o("bt_update_coupon_code_ok");
                throw null;
            }
            textView3.setBackgroundResource(2131233725);
            View view7 = this.t;
            if (view7 == null) {
                i.o("fl_coupon_code_clear_icon");
                throw null;
            }
            view7.setVisibility(8);
        } else {
            EditText editText5 = this.p;
            if (editText5 == null) {
                i.o("et_coupon_code_input_view");
                throw null;
            }
            editText5.setText(this.l);
            CouponCodePromotionV3Info couponCodePromotionV3Info2 = this.u;
            U2(couponCodePromotionV3Info2 != null ? couponCodePromotionV3Info2.appliedTips : null, false);
            TextView textView4 = this.q;
            if (textView4 == null) {
                i.o("bt_update_coupon_code_ok");
                throw null;
            }
            textView4.setEnabled(true);
            TextView textView5 = this.q;
            if (textView5 == null) {
                i.o("bt_update_coupon_code_ok");
                throw null;
            }
            textView5.setBackgroundResource(2131233654);
            View view8 = this.t;
            if (view8 == null) {
                i.o("fl_coupon_code_clear_icon");
                throw null;
            }
            view8.setVisibility(0);
        }
        EditText editText6 = this.p;
        if (editText6 == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        CouponCodePromotionV3Info couponCodePromotionV3Info3 = this.u;
        editText6.setHint(couponCodePromotionV3Info3 != null ? couponCodePromotionV3Info3.placeholderText : null);
        EditText editText7 = this.p;
        if (editText7 == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        editText7.postDelayed(new d(this, 7), 400L);
        CouponCodePromotionV3Info couponCodePromotionV3Info4 = this.u;
        if (couponCodePromotionV3Info4 == null || (string = couponCodePromotionV3Info4.title) == null) {
            string = getString(2131886562);
        }
        this.m = string;
        TextView textView6 = this.n;
        if (textView6 == null) {
            i.o("tv_edit_coupon_code_message");
            throw null;
        }
        CouponCodePromotionV3Info couponCodePromotionV3Info5 = this.u;
        textView6.setText((couponCodePromotionV3Info5 == null || (str = couponCodePromotionV3Info5.inputBoxTitle) == null) ? null : com.aliexpress.htmlspannable.a.a(textView6, str));
        TextView textView7 = this.q;
        if (textView7 == null) {
            i.o("bt_update_coupon_code_ok");
            throw null;
        }
        textView7.setText(getString(2131886554));
        TextView textView8 = this.q;
        if (textView8 == null) {
            i.o("bt_update_coupon_code_ok");
            throw null;
        }
        textView8.setOnClickListener(new n(this, 8));
        View view9 = this.o;
        if (view9 != null) {
            return view9;
        }
        i.o("rl_coupon_code_edit_container");
        throw null;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @Nullable
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "910582007") ? (String) iSurgeon.surgeon$dispatch("910582007", new Object[]{this}) : this.m;
    }

    public final void U2(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66281460")) {
            iSurgeon.surgeon$dispatch("66281460", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        if (str == null) {
            TextView textView = this.r;
            if (textView == null) {
                i.o("tv_coupon_code_validation_tips");
                throw null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = this.r;
            if (textView2 == null) {
                i.o("tv_coupon_code_validation_tips");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.r;
            if (textView3 == null) {
                i.o("tv_coupon_code_validation_tips");
                throw null;
            }
            textView3.setText(com.aliexpress.htmlspannable.a.a(textView3, str));
        }
        if (!z) {
            EditText editText = this.p;
            if (editText == null) {
                i.o("et_coupon_code_input_view");
                throw null;
            }
            editText.setBackgroundResource(editText.hasFocus() ? 2131233729 : 2131233730);
            TextView textView4 = this.s;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            } else {
                i.o("tv_warin_icon");
                throw null;
            }
        }
        EditText editText2 = this.p;
        if (editText2 == null) {
            i.o("et_coupon_code_input_view");
            throw null;
        }
        editText2.setBackgroundResource(2131233728);
        TextView textView5 = this.s;
        if (textView5 == null) {
            i.o("tv_warin_icon");
            throw null;
        }
        textView5.setVisibility(0);
        TextView textView6 = this.q;
        if (textView6 == null) {
            i.o("bt_update_coupon_code_ok");
            throw null;
        }
        textView6.setEnabled(false);
        TextView textView7 = this.q;
        if (textView7 != null) {
            textView7.setBackgroundResource(2131233725);
        } else {
            i.o("bt_update_coupon_code_ok");
            throw null;
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1049271418") ? (String) iSurgeon.surgeon$dispatch("-1049271418", new Object[]{this}) : "AePlatformCouponCodeEditDialog";
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651933756")) {
            iSurgeon.surgeon$dispatch("-1651933756", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("floatFragType");
            this.l = arguments.getString(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE);
            try {
                this.u = (CouponCodePromotionV3Info) JSON.parseObject(arguments.getString("floatFragDataKey"), CouponCodePromotionV3Info.class);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.box-impl(obj);
        }
        ke.i.f("PlaceOrder", "Page_PlaceOrder_PromoCodeWindowDisplay", new LinkedHashMap());
    }
}
