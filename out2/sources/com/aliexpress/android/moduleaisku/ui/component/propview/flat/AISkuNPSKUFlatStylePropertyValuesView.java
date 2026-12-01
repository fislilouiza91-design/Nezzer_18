package com.aliexpress.android.moduleaisku.ui.component.propview.flat;

import aa0.b0;
import aa0.c0;
import aa0.d0;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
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
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.painter.widget.ExtendedRemoteImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.google.android.flexbox.FlexboxLayout;
import hc.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import kv1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B®\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012:\b\u0002\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015\u0012f\b\u0002\u0010\u001c\u001a`\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010'J)\u0010+\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010*\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000bH\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0014¢\u0006\u0004\b/\u0010.J;\u00107\u001a\u0004\u0018\u0001062\u0006\u00100\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u0001012\u0016\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010403\"\u0004\u0018\u000104H\u0016¢\u0006\u0004\b7\u00108R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/flat/AISkuNPSKUFlatStylePropertyValuesView;", "Landroid/widget/RelativeLayout;", "Lz0/b;", "Lm70/d;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "selectChange", InitSecurityBridge.BLANK_STRING, "asyncSku", "Lcom/aliexpress/android/moduleaisku/util/w;", "skuTracker", InitSecurityBridge.BLANK_STRING, "showBigImage", "showLongImage", "unfoldIcon", "Lkotlin/Function2;", "imgUrl", "jumpBigImageBrowserPage", "Lkotlin/Function4;", InitSecurityBridge.BLANK_STRING, "position", "selectPv", "jumpNewBigImageBrowserPage", "Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", "skuCustomParam", "Lcom/alibaba/fastjson/JSONObject;", "extraInfo", "<init>", "(Landroid/content/Context;Lkv1/l;Lkv1/l;Lcom/aliexpress/android/moduleaisku/util/w;ZZLjava/lang/String;Lkv1/p;Lkv1/r;Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "skuProperty", "index", "setData", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;I)V", "refresh", "cautionIcon", "cautionText", "refreshNonSelectTipsUi", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;Ljava/lang/String;Ljava/lang/String;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "id", "Lz0/a;", "ctx", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "obj", "Lz0/c;", "onEvent", "(ILz0/a;[Ljava/lang/Object;)Lz0/c;", "a", "Lkv1/l;", "getAsyncSku", "()Lkv1/l;", "b", "Lcom/aliexpress/android/moduleaisku/util/w;", "getSkuTracker", "()Lcom/aliexpress/android/moduleaisku/util/w;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuNPSKUFlatStylePropertyValuesView extends RelativeLayout implements z0.b, m70.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final l<String, kotlin.l> asyncSku;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final w skuTracker;

    @Nullable
    public final p<Context, String, kotlin.l> c;

    @Nullable
    public final r<Context, String, Integer, GalaxySKUPropertyValue, kotlin.l> d;

    @Nullable
    public final JSONObject e;

    @Nullable
    public GalaxySKUProperty f;

    @NotNull
    public final TextView g;

    @NotNull
    public final TextView h;

    @NotNull
    public final TextView i;

    @NotNull
    public final View j;

    @NotNull
    public final FlexboxLayout k;

    @NotNull
    public final TextView l;

    @NotNull
    public final TextView m;

    @NotNull
    public final AEIconFontView n;

    @NotNull
    public final AppCompatTextView o;

    @NotNull
    public final ExtendedRemoteImageView p;

    @NotNull
    public final RelativeLayout q;
    public boolean r;

    @NotNull
    public final TextView s;

    @NotNull
    public final LinearLayout t;

    @NotNull
    public final RemoteImageView u;

    @NotNull
    public final LinearLayout v;

    @NotNull
    public final AppCompatTextView w;

    @NotNull
    public final AISkuFlatStyleSkuItemAdapter x;

    public /* synthetic */ AISkuNPSKUFlatStylePropertyValuesView(Context context, l lVar, l lVar2, w wVar, boolean z, boolean z2, String str, p pVar, r rVar, AISkuCustomParam aISkuCustomParam, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, lVar2, (i & 8) != 0 ? null : wVar, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : str, (i & 128) != 0 ? null : pVar, (i & 256) != 0 ? null : rVar, (i & 512) != 0 ? null : aISkuCustomParam, (i & 1024) != 0 ? null : jSONObject);
    }

    public static void a(AISkuNPSKUFlatStylePropertyValuesView aISkuNPSKUFlatStylePropertyValuesView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190807584")) {
            iSurgeon.surgeon$dispatch("1190807584", new Object[]{aISkuNPSKUFlatStylePropertyValuesView});
            return;
        }
        FlexboxLayout flexboxLayout = aISkuNPSKUFlatStylePropertyValuesView.k;
        if ((flexboxLayout != null ? flexboxLayout.getContext() : null) instanceof Activity) {
            Context context = flexboxLayout != null ? flexboxLayout.getContext() : null;
            i.d(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isDestroyed()) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1243709456")) {
                iSurgeon2.surgeon$dispatch("1243709456", new Object[]{aISkuNPSKUFlatStylePropertyValuesView, flexboxLayout});
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(flexboxLayout, "translationX", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 25.0f, -25.0f, 25.0f, -25.0f, 15.0f, -15.0f, 6.0f, -6.0f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.start();
        }
    }

    public static void b(AISkuNPSKUFlatStylePropertyValuesView aISkuNPSKUFlatStylePropertyValuesView, String str, BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733519781")) {
            iSurgeon.surgeon$dispatch("733519781", new Object[]{aISkuNPSKUFlatStylePropertyValuesView, str, businessResult});
            return;
        }
        i.f(aISkuNPSKUFlatStylePropertyValuesView, "this$0");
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
                aISkuNPSKUFlatStylePropertyValuesView.asyncSku.invoke(str);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Result.isFailure-impl(obj);
    }

    public static void c(GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568472873")) {
            iSurgeon.surgeon$dispatch("568472873", new Object[]{galaxySKUProperty, view});
            return;
        }
        i.f(galaxySKUProperty, "$prop");
        Bundle bundle = new Bundle();
        GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
        bundle.putString(DialogData.ActionBtn.ACTION_URL, sizeInfo != null ? sizeInfo.url : null);
        Nav.d(view.getContext()).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
    }

    public static void d(AISkuNPSKUFlatStylePropertyValuesView aISkuNPSKUFlatStylePropertyValuesView, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306647493")) {
            iSurgeon.surgeon$dispatch("306647493", new Object[]{aISkuNPSKUFlatStylePropertyValuesView, galaxySKUProperty, view});
            return;
        }
        i.f(aISkuNPSKUFlatStylePropertyValuesView, "this$0");
        i.f(galaxySKUProperty, "$prop");
        aISkuNPSKUFlatStylePropertyValuesView.h(galaxySKUProperty);
    }

    public static void e(AISkuNPSKUFlatStylePropertyValuesView aISkuNPSKUFlatStylePropertyValuesView, GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856933692")) {
            iSurgeon.surgeon$dispatch("-856933692", new Object[]{aISkuNPSKUFlatStylePropertyValuesView, galaxySKUProperty, view});
            return;
        }
        i.f(aISkuNPSKUFlatStylePropertyValuesView, "this$0");
        i.f(galaxySKUProperty, "$prop");
        aISkuNPSKUFlatStylePropertyValuesView.h(galaxySKUProperty);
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
    public final void f(GalaxySKUProperty galaxySKUProperty) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601738661")) {
            iSurgeon.surgeon$dispatch("-601738661", new Object[]{this, galaxySKUProperty});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(galaxySKUProperty.getPropValues());
        JSONObject jSONObject5 = this.e;
        Object obj = null;
        if ((jSONObject5 != null ? jSONObject5.getJSONObject("navigateInfo") : null) != null) {
            String string = (jSONObject5 == null || (jSONObject4 = jSONObject5.getJSONObject("navigateInfo")) == null) ? null : jSONObject4.getString("skuPropertyId");
            if (i.a(string, galaxySKUProperty.getSkuPropertyId())) {
                EmptyList emptyList = EmptyList.INSTANCE;
                String string2 = (jSONObject5 == null || (jSONObject3 = jSONObject5.getJSONObject("navigateInfo")) == null) ? null : jSONObject3.getString("skuPropertyName");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                arrayList.add(new GalaxySKUPropertyValue(null, emptyList, null, string, InitSecurityBridge.BLANK_STRING, string2, null, null, false, null, null, null, false, null, null, null, (jSONObject5 == null || (jSONObject2 = jSONObject5.getJSONObject("navigateInfo")) == null) ? null : jSONObject2.getString("actionTarget"), (jSONObject5 == null || (jSONObject = jSONObject5.getJSONObject("navigateInfo")) == null) ? null : jSONObject.getString("toast"), 63489, null));
            }
        }
        AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter = this.x;
        aISkuFlatStyleSkuItemAdapter.w(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            int itemViewType = aISkuFlatStyleSkuItemAdapter.getItemViewType(i);
            ViewGroup viewGroup = this.k;
            m70.b bVarOnCreateViewHolder = aISkuFlatStyleSkuItemAdapter.onCreateViewHolder(viewGroup, itemViewType);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView.getLayoutParams());
            layoutParams.setMargins(0, com.aliexpress.service.utils.a.a(getContext(), 10.0f), com.aliexpress.service.utils.a.a(getContext(), 10.0f), 0);
            viewGroup.addView(((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView, (ViewGroup.LayoutParams) layoutParams);
            ((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView.setTag(2131363078, bVarOnCreateViewHolder);
            ((RecyclerView.ViewHolder) bVarOnCreateViewHolder).itemView.setTag(Integer.valueOf(i));
            aISkuFlatStyleSkuItemAdapter.onBindViewHolder(bVarOnCreateViewHolder, i);
        }
        for (Object obj2 : arrayList) {
            if (((GalaxySKUPropertyValue) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        i(galaxySKUProperty, (GalaxySKUPropertyValue) obj);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310241007")) {
            iSurgeon.surgeon$dispatch("1310241007", new Object[]{this});
        } else {
            if (this.r) {
                return;
            }
            this.r = true;
            z0.d.c().a(this);
        }
    }

    @NotNull
    public final l<String, kotlin.l> getAsyncSku() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-302371002") ? (l) iSurgeon.surgeon$dispatch("-302371002", new Object[]{this}) : this.asyncSku;
    }

    @Nullable
    public final w getSkuTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2008016466") ? (w) iSurgeon.surgeon$dispatch("-2008016466", new Object[]{this}) : this.skuTracker;
    }

    public final void h(GalaxySKUProperty galaxySKUProperty) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731387727")) {
            iSurgeon.surgeon$dispatch("1731387727", new Object[]{this, galaxySKUProperty});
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
            aISkuCountrySizeTypeFragmentA.H2(new l<ProductDetail.CountryItem, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUFlatStylePropertyValuesView$popCountryList$1$1$1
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
                    if (InstrumentAPI.support(iSurgeon2, "-1357512308")) {
                        iSurgeon2.surgeon$dispatch("-1357512308", new Object[]{this, countryItem});
                        return;
                    }
                    i.f(countryItem, "it");
                    GalaxySKUProperty galaxySKUProperty2 = this.this$0.f;
                    if (galaxySKUProperty2 != null) {
                        AISkuNPSKUFlatStylePropertyValuesView aISkuNPSKUFlatStylePropertyValuesView = this.this$0;
                        aISkuNPSKUFlatStylePropertyValuesView.k.removeAllViews();
                        aISkuNPSKUFlatStylePropertyValuesView.f(galaxySKUProperty2);
                    }
                    this.this$0.j(countryItem.id);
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

    public final void i(GalaxySKUProperty galaxySKUProperty, GalaxySKUPropertyValue galaxySKUPropertyValue) {
        List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo;
        Spannable spannable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661604099")) {
            iSurgeon.surgeon$dispatch("1661604099", new Object[]{this, galaxySKUProperty, galaxySKUPropertyValue});
            return;
        }
        LinearLayout linearLayout = this.t;
        TextView textView = this.m;
        if (galaxySKUPropertyValue == null || !galaxySKUProperty.hasValidSizeInfo() || !galaxySKUPropertyValue.isSelected() || (propertySizeChartInfo = galaxySKUPropertyValue.getPropertySizeChartInfo()) == null || propertySizeChartInfo.isEmpty()) {
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        String sizeTipTitle = galaxySKUProperty.getSizeTipTitle();
        TextView textView2 = this.s;
        if (sizeTipTitle == null || sizeTipTitle.length() <= 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(galaxySKUProperty.getSizeTipTitle());
            textView2.setVisibility(0);
        }
        textView.setVisibility(0);
        List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo2 = galaxySKUPropertyValue.getPropertySizeChartInfo();
        i.c(propertySizeChartInfo2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1813024305")) {
            spannable = (Spannable) iSurgeon2.surgeon$dispatch("1813024305", new Object[]{this, propertySizeChartInfo2});
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (GalaxyProductDetail.GalaxySKUPropertySizeInfo galaxySKUPropertySizeInfo : propertySizeChartInfo2) {
                spannableStringBuilder.append((CharSequence) (galaxySKUPropertySizeInfo.name + ":  "));
                String str = galaxySKUPropertySizeInfo.value;
                if (str != null) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) galaxySKUPropertySizeInfo.value);
                    spannableStringBuilder.setSpan(new StyleSpan(0), length, str.length() + length, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#191919")), length, str.length() + length, 33);
                }
                spannableStringBuilder.append((CharSequence) "    ");
            }
            spannable = spannableStringBuilder;
        }
        textView.setText(spannable);
    }

    public final void j(final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338243226")) {
            iSurgeon.surgeon$dispatch("1338243226", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            if (j61.a.b().k()) {
                f.d().k(new f70.d(str)).j(true).h(new b61.b() { // from class: com.aliexpress.android.moduleaisku.ui.component.propview.flat.d
                    public final void onBusinessResult(BusinessResult businessResult) {
                        AISkuNPSKUFlatStylePropertyValuesView.b(this.a, str, businessResult);
                    }
                }, true).f().u();
            } else {
                this.asyncSku.invoke(str);
            }
        }
    }

    public final void k(GalaxySKUProperty galaxySKUProperty, int i) {
        String str;
        Object next;
        List<GalaxyProductDetail.GalaxyCountryItem> countryList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970048019")) {
            iSurgeon.surgeon$dispatch("1970048019", new Object[]{this, galaxySKUProperty, Integer.valueOf(i)});
            return;
        }
        RelativeLayout relativeLayout = this.q;
        kotlin.l lVar = null;
        if (i == 0) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = com.aliexpress.service.utils.a.a(relativeLayout.getContext(), 16.0f);
            }
        }
        String skuPropertyName = galaxySKUProperty.getSkuPropertyName();
        if (skuPropertyName == null || skuPropertyName.length() <= 0) {
            str = InitSecurityBridge.BLANK_STRING;
        } else {
            str = galaxySKUProperty.getSkuPropertyName() + ": ";
        }
        TextView textView = this.g;
        textView.setText(str);
        textView.setVisibility(0);
        List<GalaxySKUPropertyValue> propValues = galaxySKUProperty.getPropValues();
        boolean z = propValues instanceof Collection;
        TextView textView2 = this.h;
        if (!z || !propValues.isEmpty()) {
            Iterator<T> it = propValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    textView2.setText(InitSecurityBridge.BLANK_STRING);
                    break;
                }
                if (((GalaxySKUPropertyValue) it.next()).isSelected()) {
                    Iterator<T> it2 = galaxySKUProperty.getPropValues().iterator();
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
                    } else {
                        textView2.setText(String.valueOf(galaxySKUPropertyValue.getName()));
                        break;
                    }
                }
            }
        } else {
            textView2.setText(InitSecurityBridge.BLANK_STRING);
            break;
        }
        textView2.setVisibility(0);
        boolean zHasValidSizeInfo = galaxySKUProperty.hasValidSizeInfo();
        View view = this.j;
        if (zHasValidSizeInfo) {
            GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
            this.l.setText(sizeInfo != null ? sizeInfo.title : null);
            view.setVisibility(0);
            view.setOnClickListener(new b0(galaxySKUProperty, 1));
            GalaxyProductDetail.GalaxySizeInfo sizeInfo2 = galaxySKUProperty.getSizeInfo();
            boolean zIsEmpty = TextUtils.isEmpty(sizeInfo2 != null ? sizeInfo2.icon : null);
            AppCompatTextView appCompatTextView = this.o;
            ExtendedRemoteImageView extendedRemoteImageView = this.p;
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
        TextView textView3 = this.i;
        textView3.setVisibility(8);
        List<GalaxyProductDetail.GalaxyCountryItem> countryList2 = galaxySKUProperty.getCountryList();
        if (countryList2 != null && !countryList2.isEmpty()) {
            textView3.setVisibility(0);
            textView3.setOnClickListener(new c0(this, galaxySKUProperty, 4));
            textView.setOnClickListener(new d0(this, galaxySKUProperty, 4));
            try {
                w wVar = this.skuTracker;
                if (wVar != null) {
                    w.a(wVar, "Page_Detail_BDG_SizeSwitch_Exposure", "SizeSwitch", null, null, false, 60);
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        this.n.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339285265")) {
            iSurgeon.surgeon$dispatch("-339285265", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545177006")) {
            iSurgeon.surgeon$dispatch("-545177006", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-488131454")) {
            iSurgeon2.surgeon$dispatch("-488131454", new Object[]{this});
        } else if (this.r) {
            this.r = false;
            z0.d.c().f(this);
        }
    }

    @Nullable
    public z0.c onEvent(int id, @Nullable z0.a ctx, @NotNull Object... obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306576762")) {
            return (z0.c) iSurgeon.surgeon$dispatch("1306576762", new Object[]{this, Integer.valueOf(id), ctx, obj});
        }
        i.f(obj, "obj");
        if (id == 3005) {
            Object obj2 = obj[0];
            JSONObject object = JSON.parseObject(obj2 instanceof String ? (String) obj2 : null);
            String string = object.getString("event");
            JSONObject jSONObject = object.getJSONObject("param");
            String string2 = jSONObject != null ? jSONObject.getString("countryCode") : null;
            if (i.a(string, "AESizeChartUpdateData") && string2 != null && string2.length() != 0) {
                GalaxySKUProperty galaxySKUProperty = this.f;
                if (galaxySKUProperty != null) {
                    this.k.removeAllViews();
                    f(galaxySKUProperty);
                }
                j(string2);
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
    @Override // m70.d
    public void refresh(@NotNull GalaxySKUProperty skuProperty, int index) {
        Object obj;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760970348")) {
            iSurgeon.surgeon$dispatch("1760970348", new Object[]{this, skuProperty, Integer.valueOf(index)});
            return;
        }
        i.f(skuProperty, "skuProperty");
        List<GalaxySKUPropertyValue> propValues = skuProperty.getPropValues();
        AISkuFlatStyleSkuItemAdapter aISkuFlatStyleSkuItemAdapter = this.x;
        aISkuFlatStyleSkuItemAdapter.w(propValues);
        FlexboxLayout flexboxLayout = this.k;
        int childCount = flexboxLayout.getChildCount();
        while (true) {
            obj = null;
            if (i >= childCount) {
                break;
            }
            Object tag = flexboxLayout.getChildAt(i).getTag(2131363078);
            m70.b bVar = tag instanceof m70.b ? (m70.b) tag : null;
            if (bVar != null) {
                aISkuFlatStyleSkuItemAdapter.onBindViewHolder(bVar, i);
            }
            i++;
        }
        k(skuProperty, index);
        for (Object obj2 : skuProperty.getPropValues()) {
            if (((GalaxySKUPropertyValue) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) obj;
        i(skuProperty, galaxySKUPropertyValue);
        if (galaxySKUPropertyValue != null) {
            this.v.setVisibility(8);
        }
    }

    public final void refreshNonSelectTipsUi(@NotNull GalaxySKUProperty skuProperty, @Nullable String cautionIcon, @Nullable String cautionText) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394100282")) {
            iSurgeon.surgeon$dispatch("394100282", new Object[]{this, skuProperty, cautionIcon, cautionText});
            return;
        }
        i.f(skuProperty, "skuProperty");
        Iterator<T> it = skuProperty.getPropValues().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((GalaxySKUPropertyValue) next).isSelected());
        GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) next;
        LinearLayout linearLayout = this.v;
        if (galaxySKUPropertyValue != null) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        this.u.load(cautionIcon);
        if (cautionText == null) {
            cautionText = InitSecurityBridge.BLANK_STRING;
        }
        this.w.setText(cautionText);
        postDelayed(new androidx.activity.i(this, 4), 50L);
    }

    @Override // m70.d
    public void setData(@Nullable GalaxySKUProperty skuProperty, int index) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833892805")) {
            iSurgeon.surgeon$dispatch("-833892805", new Object[]{this, skuProperty, Integer.valueOf(index)});
        } else if (skuProperty != null) {
            this.f = skuProperty;
            k(skuProperty, index);
            f(skuProperty);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AISkuNPSKUFlatStylePropertyValuesView(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, @NotNull l<? super String, kotlin.l> lVar2, @Nullable w wVar, boolean z, boolean z2, @Nullable String str, @Nullable p<? super Context, ? super String, kotlin.l> pVar, @Nullable r<? super Context, ? super String, ? super Integer, ? super GalaxySKUPropertyValue, kotlin.l> rVar, @Nullable AISkuCustomParam aISkuCustomParam, @Nullable JSONObject jSONObject) {
        super(context);
        i.f(context, "context");
        i.f(lVar, "selectChange");
        i.f(lVar2, "asyncSku");
        this.asyncSku = lVar2;
        this.skuTracker = wVar;
        this.c = pVar;
        this.d = rVar;
        this.e = jSONObject;
        this.x = new AISkuFlatStyleSkuItemAdapter(lVar, z, z2, str, pVar, rVar, aISkuCustomParam, wVar);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(2131559905, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367064);
        i.e(viewFindViewById, "findViewById(R.id.tv_arrow_up)");
        this.i = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365570);
        i.e(viewFindViewById2, "findViewById(R.id.property_group_title)");
        this.g = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367880);
        i.e(viewFindViewById3, "findViewById(R.id.tv_selected)");
        this.h = (TextView) viewFindViewById3;
        FlexboxLayout flexboxLayoutFindViewById = findViewById(2131362934);
        i.e(flexboxLayoutFindViewById, "findViewById(R.id.content_container)");
        this.k = flexboxLayoutFindViewById;
        View viewFindViewById4 = findViewById(2131366428);
        i.e(viewFindViewById4, "findViewById(R.id.size_chat_container)");
        this.j = viewFindViewById4;
        View viewFindViewById5 = findViewById(2131367937);
        i.e(viewFindViewById5, "findViewById(R.id.tv_size_info)");
        this.l = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367945);
        i.e(viewFindViewById6, "findViewById(R.id.tv_sku_property_tips)");
        this.m = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131367938);
        i.e(viewFindViewById7, "findViewById(R.id.tv_size_tips_title)");
        this.s = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131364852);
        i.e(viewFindViewById8, "findViewById(R.id.ll_size_tips_layout)");
        this.t = (LinearLayout) viewFindViewById8;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131364098);
        i.e(aEIconFontViewFindViewById, "findViewById(R.id.iv_arrow)");
        this.n = aEIconFontViewFindViewById;
        ExtendedRemoteImageView extendedRemoteImageViewFindViewById = findViewById(2131364311);
        i.e(extendedRemoteImageViewFindViewById, "findViewById(R.id.iv_nons_size_icon)");
        this.p = extendedRemoteImageViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131363848);
        i.e(appCompatTextViewFindViewById, "findViewById(R.id.ic_size_icon)");
        this.o = appCompatTextViewFindViewById;
        View viewFindViewById9 = findViewById(2131365994);
        i.e(viewFindViewById9, "findViewById(R.id.rl_option_name)");
        this.q = (RelativeLayout) viewFindViewById9;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364436);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_tip_icon)");
        this.u = remoteImageViewFindViewById;
        View viewFindViewById10 = findViewById(2131364757);
        i.e(viewFindViewById10, "findViewById(R.id.ll_no_select_tip_container)");
        this.v = (LinearLayout) viewFindViewById10;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367637);
        i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_non_select_text)");
        this.w = appCompatTextViewFindViewById2;
        g();
    }
}
