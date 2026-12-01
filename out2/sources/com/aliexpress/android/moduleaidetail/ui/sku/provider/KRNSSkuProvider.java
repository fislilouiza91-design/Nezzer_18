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
import c60.f;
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
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class KRNSSkuProvider extends BaseSkuProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Companion j = new Companion();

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
    public final d i;

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a(@NotNull AIProductDetailViewModel aIProductDetailViewModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-881650191")) {
                return (Map) iSurgeon.surgeon$dispatch("-881650191", new Object[]{this, aIProductDetailViewModel});
            }
            i.f(aIProductDetailViewModel, "viewModel");
            return j50.a.g.a(aIProductDetailViewModel);
        }

        @NotNull
        public final l<SkuImageItemView, kotlin.l> b(final float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1284004804") ? (l) iSurgeon.surgeon$dispatch("1284004804", new Object[]{this, Float.valueOf(f)}) : new l<SkuImageItemView, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$Companion$buildImageConfig$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SkuImageItemView) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull SkuImageItemView skuImageItemView) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "174292137")) {
                        iSurgeon2.surgeon$dispatch("174292137", new Object[]{this, skuImageItemView});
                        return;
                    }
                    i.f(skuImageItemView, "it");
                    skuImageItemView.setImageWidth((int) (45 * f));
                    skuImageItemView.setImageHeight((int) (60 * f));
                    skuImageItemView.setCornerRadius(8 * f);
                    skuImageItemView.setUseSimpleSelectedBorder(true);
                }
            };
        }

        @NotNull
        public final l<SkuTextItemView, kotlin.l> c(final float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1391952014") ? (l) iSurgeon.surgeon$dispatch("-1391952014", new Object[]{this, Float.valueOf(f)}) : new l<SkuTextItemView, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$Companion$buildTextConfig$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SkuTextItemView) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull SkuTextItemView skuTextItemView) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1626952401")) {
                        iSurgeon2.surgeon$dispatch("-1626952401", new Object[]{this, skuTextItemView});
                        return;
                    }
                    i.f(skuTextItemView, "it");
                    skuTextItemView.setItemMinWidth((int) (52 * f));
                    skuTextItemView.setItemMinHeight((int) (34 * f));
                }
            };
        }

        @NotNull
        public final a d(@NotNull c60.e eVar) {
            Object next;
            List<c60.e.a> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1428374934")) {
                return (a) iSurgeon.surgeon$dispatch("1428374934", new Object[]{this, eVar});
            }
            i.f(eVar, "property");
            List<c60.e.a> listG = eVar.g();
            List<c60.e.a> list2 = listG;
            if (list2 != null && !list2.isEmpty()) {
                return new a.c(listG);
            }
            boolean zN = eVar.n();
            Iterator<T> it = eVar.f().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((f) next).o());
            f fVar = (f) next;
            List<c60.e.a> listJ = fVar != null ? fVar.j() : null;
            return (!zN || fVar == null || (list = listJ) == null || list.isEmpty()) ? a.C0066a.a : new a.b(eVar.i(), listJ);
        }

        @NotNull
        public final UpdateAction e(@Nullable String str, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1559154818")) {
                return (UpdateAction) iSurgeon.surgeon$dispatch("-1559154818", new Object[]{this, str, Boolean.valueOf(z)});
            }
            if (str == null) {
                return UpdateAction.NoOp;
            }
            return z ? UpdateAction.NetworkThenRefresh : UpdateAction.DirectRefresh;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/sku/provider/KRNSSkuProvider$UpdateAction;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "NoOp", "DirectRefresh", "NetworkThenRefresh", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum UpdateAction {
        NoOp,
        DirectRefresh,
        NetworkThenRefresh
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$a$a, reason: collision with other inner class name */
        public static final class C0066a extends a {

            @NotNull
            public static final C0066a a = new C0066a();
        }

        public static final class b extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String a;

            @NotNull
            public final List<c60.e.a> b;

            public b(@Nullable String str, @NotNull List<c60.e.a> list) {
                i.f(list, "chartInfo");
                this.a = str;
                this.b = list;
            }

            @NotNull
            public final List<c60.e.a> a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-12031942") ? (List) iSurgeon.surgeon$dispatch("-12031942", new Object[]{this}) : this.b;
            }

            @Nullable
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-749933953") ? (String) iSurgeon.surgeon$dispatch("-749933953", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-811796892")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-811796892", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return i.a(this.a, bVar.a) && i.a(this.b, bVar.b);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1913270811")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("1913270811", new Object[]{this})).intValue();
                }
                String str = this.a;
                return this.b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1715776329")) {
                    return (String) iSurgeon.surgeon$dispatch("1715776329", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("Valid(title=");
                sb.append(this.a);
                sb.append(", chartInfo=");
                return d20.c.a(sb, this.b, ')');
            }
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final List<c60.e.a> a;

            public c(@NotNull List<c60.e.a> list) {
                i.f(list, "chartInfo");
                this.a = list;
            }

            @NotNull
            public final List<c60.e.a> a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "854088082") ? (List) iSurgeon.surgeon$dispatch("854088082", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-668318708")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-668318708", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-671625277") ? ((Integer) iSurgeon.surgeon$dispatch("-671625277", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1868632737") ? (String) iSurgeon.surgeon$dispatch("1868632737", new Object[]{this}) : d20.c.a(new StringBuilder("Wigs(chartInfo="), this.a, ')');
            }
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UpdateAction.values().length];
            iArr[UpdateAction.NoOp.ordinal()] = 1;
            iArr[UpdateAction.DirectRefresh.ordinal()] = 2;
            iArr[UpdateAction.NetworkThenRefresh.ordinal()] = 3;
            a = iArr;
        }
    }

    public static final class c implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1185769566")) {
                iSurgeon.surgeon$dispatch("-1185769566", new Object[]{this, view});
                return;
            }
            i.f(view, "v");
            KRNSSkuProvider kRNSSkuProvider = KRNSSkuProvider.this;
            if (kRNSSkuProvider.g) {
                return;
            }
            kRNSSkuProvider.g = true;
            z0.d.c().a(kRNSSkuProvider.i);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1234715745")) {
                iSurgeon.surgeon$dispatch("-1234715745", new Object[]{this, view});
                return;
            }
            i.f(view, "v");
            KRNSSkuProvider kRNSSkuProvider = KRNSSkuProvider.this;
            if (kRNSSkuProvider.g) {
                kRNSSkuProvider.g = false;
                z0.d.c().f(kRNSSkuProvider.i);
            }
        }
    }

    public static final class d implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Nullable
        public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "895964000")) {
                return (z0.c) iSurgeon.surgeon$dispatch("895964000", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i == 3005) {
                KRNSSkuProvider kRNSSkuProvider = KRNSSkuProvider.this;
                try {
                    Object objP = o.p(0, objArr);
                    JSONObject object = JSON.parseObject(objP instanceof String ? (String) objP : null);
                    String string = object.getString("event");
                    JSONObject jSONObject = object.getJSONObject("param");
                    String string2 = jSONObject != null ? jSONObject.getString("countryCode") : null;
                    if (i.a(string, "AESizeChartUpdateData") && string2 != null && string2.length() != 0) {
                        KRNSSkuProvider.E(kRNSSkuProvider, string2);
                    }
                    Result.constructor-impl(kotlin.l.a);
                    return null;
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KRNSSkuProvider(@NotNull final AIProductDetailViewModel aIProductDetailViewModel, @Nullable j50.a aVar) {
        super(aIProductDetailViewModel, aVar);
        i.f(aIProductDetailViewModel, "detailViewModel");
        this.e = new ArrayList();
        this.f = new LinkedHashMap();
        this.h = new j50.a(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$detailTracker$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1105872900") ? (Map) iSurgeon.surgeon$dispatch("-1105872900", new Object[]{this}) : KRNSSkuProvider.j.a(aIProductDetailViewModel);
            }
        });
        this.i = new d();
    }

    public static void B(final KRNSSkuProvider kRNSSkuProvider, Context context, c60.e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072404578")) {
            iSurgeon.surgeon$dispatch("-2072404578", new Object[]{kRNSSkuProvider, context, eVar, view});
            return;
        }
        i.f(kRNSSkuProvider, "this$0");
        i.f(eVar, "$property");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-252133482")) {
            iSurgeon2.surgeon$dispatch("-252133482", new Object[]{kRNSSkuProvider, context, eVar});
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
        aISkuCountrySizeTypeFragmentA.H2(new l<ProductDetail.CountryItem, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$popCountryList$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ProductDetail.CountryItem) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull ProductDetail.CountryItem countryItem) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-106965849")) {
                    iSurgeon3.surgeon$dispatch("-106965849", new Object[]{this, countryItem});
                } else {
                    i.f(countryItem, "item");
                    KRNSSkuProvider.E(this.this$0, countryItem.id);
                }
            }
        });
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        i.e(supportFragmentManager, "act.supportFragmentManager");
        aISkuCountrySizeTypeFragmentA.I2(appCompatActivity, supportFragmentManager);
        try {
            j50.a.f(kRNSSkuProvider.h, "Page_Detail_BDG_SizeSwitch_Click", "SizeSwitch", null, null, 28);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void C(LinearLayout linearLayout, Context context, c60.e.b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2108010931")) {
            iSurgeon.surgeon$dispatch("2108010931", new Object[]{linearLayout, context, bVar, view});
            return;
        }
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(context).z(bVar.d())));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void D(KRNSSkuProvider kRNSSkuProvider, String str, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252655842")) {
            iSurgeon.surgeon$dispatch("1252655842", new Object[]{kRNSSkuProvider, str, businessResult});
            return;
        }
        i.f(kRNSSkuProvider, "this$0");
        i.f(str, "$safeId");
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
                kRNSSkuProvider.t().n4(str);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static final void E(final KRNSSkuProvider kRNSSkuProvider, final String str) {
        kRNSSkuProvider.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "725397804")) {
            iSurgeon.surgeon$dispatch("725397804", new Object[]{kRNSSkuProvider, str});
            return;
        }
        int i = b.a[j.e(str, j61.a.b().k()).ordinal()];
        if (i == 2) {
            AIProductDetailViewModel aIProductDetailViewModelT = kRNSSkuProvider.t();
            i.c(str);
            aIProductDetailViewModelT.n4(str);
        } else {
            if (i != 3) {
                return;
            }
            i.c(str);
            hc.f.d().k(new f70.d(str)).j(true).h(new b61.b() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.d
                public final void onBusinessResult(BusinessResult businessResult) {
                    KRNSSkuProvider.D(this.a, str, businessResult);
                }
            }, true).f().u();
        }
    }

    public final View F(Context context, String str, List<c60.e.a> list) {
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785835459")) {
            return (View) iSurgeon.surgeon$dispatch("-785835459", new Object[]{this, context, str, list});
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
        if (InstrumentAPI.support(iSurgeon2, "-1304128584")) {
            charSequence = (Spannable) iSurgeon2.surgeon$dispatch("-1304128584", new Object[]{this, list});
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

    public final void G(SkuPropertyRowView skuPropertyRowView, c60.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460164848")) {
            iSurgeon.surgeon$dispatch("1460164848", new Object[]{this, skuPropertyRowView, eVar});
            return;
        }
        a aVarD = j.d(eVar);
        if (aVarD instanceof a.c) {
            Context context = skuPropertyRowView.getContext();
            i.e(context, "rowView.context");
            skuPropertyRowView.setExtraView(F(context, null, ((a.c) aVarD).a()));
        } else if (!(aVarD instanceof a.b)) {
            if (i.a(aVarD, a.C0066a.a)) {
                skuPropertyRowView.setExtraView(null);
            }
        } else {
            Context context2 = skuPropertyRowView.getContext();
            i.e(context2, "rowView.context");
            a.b bVar = (a.b) aVarD;
            skuPropertyRowView.setExtraView(F(context2, bVar.b(), bVar.a()));
        }
    }

    public final void H(SkuPropertyRowView skuPropertyRowView, final c60.e eVar, int i) {
        Object next;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486274842")) {
            iSurgeon.surgeon$dispatch("1486274842", new Object[]{this, skuPropertyRowView, eVar, Integer.valueOf(i)});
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
        } while (!((f) next).o());
        f fVar = (f) next;
        boolean z2 = (fVar == null || z) ? false : true;
        if (z) {
            AEIconFontView aEIconFontView = new AEIconFontView(context);
            aEIconFontView.setText(context.getString(2131888414));
            aEIconFontView.setTextColor(Color.parseColor("#191919"));
            aEIconFontView.setTextSize(20.0f);
            aEIconFontView.setGravity(17);
            aEIconFontView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    KRNSSkuProvider.B(this.a, context, eVar, view2);
                }
            });
            int i2 = (int) (20 * f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
            layoutParams.leftMargin = (int) (4 * f);
            kotlin.l lVar = kotlin.l.a;
            linearLayout.addView((View) aEIconFontView, (ViewGroup.LayoutParams) layoutParams);
            try {
                j50.a.b(this.h, "Page_Detail_BDG_SizeSwitch_Exposure", "SizeSwitch", null, null, null, 28);
                Result.constructor-impl(kotlin.l.a);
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
            kotlin.l lVar2 = kotlin.l.a;
            linearLayout.addView(textView2, layoutParams2);
        } else {
            View view2 = new View(context);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 1);
            layoutParams3.weight = 1.0f;
            kotlin.l lVar3 = kotlin.l.a;
            linearLayout.addView(view2, layoutParams3);
        }
        c60.e.b bVarH = eVar.h();
        if (bVarH == null || !eVar.n()) {
            if (i == 0) {
                AEIconFontView aEIconFontView2 = new AEIconFontView(context);
                n50.a.a.a(context, aEIconFontView2);
                aEIconFontView2.setTextColor(Color.parseColor("#191919"));
                aEIconFontView2.setTextSize(16.0f);
                aEIconFontView2.setGravity(16);
                int i3 = (int) (16 * f);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i3, i3);
                layoutParams4.leftMargin = (int) (4 * f);
                linearLayout.addView((View) aEIconFontView2, (ViewGroup.LayoutParams) layoutParams4);
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1649129677")) {
            view = (View) iSurgeon2.surgeon$dispatch("-1649129677", new Object[]{this, context, bVarH});
        } else {
            float f2 = context.getResources().getDisplayMetrics().density;
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.e(linearLayout2, context, bVarH));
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
                int i4 = (int) (18 * f2);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i4, i4);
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
        return InstrumentAPI.support(iSurgeon, "-1858584801") ? (Map) iSurgeon.surgeon$dispatch("-1858584801", new Object[]{this}) : i0.q(this.f);
    }

    @Override // p60.c
    @NotNull
    public final List<c60.e> h(@NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864821082")) {
            return (List) iSurgeon.surgeon$dispatch("-1864821082", new Object[]{this, list});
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
        if (InstrumentAPI.support(iSurgeon, "-544210836")) {
            iSurgeon.surgeon$dispatch("-544210836", new Object[]{this, view, list});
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
        Context context = linearLayout.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        for (c60.e eVar : list) {
            int i2 = i + 1;
            SkuPropertyRowView skuPropertyRowView = new SkuPropertyRowView(context, null, 2, null);
            Companion companion = j;
            skuPropertyRowView.setImageItemConfig(companion.b(f));
            skuPropertyRowView.setTextItemConfig(companion.c(f));
            skuPropertyRowView.setOnValueClickListener(new p<String, String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$onRenderContent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str, @NotNull String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-659519298")) {
                        iSurgeon2.surgeon$dispatch("-659519298", new Object[]{this, str, str2});
                        return;
                    }
                    i.f(str, "propertyId");
                    i.f(str2, "valueId");
                    this.this$0.A(str, str2);
                    this.this$0.t().H3(str, str2, AdjustTriggerType.ChangeSku);
                }
            });
            H(skuPropertyRowView, eVar, i);
            skuPropertyRowView.setData(eVar);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (i > 0) {
                layoutParams.topMargin = (int) (16 * f);
            }
            linearLayout.addView(skuPropertyRowView, layoutParams);
            arrayList.add(skuPropertyRowView);
            linkedHashMap.put(eVar.j(), skuPropertyRowView);
            G(skuPropertyRowView, eVar);
            i = i2;
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void j(@NotNull View view, @NotNull List<c60.e> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393011279")) {
            iSurgeon.surgeon$dispatch("-1393011279", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        for (SkuPropertyRowView skuPropertyRowView : this.e) {
            int i2 = i + 1;
            if (i < list.size()) {
                H(skuPropertyRowView, list.get(i), i);
                skuPropertyRowView.refresh(list.get(i));
                G(skuPropertyRowView, list.get(i));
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
        if (InstrumentAPI.support(iSurgeon, "1749534137")) {
            return (View) iSurgeon.surgeon$dispatch("1749534137", new Object[]{this, viewGroup});
        }
        Context context = viewGroup.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int i = (int) (12 * f);
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addOnAttachStateChangeListener(new c());
        z(linearLayout, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.KRNSSkuProvider$onCreateContentView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m759invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m759invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-885924022")) {
                    iSurgeon2.surgeon$dispatch("-885924022", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "840042964")) {
            iSurgeon.surgeon$dispatch("840042964", new Object[]{this});
            return;
        }
        super.y();
        try {
            ke.i.E("Page_Detail", "Page_Detail_Button-topskubtn_more_Click", "a1z65.detail.topsku.morebtn", (Map) null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
