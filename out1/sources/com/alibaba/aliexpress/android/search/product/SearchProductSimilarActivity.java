package com.alibaba.aliexpress.android.search.product;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.k;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.event.EventStreamId;
import com.alibaba.aliexpress.android.search.image.view.SearchProductSimilarFragment;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.annotation.Subscribe;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.home.debug.j0;
import com.aliexpress.module.home.debug.k0;
import com.aliexpress.module.home.debug.l0;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.facebook.m;
import ir0.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.q;
import vm.e;
import wa0.c;
import ya.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/alibaba/aliexpress/android/search/product/SearchProductSimilarActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "onPause", "Lcom/alibaba/aliexpress/android/search/event/EventStreamId;", "event", "onEventMainThread", "(Lcom/alibaba/aliexpress/android/search/event/EventStreamId;)V", CodeInputView.EMPTY_TEXT, "needTrack", "()Z", CodeInputView.EMPTY_TEXT, "getSPM_B", "()Ljava/lang/String;", "getPage", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SearchProductSimilarActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f7349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RoundedTextView f7350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f7351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f7352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f7353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final HashSet<String> f7354f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f7355g = CodeInputView.EMPTY_TEXT;

    public static void n(SearchProductSimilarActivity searchProductSimilarActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340421858")) {
            iSurgeon.surgeon$dispatch("340421858", new Object[]{searchProductSimilarActivity, view});
        } else {
            searchProductSimilarActivity.finish();
            searchProductSimilarActivity.q("button");
        }
    }

    public static void o(SearchProductSimilarActivity searchProductSimilarActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175098591")) {
            iSurgeon.surgeon$dispatch("-175098591", new Object[]{searchProductSimilarActivity, view});
        } else {
            searchProductSimilarActivity.finish();
            searchProductSimilarActivity.q("button");
        }
    }

    public static void p(SearchProductSimilarActivity searchProductSimilarActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "855942307")) {
            iSurgeon.surgeon$dispatch("855942307", new Object[]{searchProductSimilarActivity, view});
        } else {
            searchProductSimilarActivity.finish();
            searchProductSimilarActivity.q("mask");
        }
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1655325117") ? (String) iSurgeon.surgeon$dispatch("-1655325117", new Object[]{this}) : "ImageSearchProductSimilar";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-623396491") ? (String) iSurgeon.surgeon$dispatch("-623396491", new Object[]{this}) : "imagesearchproductsimilar";
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94258319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-94258319", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555168281")) {
            iSurgeon.surgeon$dispatch("-555168281", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        if (b.d()) {
            FrameLayout frameLayout = new FrameLayout(this);
            setContentView(frameLayout);
            frameLayout.setId(View.generateViewId());
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.j(frameLayout.getId(), new SearchProductSimilarFragment(), "search_product_similar_fragment");
            bVar.o(true);
        } else {
            setContentView(2131558460);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1921884301")) {
                iSurgeon2.surgeon$dispatch("-1921884301", new Object[]{this});
            } else {
                View viewFindViewById = findViewById(2131363629);
                i.e(viewFindViewById, "findViewById(R.id.fr_close)");
                this.f7352d = viewFindViewById;
                View viewFindViewById2 = findViewById(2131363829);
                i.e(viewFindViewById2, "findViewById(R.id.hy_container)");
                View viewFindViewById3 = findViewById(2131362923);
                i.e(viewFindViewById3, "findViewById(R.id.container_view)");
                View viewFindViewById4 = findViewById(2131368062);
                i.e(viewFindViewById4, "findViewById(R.id.tv_title)");
                View viewFindViewById5 = findViewById(2131368026);
                i.e(viewFindViewById5, "findViewById(R.id.tv_subtitle)");
                View viewFindViewById6 = findViewById(2131367179);
                i.e(viewFindViewById6, "findViewById(R.id.tv_close)");
                this.f7350b = (RoundedTextView) viewFindViewById6;
                View viewFindViewById7 = findViewById(2131368056);
                i.e(viewFindViewById7, "findViewById(R.id.tv_tip)");
                this.f7351c = (TextView) viewFindViewById7;
                View viewFindViewById8 = findViewById(2131364637);
                i.e(viewFindViewById8, "findViewById(R.id.ll_content)");
                this.f7349a = viewFindViewById8;
                View viewFindViewById9 = findViewById(2131364986);
                i.e(viewFindViewById9, "findViewById(R.id.mask_view)");
                this.f7353e = viewFindViewById9;
                int iA = c.a();
                View view = this.f7349a;
                if (view == null) {
                    i.o("mContent");
                    throw null;
                }
                float f10 = iA;
                view.getLayoutParams().height = (int) (0.8f * f10);
                View view2 = this.f7353e;
                if (view2 == null) {
                    i.o("mMaskView");
                    throw null;
                }
                view2.getLayoutParams().height = (int) (f10 * 0.2f);
                View view3 = this.f7352d;
                if (view3 == null) {
                    i.o("mClose");
                    throw null;
                }
                view3.setOnClickListener(new j0(this, 3));
                RoundedTextView roundedTextView = this.f7350b;
                if (roundedTextView == null) {
                    i.o("mCloseTitle");
                    throw null;
                }
                roundedTextView.setOnClickListener(new k0(this, 3));
                View view4 = this.f7353e;
                if (view4 == null) {
                    i.o("mMaskView");
                    throw null;
                }
                view4.setOnClickListener(new l0(this, 1));
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-932917170")) {
                iSurgeon3.surgeon$dispatch("-932917170", new Object[]{this});
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-912748448")) {
                    iSurgeon4.surgeon$dispatch("-912748448", new Object[]{this});
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1298049299")) {
                    iSurgeon5.surgeon$dispatch("1298049299", new Object[]{this});
                } else {
                    Bundle extras = getIntent().getExtras();
                    String string4 = extras != null ? extras.getString("osf") : null;
                    if (extras != null) {
                        extras.getString("tips");
                    }
                    String string5 = extras != null ? extras.getString(ProductTag.TAG_IMAGE) : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (TextUtils.isEmpty(string5) || TextUtils.isEmpty(string4)) {
                        l.c("SearchProductSimilarActivity", m.c("params error , image = ", string5, ", osf = ", string4), new Object[0]);
                        finish();
                    }
                    if (string4 != null) {
                        linkedHashMap.put("osf", string4);
                    }
                    if (string5 != null) {
                        linkedHashMap.put(ProductTag.TAG_IMAGE, string5);
                    }
                    if (extras != null && (string3 = extras.getString("productId")) != null) {
                        linkedHashMap.put("productId", string3);
                    }
                    if (extras != null && (string2 = extras.getString("skuId")) != null) {
                        linkedHashMap.put("skuId", string2);
                    }
                    if (extras != null && (string = extras.getString("subScenario")) != null) {
                        linkedHashMap.put("subScenario", string);
                    }
                    linkedHashMap.put("page", "1");
                    linkedHashMap.put("pageSize", q.SECURITY_FAILED);
                    linkedHashMap.put("isNewImageSearch", "true");
                    linkedHashMap.put("isSimilarPage", "true");
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1412555071")) {
                        iSurgeon6.surgeon$dispatch("-1412555071", new Object[]{this});
                    }
                    TextView textView = this.f7351c;
                    if (textView == null) {
                        i.o("mTip");
                        throw null;
                    }
                    textView.setVisibility(8);
                }
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1925270375")) {
            iSurgeon7.surgeon$dispatch("-1925270375", new Object[]{this});
        } else {
            overridePendingTransition(2130772097, 2130772098);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890403047")) {
            iSurgeon.surgeon$dispatch("1890403047", new Object[]{this});
        } else {
            super.onDestroy();
            e.a().f(this);
        }
    }

    @Subscribe
    public final void onEventMainThread(@NotNull EventStreamId event) {
        String str = this.f7355g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12185672")) {
            iSurgeon.surgeon$dispatch("12185672", new Object[]{this, event});
            return;
        }
        i.f(event, "event");
        try {
            a result = event.getResult();
            HashMap map = new HashMap();
            if (i.a(str, CodeInputView.EMPTY_TEXT)) {
                result.getClass();
            }
            if (!i.a(str, CodeInputView.EMPTY_TEXT)) {
                map.put("utLogMap", str);
            }
            result.getClass();
            boolean zF = x.f((String) null);
            HashSet<String> hashSet = this.f7354f;
            if (zF) {
                hashSet.add(null);
            }
            if (!hashSet.isEmpty()) {
                map.put("streamId_list", event.formatString(hashSet));
            }
            ke.i.B(this, false, map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014867563")) {
            iSurgeon.surgeon$dispatch("1014867563", new Object[]{this});
        } else {
            super.onPause();
            e.a().f(this);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251057412")) {
            iSurgeon.surgeon$dispatch("-1251057412", new Object[]{this});
            return;
        }
        super.onResume();
        this.f7354f.clear();
        e.a().a(this);
    }

    public final void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223742817")) {
            iSurgeon.surgeon$dispatch("-223742817", new Object[]{this, str});
            return;
        }
        ke.i.E(getPage(), "Image_Search_Similar_Close", "a1z65." + getSPM_B() + ".0.0", k.b("source", str));
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
