package com.aliexpress.android.aeaicart.ui.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.summary.DiscountReplacement;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.localprice.api.Template;
import com.aliexpress.module.addon.anc.biz.components.pop_rec.ANCRecommendListPopupPage;
import com.aliexpress.module.cart.anc.biz.components.invalid_product.UniInvalidProductVH;
import com.google.android.flexbox.FlexboxLayout;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/g0;", "Lcom/google/android/material/bottomsheet/i;", "<init>", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class g0 extends com.google.android.material.bottomsheet.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public DiscountReplacement a;

    public static void F2(LinkedHashMap linkedHashMap, g0 g0Var, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650944694")) {
            iSurgeon.surgeon$dispatch("1650944694", new Object[]{linkedHashMap, g0Var, view});
        } else {
            wu.d.a.i("click_WD_comfirm", "Cart", "a1z65.cart", linkedHashMap);
            g0Var.dismiss();
        }
    }

    public static void G2(LinkedHashMap linkedHashMap, g0 g0Var, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574391285")) {
            iSurgeon.surgeon$dispatch("574391285", new Object[]{linkedHashMap, g0Var, view});
        } else {
            wu.d.a.i("click_WD_close", "Cart", "a1z65.cart", linkedHashMap);
            g0Var.dismiss();
        }
    }

    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747086411")) {
            iSurgeon.surgeon$dispatch("-747086411", new Object[]{this});
            return;
        }
        try {
            dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327406063")) {
            iSurgeon.surgeon$dispatch("1327406063", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.n*/.onActivityCreated(bundle);
        View view = getView();
        ViewParent parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202905916")) {
            iSurgeon.surgeon$dispatch("-1202905916", new Object[]{this, bundle});
            return;
        }
        super/*androidx.fragment.app.n*/.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("discount_replacement_data");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            try {
                this.a = (DiscountReplacement) JSON.parseObject(string, DiscountReplacement.class);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680846784")) {
            return (View) iSurgeon.surgeon$dispatch("-1680846784", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559456, viewGroup, false);
        if (viewInflate == null) {
            return null;
        }
        dh0.f.j(viewInflate);
        return viewInflate;
    }

    public final void onDismiss(@NotNull DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922899058")) {
            iSurgeon.surgeon$dispatch("922899058", new Object[]{this, dialogInterface});
        } else {
            kotlin.jvm.internal.i.f(dialogInterface, "dialog");
            super/*androidx.fragment.app.n*/.onDismiss(dialogInterface);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0197  */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String string;
        String str;
        CharSequence charSequenceA;
        Object obj;
        String string2;
        Integer numValueOf;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230655011")) {
            iSurgeon.surgeon$dispatch("-230655011", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(2131368062);
        TextView textView2 = (TextView) view.findViewById(2131368026);
        TextView textView3 = (TextView) view.findViewById(2131368056);
        TextView textView4 = (TextView) view.findViewById(2131362431);
        View viewFindViewById = view.findViewById(2131364161);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(2131362934);
        DiscountReplacement discountReplacement = this.a;
        if (discountReplacement != null) {
            textView.setText(discountReplacement.title);
            String str2 = discountReplacement.content;
            int i2 = 8;
            if (str2 == null || str2.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                String str3 = discountReplacement.content;
                textView2.setText(str3 != null ? com.aliexpress.htmlspannable.a.a(textView2, str3) : null);
            }
            String str4 = discountReplacement.tip;
            if (str4 == null || str4.length() == 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                String str5 = discountReplacement.tip;
                textView3.setText(str5 != null ? com.aliexpress.htmlspannable.a.a(textView3, str5) : null);
            }
            List<DiscountReplacement.ContentLine> list = discountReplacement.contentLines;
            if (list != null) {
                for (DiscountReplacement.ContentLine contentLine : list) {
                    View viewInflate = LayoutInflater.from(getContext()).inflate(2131559478, (ViewGroup) linearLayout, false);
                    TextView textView5 = (TextView) viewInflate.findViewById(2131366812);
                    RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131365849);
                    RemoteImageView remoteImageViewFindViewById2 = viewInflate.findViewById(2131364116);
                    FlexboxLayout flexboxLayoutFindViewById = viewInflate.findViewById(2131368429);
                    String str6 = contentLine.title;
                    if (str6 == null || (charSequenceA = com.aliexpress.htmlspannable.a.a(textView5, str6)) == null) {
                        charSequenceA = InitSecurityBridge.BLANK_STRING;
                    }
                    textView5.setText(charSequenceA);
                    String str7 = contentLine.imgUrl;
                    if (str7 != null) {
                        remoteImageViewFindViewById.load(str7);
                    }
                    String str8 = contentLine.bgImg;
                    if (str8 == null || str8.length() == 0) {
                        remoteImageViewFindViewById2.setVisibility(i2);
                    } else {
                        remoteImageViewFindViewById2.setVisibility(0);
                        remoteImageViewFindViewById2.load(contentLine.bgImg);
                    }
                    flexboxLayoutFindViewById.removeAllViews();
                    Context contextRequireContext = requireContext();
                    kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
                    vu.d dVar = new vu.d(contextRequireContext);
                    JSONArray jSONArray = contentLine.priceViewList;
                    if (jSONArray != null) {
                        for (Object obj2 : jSONArray) {
                            JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                            String string3 = jSONObject != null ? jSONObject.getString("localCurrencyStyle") : null;
                            Template template = kotlin.jvm.internal.i.a(string3, "SMALL_ONLY_CURRENCY") ? Template.SMALL_ONLY_CURRENCY : kotlin.jvm.internal.i.a(string3, "INTEGER_STRESS") ? Template.INTEGER_STRESS : Template.DEFAULT;
                            View viewB = dVar.b();
                            dVar.a(viewB, jSONObject, wu.i.a.a(), template);
                            if (jSONObject != null) {
                                try {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject("cssStyle");
                                    if (jSONObject2 == null || (string2 = jSONObject2.getString("fontSize")) == null) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(Integer.parseInt(string2));
                                    }
                                } catch (Throwable th) {
                                    obj = Result.constructor-impl(kotlin.g.a(th));
                                }
                            } else {
                                numValueOf = null;
                            }
                            obj = Result.constructor-impl(numValueOf);
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            Integer num = (Integer) obj;
                            if (num != null && num.intValue() == 10) {
                                viewB.setPadding(0, com.aliexpress.service.utils.a.a(flexboxLayoutFindViewById.getContext(), 2.0f), 0, 0);
                            }
                            if (viewB instanceof TextView) {
                                ((TextView) viewB).setGravity(16);
                            }
                            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
                            layoutParams.setMargins(0, 0, com.aliexpress.service.utils.a.a(flexboxLayoutFindViewById.getContext(), 4.0f), 0);
                            kotlin.l lVar = kotlin.l.a;
                            flexboxLayoutFindViewById.addView(viewB, layoutParams);
                        }
                    }
                    if (linearLayout != null) {
                        linearLayout.addView(viewInflate);
                    }
                    i2 = 8;
                }
            }
        }
        DiscountReplacement discountReplacement2 = this.a;
        if (discountReplacement2 == null || (string = discountReplacement2.confirmButtonText) == null) {
            string = getString(2131888178);
        }
        textView4.setText(string);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        DiscountReplacement discountReplacement3 = this.a;
        if (discountReplacement3 != null && (str = discountReplacement3.dialogKey) != null) {
            linkedHashMap.put("dialogKey", str);
        }
        viewFindViewById.setOnClickListener(new e0(linkedHashMap, this, 0));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        g0.F2((LinkedHashMap) linkedHashMap, (g0) this, view2);
                        break;
                    case 1:
                        ANCRecommendListPopupPage.A((ANCRecommendListPopupPage) linkedHashMap, (com.aliexpress.module.addon.anc.biz.components.recommend.e) this, view2);
                        break;
                    default:
                        UniInvalidProductVH.VH.X((em0.a) linkedHashMap, (UniInvalidProductVH.VH) this, view2);
                        break;
                }
            }
        });
        vu.e.a.c(view.getContext());
        wu.d.a.g("Page_Cart", "Show_WD_pointer", "a1z65.cart", linkedHashMap);
    }
}
