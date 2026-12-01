package com.alibaba.aliexpress.android.search.image.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.k;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.Lifecycle;
import be1.g;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.l;
import com.facebook.m;
import gb.a;
import gb.b;
import java.util.LinkedHashMap;
import ke.f;
import ke.i;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.q;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/view/SearchProductSimilarFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lgb/a;", "<init>", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchProductSimilarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchProductSimilarFragment.kt\ncom/alibaba/aliexpress/android/search/image/view/SearchProductSimilarFragment\n+ 2 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n*L\n1#1,185:1\n13#2:186\n13#2:187\n13#2:188\n13#2:189\n13#2:190\n13#2:191\n13#2:192\n13#2:193\n13#2:194\n*S KotlinDebug\n*F\n+ 1 SearchProductSimilarFragment.kt\ncom/alibaba/aliexpress/android/search/image/view/SearchProductSimilarFragment\n*L\n62#1:186\n63#1:187\n64#1:188\n65#1:189\n66#1:190\n67#1:191\n68#1:192\n69#1:193\n70#1:194\n*E\n"})
public final class SearchProductSimilarFragment extends AEBasicFragment implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageSearchV3Presenter f7330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f7331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f7332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f7333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f7334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RoundedTextView f7335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f7336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f7337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f7338i;

    public static void E2(SearchProductSimilarFragment searchProductSimilarFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1797400594")) {
            iSurgeon.surgeon$dispatch("1797400594", new Object[]{searchProductSimilarFragment, view});
            return;
        }
        FragmentActivity activity = searchProductSimilarFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        searchProductSimilarFragment.H2("mask");
    }

    public static void F2(SearchProductSimilarFragment searchProductSimilarFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564212365")) {
            iSurgeon.surgeon$dispatch("-1564212365", new Object[]{searchProductSimilarFragment, view});
            return;
        }
        FragmentActivity activity = searchProductSimilarFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        searchProductSimilarFragment.H2("button");
    }

    public static void G2(SearchProductSimilarFragment searchProductSimilarFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630858028")) {
            iSurgeon.surgeon$dispatch("-630858028", new Object[]{searchProductSimilarFragment, view});
            return;
        }
        FragmentActivity activity = searchProductSimilarFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        searchProductSimilarFragment.H2("button");
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701072645")) {
            iSurgeon.surgeon$dispatch("-701072645", new Object[]{this, str});
            return;
        }
        i.E(getPage(), "Image_Search_Similar_Close", "a1z65." + getSPM_B() + ".0.0", k.b("source", str));
    }

    @Override // gb.a
    @NotNull
    public final Lifecycle getLifeCycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949939466")) {
            return (Lifecycle) iSurgeon.surgeon$dispatch("-949939466", new Object[]{this});
        }
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
        return lifecycle;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1527000417") ? (String) iSurgeon.surgeon$dispatch("-1527000417", new Object[]{this}) : "ImageSearchProductSimilar";
    }

    @Override // gb.a
    @NotNull
    public final f getPageTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589922348")) {
            return (f) iSurgeon.surgeon$dispatch("589922348", new Object[]{this});
        }
        LayoutInflater.Factory factoryRequireActivity = requireActivity();
        f fVar = factoryRequireActivity instanceof f ? (f) factoryRequireActivity : null;
        return fVar == null ? this : fVar;
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-940298087") ? (String) iSurgeon.surgeon$dispatch("-940298087", new Object[]{this}) : "imagesearchproductsimilar";
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154924021")) {
            iSurgeon.surgeon$dispatch("-154924021", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        this.f7330a = new ImageSearchV3Presenter(contextRequireContext, this);
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137233049")) {
            return (View) iSurgeon.surgeon$dispatch("2137233049", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = getLayoutInflater().inflate(2131558461, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "layoutInflater.inflate(R…product_similar_v2, null)");
        return viewInflate;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String string;
        String string2;
        String string3;
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879033380")) {
            iSurgeon.surgeon$dispatch("1879033380", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-416775005")) {
            iSurgeon2.surgeon$dispatch("-416775005", new Object[]{this, view});
        } else {
            View viewFindViewById = view.findViewById(2131363629);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            this.f7337h = viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131363829);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            this.f7331b = (ViewGroup) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131362923);
            if (viewFindViewById3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            View viewFindViewById4 = view.findViewById(2131368062);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7333d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(2131368026);
            if (viewFindViewById5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7334e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(2131367179);
            if (viewFindViewById6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.res.widget.rounded.RoundedTextView");
            }
            this.f7335f = (RoundedTextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(2131368056);
            if (viewFindViewById7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7336g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(2131364637);
            if (viewFindViewById8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            this.f7332c = viewFindViewById8;
            View viewFindViewById9 = view.findViewById(2131364986);
            if (viewFindViewById9 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            this.f7338i = viewFindViewById9;
            int iA = c.a();
            View view2 = this.f7332c;
            if (view2 == null) {
                kotlin.jvm.internal.i.o("mContent");
                throw null;
            }
            float f10 = iA;
            view2.getLayoutParams().height = (int) (0.8f * f10);
            View view3 = this.f7338i;
            if (view3 == null) {
                kotlin.jvm.internal.i.o("mMaskView");
                throw null;
            }
            view3.getLayoutParams().height = (int) (f10 * 0.2f);
            View view4 = this.f7337h;
            if (view4 == null) {
                kotlin.jvm.internal.i.o("mClose");
                throw null;
            }
            view4.setOnClickListener(new be1.f(this, 3));
            RoundedTextView roundedTextView = this.f7335f;
            if (roundedTextView == null) {
                kotlin.jvm.internal.i.o("mCloseTitle");
                throw null;
            }
            roundedTextView.setOnClickListener(new g(this, 4));
            View view5 = this.f7338i;
            if (view5 == null) {
                kotlin.jvm.internal.i.o("mMaskView");
                throw null;
            }
            view5.setOnClickListener(new be1.i(this, 6));
            ViewGroup viewGroup = this.f7331b;
            if (viewGroup == null) {
                kotlin.jvm.internal.i.o("mHyContainer");
                throw null;
            }
            ImageSearchV3Presenter imageSearchV3Presenter = this.f7330a;
            if (imageSearchV3Presenter == null) {
                kotlin.jvm.internal.i.o("presenter");
                throw null;
            }
            viewGroup.addView(imageSearchV3Presenter.j(), new ViewGroup.LayoutParams(-1, -1));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "438480695")) {
            iSurgeon3.surgeon$dispatch("438480695", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        String string4 = extras != null ? extras.getString("osf") : null;
        if (extras != null) {
            extras.getString("tips");
        }
        String string5 = extras != null ? extras.getString(ProductTag.TAG_IMAGE) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (TextUtils.isEmpty(string5) || TextUtils.isEmpty(string4)) {
            l.c("SearchProductSimilarActivity", m.c("params error , image = ", string5, ", osf = ", string4), new Object[0]);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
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
        ImageSearchV3Presenter imageSearchV3Presenter2 = this.f7330a;
        if (imageSearchV3Presenter2 == null) {
            kotlin.jvm.internal.i.o("presenter");
            throw null;
        }
        imageSearchV3Presenter2.g(linkedHashMap);
        ImageSearchV3Presenter imageSearchV3Presenter3 = this.f7330a;
        if (imageSearchV3Presenter3 == null) {
            kotlin.jvm.internal.i.o("presenter");
            throw null;
        }
        imageSearchV3Presenter3.m();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2069149213")) {
            iSurgeon4.surgeon$dispatch("2069149213", new Object[]{this});
        } else {
            ImageSearchV3Presenter imageSearchV3Presenter4 = this.f7330a;
            if (imageSearchV3Presenter4 == null) {
                kotlin.jvm.internal.i.o("presenter");
                throw null;
            }
            imageSearchV3Presenter4.D(new b(this));
        }
        TextView textView = this.f7336g;
        if (textView != null) {
            textView.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mTip");
            throw null;
        }
    }
}
