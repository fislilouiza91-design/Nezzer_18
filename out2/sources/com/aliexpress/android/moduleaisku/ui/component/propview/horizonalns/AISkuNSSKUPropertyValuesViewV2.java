package com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns;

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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.painter.widget.ExtendedRemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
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
import com.aliexpress.w.counter.signup.WSignUpCounterRepository;
import hc.f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B^\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ;\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0016\u0010$\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010#0\"\"\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizonalns/AISkuNSSKUPropertyValuesViewV2;", "Landroid/widget/RelativeLayout;", "Lz0/b;", "Lm70/c;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "selectChange", InitSecurityBridge.BLANK_STRING, "asyncSku", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", "Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", "skuCustomParam", "<init>", "(Landroid/content/Context;Lkv1/l;Lkv1/l;Lcom/aliexpress/android/moduleaisku/util/w;Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;)V", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "skuProperty", "setData", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;)V", "src", "refresh", "onAttachedToWindow", "()V", "onDetachedFromWindow", InitSecurityBridge.BLANK_STRING, "id", "Lz0/a;", "ctx", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "obj", "Lz0/c;", "onEvent", "(ILz0/a;[Ljava/lang/Object;)Lz0/c;", "a", "Lkv1/l;", "getAsyncSku", "()Lkv1/l;", "b", "Lcom/aliexpress/android/moduleaisku/util/w;", "getSkuTracker", "()Lcom/aliexpress/android/moduleaisku/util/w;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuNSSKUPropertyValuesViewV2 extends RelativeLayout implements z0.b, m70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final l<String, kotlin.l> asyncSku;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final w skuTracker;

    @NotNull
    public final TextView c;

    @NotNull
    public final TextView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final View f;

    @NotNull
    public final RecyclerView g;

    @NotNull
    public final TextView h;

    @NotNull
    public final TextView i;

    @NotNull
    public final AEIconFontView j;

    @NotNull
    public final AppCompatTextView k;

    @NotNull
    public final ExtendedRemoteImageView l;
    public boolean m;

    @NotNull
    public final d n;

    public /* synthetic */ AISkuNSSKUPropertyValuesViewV2(Context context, l lVar, l lVar2, w wVar, AISkuCustomParam aISkuCustomParam, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, lVar2, (i & 8) != 0 ? null : wVar, (i & 16) != 0 ? null : aISkuCustomParam);
    }

    public static void a(AISkuNSSKUPropertyValuesViewV2 aISkuNSSKUPropertyValuesViewV2, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-411500669")) {
            iSurgeon.surgeon$dispatch("-411500669", new Object[]{aISkuNSSKUPropertyValuesViewV2, galaxySKUProperty, view});
        } else {
            aISkuNSSKUPropertyValuesViewV2.f(galaxySKUProperty);
        }
    }

    public static void b(AISkuNSSKUPropertyValuesViewV2 aISkuNSSKUPropertyValuesViewV2, String str, BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434450329")) {
            iSurgeon.surgeon$dispatch("-1434450329", new Object[]{aISkuNSSKUPropertyValuesViewV2, str, businessResult});
            return;
        }
        i.f(aISkuNSSKUPropertyValuesViewV2, "this$0");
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
                aISkuNSSKUPropertyValuesViewV2.asyncSku.invoke(str);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Result.isFailure-impl(obj);
    }

    public static void c(AISkuNSSKUPropertyValuesViewV2 aISkuNSSKUPropertyValuesViewV2, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575081854")) {
            iSurgeon.surgeon$dispatch("-1575081854", new Object[]{aISkuNSSKUPropertyValuesViewV2, galaxySKUProperty, view});
        } else {
            aISkuNSSKUPropertyValuesViewV2.f(galaxySKUProperty);
        }
    }

    public static void d(GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183898532")) {
            iSurgeon.surgeon$dispatch("183898532", new Object[]{galaxySKUProperty, view});
            return;
        }
        Bundle bundle = new Bundle();
        GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
        bundle.putString(DialogData.ActionBtn.ACTION_URL, sizeInfo != null ? sizeInfo.url : null);
        Nav.d(view.getContext()).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825538134")) {
            iSurgeon.surgeon$dispatch("-825538134", new Object[]{this});
        } else {
            if (this.m) {
                return;
            }
            this.m = true;
            z0.d.c().a(this);
        }
    }

    public final void f(GalaxySKUProperty galaxySKUProperty) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093923596")) {
            iSurgeon.surgeon$dispatch("-2093923596", new Object[]{this, galaxySKUProperty});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title", galaxySKUProperty.getSkuSizePanelTitle());
        jSONObject.put("cancelText", galaxySKUProperty.getSkuSizePanelButtonText());
        jSONObject.put("defaultCountry", galaxySKUProperty.getDefaultCountry());
        jSONObject.put("countryList", galaxySKUProperty.getCountryList());
        AppCompatActivity context = getContext();
        kotlin.l lVar = null;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? context : null;
        if (appCompatActivity != null && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null) {
            AISkuCountrySizeTypeFragment aISkuCountrySizeTypeFragmentA = AISkuCountrySizeTypeFragment.c.a(jSONObject);
            aISkuCountrySizeTypeFragmentA.H2(new l<ProductDetail.CountryItem, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.AISkuNSSKUPropertyValuesViewV2$popCountryList$1$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ProductDetail.CountryItem) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull ProductDetail.CountryItem countryItem) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1452551311")) {
                        iSurgeon2.surgeon$dispatch("-1452551311", new Object[]{this, countryItem});
                    } else {
                        i.f(countryItem, "it");
                        this.this$0.g(countryItem.id);
                    }
                }
            });
            Context context2 = getContext();
            aISkuCountrySizeTypeFragmentA.I2(context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null, supportFragmentManager);
        }
        try {
            w wVar = this.skuTracker;
            if (wVar != null) {
                w.c(wVar, "Page_Detail_BDG_SizeSwitch_Click", "SizeSwitch", null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void g(final String str) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195314859")) {
            iSurgeon.surgeon$dispatch("-195314859", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            if (j61.a.b().k()) {
                f.d().k(new f70.d(str)).j(true).h(new b61.b() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.b
                    public final void onBusinessResult(BusinessResult businessResult) {
                        switch (i) {
                            case 0:
                                AISkuNSSKUPropertyValuesViewV2.b((AISkuNSSKUPropertyValuesViewV2) this, (String) str, businessResult);
                                break;
                            default:
                                WSignUpCounterRepository.WSignUpCounterDatSource.g((l) this, (WSignUpCounterRepository.WSignUpCounterDatSource) str, businessResult);
                                break;
                        }
                    }
                }, true).f().u();
            } else {
                this.asyncSku.invoke(str);
            }
        }
    }

    @NotNull
    public final l<String, kotlin.l> getAsyncSku() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "900531969") ? (l) iSurgeon.surgeon$dispatch("900531969", new Object[]{this}) : this.asyncSku;
    }

    @Nullable
    public final w getSkuTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2046177385") ? (w) iSurgeon.surgeon$dispatch("2046177385", new Object[]{this}) : this.skuTracker;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819902890")) {
            iSurgeon.surgeon$dispatch("1819902890", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34564019")) {
            iSurgeon.surgeon$dispatch("-34564019", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1838998041")) {
            iSurgeon2.surgeon$dispatch("-1838998041", new Object[]{this});
        } else if (this.m) {
            this.m = false;
            z0.d.c().f(this);
        }
    }

    @Nullable
    public z0.c onEvent(int id, @Nullable z0.a ctx, @NotNull Object... obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025293217")) {
            return (z0.c) iSurgeon.surgeon$dispatch("-2025293217", new Object[]{this, Integer.valueOf(id), ctx, obj});
        }
        i.f(obj, "obj");
        if (id == 3005) {
            Object obj2 = obj[0];
            JSONObject object = JSON.parseObject(obj2 instanceof String ? (String) obj2 : null);
            String string = object.getString("event");
            JSONObject jSONObject = object.getJSONObject("param");
            String string2 = jSONObject != null ? jSONObject.getString("countryCode") : null;
            if (i.a(string, "AESizeChartUpdateData") && string2 != null && string2.length() != 0) {
                g(string2);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable] */
    @Override // m70.c
    @SuppressLint({"NotifyDataSetChanged"})
    public void refresh(@NotNull GalaxySKUProperty src) {
        Object next;
        List<GalaxyProductDetail.GalaxyCountryItem> countryList;
        kotlin.l lVar;
        List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo;
        ?? spannableStringBuilder;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656723826")) {
            iSurgeon.surgeon$dispatch("1656723826", new Object[]{this, src});
            return;
        }
        i.f(src, "src");
        final GalaxySKUProperty galaxySKUProperty = new GalaxySKUProperty(src.getSkuPropertyId(), src.getSkuPropertyName(), src.getPropValues(), src.getSizeInfo(), src.getShowTypeColor(), src.getHasSkuImage(), src.getDefaultCountry(), src.getCountryList(), src.getSkuSizePanelButtonText(), src.getSkuSizePanelTitle(), null, false, 3072, null);
        galaxySKUProperty.setNeedToDisplay(src.getNeedToDisplay());
        List<GalaxySKUPropertyValue> propValues = galaxySKUProperty.getPropValues();
        d dVar = this.n;
        dVar.w(propValues);
        dVar.notifyDataSetChanged();
        ISurgeon iSurgeon2 = $surgeonFlag;
        Object obj = null;
        if (InstrumentAPI.support(iSurgeon2, "-755869717")) {
            iSurgeon2.surgeon$dispatch("-755869717", new Object[]{this, galaxySKUProperty});
        } else {
            String skuPropertyName = galaxySKUProperty.getSkuPropertyName();
            TextView textView = this.c;
            textView.setText(skuPropertyName);
            textView.setVisibility(0);
            List<GalaxySKUPropertyValue> propValues2 = galaxySKUProperty.getPropValues();
            boolean z = propValues2 instanceof Collection;
            TextView textView2 = this.d;
            if (!z || !propValues2.isEmpty()) {
                Iterator it = propValues2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        textView2.setText(InitSecurityBridge.BLANK_STRING);
                        break;
                    }
                    if (((GalaxySKUPropertyValue) it.next()).isSelected()) {
                        Iterator it2 = galaxySKUProperty.getPropValues().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!((GalaxySKUPropertyValue) next).isSelected());
                        GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) next;
                        if (galaxySKUPropertyValue == null || ((countryList = galaxySKUProperty.getCountryList()) != null && !countryList.isEmpty())) {
                            break;
                            break;
                        }
                        textView2.setText(": " + galaxySKUPropertyValue.getName());
                        break;
                    }
                }
            } else {
                textView2.setText(InitSecurityBridge.BLANK_STRING);
                break;
            }
            textView2.setVisibility(0);
            boolean zHasValidSizeInfo = galaxySKUProperty.hasValidSizeInfo();
            View view = this.f;
            if (zHasValidSizeInfo) {
                GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
                this.h.setText(sizeInfo != null ? sizeInfo.title : null);
                view.setVisibility(0);
                view.setOnClickListener(new cm0.a(galaxySKUProperty, 2));
                GalaxyProductDetail.GalaxySizeInfo sizeInfo2 = galaxySKUProperty.getSizeInfo();
                boolean zIsEmpty = TextUtils.isEmpty(sizeInfo2 != null ? sizeInfo2.icon : null);
                AppCompatTextView appCompatTextView = this.k;
                ExtendedRemoteImageView extendedRemoteImageView = this.l;
                if (zIsEmpty) {
                    extendedRemoteImageView.setVisibility(8);
                    appCompatTextView.setVisibility(0);
                } else {
                    extendedRemoteImageView.setVisibility(0);
                    appCompatTextView.setVisibility(8);
                    GalaxyProductDetail.GalaxySizeInfo sizeInfo3 = galaxySKUProperty.getSizeInfo();
                    extendedRemoteImageView.load(sizeInfo3 != null ? sizeInfo3.icon : null);
                }
            } else {
                view.setVisibility(8);
            }
            TextView textView3 = this.e;
            textView3.setVisibility(8);
            List<GalaxyProductDetail.GalaxyCountryItem> countryList2 = galaxySKUProperty.getCountryList();
            if (countryList2 != null && !countryList2.isEmpty()) {
                textView3.setVisibility(0);
                textView3.setOnClickListener(new cm0.b(this, galaxySKUProperty, 1));
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AISkuNSSKUPropertyValuesViewV2.a(this.a, galaxySKUProperty, view2);
                    }
                });
                try {
                    w wVar = this.skuTracker;
                    if (wVar != null) {
                        w.a(wVar, "Page_Detail_BDG_SizeSwitch_Exposure", "SizeSwitch", null, null, false, 60);
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            this.j.setVisibility(8);
        }
        for (Object obj2 : galaxySKUProperty.getPropValues()) {
            if (((GalaxySKUPropertyValue) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        GalaxySKUPropertyValue galaxySKUPropertyValue2 = (GalaxySKUPropertyValue) obj;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-991394264")) {
            iSurgeon3.surgeon$dispatch("-991394264", new Object[]{this, galaxySKUProperty, galaxySKUPropertyValue2});
        } else {
            ?? r0 = this.i;
            if (galaxySKUPropertyValue2 == null || !galaxySKUProperty.hasValidSizeInfo() || !galaxySKUPropertyValue2.isSelected() || (propertySizeChartInfo = galaxySKUPropertyValue2.getPropertySizeChartInfo()) == null || propertySizeChartInfo.isEmpty()) {
                r0.setVisibility(8);
            } else {
                r0.setVisibility(0);
                List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo2 = galaxySKUPropertyValue2.getPropertySizeChartInfo();
                i.c(propertySizeChartInfo2);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-151691690")) {
                    spannableStringBuilder = (Spannable) iSurgeon4.surgeon$dispatch("-151691690", new Object[]{this, propertySizeChartInfo2});
                } else {
                    spannableStringBuilder = new SpannableStringBuilder();
                    for (GalaxyProductDetail.GalaxySKUPropertySizeInfo galaxySKUPropertySizeInfo : propertySizeChartInfo2) {
                        spannableStringBuilder.append(galaxySKUPropertySizeInfo.name + ":  ");
                        String str = galaxySKUPropertySizeInfo.value;
                        if (str != null) {
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append(galaxySKUPropertySizeInfo.value);
                            spannableStringBuilder.setSpan(new StyleSpan(0), length, str.length() + length, 33);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR)), length, str.length() + length, 33);
                        }
                        spannableStringBuilder.append("    ");
                    }
                }
                r0.setText(spannableStringBuilder);
            }
        }
        Iterator<GalaxySKUPropertyValue> it3 = galaxySKUProperty.getPropValues().iterator();
        while (true) {
            if (!it3.hasNext()) {
                i = -1;
                break;
            } else if (it3.next().isSelected()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.g.scrollToPosition(i);
        }
    }

    @Override // m70.c
    public void setData(@Nullable GalaxySKUProperty skuProperty) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573018563")) {
            iSurgeon.surgeon$dispatch("1573018563", new Object[]{this, skuProperty});
        } else if (skuProperty != null) {
            refresh(skuProperty);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuNSSKUPropertyValuesViewV2(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @NotNull l<? super String, kotlin.l> lVar2, @Nullable w wVar, @Nullable AISkuCustomParam aISkuCustomParam) {
        super(context);
        i.f(context, "context");
        i.f(lVar, "selectChange");
        i.f(lVar2, "asyncSku");
        this.asyncSku = lVar2;
        this.skuTracker = wVar;
        d dVar = new d(lVar, aISkuCustomParam);
        this.n = dVar;
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(2131559907, (ViewGroup) this, true);
        setClipChildren(false);
        setClipToPadding(false);
        View viewFindViewById = findViewById(2131367064);
        i.e(viewFindViewById, "findViewById(R.id.tv_arrow_up)");
        this.e = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365570);
        i.e(viewFindViewById2, "findViewById(R.id.property_group_title)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367880);
        i.e(viewFindViewById3, "findViewById(R.id.tv_selected)");
        this.d = (TextView) viewFindViewById3;
        RecyclerView recyclerViewFindViewById = findViewById(2131362934);
        i.e(recyclerViewFindViewById, "findViewById(R.id.content_container)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.g = recyclerView;
        View viewFindViewById4 = findViewById(2131366428);
        i.e(viewFindViewById4, "findViewById(R.id.size_chat_container)");
        this.f = viewFindViewById4;
        View viewFindViewById5 = findViewById(2131367937);
        i.e(viewFindViewById5, "findViewById(R.id.tv_size_info)");
        this.h = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367945);
        i.e(viewFindViewById6, "findViewById(R.id.tv_sku_property_tips)");
        this.i = (TextView) viewFindViewById6;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131364098);
        i.e(aEIconFontViewFindViewById, "findViewById(R.id.iv_arrow)");
        this.j = aEIconFontViewFindViewById;
        ExtendedRemoteImageView extendedRemoteImageViewFindViewById = findViewById(2131364311);
        i.e(extendedRemoteImageViewFindViewById, "findViewById(R.id.iv_nons_size_icon)");
        this.l = extendedRemoteImageViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131363848);
        i.e(appCompatTextViewFindViewById, "findViewById(R.id.ic_size_icon)");
        this.k = appCompatTextViewFindViewById;
        recyclerView.setAdapter(dVar);
        e();
    }
}
