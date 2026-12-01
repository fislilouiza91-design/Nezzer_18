package com.aliexpress.android.tracking.ui.dialog;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.CoinEntryView;
import com.aliexpress.android.tracking.types.tracking.model.CarrierInfoItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.htmlspannable.HtmlSpannable;
import com.aliexpress.module.addon.anc.biz.components.header.ANCHeaderVH;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Object h = i0.i(new Pair[]{new Pair(CarrierInfoItem.ACTION_NAV, new a("carrier_website_exp", "carrier_website_clk", "a1z65.aeshippingtracking.carrierPopUp.cpWeb", "carrierWebsite")), new Pair("2", new a("carrier_phone_exp", "carrier_phone_clk", "a1z65.aeshippingtracking.carrierPopUp.cpPhone", "carrierPhone")), new Pair("3", new a("carrier_email_exp", "carrier_email_clk", "a1z65.aeshippingtracking.carrierPopUp.cpEmail", "carrierEmail"))});

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        @NotNull
        public final String d;

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1338950375") ? (String) iSurgeon.surgeon$dispatch("-1338950375", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-946558683") ? (String) iSurgeon.surgeon$dispatch("-946558683", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1067763897") ? (String) iSurgeon.surgeon$dispatch("1067763897", new Object[]{this}) : this.d;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1260478305") ? (String) iSurgeon.surgeon$dispatch("-1260478305", new Object[]{this}) : this.c;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void r(e eVar, CarrierInfoItem carrierInfoItem, View view) {
        String clickType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940931586")) {
            iSurgeon.surgeon$dispatch("940931586", new Object[]{eVar, carrierInfoItem, view});
        }
        i.f(eVar, "this$0");
        eVar.s(carrierInfoItem, false);
        if (TextUtils.isEmpty(carrierInfoItem.getContent()) || (clickType = carrierInfoItem.getClickType()) == null) {
            return;
        }
        switch (clickType.hashCode()) {
            case 49:
                if (clickType.equals("1")) {
                    eVar.f(carrierInfoItem.getContent(), carrierInfoItem.getSuccessDesc());
                    break;
                }
                break;
            case CoinEntryView.EXPAND_TRANSLATE_X_DP /* 50 */:
                if (clickType.equals("2")) {
                    eVar.m(carrierInfoItem.getContent());
                    break;
                }
                break;
            case 51:
                if (clickType.equals("3")) {
                    eVar.l(carrierInfoItem.getContent(), carrierInfoItem.getFailDesc());
                    break;
                }
                break;
            case 52:
                if (clickType.equals(CarrierInfoItem.ACTION_NAV)) {
                    eVar.g(carrierInfoItem.getContent());
                }
                break;
        }
    }

    @Override // com.aliexpress.android.tracking.ui.dialog.c
    public final void e() {
        Object obj;
        View viewInflate;
        int i;
        int iA;
        int iA2;
        int i2;
        int i3 = 1;
        final int i4 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788319784")) {
            iSurgeon.surgeon$dispatch("1788319784", new Object[]{this});
            return;
        }
        i().removeAllViews();
        ViewGroup viewGroup = null;
        try {
            JSONArray jSONArrayN = n(j(), "infoList");
            obj = Result.constructor-impl(JSON.parseArray(jSONArrayN != null ? jSONArrayN.toJSONString() : null, CarrierInfoItem.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        List list = (List) obj;
        if (list != null) {
            Iterator it = list.iterator();
            String type = null;
            while (it.hasNext()) {
                final CarrierInfoItem carrierInfoItem = (CarrierInfoItem) it.next();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = com.aliexpress.service.utils.a.a(h(), TextUtils.equals(type, carrierInfoItem.getType()) ? 12.0f : 16.0f);
                if (TextUtils.equals(carrierInfoItem.getType(), "3")) {
                    layoutParams.height = com.aliexpress.service.utils.a.a(h(), 1.0f);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1695245298")) {
                        Object[] objArr = new Object[i3];
                        objArr[0] = this;
                        viewInflate = (View) iSurgeon2.surgeon$dispatch("-1695245298", objArr);
                    } else {
                        viewInflate = new View(h());
                        viewInflate.setBackgroundColor(Color.parseColor("#E5E5E5"));
                    }
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1235371266")) {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = this;
                        objArr2[i3] = carrierInfoItem;
                        viewInflate = (View) iSurgeon3.surgeon$dispatch("-1235371266", objArr2);
                    } else {
                        viewInflate = LayoutInflater.from(h()).inflate(2131559754, viewGroup);
                        RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131363920);
                        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131363997);
                        TextView textView = (TextView) viewInflate.findViewById(2131366812);
                        TextView textView2 = (TextView) viewInflate.findViewById(2131362802);
                        if (TextUtils.equals(carrierInfoItem.getType(), "2")) {
                            iA = com.aliexpress.service.utils.a.a(h(), 8.0f);
                            iA2 = com.aliexpress.service.utils.a.a(h(), 8.0f);
                            textView.setMaxLines(i3);
                            i = 17;
                            i2 = 2131234096;
                        } else {
                            i = 8388611;
                            iA = 0;
                            iA2 = 0;
                            i2 = 0;
                        }
                        CharSequence charSequenceD = HtmlSpannable.a.d(textView, carrierInfoItem.getTitle());
                        if (TextUtils.isEmpty(charSequenceD)) {
                            remoteImageViewFindViewById.setVisibility(8);
                        } else {
                            textView.setVisibility(0);
                            textView.setText(charSequenceD);
                        }
                        if (TextUtils.isEmpty(carrierInfoItem.getClickDesc())) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setVisibility(0);
                            textView2.setText(carrierInfoItem.getClickDesc());
                        }
                        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
                        if (layoutParams3 != null) {
                            layoutParams3.gravity = i;
                        }
                        linearLayout.setLayoutParams(layoutParams2);
                        viewInflate.setPadding(iA, iA2, iA, iA2);
                        viewInflate.setBackgroundResource(i2);
                        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.tracking.ui.dialog.d
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i4) {
                                    case 0:
                                        e.r((e) this, (CarrierInfoItem) carrierInfoItem, view);
                                        break;
                                    default:
                                        ANCHeaderVH.VH.V((ANCHeaderVH) this, (Context) carrierInfoItem, view);
                                        break;
                                }
                            }
                        });
                        i3 = 1;
                        s(carrierInfoItem, true);
                    }
                    i().addView(viewInflate, layoutParams);
                    type = carrierInfoItem.getType();
                    it = it;
                    viewGroup = null;
                }
                i().addView(viewInflate, layoutParams);
                type = carrierInfoItem.getType();
                it = it;
                viewGroup = null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final void s(CarrierInfoItem carrierInfoItem, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577152873")) {
            iSurgeon.surgeon$dispatch("-1577152873", new Object[]{this, carrierInfoItem, Boolean.valueOf(z)});
            return;
        }
        a aVar = (a) h.get(carrierInfoItem.getClickType());
        if (aVar == null) {
            return;
        }
        String strB = z ? aVar.b() : aVar.a();
        String strD = aVar.d();
        String strC = aVar.c();
        String content = carrierInfoItem.getContent();
        if (content == null) {
            content = InitSecurityBridge.BLANK_STRING;
        }
        ke.i.e("Page_AEShippingTracking", strB, strD, h0.b(new Pair(strC, content)));
    }
}
