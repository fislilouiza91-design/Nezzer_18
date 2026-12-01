package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.google.android.flexbox.FlexboxLayout;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*BP\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001e\u0010\u001dJ;\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0016\u0010%\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010$0#\"\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizontal/AISkuSKUPropertyValuesView;", "Landroid/widget/RelativeLayout;", "Lm70/c;", "Lz0/b;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "selectChange", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", InitSecurityBridge.BLANK_STRING, "supportsNoStock", InitSecurityBridge.BLANK_STRING, "defaultCountry", "<init>", "(Landroid/content/Context;Lkv1/l;Lcom/aliexpress/android/moduleaisku/util/w;ZLjava/lang/String;)V", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "prop", "setTitle", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;)V", "skuProperty", "setData", "refresh", "onAttachedToWindow", "()V", "onDetachedFromWindow", InitSecurityBridge.BLANK_STRING, "id", "Lz0/a;", "ctx", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "obj", "Lz0/c;", "onEvent", "(ILz0/a;[Ljava/lang/Object;)Lz0/c;", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuSKUPropertyValuesView extends RelativeLayout implements m70.c, z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    public static String m;

    @Nullable
    public final w a;

    @Nullable
    public final String b;

    @Nullable
    public GalaxySKUProperty c;

    @NotNull
    public final TextView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final TextView f;

    @NotNull
    public final View g;

    @NotNull
    public final FlexboxLayout h;

    @NotNull
    public final TextView i;

    @NotNull
    public final TextView j;

    @NotNull
    public final m70.a k;
    public boolean l;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSKUPropertyValuesView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1033835612") ? (String) iSurgeon.surgeon$dispatch("1033835612", new Object[]{this}) : AISkuSKUPropertyValuesView.m;
        }

        public final void b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1519198106")) {
                iSurgeon.surgeon$dispatch("1519198106", new Object[]{this, str});
            } else {
                AISkuSKUPropertyValuesView.m = str;
            }
        }
    }

    public /* synthetic */ AISkuSKUPropertyValuesView(Context context, l lVar, w wVar, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, wVar, (i & 8) != 0 ? false : z, str);
    }

    public static void a(AISkuSKUPropertyValuesView aISkuSKUPropertyValuesView, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960580609")) {
            iSurgeon.surgeon$dispatch("-1960580609", new Object[]{aISkuSKUPropertyValuesView, galaxySKUProperty, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuSKUPropertyValuesView, "this$0");
        kotlin.jvm.internal.i.f(galaxySKUProperty, "$prop");
        w wVar = aISkuSKUPropertyValuesView.a;
        if (wVar != null) {
            w.c(wVar, "BDG_SKU_Size_Click", null, "size", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
        }
        Bundle bundle = new Bundle();
        GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
        bundle.putString(DialogData.ActionBtn.ACTION_URL, sizeInfo != null ? sizeInfo.url : null);
        Nav.d(view.getContext()).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
    }

    public static void b(AISkuSKUPropertyValuesView aISkuSKUPropertyValuesView, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810748322")) {
            iSurgeon.surgeon$dispatch("-810748322", new Object[]{aISkuSKUPropertyValuesView, galaxySKUProperty, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuSKUPropertyValuesView, "this$0");
        kotlin.jvm.internal.i.f(galaxySKUProperty, "$prop");
        aISkuSKUPropertyValuesView.g(galaxySKUProperty);
    }

    public static void c(BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539894407")) {
            iSurgeon.surgeon$dispatch("1539894407", new Object[]{businessResult});
            return;
        }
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
            kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("result") : null, "true");
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.isFailure-impl(obj);
    }

    public static void d(AISkuSKUPropertyValuesView aISkuSKUPropertyValuesView, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339083965")) {
            iSurgeon.surgeon$dispatch("339083965", new Object[]{aISkuSKUPropertyValuesView, galaxySKUProperty, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuSKUPropertyValuesView, "this$0");
        kotlin.jvm.internal.i.f(galaxySKUProperty, "$prop");
        aISkuSKUPropertyValuesView.g(galaxySKUProperty);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTitle(GalaxySKUProperty prop) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886138629")) {
            iSurgeon.surgeon$dispatch("-1886138629", new Object[]{this, prop});
            return;
        }
        String str2 = m;
        if (str2 == null) {
            str2 = this.b;
        }
        List<GalaxyProductDetail.GalaxyCountryItem> countryList = prop.getCountryList();
        GalaxyProductDetail.GalaxyCountryItem galaxyCountryItem = null;
        Object obj = null;
        if (countryList != null) {
            for (Object obj2 : countryList) {
                GalaxyProductDetail.GalaxyCountryItem galaxyCountryItem2 = (GalaxyProductDetail.GalaxyCountryItem) obj2;
                if (kotlin.jvm.internal.i.a(galaxyCountryItem2 != null ? galaxyCountryItem2.id : null, str2)) {
                    obj = obj2;
                    break;
                }
            }
            galaxyCountryItem = (GalaxyProductDetail.GalaxyCountryItem) obj;
        }
        TextView textView = this.d;
        if (galaxyCountryItem == null || (str = galaxyCountryItem.name) == null || str.length() == 0) {
            textView.setText(prop.getSkuPropertyName() + ": ");
            return;
        }
        textView.setText(prop.getSkuPropertyName() + '(' + galaxyCountryItem.name + ')');
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(GalaxySKUProperty galaxySKUProperty) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "219198306")) {
            iSurgeon.surgeon$dispatch("219198306", new Object[]{this, galaxySKUProperty});
            return;
        }
        List<GalaxySKUPropertyValue> propValues = galaxySKUProperty.getPropValues();
        m70.a aVar = this.k;
        aVar.w(propValues);
        int size = propValues.size();
        for (int i = 0; i < size; i++) {
            int itemViewType = aVar.getItemViewType(i);
            ViewGroup viewGroup = this.h;
            m70.b bVarOnCreateViewHolder = aVar.onCreateViewHolder(viewGroup, itemViewType);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView.getLayoutParams());
            layoutParams.setMargins(0, com.aliexpress.service.utils.a.a(getContext(), 10.0f), com.aliexpress.service.utils.a.a(getContext(), 10.0f), 0);
            viewGroup.addView(((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView, (ViewGroup.LayoutParams) layoutParams);
            ((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView.setTag(2131363078, bVarOnCreateViewHolder);
            ((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView.setTag(Integer.valueOf(i));
            aVar.onBindViewHolder(bVarOnCreateViewHolder, i);
        }
        for (Object obj : propValues) {
            if (((GalaxySKUPropertyValue) obj).isSelected()) {
                h(galaxySKUProperty, (GalaxySKUPropertyValue) obj);
            }
        }
        obj = null;
        h(galaxySKUProperty, (GalaxySKUPropertyValue) obj);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957574326")) {
            iSurgeon.surgeon$dispatch("1957574326", new Object[]{this});
        } else {
            if (this.l) {
                return;
            }
            this.l = true;
            z0.d.c().a(this);
        }
    }

    public final void g(final GalaxySKUProperty galaxySKUProperty) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065132904")) {
            iSurgeon.surgeon$dispatch("1065132904", new Object[]{this, galaxySKUProperty});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title", galaxySKUProperty.getSkuSizePanelTitle());
        jSONObject.put("cancelText", galaxySKUProperty.getSkuSizePanelButtonText());
        String defaultCountry = m;
        if (defaultCountry == null) {
            defaultCountry = galaxySKUProperty.getDefaultCountry();
        }
        jSONObject.put("defaultCountry", defaultCountry);
        jSONObject.put("countryList", galaxySKUProperty.getCountryList());
        AppCompatActivity context = getContext();
        kotlin.l lVar = null;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
        if (appCompatActivity != null && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null) {
            AISkuCountrySizeTypeFragment aISkuCountrySizeTypeFragmentA = AISkuCountrySizeTypeFragment.c.a(jSONObject);
            aISkuCountrySizeTypeFragmentA.H2(new l<ProductDetail.CountryItem, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSKUPropertyValuesView$popCountryList$1$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ProductDetail.CountryItem) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull ProductDetail.CountryItem countryItem) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "268569829")) {
                        iSurgeon2.surgeon$dispatch("268569829", new Object[]{this, countryItem});
                        return;
                    }
                    kotlin.jvm.internal.i.f(countryItem, "it");
                    AISkuSKUPropertyValuesView.INSTANCE.b(countryItem.id);
                    GalaxySKUProperty galaxySKUProperty2 = this.this$0.c;
                    if (galaxySKUProperty2 != null) {
                        AISkuSKUPropertyValuesView aISkuSKUPropertyValuesView = this.this$0;
                        aISkuSKUPropertyValuesView.h.removeAllViews();
                        aISkuSKUPropertyValuesView.e(galaxySKUProperty2);
                    }
                    this.this$0.i(countryItem.id);
                    this.this$0.setTitle(galaxySKUProperty);
                }
            });
            Context context2 = getContext();
            aISkuCountrySizeTypeFragmentA.I2(context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null, supportFragmentManager);
        }
        try {
            w wVar = this.a;
            if (wVar != null) {
                w.c(wVar, "Page_Detail_BDG_SizeSwitch_Click", "SizeSwitch", null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void h(GalaxySKUProperty galaxySKUProperty, GalaxySKUPropertyValue galaxySKUPropertyValue) {
        Spannable spannable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780120420")) {
            iSurgeon.surgeon$dispatch("-1780120420", new Object[]{this, galaxySKUProperty, galaxySKUPropertyValue});
            return;
        }
        TextView textView = this.j;
        if (galaxySKUPropertyValue == null || !galaxySKUProperty.hasValidSizeInfo() || !galaxySKUPropertyValue.isSelected()) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo = galaxySKUPropertyValue.getPropertySizeChartInfo();
        if (propertySizeChartInfo == null || propertySizeChartInfo.isEmpty()) {
            if (TextUtils.isEmpty(galaxySKUPropertyValue.getTip())) {
                textView.setVisibility(8);
                return;
            } else {
                textView.setText(galaxySKUPropertyValue.getTip());
                return;
            }
        }
        List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo2 = galaxySKUPropertyValue.getPropertySizeChartInfo();
        kotlin.jvm.internal.i.c(propertySizeChartInfo2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1053693750")) {
            spannable = (Spannable) iSurgeon2.surgeon$dispatch("-1053693750", new Object[]{this, propertySizeChartInfo2});
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (GalaxyProductDetail.GalaxySKUPropertySizeInfo galaxySKUPropertySizeInfo : propertySizeChartInfo2) {
                spannableStringBuilder.append((CharSequence) (galaxySKUPropertySizeInfo.name + ":  "));
                String str = galaxySKUPropertySizeInfo.value;
                if (str != null) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) galaxySKUPropertySizeInfo.value);
                    spannableStringBuilder.setSpan(new StyleSpan(1), length, str.length() + length, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR)), length, str.length() + length, 33);
                }
                spannableStringBuilder.append((CharSequence) "    ");
            }
            spannable = spannableStringBuilder;
        }
        textView.setText(spannable);
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598353311")) {
            iSurgeon.surgeon$dispatch("-1598353311", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            hc.f.d().k(new f70.d(str)).j(true).h(new c(), true).f().u();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    public final void j(final GalaxySKUProperty galaxySKUProperty) {
        Object next;
        List<GalaxyProductDetail.GalaxyCountryItem> countryList;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609366025")) {
            iSurgeon.surgeon$dispatch("-1609366025", new Object[]{this, galaxySKUProperty});
            return;
        }
        setTitle(galaxySKUProperty);
        TextView textView = this.d;
        textView.setVisibility(0);
        List<GalaxySKUPropertyValue> propValues = galaxySKUProperty.getPropValues();
        boolean z = propValues instanceof Collection;
        kotlin.l lVar = null;
        TextView textView2 = this.e;
        if (z && propValues.isEmpty()) {
            textView2.setVisibility(0);
            countryList = galaxySKUProperty.getCountryList();
            if (countryList != null) {
                textView2.setText(com.aidc.immortal.a.a.getResources().getString(2131890374));
            } else {
                textView2.setText(com.aidc.immortal.a.a.getResources().getString(2131890374));
            }
        } else {
            Iterator<T> it = propValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    textView2.setVisibility(0);
                    countryList = galaxySKUProperty.getCountryList();
                    if (countryList != null || countryList.isEmpty()) {
                        textView2.setText(com.aidc.immortal.a.a.getResources().getString(2131890374));
                    } else {
                        textView2.setText(InitSecurityBridge.BLANK_STRING);
                    }
                } else if (((GalaxySKUPropertyValue) it.next()).isSelected()) {
                    Iterator<T> it2 = galaxySKUProperty.getPropValues().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!((GalaxySKUPropertyValue) next).isSelected());
                    GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) next;
                    if (galaxySKUPropertyValue != null) {
                        List<GalaxyProductDetail.GalaxyCountryItem> countryList2 = galaxySKUProperty.getCountryList();
                        if (countryList2 == null || countryList2.isEmpty()) {
                            textView2.setVisibility(0);
                            textView2.setText(galaxySKUPropertyValue.getName());
                        } else {
                            textView2.setVisibility(8);
                        }
                    }
                }
            }
        }
        boolean zHasValidSizeInfo = galaxySKUProperty.hasValidSizeInfo();
        View view = this.g;
        if (zHasValidSizeInfo) {
            GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
            this.i.setText(sizeInfo != null ? sizeInfo.title : null);
            view.setVisibility(0);
            view.setOnClickListener(new d(this, galaxySKUProperty, 0));
        } else {
            view.setVisibility(8);
        }
        TextView textView3 = this.f;
        textView3.setVisibility(8);
        List<GalaxyProductDetail.GalaxyCountryItem> countryList3 = galaxySKUProperty.getCountryList();
        if (countryList3 == null || countryList3.isEmpty()) {
            return;
        }
        textView3.setVisibility(0);
        textView3.setOnClickListener(new be1.a(this, galaxySKUProperty, 1));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        AISkuSKUPropertyValuesView.d((AISkuSKUPropertyValuesView) this, (GalaxySKUProperty) galaxySKUProperty, view2);
                        break;
                    default:
                        xk0.a.G2((xk0.a) this, (String) galaxySKUProperty, view2);
                        break;
                }
            }
        });
        try {
            w wVar = this.a;
            if (wVar != null) {
                w.a(wVar, "Page_Detail_BDG_SizeSwitch_Exposure", "SizeSwitch", null, null, false, 60);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308048054")) {
            iSurgeon.surgeon$dispatch("308048054", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228115367")) {
            iSurgeon.surgeon$dispatch("-1228115367", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-184384165")) {
            iSurgeon2.surgeon$dispatch("-184384165", new Object[]{this});
        } else if (this.l) {
            this.l = false;
            z0.d.c().f(this);
        }
        m = null;
    }

    @Nullable
    public z0.c onEvent(int id, @Nullable z0.a ctx, @NotNull Object... obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293510701")) {
            return (z0.c) iSurgeon.surgeon$dispatch("-1293510701", new Object[]{this, Integer.valueOf(id), ctx, obj});
        }
        kotlin.jvm.internal.i.f(obj, "obj");
        if (id == 3005) {
            Object obj2 = obj[0];
            JSONObject object = JSON.parseObject(obj2 instanceof String ? (String) obj2 : null);
            String string = object.getString("event");
            JSONObject jSONObject = object.getJSONObject("param");
            String string2 = jSONObject != null ? jSONObject.getString("countryCode") : null;
            if (kotlin.jvm.internal.i.a(string, "AESizeChartUpdateData") && string2 != null && string2.length() != 0) {
                m = string2;
                GalaxySKUProperty galaxySKUProperty = this.c;
                if (galaxySKUProperty != null) {
                    this.h.removeAllViews();
                    e(galaxySKUProperty);
                }
                i(string2);
                GalaxySKUProperty galaxySKUProperty2 = this.c;
                if (galaxySKUProperty2 != null) {
                    setTitle(galaxySKUProperty2);
                }
            }
        }
        return null;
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
    @Override // m70.c
    public void refresh(@NotNull GalaxySKUProperty skuProperty) {
        Object obj;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959072638")) {
            iSurgeon.surgeon$dispatch("1959072638", new Object[]{this, skuProperty});
            return;
        }
        kotlin.jvm.internal.i.f(skuProperty, "skuProperty");
        List<GalaxySKUPropertyValue> propValues = skuProperty.getPropValues();
        m70.a aVar = this.k;
        aVar.w(propValues);
        FlexboxLayout flexboxLayout = this.h;
        int childCount = flexboxLayout.getChildCount();
        while (true) {
            obj = null;
            if (i >= childCount) {
                break;
            }
            Object tag = flexboxLayout.getChildAt(i).getTag(2131363078);
            m70.b bVar = tag instanceof m70.b ? (m70.b) tag : null;
            if (bVar != null) {
                aVar.onBindViewHolder(bVar, i);
            }
            i++;
        }
        j(skuProperty);
        for (Object obj2 : skuProperty.getPropValues()) {
            if (((GalaxySKUPropertyValue) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        h(skuProperty, (GalaxySKUPropertyValue) obj);
    }

    @Override // m70.c
    public void setData(@Nullable GalaxySKUProperty skuProperty) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875367375")) {
            iSurgeon.surgeon$dispatch("1875367375", new Object[]{this, skuProperty});
        } else if (skuProperty != null) {
            this.c = skuProperty;
            j(skuProperty);
            e(skuProperty);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuSKUPropertyValuesView(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @Nullable w wVar, boolean z, @Nullable String str) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(lVar, "selectChange");
        this.a = wVar;
        this.b = str;
        this.k = z ? new h(str, lVar) : new f(lVar);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(2131559080, (ViewGroup) this, true);
        setClipChildren(false);
        setClipToPadding(false);
        View viewFindViewById = findViewById(2131365570);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.property_group_title)");
        this.d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131367880);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_selected)");
        this.e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367064);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_arrow_up)");
        this.f = (TextView) viewFindViewById3;
        FlexboxLayout flexboxLayoutFindViewById = findViewById(2131362934);
        kotlin.jvm.internal.i.e(flexboxLayoutFindViewById, "findViewById(R.id.content_container)");
        this.h = flexboxLayoutFindViewById;
        View viewFindViewById4 = findViewById(2131366428);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.size_chat_container)");
        this.g = viewFindViewById4;
        View viewFindViewById5 = findViewById(2131367937);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.tv_size_info)");
        this.i = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367945);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.tv_sku_property_tips)");
        this.j = (TextView) viewFindViewById6;
        setLayoutTransition(new LayoutTransition());
        f();
    }
}
