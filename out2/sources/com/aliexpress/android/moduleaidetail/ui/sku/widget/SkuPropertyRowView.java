package com.aliexpress.android.moduleaidetail.ui.sku.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.CycleInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c60.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001c¢\u0006\u0004\b&\u0010\u001fJ#\u0010*\u001a\u00020\n2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\n\u0018\u00010'¢\u0006\u0004\b*\u0010+J#\u0010-\u001a\u00020\n2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\n\u0018\u00010'¢\u0006\u0004\b-\u0010+JG\u00104\u001a\u00020\n28\u00103\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\n\u0018\u00010.¢\u0006\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/sku/widget/SkuPropertyRowView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lc60/e;", "property", "Lkotlin/l;", "setData", "(Lc60/e;)V", "refresh", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "setTitle", "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "getTitleContainer", "()Landroid/view/ViewGroup;", "Landroid/view/View;", "getRecyclerView", "()Landroid/view/View;", "getExtraContainer", "view", "setExtraView", "(Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "spacingDp", "setItemSpacing", "(I)V", "lastItemEndExtraDp", "setItemSpacingWithLastItemEnd", "(II)V", "shake", "()V", "count", "setMaxDisplayCount", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaidetail/ui/sku/widget/SkuImageItemView;", ManifestProperty.FetchType.CONFIG, "setImageItemConfig", "(Lkv1/l;)V", "Lcom/aliexpress/android/moduleaidetail/ui/sku/widget/SkuTextItemView;", "setTextItemConfig", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "propertyId", "valueId", "listener", "setOnValueClickListener", "(Lkv1/p;)V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SkuPropertyRowView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @Deprecated
    public static final float HOT_ICON_OVERFLOW_DP = 6.0f;

    @Deprecated
    public static final float SHAKE_CYCLES = 2.0f;

    @Deprecated
    public static final long SHAKE_DURATION_MS = 400;

    @NotNull
    public final LinearLayout a;

    @NotNull
    public final RecyclerView b;

    @NotNull
    public final FrameLayout c;

    @NotNull
    public final com.aliexpress.android.moduleaidetail.ui.sku.widget.b d;

    @NotNull
    public c e;

    @Nullable
    public p<? super String, ? super String, l> f;

    public static final class a extends RecyclerView.SimpleOnItemTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ n a;

        public a(n nVar) {
            this.a = nVar;
        }

        public final boolean onInterceptTouchEvent(@NotNull RecyclerView recyclerView, @NotNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-56082253")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-56082253", new Object[]{this, recyclerView, motionEvent})).booleanValue();
            }
            i.f(recyclerView, "rv");
            i.f(motionEvent, "e");
            this.a.a.a.onTouchEvent(motionEvent);
            return false;
        }
    }

    public static final class b extends GestureDetector.SimpleOnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(@NotNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1718291577")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1718291577", new Object[]{this, motionEvent})).booleanValue();
            }
            i.f(motionEvent, "e");
            SkuPropertyRowView skuPropertyRowView = SkuPropertyRowView.this;
            if (skuPropertyRowView.b.findChildViewUnder(motionEvent.getX(), motionEvent.getY()) != null) {
                return false;
            }
            SkuPropertyRowView.access$callParentPerformClick(skuPropertyRowView);
            return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public SkuPropertyRowView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void access$callParentPerformClick(SkuPropertyRowView skuPropertyRowView) {
        skuPropertyRowView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773703374")) {
            iSurgeon.surgeon$dispatch("773703374", new Object[]{skuPropertyRowView});
            return;
        }
        for (ViewParent parent = skuPropertyRowView.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                if (view.hasOnClickListeners()) {
                    view.performClick();
                    return;
                }
            }
        }
    }

    public final float a(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820665521") ? ((Float) iSurgeon.surgeon$dispatch("1820665521", new Object[]{this, Float.valueOf(f)})).floatValue() : f * getResources().getDisplayMetrics().density;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158007624")) {
            iSurgeon.surgeon$dispatch("158007624", new Object[]{this});
            return;
        }
        int iP = this.d.p();
        if (iP == -1) {
            iP = 0;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-650670736")) {
            iSurgeon2.surgeon$dispatch("-650670736", new Object[]{this, Integer.valueOf(iP)});
            return;
        }
        LinearLayoutManager layoutManager = this.b.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(iP, 0);
        }
    }

    @NotNull
    public final ViewGroup getExtraContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1780625745") ? (ViewGroup) iSurgeon.surgeon$dispatch("-1780625745", new Object[]{this}) : this.c;
    }

    @NotNull
    public final View getRecyclerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718277781") ? (View) iSurgeon.surgeon$dispatch("718277781", new Object[]{this}) : this.b;
    }

    @NotNull
    public final ViewGroup getTitleContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151228775") ? (ViewGroup) iSurgeon.surgeon$dispatch("1151228775", new Object[]{this}) : this.a;
    }

    public void refresh(@NotNull e property) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336716256")) {
            iSurgeon.surgeon$dispatch("1336716256", new Object[]{this, property});
            return;
        }
        i.f(property, "property");
        this.d.q(property);
        b();
    }

    public void setData(@NotNull e property) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611856433")) {
            iSurgeon.surgeon$dispatch("611856433", new Object[]{this, property});
            return;
        }
        i.f(property, "property");
        this.d.v(property);
        b();
    }

    public final void setExtraView(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963334296")) {
            iSurgeon.surgeon$dispatch("-963334296", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = this.c;
        frameLayout.removeAllViews();
        if (view == null) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            frameLayout.addView(view);
        }
    }

    public final void setImageItemConfig(@Nullable kv1.l<? super SkuImageItemView, l> config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1535688821")) {
            iSurgeon.surgeon$dispatch("1535688821", new Object[]{this, config});
        } else {
            this.d.s(config);
        }
    }

    public final void setItemSpacing(int spacingDp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194868492")) {
            iSurgeon.surgeon$dispatch("-194868492", new Object[]{this, Integer.valueOf(spacingDp)});
            return;
        }
        c cVar = this.e;
        RecyclerView recyclerView = this.b;
        recyclerView.removeItemDecoration(cVar);
        c cVar2 = new c((int) a(spacingDp), 0);
        this.e = cVar2;
        recyclerView.addItemDecoration(cVar2);
    }

    public final void setItemSpacingWithLastItemEnd(int spacingDp, int lastItemEndExtraDp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51929679")) {
            iSurgeon.surgeon$dispatch("51929679", new Object[]{this, Integer.valueOf(spacingDp), Integer.valueOf(lastItemEndExtraDp)});
            return;
        }
        c cVar = this.e;
        RecyclerView recyclerView = this.b;
        recyclerView.removeItemDecoration(cVar);
        c cVar2 = new c((int) a(spacingDp), (int) a(lastItemEndExtraDp));
        this.e = cVar2;
        recyclerView.addItemDecoration(cVar2);
    }

    public final void setMaxDisplayCount(int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265422517")) {
            iSurgeon.surgeon$dispatch("265422517", new Object[]{this, Integer.valueOf(count)});
        } else {
            this.d.t(count);
        }
    }

    public final void setOnValueClickListener(@Nullable p<? super String, ? super String, l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689847750")) {
            iSurgeon.surgeon$dispatch("689847750", new Object[]{this, listener});
        } else {
            this.f = listener;
        }
    }

    public final void setTextItemConfig(@Nullable kv1.l<? super SkuTextItemView, l> config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137506383")) {
            iSurgeon.surgeon$dispatch("2137506383", new Object[]{this, config});
        } else {
            this.d.u(config);
        }
    }

    public final void setTitle(@Nullable String text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580704815")) {
            iSurgeon.surgeon$dispatch("-580704815", new Object[]{this, text});
            return;
        }
        LinearLayout linearLayout = this.a;
        linearLayout.removeAllViews();
        if (text == null || text.length() == 0) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextColor(Color.parseColor("#666666"));
        textView.setTextSize(12.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = (int) a(8.0f);
        linearLayout.addView(textView, layoutParams);
    }

    public final void shake() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490426503")) {
            iSurgeon.surgeon$dispatch("490426503", new Object[]{this});
            return;
        }
        float fA = a(8.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fA, -fA, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(2.0f));
        objectAnimatorOfFloat.start();
    }

    public /* synthetic */ SkuPropertyRowView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView$1] */
    @JvmOverloads
    public SkuPropertyRowView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(2131560977, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364857);
        i.e(viewFindViewById, "findViewById(R.id.ll_sku_title)");
        this.a = (LinearLayout) viewFindViewById;
        RecyclerView recyclerViewFindViewById = findViewById(2131366172);
        i.e(recyclerViewFindViewById, "findViewById(R.id.rv_sku_values)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.b = recyclerView;
        View viewFindViewById2 = findViewById(2131363551);
        i.e(viewFindViewById2, "findViewById(R.id.fl_sku_extra)");
        this.c = (FrameLayout) viewFindViewById2;
        this.e = new c((int) a(8.0f), 0);
        com.aliexpress.android.moduleaidetail.ui.sku.widget.b bVar = new com.aliexpress.android.moduleaidetail.ui.sku.widget.b(new kv1.a<p<? super String, ? super String, ? extends l>>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final p<String, String, l> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1235852099") ? (p) iSurgeon.surgeon$dispatch("1235852099", new Object[]{this}) : SkuPropertyRowView.this.f;
            }
        });
        this.d = bVar;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(bVar);
        recyclerView.addItemDecoration(this.e);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        int iA = (int) a(6.0f);
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        recyclerView.setPaddingRelative(0, iA, iA, 0);
        recyclerView.addOnItemTouchListener(new a(new n(context, new b())));
    }
}
