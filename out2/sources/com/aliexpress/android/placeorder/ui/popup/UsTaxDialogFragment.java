package com.aliexpress.android.placeorder.ui.popup;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.headerimage.p;
import com.aliexpress.android.placeorder.ui.popup.compliance.HtmlNavUtils;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/UsTaxDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UsTaxDialogFragment extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String l = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public JSONArray m;

    @Nullable
    public Boolean n;

    public static void Q2(UsTaxDialogFragment usTaxDialogFragment, CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148547313")) {
            iSurgeon.surgeon$dispatch("1148547313", new Object[]{usTaxDialogFragment, compoundButton, Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(usTaxDialogFragment, "this$0");
            usTaxDialogFragment.H2(0, "tax_dialog_event", Boolean.valueOf(z));
        }
    }

    public static void R2(UsTaxDialogFragment usTaxDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019625338")) {
            iSurgeon.surgeon$dispatch("-1019625338", new Object[]{usTaxDialogFragment, view});
        } else {
            kotlin.jvm.internal.i.f(usTaxDialogFragment, "this$0");
            usTaxDialogFragment.M2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.view.View] */
    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        Typeface typeface;
        ?? linearLayout;
        ?? r9;
        int i = 2;
        ?? r3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895422776")) {
            return (View) iSurgeon.surgeon$dispatch("-895422776", new Object[]{this, layoutInflater});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "mInflater");
        Typeface typeface2 = null;
        View viewInflate = layoutInflater.inflate(2131559518, (ViewGroup) null);
        ?? r5 = (LinearLayout) viewInflate.findViewById(2131362901);
        TextView textView = (TextView) viewInflate.findViewById(2131362431);
        JSONArray jSONArray = this.m;
        if (jSONArray != null) {
            int i2 = 0;
            for (Object obj : jSONArray) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    ?? r16 = typeface2;
                    r.l();
                    throw r16;
                }
                if (i2 > 0) {
                    View view = new View(getContext());
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, 1);
                    marginLayoutParams.topMargin = com.aliexpress.service.utils.a.a(view.getContext(), 12.0f);
                    marginLayoutParams.bottomMargin = com.aliexpress.service.utils.a.a(view.getContext(), 12.0f);
                    view.setLayoutParams(marginLayoutParams);
                    view.setBackgroundColor(Color.parseColor("#F0F3F7"));
                    r5.addView(view);
                }
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1040078364")) {
                        Object[] objArr = new Object[i];
                        objArr[r3] = this;
                        objArr[1] = jSONObject;
                        typeface = typeface2;
                        r9 = (View) iSurgeon2.surgeon$dispatch("-1040078364", objArr);
                    } else {
                        linearLayout = new LinearLayout(getContext());
                        linearLayout.setOrientation(1);
                        TextView textView2 = new TextView(getContext());
                        textView2.setTextSize(1, 12.0f);
                        textView2.setTextColor(ContextCompat.b(textView2.getContext(), 2131099910));
                        String string = jSONObject.getString("title");
                        String str = InitSecurityBridge.BLANK_STRING;
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        textView2.setText(string);
                        textView2.setTypeface(typeface2, 1);
                        linearLayout.addView(textView2);
                        TextView textView3 = new TextView(getContext());
                        textView3.setTextSize(1, 12.0f);
                        textView3.setMovementMethod(LinkMovementMethod.getInstance());
                        String string2 = jSONObject.getString("desc");
                        if (string2 != null) {
                            str = string2;
                        }
                        textView3.setText(Html.fromHtml(str));
                        textView3.setTextColor(ContextCompat.b(textView3.getContext(), 2131099929));
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                        typeface = typeface2;
                        marginLayoutParams2.topMargin = com.aliexpress.service.utils.a.a(textView3.getContext(), 6.0f);
                        textView3.setLayoutParams(marginLayoutParams2);
                        linearLayout.addView(textView3);
                        JSONObject jSONObject2 = jSONObject.getJSONObject("subDesc");
                        r9 = linearLayout;
                        if (jSONObject2 != null && !jSONObject2.isEmpty()) {
                            r9 = linearLayout;
                            View viewInflate2 = LayoutInflater.from(linearLayout.getContext()).inflate(2131559519, linearLayout, r3);
                            ((TextView) viewInflate2.findViewById(2131368139)).setText(jSONObject2.getString("warning"));
                            TextView textView4 = (TextView) viewInflate2.findViewById(2131367275);
                            HtmlNavUtils htmlNavUtils = HtmlNavUtils.a;
                            String string3 = jSONObject2.getString("checkDesc");
                            kotlin.jvm.internal.i.e(string3, "subDesc.getString(\"checkDesc\")");
                            textView4.setText(HtmlNavUtils.a(htmlNavUtils, com.aliexpress.htmlspannable.a.a(textView4, string3)));
                            CheckBox checkBox = (CheckBox) viewInflate2.findViewById(2131362687);
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-1, -2);
                            marginLayoutParams3.topMargin = com.aliexpress.service.utils.a.a(getContext(), 6.0f);
                            viewInflate2.setLayoutParams(marginLayoutParams3);
                            checkBox.setChecked(kotlin.jvm.internal.i.a(this.n, Boolean.TRUE));
                            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.android.placeorder.ui.popup.n
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                    UsTaxDialogFragment.Q2(this.a, compoundButton, z);
                                }
                            });
                            linearLayout.addView(viewInflate2);
                            r9 = linearLayout;
                        }
                    }
                    r9 = linearLayout;
                    r5.addView(r9);
                } else {
                    typeface = typeface2;
                }
                i2 = i3;
                typeface2 = typeface;
                i = 2;
                r3 = 0;
            }
        }
        textView.setOnClickListener(new p(this, 1));
        return viewInflate;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1052192192") ? (String) iSurgeon.surgeon$dispatch("-1052192192", new Object[]{this}) : this.l;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907671245")) {
            iSurgeon.surgeon$dispatch("1907671245", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952269);
        try {
            Bundle arguments = getArguments();
            JSONObject object = JSON.parseObject(arguments != null ? arguments.getString("floatFragDataKey") : null);
            String string = object != null ? object.getString("title") : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            this.l = string;
            this.m = object != null ? object.getJSONArray("groupList") : null;
            Bundle arguments2 = getArguments();
            this.n = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("tax_user_agree")) : null;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343568745")) {
            return (View) iSurgeon.surgeon$dispatch("-1343568745", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewOnCreateView != null && (textView = (TextView) viewOnCreateView.findViewById(2131367294)) != null) {
            textView.setPadding(com.aliexpress.service.utils.a.a(getContext(), 12.0f), 0, 0, 0);
        }
        return viewOnCreateView;
    }
}
