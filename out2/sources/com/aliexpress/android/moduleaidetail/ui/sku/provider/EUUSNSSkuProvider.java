package com.aliexpress.android.moduleaidetail.ui.sku.provider;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.sku.AdjustTriggerType;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuImageItemView;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuTextItemView;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.placeorder.biz.components_v2.product_item_list.galaxy.AEGProductItemListVH;
import com.aliexpress.module.placeorder.biz.components_v2.product_item_list.galaxy.ProductItemListViewModel;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import hc.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class EUUSNSSkuProvider extends BaseSkuProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public LinearLayout d;

    @NotNull
    public final ArrayList e;

    @NotNull
    public final LinkedHashMap f;
    public boolean g;

    @NotNull
    public final j50.a h;

    @NotNull
    public final b i;

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1750584357")) {
                iSurgeon.surgeon$dispatch("-1750584357", new Object[]{this, view});
                return;
            }
            i.f(view, "v");
            EUUSNSSkuProvider eUUSNSSkuProvider = EUUSNSSkuProvider.this;
            if (eUUSNSSkuProvider.g) {
                return;
            }
            eUUSNSSkuProvider.g = true;
            z0.d.c().a(eUUSNSSkuProvider.i);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1439116696")) {
                iSurgeon.surgeon$dispatch("1439116696", new Object[]{this, view});
                return;
            }
            i.f(view, "v");
            EUUSNSSkuProvider eUUSNSSkuProvider = EUUSNSSkuProvider.this;
            if (eUUSNSSkuProvider.g) {
                eUUSNSSkuProvider.g = false;
                z0.d.c().f(eUUSNSSkuProvider.i);
            }
        }
    }

    public static final class b implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Nullable
        public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "390928921")) {
                return (z0.c) iSurgeon.surgeon$dispatch("390928921", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i == 3005) {
                EUUSNSSkuProvider eUUSNSSkuProvider = EUUSNSSkuProvider.this;
                try {
                    Object objP = o.p(0, objArr);
                    JSONObject object = JSON.parseObject(objP instanceof String ? (String) objP : null);
                    String string = object.getString("event");
                    JSONObject jSONObject = object.getJSONObject("param");
                    String string2 = jSONObject != null ? jSONObject.getString("countryCode") : null;
                    if (i.a(string, "AESizeChartUpdateData") && string2 != null && string2.length() != 0) {
                        EUUSNSSkuProvider.G(eUUSNSSkuProvider, string2);
                    }
                    Result.constructor-impl(l.a);
                    return null;
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EUUSNSSkuProvider(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @Nullable j50.a aVar) {
        super(aIProductDetailViewModel, aVar);
        i.f(aIProductDetailViewModel, "detailViewModel");
        this.e = new ArrayList();
        this.f = new LinkedHashMap();
        this.h = new j50.a(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider$detailTracker$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1426404195") ? (Map) iSurgeon.surgeon$dispatch("1426404195", new Object[]{this}) : EUUSNSSkuProvider.E(this.this$0);
            }
        });
        this.i = new b();
    }

    public static void B(EUUSNSSkuProvider eUUSNSSkuProvider, String str, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73454533")) {
            iSurgeon.surgeon$dispatch("73454533", new Object[]{eUUSNSSkuProvider, str, businessResult});
            return;
        }
        i.f(eUUSNSSkuProvider, "this$0");
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf != null && numValueOf.intValue() == 1) {
                boolean z = businessResult.getData() instanceof AkException;
                return;
            }
            return;
        }
        try {
            Object data = businessResult.getData();
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            if (i.a(jSONObject != null ? jSONObject.getString("result") : null, "true")) {
                eUUSNSSkuProvider.t().n4(str);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void C(final EUUSNSSkuProvider eUUSNSSkuProvider, Context context, c60.e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642283502")) {
            iSurgeon.surgeon$dispatch("1642283502", new Object[]{eUUSNSSkuProvider, context, eVar, view});
            return;
        }
        i.f(eUUSNSSkuProvider, "this$0");
        i.f(eVar, "$property");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-694582531")) {
            iSurgeon2.surgeon$dispatch("-694582531", new Object[]{eUUSNSSkuProvider, context, eVar});
            return;
        }
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title", eVar.m());
        jSONObject.put("cancelText", eVar.l());
        jSONObject.put("defaultCountry", eVar.c());
        jSONObject.put("countryList", eVar.b());
        AISkuCountrySizeTypeFragment aISkuCountrySizeTypeFragmentA = AISkuCountrySizeTypeFragment.c.a(jSONObject);
        aISkuCountrySizeTypeFragmentA.H2(new kv1.l<ProductDetail.CountryItem, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider$popCountryList$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ProductDetail.CountryItem) obj);
                return l.a;
            }

            public final void invoke(@NotNull ProductDetail.CountryItem countryItem) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1081193248")) {
                    iSurgeon3.surgeon$dispatch("-1081193248", new Object[]{this, countryItem});
                } else {
                    i.f(countryItem, "item");
                    EUUSNSSkuProvider.G(this.this$0, countryItem.id);
                }
            }
        });
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        i.e(supportFragmentManager, "act.supportFragmentManager");
        aISkuCountrySizeTypeFragmentA.I2(appCompatActivity, supportFragmentManager);
        try {
            j50.a.f(eUUSNSSkuProvider.h, "Page_Detail_BDG_SizeSwitch_Click", "SizeSwitch", null, null, 28);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void D(LinearLayout linearLayout, Context context, c60.e.b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467637710")) {
            iSurgeon.surgeon$dispatch("467637710", new Object[]{linearLayout, context, bVar, view});
            return;
        }
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(context).z(bVar.d())));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static final Map E(EUUSNSSkuProvider eUUSNSSkuProvider) {
        eUUSNSSkuProvider.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1926074547") ? (Map) iSurgeon.surgeon$dispatch("1926074547", new Object[]{eUUSNSSkuProvider}) : j50.a.g.a(eUUSNSSkuProvider.t());
    }

    public static final void F(EUUSNSSkuProvider eUUSNSSkuProvider, Context context, String str) {
        String string;
        eUUSNSSkuProvider.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906071017")) {
            iSurgeon.surgeon$dispatch("-1906071017", new Object[]{eUUSNSSkuProvider, context, str});
            return;
        }
        JSONObject jSONObjectW2 = eUUSNSSkuProvider.t().W2();
        if (jSONObjectW2 == null || !i.a(jSONObjectW2.getString("skuPropertyId"), str) || (string = jSONObjectW2.getString("actionTarget")) == null || string.length() == 0) {
            return;
        }
        try {
            j50.a.f(eUUSNSSkuProvider.h, "BDG_SizeSku_SizeCross_Click", "sku", "SizeCross", null, 24);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(context).z(string)));
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
        String string2 = jSONObjectW2.getString("toast");
        if (string2 == null || string2.length() == 0) {
            return;
        }
        ToastUtil.b(context, 0, string2);
    }

    public static final void G(final EUUSNSSkuProvider eUUSNSSkuProvider, final String str) {
        eUUSNSSkuProvider.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389484627")) {
            iSurgeon.surgeon$dispatch("1389484627", new Object[]{eUUSNSSkuProvider, str});
        } else {
            if (str == null) {
                return;
            }
            if (j61.a.b().k()) {
                f.d().k(new f70.d(str)).j(true).h(new b61.b() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.a
                    public final void onBusinessResult(BusinessResult businessResult) {
                        EUUSNSSkuProvider.B(this.a, str, businessResult);
                    }
                }, true).f().u();
            } else {
                eUUSNSSkuProvider.t().n4(str);
            }
        }
    }

    public final c60.e H(c60.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408303367")) {
            return (c60.e) iSurgeon.surgeon$dispatch("408303367", new Object[]{this, eVar});
        }
        JSONObject jSONObjectW2 = t().W2();
        if (jSONObjectW2 == null || !i.a(jSONObjectW2.getString("skuPropertyId"), eVar.j())) {
            return eVar;
        }
        String string = jSONObjectW2.getString("actionTarget");
        if (string != null && string.length() != 0) {
            try {
                j50.a.b(this.h, "Page_Detail_BDG_SizeSku_SizeCross_Exposure", "sku", "SizeCross", null, null, 24);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        String strJ = eVar.j();
        String string2 = jSONObjectW2.getString("skuPropertyName");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        return c60.e.a(eVar, y.W(eVar.f(), new c60.f(InitSecurityBridge.BLANK_STRING, strJ, string2, null, null, null, false, null, null, string, jSONObjectW2.getString("toast"), 8184)), 16379);
    }

    public final View I(Context context, String str, List<c60.e.a> list) {
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502636674")) {
            return (View) iSurgeon.surgeon$dispatch("502636674", new Object[]{this, context, str, list});
        }
        float f = context.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight((int) (38 * f));
        int i = (int) (8 * f);
        linearLayout.setPadding(i, i, i, i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F0F3F7"));
        gradientDrawable.setCornerRadius(2 * f);
        linearLayout.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (10 * f);
        linearLayout.setLayoutParams(layoutParams);
        if (str != null && str.length() != 0) {
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setGravity(8388627);
            textView.setTextColor(Color.parseColor("#606472"));
            textView.setTextSize(10.0f);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        TextView textView2 = new TextView(context);
        textView2.setGravity(8388627);
        textView2.setTextColor(Color.parseColor("#191919"));
        textView2.setTextSize(10.0f);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2100483560")) {
            charSequence = (Spannable) iSurgeon2.surgeon$dispatch("-2100483560", new Object[]{this, list});
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (c60.e.a aVar : list) {
                spannableStringBuilder.append((CharSequence) (aVar.a() + ":  "));
                String strB = aVar.b();
                if (strB != null) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) strB);
                    spannableStringBuilder.setSpan(new StyleSpan(0), length, strB.length() + length, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#191919")), length, strB.length() + length, 33);
                }
                spannableStringBuilder.append((CharSequence) "    ");
            }
            charSequence = spannableStringBuilder;
        }
        textView2.setText(charSequence);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    public final void J(SkuPropertyRowView skuPropertyRowView, c60.e eVar) {
        Object next;
        List<c60.e.a> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "477065415")) {
            iSurgeon.surgeon$dispatch("477065415", new Object[]{this, skuPropertyRowView, eVar});
            return;
        }
        List<c60.e.a> listG = eVar.g();
        List<c60.e.a> list2 = listG;
        if (list2 != null && !list2.isEmpty()) {
            Context context = skuPropertyRowView.getContext();
            i.e(context, "rowView.context");
            skuPropertyRowView.setExtraView(I(context, null, listG));
            return;
        }
        boolean zN = eVar.n();
        Iterator<T> it = eVar.f().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((c60.f) next).o());
        c60.f fVar = (c60.f) next;
        List<c60.e.a> listJ = fVar != null ? fVar.j() : null;
        if (!zN || fVar == null || (list = listJ) == null || list.isEmpty()) {
            skuPropertyRowView.setExtraView(null);
            return;
        }
        Context context2 = skuPropertyRowView.getContext();
        i.e(context2, "rowView.context");
        skuPropertyRowView.setExtraView(I(context2, eVar.i(), listJ));
    }

    public final void K(SkuPropertyRowView skuPropertyRowView, final c60.e eVar, int i) {
        Object next;
        View view;
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136648881")) {
            iSurgeon.surgeon$dispatch("1136648881", new Object[]{this, skuPropertyRowView, eVar, Integer.valueOf(i)});
            return;
        }
        ViewGroup titleContainer = skuPropertyRowView.getTitleContainer();
        LinearLayout linearLayout = titleContainer instanceof LinearLayout ? (LinearLayout) titleContainer : null;
        if (linearLayout == null) {
            return;
        }
        final Context context = linearLayout.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        linearLayout.removeAllViews();
        linearLayout.setVisibility(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, 0, 0, (int) (8 * f));
        TextView textView = new TextView(context);
        String strK = eVar.k();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strK == null) {
            strK = InitSecurityBridge.BLANK_STRING;
        }
        textView.setText(strK);
        textView.setTextColor(Color.parseColor("#191919"));
        textView.setTextSize(14.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setMaxLines(1);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        JSONArray jSONArrayB = eVar.b();
        boolean z = (jSONArrayB == null || jSONArrayB.isEmpty()) ? false : true;
        Iterator<T> it = eVar.f().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((c60.f) next).o());
        c60.f fVar = (c60.f) next;
        boolean z2 = (fVar == null || z) ? false : true;
        if (z) {
            AEIconFontView aEIconFontView = new AEIconFontView(context);
            aEIconFontView.setText(context.getString(2131888414));
            aEIconFontView.setTextColor(Color.parseColor("#191919"));
            aEIconFontView.setTextSize(20.0f);
            aEIconFontView.setGravity(17);
            aEIconFontView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EUUSNSSkuProvider.C(this.a, context, eVar, view2);
                }
            });
            int i3 = (int) (20 * f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            layoutParams.leftMargin = (int) (4 * f);
            l lVar = l.a;
            linearLayout.addView((View) aEIconFontView, (ViewGroup.LayoutParams) layoutParams);
            try {
                j50.a.b(this.h, "Page_Detail_BDG_SizeSwitch_Exposure", "SizeSwitch", null, null, null, 28);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        if (z2) {
            TextView textView2 = new TextView(context);
            StringBuilder sb = new StringBuilder(": ");
            String strI = fVar != null ? fVar.i() : null;
            if (strI == null) {
                strI = InitSecurityBridge.BLANK_STRING;
            }
            sb.append(strI);
            textView2.setText(sb.toString());
            textView2.setTextColor(Color.parseColor("#191919"));
            textView2.setTextSize(14.0f);
            textView2.setTypeface(textView2.getTypeface(), 1);
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
            layoutParams2.weight = 1.0f;
            l lVar2 = l.a;
            linearLayout.addView(textView2, layoutParams2);
        } else {
            View view2 = new View(context);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 1);
            layoutParams3.weight = 1.0f;
            l lVar3 = l.a;
            linearLayout.addView(view2, layoutParams3);
        }
        final c60.e.b bVarH = eVar.h();
        if (bVarH == null || !eVar.n()) {
            if (i == 0) {
                AEIconFontView aEIconFontView2 = new AEIconFontView(context);
                n50.a.a.a(context, aEIconFontView2);
                aEIconFontView2.setTextColor(Color.parseColor("#191919"));
                aEIconFontView2.setTextSize(16.0f);
                aEIconFontView2.setGravity(16);
                int i4 = (int) (16 * f);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i4, i4);
                layoutParams4.leftMargin = (int) (4 * f);
                linearLayout.addView((View) aEIconFontView2, (ViewGroup.LayoutParams) layoutParams4);
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "430422030")) {
            view = (View) iSurgeon2.surgeon$dispatch("430422030", new Object[]{this, context, bVarH});
        } else {
            float f2 = context.getResources().getDisplayMetrics().density;
            final LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    switch (i2) {
                        case 0:
                            EUUSNSSkuProvider.D((LinearLayout) linearLayout2, (Context) context, (c60.e.b) bVarH, view3);
                            break;
                        default:
                            AEGProductItemListVH.create.1.X((com.aliexpress.module.placeorder.biz.components_v2.product_item_list.galaxy.c) linearLayout2, (ProductItemListViewModel) context, view3, (AEGProductItemListVH.create.1) bVarH);
                            break;
                    }
                }
            });
            String strB = bVarH.b();
            if (strB == null || strB.length() == 0) {
                AEIconFontView aEIconFontView3 = new AEIconFontView(context);
                aEIconFontView3.setText(context.getString(2131888341));
                aEIconFontView3.setTextColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
                aEIconFontView3.setTextSize(16.0f);
                aEIconFontView3.setGravity(17);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams5.rightMargin = (int) (5 * f2);
                linearLayout2.addView((View) aEIconFontView3, (ViewGroup.LayoutParams) layoutParams5);
            } else {
                View remoteImageView = new RemoteImageView(context);
                remoteImageView.load(bVarH.b());
                int i5 = (int) (18 * f2);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i5, i5);
                layoutParams6.rightMargin = (int) (5 * f2);
                linearLayout2.addView(remoteImageView, layoutParams6);
            }
            TextView textView3 = new TextView(context);
            String strC = bVarH.c();
            if (strC != null) {
                str = strC;
            }
            textView3.setText(str);
            textView3.setTextColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
            textView3.setTextSize(10.0f);
            textView3.setMaxLines(1);
            linearLayout2.addView(textView3);
            view = linearLayout2;
        }
        linearLayout.addView(view);
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    @NotNull
    public final Map<String, SkuPropertyRowView> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-667406184") ? (Map) iSurgeon.surgeon$dispatch("-667406184", new Object[]{this}) : i0.q(this.f);
    }

    @Override // p60.c
    @NotNull
    public final List<c60.e> h(@NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894730335")) {
            return (List) iSurgeon.surgeon$dispatch("894730335", new Object[]{this, list});
        }
        i.f(list, "allProperties");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((c60.e) obj).e()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p60.c
    public final void i(@NotNull View view, @NotNull List<c60.e> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147929709")) {
            iSurgeon.surgeon$dispatch("-1147929709", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        ArrayList arrayList = this.e;
        arrayList.clear();
        LinkedHashMap linkedHashMap = this.f;
        linkedHashMap.clear();
        final Context context = linearLayout.getContext();
        final float f = context.getResources().getDisplayMetrics().density;
        for (c60.e eVar : list) {
            int i2 = i + 1;
            SkuPropertyRowView skuPropertyRowView = new SkuPropertyRowView(context, null, 2, null);
            skuPropertyRowView.setImageItemConfig(new kv1.l<SkuImageItemView, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider$onRenderContent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SkuImageItemView) obj);
                    return l.a;
                }

                public final void invoke(@NotNull SkuImageItemView skuImageItemView) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "34569265")) {
                        iSurgeon2.surgeon$dispatch("34569265", new Object[]{this, skuImageItemView});
                        return;
                    }
                    i.f(skuImageItemView, "it");
                    skuImageItemView.setImageWidth((int) (45 * f));
                    skuImageItemView.setImageHeight((int) (60 * f));
                    skuImageItemView.setCornerRadius(3 * f);
                    skuImageItemView.setUseSimpleSelectedBorder(true);
                }
            });
            skuPropertyRowView.setTextItemConfig(new kv1.l<SkuTextItemView, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider$onRenderContent$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SkuTextItemView) obj);
                    return l.a;
                }

                public final void invoke(@NotNull SkuTextItemView skuTextItemView) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1172522648")) {
                        iSurgeon2.surgeon$dispatch("-1172522648", new Object[]{this, skuTextItemView});
                        return;
                    }
                    i.f(skuTextItemView, "it");
                    skuTextItemView.setItemMinWidth((int) (52 * f));
                    skuTextItemView.setItemMinHeight((int) (34 * f));
                }
            });
            skuPropertyRowView.setOnValueClickListener(new p<String, String, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider$onRenderContent$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (String) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull String str, @NotNull String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "715342563")) {
                        iSurgeon2.surgeon$dispatch("715342563", new Object[]{this, str, str2});
                        return;
                    }
                    i.f(str, "propertyId");
                    i.f(str2, "valueId");
                    if (str2.length() != 0) {
                        this.this$0.A(str, str2);
                        this.this$0.t().H3(str, str2, AdjustTriggerType.ChangeSku);
                    } else {
                        EUUSNSSkuProvider eUUSNSSkuProvider = this.this$0;
                        Context context2 = context;
                        i.e(context2, "context");
                        EUUSNSSkuProvider.F(eUUSNSSkuProvider, context2, str);
                    }
                }
            });
            K(skuPropertyRowView, eVar, i);
            skuPropertyRowView.setData(H(eVar));
            J(skuPropertyRowView, eVar);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (i > 0) {
                layoutParams.topMargin = (int) (16 * f);
            }
            linearLayout.addView(skuPropertyRowView, layoutParams);
            arrayList.add(skuPropertyRowView);
            linkedHashMap.put(eVar.j(), skuPropertyRowView);
            i = i2;
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void j(@NotNull View view, @NotNull List<c60.e> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366540138")) {
            iSurgeon.surgeon$dispatch("1366540138", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        for (SkuPropertyRowView skuPropertyRowView : this.e) {
            int i2 = i + 1;
            if (i < list.size()) {
                K(skuPropertyRowView, list.get(i), i);
                skuPropertyRowView.refresh(H(list.get(i)));
                J(skuPropertyRowView, list.get(i));
            }
            i = i2;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider
    @NotNull
    public final View x(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436097586")) {
            return (View) iSurgeon.surgeon$dispatch("1436097586", new Object[]{this, viewGroup});
        }
        Context context = viewGroup.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int i = (int) (12 * f);
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addOnAttachStateChangeListener(new a());
        z(linearLayout, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNSSkuProvider$onCreateContentView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m753invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m753invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1871360433")) {
                    iSurgeon2.surgeon$dispatch("1871360433", new Object[]{this});
                } else {
                    this.this$0.y();
                }
            }
        });
        this.d = linearLayout;
        return linearLayout;
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94609267")) {
            iSurgeon.surgeon$dispatch("-94609267", new Object[]{this});
            return;
        }
        super.y();
        try {
            ke.i.E("Page_Detail", "Page_Detail_Button-topskubtn_more_Click", "a1z65.detail.topsku.morebtn", (Map) null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
