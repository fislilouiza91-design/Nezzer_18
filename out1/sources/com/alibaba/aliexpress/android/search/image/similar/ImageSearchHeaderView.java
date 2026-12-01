package com.alibaba.aliexpress.android.search.image.similar;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpress.android.search.image.bean.CompareTips;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import java.text.MessageFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;
import tg0.e;
import xa.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0017\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR#\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/similar/ImageSearchHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "page", "spmB", "Lkotlin/l;", "initView", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/alibaba/aliexpress/android/search/image/similar/ImageSearchSimilarBeanV3;", "headerBean", "Lcom/alibaba/aliexpress/android/search/image/bean/CompareTips;", "compareTips", "Lcom/alibaba/aliexpress/android/search/image/presenter/b;", "dataSource", "Ll8/a;", "searchAdapter", "showData", "(Lcom/alibaba/aliexpress/android/search/image/similar/ImageSearchSimilarBeanV3;Lcom/alibaba/aliexpress/android/search/image/bean/CompareTips;Lcom/alibaba/aliexpress/android/search/image/presenter/b;Ll8/a;)V", "Landroid/view/View;", "v", SearchEventType.BUS_CARD_ON_CLICK, "(Landroid/view/View;)V", CodeInputView.EMPTY_TEXT, "y", "Ljava/util/Map;", "getTrackMap", "()Ljava/util/Map;", "trackMap", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSearchHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchHeaderView.kt\ncom/alibaba/aliexpress/android/search/image/similar/ImageSearchHeaderView\n+ 2 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n13#2:376\n13#2:377\n13#2:378\n13#2:379\n13#2:380\n13#2:381\n13#2:382\n13#2:383\n13#2:384\n1#3:385\n*S KotlinDebug\n*F\n+ 1 ImageSearchHeaderView.kt\ncom/alibaba/aliexpress/android/search/image/similar/ImageSearchHeaderView\n*L\n71#1:376\n72#1:377\n73#1:378\n74#1:379\n75#1:380\n76#1:381\n77#1:382\n78#1:383\n79#1:384\n*E\n"})
public final class ImageSearchHeaderView extends ConstraintLayout implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public l8.a A;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public TextView f7293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public TextView f7294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public RemoteImageView f7295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public RemoteImageView f7296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public RemoteImageView f7297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public TextView f7298r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public RemoteImageView f7299s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public TextView f7300t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public ImageSearchSimilarBeanV3 f7301u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public b f7302v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpress.android.search.image.presenter.b f7303w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public String f7304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f7305y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public String f7306z;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ImageSearchHeaderView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final void c(ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434184661")) {
            iSurgeon.surgeon$dispatch("434184661", new Object[]{this, imageSearchSimilarBeanV3});
            return;
        }
        try {
            String str = imageSearchSimilarBeanV3.productId;
            if (str == null) {
                return;
            }
            String str2 = imageSearchSimilarBeanV3.skuId;
            JSONObject jSONObject = imageSearchSimilarBeanV3.trace;
            if (jSONObject == null) {
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("pdpParams");
            JSONObject jSONObject3 = jSONObject.getJSONObject("detailPage");
            String jSONString = jSONObject3 != null ? jSONObject3.toJSONString() : null;
            if (imageSearchSimilarBeanV3.union != null) {
                string = "https://m.aliexpress.com/app/aff_product_detail.html";
            } else {
                boolean z10 = getContext() instanceof Activity;
                string = TextUtils.isEmpty(CodeInputView.EMPTY_TEXT) ? MessageFormat.format("https://m.aliexpress.com/s/item/{0}.html", str) : MessageFormat.format("https://m.aliexpress.com/s/item/{0}.html?currentVehicleId={1}", str, CodeInputView.EMPTY_TEXT);
            }
            JSONObject jSONObject4 = imageSearchSimilarBeanV3.p4p;
            String string2 = jSONObject4 != null ? jSONObject4.getString("clickUrl") : null;
            if (!TextUtils.isEmpty(string2)) {
                ma.b.b(string2);
            }
            ImageSearchSimilarBeanV3.Image image = imageSearchSimilarBeanV3.image;
            String str3 = image != null ? image.imgUrl : null;
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString("productDetail_image_url", str3);
            }
            if (jSONString != null && jSONString.length() < 131072) {
                bundle.putString("detail.trace.page", jSONString);
            }
            bundle.putString("source", "imageSearchsimliar");
            bundle.putBoolean("turnOnDetailCache", true);
            bundle.putString("spm", "a1z65.imagesearchsimilar.topheader.0");
            bundle.putString("productId", str);
            if (jSONObject2 != null) {
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                for (String str4 : jSONObject2.keySet()) {
                    if (jSONObject2.getString(str4) != null) {
                        builderBuildUpon.appendQueryParameter(str4, Uri.encode(jSONObject2.getString(str4)));
                    }
                }
                if (str2 != null) {
                    builderBuildUpon.appendQueryParameter("preselectSkuId", str2);
                }
                string = builderBuildUpon.toString();
            }
            Nav.d(getContext()).C(bundle).z(string);
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final Map<String, String> getTrackMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1789176887") ? (Map) iSurgeon.surgeon$dispatch("-1789176887", new Object[]{this}) : this.f7305y;
    }

    public final void initView(@NotNull String page, @NotNull String spmB) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426695502")) {
            iSurgeon.surgeon$dispatch("1426695502", new Object[]{this, page, spmB});
            return;
        }
        i.f(page, "page");
        i.f(spmB, "spmB");
        this.f7304x = page;
        View viewFindViewById = findViewById(2131367457);
        if (viewFindViewById == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f7293m = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131367455);
        if (viewFindViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f7294n = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131366702);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        }
        this.f7295o = (RemoteImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131364430);
        if (viewFindViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        }
        this.f7296p = (RemoteImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131364431);
        if (viewFindViewById5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        }
        this.f7297q = (RemoteImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367744);
        if (viewFindViewById6 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f7300t = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131364417);
        if (viewFindViewById7 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        }
        this.f7299s = (RemoteImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131367986);
        if (viewFindViewById8 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f7298r = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(2131362264);
        if (viewFindViewById9 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        this.f7302v = new b((ViewGroup) viewFindViewById9);
        this.f7306z = spmB;
        String strB = android.taobao.windvane.extra.uc.i.b("a1z65.", spmB, ".topheader.-1");
        LinkedHashMap linkedHashMap = this.f7305y;
        linkedHashMap.put("spm-cnt", strB);
        linkedHashMap.put("spm", strB);
        linkedHashMap.put("scene", "image_search");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.alibaba.aliexpress.android.search.image.similar.ImageSearchHeaderView$onClick$2] */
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
    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v10) {
        cb.a aVarT;
        JSONObject pageInfo;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114103456")) {
            iSurgeon.surgeon$dispatch("114103456", new Object[]{this, v10});
            return;
        }
        if (i.a(v10, this.f7296p)) {
            c cVar = c.f16884a;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("country", (Object) e.q().g());
            com.alibaba.aliexpress.android.search.image.presenter.b bVar = this.f7303w;
            jSONObject2.put("group", (Object) ((bVar == null || (aVarT = bVar.T()) == null || (pageInfo = aVarT.getPageInfo()) == null || (jSONObject = pageInfo.getJSONObject("maskTips")) == null) ? null : jSONObject.getString("group")));
            cVar.a(jSONObject2, new kv1.a<l>() { // from class: com.alibaba.aliexpress.android.search.image.similar.ImageSearchHeaderView.onClick.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m137invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m137invoke() {
                    kv1.l<d, l> lVarF;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1367789820")) {
                        iSurgeon2.surgeon$dispatch("-1367789820", new Object[]{this});
                        return;
                    }
                    l8.a aVar = ImageSearchHeaderView.this.A;
                    if (aVar != null && (lVarF = aVar.f()) != null) {
                        lVarF.invoke(new d(SearchEventType.SEARCH_DSA_REFRESH_LIST, Boolean.TRUE, null, new Object[0], 4));
                    }
                    ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3 = ImageSearchHeaderView.this.f7301u;
                    if (imageSearchSimilarBeanV3 != null) {
                        ImageSearchHeaderView imageSearchHeaderView = ImageSearchHeaderView.this;
                        imageSearchHeaderView.c(imageSearchSimilarBeanV3);
                        String str = imageSearchHeaderView.f7304x;
                        if (str != null) {
                            ke.i.F(str, "Product_Click_Event", imageSearchHeaderView.getTrackMap());
                        }
                    }
                }
            });
            return;
        }
        ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3 = this.f7301u;
        if (imageSearchSimilarBeanV3 != null) {
            c(imageSearchSimilarBeanV3);
            String str = this.f7304x;
            if (str != null) {
                ke.i.F(str, "Product_Click_Event", this.f7305y);
            }
        }
    }

    public final void showData(@Nullable ImageSearchSimilarBeanV3 headerBean, @Nullable CompareTips compareTips, @Nullable com.alibaba.aliexpress.android.search.image.presenter.b dataSource, @NotNull l8.a searchAdapter) {
        cb.a aVarO;
        JSONObject jSONObjectB;
        RemoteImageView remoteImageView;
        ViewGroup.LayoutParams layoutParams;
        String string;
        String string2;
        String string3;
        int i10 = -1;
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406039352")) {
            iSurgeon.surgeon$dispatch("-1406039352", new Object[]{this, headerBean, compareTips, dataSource, searchAdapter});
            return;
        }
        i.f(searchAdapter, "searchAdapter");
        if (headerBean == null) {
            return;
        }
        this.A = searchAdapter;
        TextView textView = this.f7293m;
        if (textView != null) {
            ImageSearchSimilarBeanV3.Title title = headerBean.title;
            textView.setText(title != null ? title.displayTitle : null);
        }
        this.f7303w = dataSource;
        JSONObject jSONObject = headerBean.prices;
        if (jSONObject != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1041013095")) {
                iSurgeon2.surgeon$dispatch("1041013095", new Object[]{this, jSONObject});
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("modsStyle");
                JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("prices") : null;
                if (jSONObject3 != null && (string = jSONObject.getString("currencySymbol")) != null && (string2 = jSONObject3.getString("comma_style")) != null) {
                    String string4 = jSONObject3.getString("decimal_point");
                    JSONObject jSONObject4 = jSONObject.getJSONObject("salePrice");
                    if (jSONObject4 != null && (string3 = jSONObject4.getString("minPrice")) != null) {
                        String string5 = jSONObject4.getString("currencyCode");
                        String string6 = jSONObject3.getString("symbol_position");
                        if (string6 == null) {
                            string6 = Constants.Event.PARAM_DIRECTION_LEFT;
                        }
                        List listM = w.M(string3, new String[]{"."}, 0, 6);
                        if (!listM.isEmpty()) {
                            String str = (String) listM.get(0);
                            StringBuilder sb2 = new StringBuilder();
                            int length = str.length() - 1;
                            while (i10 < length) {
                                sb2.insert(i11, str.charAt(length));
                                int length2 = str.length() - length;
                                if (length2 != str.length() && length2 % 3 == 0) {
                                    sb2.insert(0, string2);
                                }
                                length--;
                                i10 = -1;
                                i11 = 0;
                            }
                            if (string6.equals(Constants.Event.PARAM_DIRECTION_LEFT)) {
                                sb2.insert(0, string);
                            }
                            int length3 = sb2.length();
                            if (!i.a(string5, "KRW")) {
                                sb2.append(string4);
                                if (listM.size() == 1) {
                                    sb2.append("00");
                                } else {
                                    String str2 = (String) listM.get(1);
                                    if (str2.length() == 1) {
                                        sb2.append(str2);
                                        sb2.append(SplashScreen.track.spmD);
                                    } else {
                                        sb2.append(str2);
                                    }
                                }
                            }
                            if (string6.equals(Constants.Event.PARAM_DIRECTION_RIGHT)) {
                                sb2.append(string);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
                            int iA = com.aliexpress.service.utils.a.a(getContext(), 20.0f);
                            int iA2 = com.aliexpress.service.utils.a.a(getContext(), 12.0f);
                            try {
                                if (string6.equals(Constants.Event.PARAM_DIRECTION_LEFT)) {
                                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, sb2.length(), 18);
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA2), 0, string.length(), 18);
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA), string.length(), length3, 18);
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA2), length3, sb2.length(), 18);
                                } else {
                                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, sb2.length(), 18);
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA), 0, length3, 18);
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA2), length3, sb2.length(), 18);
                                }
                            } catch (Exception unused) {
                            }
                            TextView textView2 = this.f7300t;
                            if (textView2 != null) {
                                textView2.setText(spannableStringBuilder);
                            }
                        }
                    }
                }
            }
        }
        TextView textView3 = this.f7294n;
        if (textView3 != null) {
            ImageSearchSimilarBeanV3.Trade trade = headerBean.trade;
            textView3.setText(trade != null ? trade.tradeDesc : null);
        }
        ImageSearchSimilarBeanV3.Image image = headerBean.image;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "615575325")) {
            iSurgeon3.surgeon$dispatch("615575325", new Object[]{this, image});
        } else if (image != null) {
            String str3 = image.imgHeight;
            int i12 = str3 != null ? Integer.parseInt(str3) : 0;
            String str4 = image.imgWidth;
            int i13 = str4 != null ? Integer.parseInt(str4) : 0;
            if (i13 != 0 && i12 != 0 && image.imgUrl != null) {
                int iA3 = com.aliexpress.service.utils.a.a(getContext(), 72.0f);
                l8.a aVar = this.A;
                if (aVar != null && aVar.d() && i.a(image.maskType, "dsaRiskImg")) {
                    RemoteImageView remoteImageView2 = this.f7295o;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(4);
                    }
                    RemoteImageView remoteImageView3 = this.f7296p;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setVisibility(0);
                    }
                    RemoteImageView remoteImageView4 = this.f7297q;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setVisibility(0);
                    }
                    RemoteImageView remoteImageView5 = this.f7296p;
                    if (remoteImageView5 != null) {
                        ViewGroup.LayoutParams layoutParams2 = remoteImageView5.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = (iA3 * i13) / i12;
                        }
                        remoteImageView5.load("https://ae-pic-a1.aliexpress-media.com/kf/S7910885544594d43b623c5606724e94ah/1198x1198.png");
                        remoteImageView5.setOnClickListener(this);
                    }
                    RemoteImageView remoteImageView6 = this.f7297q;
                    if (remoteImageView6 != null) {
                        remoteImageView6.load("https://ae-pic-a1.aliexpress-media.com/kf/S082ae95bce89462b9548a1d53f222ab4p/72x72.png");
                    }
                } else {
                    RemoteImageView remoteImageView7 = this.f7295o;
                    if (remoteImageView7 != null) {
                        remoteImageView7.setVisibility(0);
                    }
                    RemoteImageView remoteImageView8 = this.f7296p;
                    if (remoteImageView8 != null) {
                        remoteImageView8.setVisibility(8);
                    }
                    RemoteImageView remoteImageView9 = this.f7297q;
                    if (remoteImageView9 != null) {
                        remoteImageView9.setVisibility(8);
                    }
                }
                RemoteImageView remoteImageView10 = this.f7295o;
                if (remoteImageView10 != null) {
                    ViewGroup.LayoutParams layoutParams3 = remoteImageView10.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = (iA3 * i13) / i12;
                    }
                    remoteImageView10.load(image.imgUrl);
                }
            }
        }
        ImageSearchSimilarBeanV3.Evaluation evaluation = headerBean.evaluation;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1519265539")) {
            iSurgeon4.surgeon$dispatch("1519265539", new Object[]{this, evaluation});
        } else if (evaluation != null) {
            String str5 = evaluation.starHeight;
            int i14 = str5 != null ? Integer.parseInt(str5) : 0;
            String str6 = evaluation.starWidth;
            int i15 = str6 != null ? Integer.parseInt(str6) : 0;
            if (i14 != 0 && i15 != 0 && evaluation.starUrl != null) {
                int iA4 = com.aliexpress.service.utils.a.a(getContext(), 11.0f);
                RemoteImageView remoteImageView11 = this.f7299s;
                if (remoteImageView11 != null) {
                    ViewGroup.LayoutParams layoutParams4 = remoteImageView11.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.width = (iA4 * i15) / i14;
                    }
                    remoteImageView11.load(evaluation.starUrl);
                }
                TextView textView4 = this.f7298r;
                if (textView4 != null) {
                    textView4.setText(evaluation.starRating);
                }
            }
        }
        this.f7301u = headerBean;
        b bVar = this.f7302v;
        if ((bVar != null ? bVar.a(compareTips, this.f7304x, this.f7306z) : false) && (remoteImageView = this.f7295o) != null && (layoutParams = remoteImageView.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        }
        setOnClickListener(this);
        String str7 = this.f7304x;
        if (str7 != null) {
            JSONObject jSONObject5 = (dataSource == null || (aVarO = dataSource.o()) == null || (jSONObjectB = aVarO.b()) == null) ? null : jSONObjectB.getJSONObject("utLogMap");
            ISurgeon iSurgeon5 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon5, "-771393330");
            LinkedHashMap linkedHashMap = this.f7305y;
            if (zSupport) {
                iSurgeon5.surgeon$dispatch("-771393330", new Object[]{this, headerBean, jSONObject5});
            } else {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.putAll(headerBean.trace.getJSONObject("utLogMap"));
                if (jSONObject5 != null) {
                    jSONObject6.putAll(jSONObject5);
                }
                Context context = getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(activity, jSONObject6.toJSONString());
                }
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(jSONObject6.toJSONString());
                String strA = fa.a.a(jSONObject6.toJSONString());
                if (strA != null) {
                }
            }
            ke.i.f(str7, "Product_Exposure_Event", linkedHashMap);
        }
    }

    public /* synthetic */ ImageSearchHeaderView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageSearchHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f7305y = new LinkedHashMap();
        this.f7306z = CodeInputView.EMPTY_TEXT;
        LayoutInflater.from(context).inflate(2131560617, (ViewGroup) this, true);
        setBackgroundResource(2131231345);
    }
}
