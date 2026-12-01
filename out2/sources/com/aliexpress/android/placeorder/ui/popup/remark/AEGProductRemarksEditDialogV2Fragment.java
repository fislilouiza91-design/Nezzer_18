package com.aliexpress.android.placeorder.ui.popup.remark;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.credentials.e;
import com.alibaba.aliexpress.android.search.core.ahe.holder.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.floors.shoptitle.ShopTitleViewModelWithAHE$openRemarkDialog$1;
import com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/remark/AEGProductRemarksEditDialogV2Fragment;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AEGProductRemarksEditDialogV2Fragment extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a s = new a();
    public View l;
    public EditText m;
    public TextView n;

    @NotNull
    public String o = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String p = InitSecurityBridge.BLANK_STRING;
    public int q = 512;

    @Nullable
    public ShopTitleViewModelWithAHE$openRemarkDialog$1 r;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AEGProductRemarksEditDialogV2Fragment a(int i, @NotNull String str, @NotNull String str2, @Nullable String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1050292060")) {
                return (AEGProductRemarksEditDialogV2Fragment) iSurgeon.surgeon$dispatch("1050292060", new Object[]{this, str, str2, Integer.valueOf(i), str3});
            }
            AEGProductRemarksEditDialogV2Fragment aEGProductRemarksEditDialogV2Fragment = new AEGProductRemarksEditDialogV2Fragment();
            Bundle bundleA = e.a("inputHint", str, "inputStr", str2);
            bundleA.putInt("maxLength", i);
            bundleA.putString("customType", str3);
            aEGProductRemarksEditDialogV2Fragment.setArguments(bundleA);
            return aEGProductRemarksEditDialogV2Fragment;
        }
    }

    public static void Q2(AEGProductRemarksEditDialogV2Fragment aEGProductRemarksEditDialogV2Fragment, View view) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647644014")) {
            iSurgeon.surgeon$dispatch("-647644014", new Object[]{aEGProductRemarksEditDialogV2Fragment, view});
            return;
        }
        i.f(aEGProductRemarksEditDialogV2Fragment, "this$0");
        EditText editText = aEGProductRemarksEditDialogV2Fragment.m;
        if (editText == null) {
            i.o("etProductRemarksInput");
            throw null;
        }
        Editable text = editText.getText();
        if (text == null || (string2 = text.toString()) == null || (string = w.X(string2).toString()) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        EditText editText2 = aEGProductRemarksEditDialogV2Fragment.m;
        if (editText2 == null) {
            i.o("etProductRemarksInput");
            throw null;
        }
        aEGProductRemarksEditDialogV2Fragment.S2(editText2);
        aEGProductRemarksEditDialogV2Fragment.dismissAllowingStateLoss();
        ShopTitleViewModelWithAHE$openRemarkDialog$1 shopTitleViewModelWithAHE$openRemarkDialog$1 = aEGProductRemarksEditDialogV2Fragment.r;
        if (shopTitleViewModelWithAHE$openRemarkDialog$1 != null) {
            shopTitleViewModelWithAHE$openRemarkDialog$1.invoke(string);
        }
    }

    public static void R2(AEGProductRemarksEditDialogV2Fragment aEGProductRemarksEditDialogV2Fragment) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032318399")) {
            iSurgeon.surgeon$dispatch("2032318399", new Object[]{aEGProductRemarksEditDialogV2Fragment});
            return;
        }
        i.f(aEGProductRemarksEditDialogV2Fragment, "this$0");
        EditText editText = aEGProductRemarksEditDialogV2Fragment.m;
        if (editText == null) {
            i.o("etProductRemarksInput");
            throw null;
        }
        editText.setFocusableInTouchMode(true);
        EditText editText2 = aEGProductRemarksEditDialogV2Fragment.m;
        if (editText2 == null) {
            i.o("etProductRemarksInput");
            throw null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "280194075")) {
            iSurgeon2.surgeon$dispatch("280194075", new Object[]{aEGProductRemarksEditDialogV2Fragment, editText2});
            return;
        }
        try {
            editText2.requestFocus();
            Object systemService = aEGProductRemarksEditDialogV2Fragment.requireActivity().getSystemService("input_method");
            i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            obj = Result.constructor-impl(Boolean.valueOf(((InputMethodManager) systemService).showSoftInput(editText2, 1)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            l.d("AEGProductRemarksEditDialog", th2, new Object[0]);
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    public final void M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820321675")) {
            iSurgeon.surgeon$dispatch("-1820321675", new Object[]{this});
            return;
        }
        EditText editText = this.m;
        if (editText == null) {
            i.o("etProductRemarksInput");
            throw null;
        }
        S2(editText);
        super.M2();
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447474544")) {
            return (View) iSurgeon.surgeon$dispatch("-447474544", new Object[]{this, layoutInflater});
        }
        i.f(layoutInflater, "mInflater");
        View viewInflate = View.inflate(getActivity(), 2131559494, null);
        i.e(viewInflate, "inflate(\n            act…e_v3_view, null\n        )");
        this.l = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131363277);
        i.e(viewFindViewById, "viewRemarksEditContainer…t_coupon_code_input_view)");
        this.m = (EditText) viewFindViewById;
        View view = this.l;
        if (view == null) {
            i.o("viewRemarksEditContainer");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(2131362464);
        i.e(viewFindViewById2, "viewRemarksEditContainer…bt_update_coupon_code_ok)");
        this.n = (TextView) viewFindViewById2;
        EditText editText = this.m;
        if (editText == null) {
            i.o("etProductRemarksInput");
            throw null;
        }
        editText.postDelayed(new o(this, 8), 400L);
        if (!w.E(this.p)) {
            EditText editText2 = this.m;
            if (editText2 == null) {
                i.o("etProductRemarksInput");
                throw null;
            }
            editText2.setText(this.p);
            EditText editText3 = this.m;
            if (editText3 == null) {
                i.o("etProductRemarksInput");
                throw null;
            }
            editText3.setSelection(editText3.getText().length());
        }
        if (this.q > 0) {
            EditText editText4 = this.m;
            if (editText4 == null) {
                i.o("etProductRemarksInput");
                throw null;
            }
            editText4.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.q)});
        }
        if (!TextUtils.isEmpty(this.o)) {
            EditText editText5 = this.m;
            if (editText5 == null) {
                i.o("etProductRemarksInput");
                throw null;
            }
            editText5.setHint(this.o);
        }
        TextView textView = this.n;
        if (textView == null) {
            i.o("btUpdateProductRemarksConfirm");
            throw null;
        }
        textView.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.l(this, 2));
        View view2 = this.l;
        if (view2 != null) {
            return view2;
        }
        i.o("viewRemarksEditContainer");
        throw null;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @Nullable
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1061134712") ? (String) iSurgeon.surgeon$dispatch("1061134712", new Object[]{this}) : "Product Remarks";
    }

    public final void S2(EditText editText) {
        Boolean boolValueOf;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1728553038")) {
            iSurgeon.surgeon$dispatch("1728553038", new Object[]{this, editText});
            return;
        }
        if (editText != null) {
            try {
                Object systemService = requireActivity().getSystemService("input_method");
                i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                boolValueOf = Boolean.valueOf(((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 2));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            boolValueOf = null;
        }
        obj = Result.constructor-impl(boolValueOf);
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            l.d("AEGProductRemarksEditDialog", th2, new Object[0]);
        }
    }

    public final void T2(@NotNull ShopTitleViewModelWithAHE$openRemarkDialog$1 shopTitleViewModelWithAHE$openRemarkDialog$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889422962")) {
            iSurgeon.surgeon$dispatch("-889422962", new Object[]{this, shopTitleViewModelWithAHE$openRemarkDialog$1});
        } else {
            this.r = shopTitleViewModelWithAHE$openRemarkDialog$1;
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-905867547") ? (String) iSurgeon.surgeon$dispatch("-905867547", new Object[]{this}) : "AeProductBuyerRemarksEditDialog";
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295294981")) {
            iSurgeon.surgeon$dispatch("1295294981", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("inputHint");
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            this.o = string;
            String string2 = arguments.getString("inputStr");
            if (string2 != null) {
                str = string2;
            }
            this.p = str;
            this.q = arguments.getInt("maxLength", 512);
            arguments.getString("customType");
        }
    }
}
