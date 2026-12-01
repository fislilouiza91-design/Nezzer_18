package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitGroup;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/CartManageDialog;", "Lcom/aliexpress/android/aeaicart/ui/dialog/base/CartBaseDialogFragment;", "<init>", "()V", "a", "b", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartManageDialog extends CartBaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a t = new a();

    @Nullable
    public com.aliexpress.android.aeaicart.ui.k g;

    @Nullable
    public com.aliexpress.android.aeaicart.ui.h h;

    @Nullable
    public JSONObject i;

    @Nullable
    public String m;

    @Nullable
    public o o;

    @Nullable
    public View p;

    @Nullable
    public String q;

    @Nullable
    public String r;

    @Nullable
    public String s;

    @NotNull
    public List<? extends ReachLimitGroup> j = EmptyList.INSTANCE;

    @Nullable
    public String k = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String l = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String n = PageConfig.AlertInfo.Action.CONFIRM;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CartManageDialog a(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1471179662")) {
                return (CartManageDialog) iSurgeon.surgeon$dispatch("1471179662", new Object[]{this, jSONObject});
            }
            CartManageDialog cartManageDialog = new CartManageDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable(AHEWrapperView.DATA, jSONObject);
            cartManageDialog.setArguments(bundle);
            return cartManageDialog;
        }
    }

    public interface b {
        void a(@NotNull String str, @NotNull List<? extends ReachLimitProduct> list);
    }

    public static void E2(CartManageDialog cartManageDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261457444")) {
            iSurgeon.surgeon$dispatch("-261457444", new Object[]{cartManageDialog, view});
            return;
        }
        kotlin.jvm.internal.i.f(cartManageDialog, "this$0");
        try {
            wu.d.a.i("Click_Cleanup_Delete", "Cart", "a1z65.cart.Click_Cleanup_Delete", kotlin.collections.i0.k(new Pair[]{new Pair("selectNum", String.valueOf(cartManageDialog.K2().size()))}));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        List<ReachLimitProduct> listK2 = cartManageDialog.K2();
        com.aliexpress.android.aeaicart.ui.k kVar = cartManageDialog.g;
        if (kVar != null) {
            kVar.a("ISLAND_ASYNC_DELETE", listK2);
        }
    }

    public static void F2(Ref.BooleanRef booleanRef, TextView textView, CartManageDialog cartManageDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295599320")) {
            iSurgeon.surgeon$dispatch("-295599320", new Object[]{booleanRef, textView, cartManageDialog, view});
            return;
        }
        kotlin.jvm.internal.i.f(cartManageDialog, "this$0");
        if (!booleanRef.element) {
            ToastUtil.b(textView.getContext(), 1, cartManageDialog.s);
            return;
        }
        try {
            wu.d.a.i("Click_Cleanup_MoveWish", "Cart", "a1z65.cart.Click_Cleanup_MoveWish", kotlin.collections.i0.k(new Pair[]{new Pair("selectNum", String.valueOf(cartManageDialog.K2().size()))}));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        List<ReachLimitProduct> listK2 = cartManageDialog.K2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK2) {
            if (kotlin.jvm.internal.i.a(((ReachLimitProduct) obj).groupType, ReachLimitGroup.GROUP_TYPE_UNAVAILABLE)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            com.aliexpress.android.aeaicart.ui.k kVar = cartManageDialog.g;
            if (kVar != null) {
                kVar.a("ISLAND_ASYNC_MOVE_WISHLIST", listK2);
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1315764334")) {
            iSurgeon2.surgeon$dispatch("1315764334", new Object[]{cartManageDialog});
            return;
        }
        try {
            List<ReachLimitProduct> listK3 = cartManageDialog.K2();
            JSONObject jSONObject = cartManageDialog.i;
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("extra") : null;
            if (jSONObject2 == null) {
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("reachLimitDoubleConfirmPopup");
            String string = jSONObject3 != null ? jSONObject3.getString("popupText") : null;
            String string2 = jSONObject3 != null ? jSONObject3.getString("deleteBtnText") : null;
            String string3 = jSONObject3 != null ? jSONObject3.getString("moveToWishlistBtnText") : null;
            Context contextRequireContext = cartManageDialog.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
            ou.f.k(new ou.c(contextRequireContext).o(string), null).i(false).l(kotlin.collections.r.g(new ou.f.a[]{new ou.f.a(string3, null, 6), new ou.f.a(string2, null, 6)}), new m(cartManageDialog, listK3)).p();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void G2(CartManageDialog cartManageDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "724775277")) {
            iSurgeon.surgeon$dispatch("724775277", new Object[]{cartManageDialog, view});
        } else {
            kotlin.jvm.internal.i.f(cartManageDialog, "this$0");
            cartManageDialog.dismissAllowingStateLoss();
        }
    }

    public static void H2(CartManageDialog cartManageDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760280274")) {
            iSurgeon.surgeon$dispatch("-760280274", new Object[]{cartManageDialog, view});
        } else {
            kotlin.jvm.internal.i.f(cartManageDialog, "this$0");
            cartManageDialog.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010f  */
    public final void I2(View view) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836846307")) {
            iSurgeon.surgeon$dispatch("-1836846307", new Object[]{this, view});
            return;
        }
        if (view == null) {
            return;
        }
        try {
            wu.d.a.g("Cart", "Show_Cleanup", "a1z65.cart.Show_Cleanup", new LinkedHashMap());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(2131365335);
        o oVar = new o();
        this.o = oVar;
        oVar.p(this.j);
        recyclerViewFindViewById.setAdapter(this.o);
        ((TextView) view.findViewById(2131367294)).setText(this.k);
        ((TextView) view.findViewById(2131368018)).setText(this.l);
        ((TextView) view.findViewById(2131367639)).setText(this.m);
        view.findViewById(2131362576).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        CartManageDialog.G2((CartManageDialog) this, view2);
                        break;
                    default:
                        SkySetPasswordActivity.n((SkySetPasswordActivity) this, view2);
                        break;
                }
            }
        });
        view.findViewById(2131365268).setOnClickListener(new j(this, 0));
        final TextView textView = (TextView) view.findViewById(2131367603);
        String str = this.q;
        if (str != null && str.length() != 0) {
            textView.setText(this.q);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        String str2 = this.r;
        if (str2 == null) {
            textView.setVisibility(0);
            booleanRef.element = true;
            textView.setAlpha(1.0f);
        } else {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1217487446) {
                if (iHashCode != -1039745817) {
                    if (iHashCode == 1671308008 && str2.equals("disable")) {
                        textView.setVisibility(0);
                        booleanRef.element = false;
                        textView.setAlpha(0.2f);
                    } else {
                        textView.setVisibility(0);
                        booleanRef.element = true;
                        textView.setAlpha(1.0f);
                    }
                } else if (str2.equals(CyPrCtPickerV2ResultParams.TYPE_NORMAL)) {
                    textView.setVisibility(0);
                    booleanRef.element = true;
                    textView.setAlpha(1.0f);
                } else {
                    textView.setVisibility(0);
                    booleanRef.element = true;
                    textView.setAlpha(1.0f);
                }
            } else if (str2.equals("hidden")) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                booleanRef.element = true;
                textView.setAlpha(1.0f);
            }
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CartManageDialog.F2(booleanRef, textView, this, view2);
            }
        });
        TextView textView2 = (TextView) view.findViewById(2131367271);
        textView2.setText(this.n);
        textView2.setOnClickListener(new l(this, 0));
    }

    @Nullable
    public final b J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "7381652") ? (b) iSurgeon.surgeon$dispatch("7381652", new Object[]{this}) : this.g;
    }

    public final List<ReachLimitProduct> K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425244799")) {
            return (List) iSurgeon.surgeon$dispatch("425244799", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.j.iterator();
        while (it.hasNext()) {
            List<ReachLimitProduct> list = ((ReachLimitGroup) it.next()).reachLimitProducts;
            if (list != null) {
                for (ReachLimitProduct reachLimitProduct : list) {
                    if (reachLimitProduct.isSelected) {
                        arrayList.add(reachLimitProduct);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void L2(@Nullable com.aliexpress.android.aeaicart.ui.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012269780")) {
            iSurgeon.surgeon$dispatch("-2012269780", new Object[]{this, kVar});
        } else {
            this.g = kVar;
        }
    }

    public final void M2(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245455869")) {
            iSurgeon.surgeon$dispatch("245455869", new Object[]{this, onDismissListener});
        } else {
            this.h = (com.aliexpress.android.aeaicart.ui.h) onDismissListener;
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "735512626") ? (String) iSurgeon.surgeon$dispatch("735512626", new Object[]{this}) : "Cart";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "478129510") ? (String) iSurgeon.surgeon$dispatch("478129510", new Object[]{this}) : "cart";
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        String string;
        Object obj2;
        List<? extends ReachLimitGroup> listI0;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449363864")) {
            iSurgeon.surgeon$dispatch("1449363864", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131952020);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                obj = Result.constructor-impl(arguments.getSerializable(AHEWrapperView.DATA));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "913663372")) {
                iSurgeon2.surgeon$dispatch("913663372", new Object[]{this, jSONObject});
                return;
            }
            this.i = jSONObject;
            this.k = jSONObject != null ? jSONObject.getString("title") : null;
            this.l = jSONObject != null ? jSONObject.getString("subTitle") : null;
            this.m = jSONObject != null ? jSONObject.getString("noticeText") : null;
            if (jSONObject != null && (string2 = jSONObject.getString("confirmButtonText")) != null && (!kotlin.text.w.E(string2))) {
                String string3 = jSONObject.getString("confirmButtonText");
                kotlin.jvm.internal.i.e(string3, "dataFieldJson.getString(\"confirmButtonText\")");
                this.n = string3;
            }
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("reachLimitGroupList");
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                string = null;
            }
            obj2 = Result.constructor-impl(JSON.parseArray(string, ReachLimitGroup.class));
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            List list = (List) obj2;
            if (list == null || (listI0 = kotlin.collections.y.i0(list)) == null) {
                listI0 = EmptyList.INSTANCE;
            }
            this.j = listI0;
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("extra") : null;
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("deleteBtn") : null;
            JSONObject jSONObject4 = jSONObject2 != null ? jSONObject2.getJSONObject("moveToWishlistBtn") : null;
            String string4 = jSONObject3 != null ? jSONObject3.getString("deleteBtnText") : null;
            String string5 = jSONObject4 != null ? jSONObject4.getString("moveToWishlistBtnText") : null;
            String string6 = jSONObject4 != null ? jSONObject4.getString("moveToWishlistBtnStatus") : null;
            this.s = jSONObject4 != null ? jSONObject4.getString("disabledMoveToWishlistBtnToastText") : null;
            if (string4 != null && string4.length() != 0) {
                this.n = string4;
            }
            this.q = string5;
            this.r = string6;
            I2(this.p);
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305784753")) {
            return (Dialog) iSurgeon.surgeon$dispatch("-305784753", new Object[]{this, bundle});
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504708884")) {
            return (View) iSurgeon.surgeon$dispatch("-1504708884", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559463, viewGroup, false);
        this.p = viewInflate;
        I2(viewInflate);
        View view = this.p;
        kotlin.jvm.internal.i.c(view);
        return view;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756805235")) {
            iSurgeon.surgeon$dispatch("756805235", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onDestroyView();
        com.aliexpress.android.aeaicart.ui.h hVar = this.h;
        if (hVar != null) {
            hVar.onDismiss();
        }
        this.h = null;
    }
}
