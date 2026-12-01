package com.aliexpress.android.placeorder.ui.header;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterViewFlipper;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.f;
import com.aliexpress.android.placeorder.types.FlipperItem;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v80.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/aliexpress/android/placeorder/ui/header/PlaceOrderHeaderView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/types/FlipperItem;", "flipperList", "Lkotlin/l;", "setupFlipper", "(Ljava/util/List;)V", InitSecurityBridge.BLANK_STRING, "titleStr", "securityTitle", "stepMode", "initToolBar", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Lkotlin/Function0;", "g", "Lkv1/a;", "getOnBackClickListener", "()Lkv1/a;", "setOnBackClickListener", "(Lkv1/a;)V", "onBackClickListener", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PlaceOrderHeaderView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String STEP_MODE_THREE = "STEP_MODE_THREE";

    @NotNull
    public static final String STEP_MODE_TWO = "STEP_MODE_TWO";

    @NotNull
    public final TextView a;

    @NotNull
    public final LinearLayout b;

    @NotNull
    public final AppCompatTextView c;

    @NotNull
    public final TextView d;

    @NotNull
    public final AdapterViewFlipper e;

    @NotNull
    public final b f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public a<l> onBackClickListener;
    public static final int h = Color.parseColor("#4BA80C");
    public static final int i = Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceOrderHeaderView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(PlaceOrderHeaderView placeOrderHeaderView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349085085")) {
            iSurgeon.surgeon$dispatch("-349085085", new Object[]{placeOrderHeaderView, view});
            return;
        }
        a<l> aVar = placeOrderHeaderView.onBackClickListener;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initToolBar$default(PlaceOrderHeaderView placeOrderHeaderView, String str, String str2, List list, String str3, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            list = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        placeOrderHeaderView.initToolBar(str, str2, list, str3);
    }

    private final void setupFlipper(List<FlipperItem> flipperList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346373271")) {
            iSurgeon.surgeon$dispatch("-346373271", new Object[]{this, flipperList});
            return;
        }
        List<FlipperItem> list = flipperList;
        AdapterViewFlipper adapterViewFlipper = this.e;
        if (list == null || list.isEmpty()) {
            adapterViewFlipper.setVisibility(8);
            return;
        }
        adapterViewFlipper.setVisibility(0);
        this.f.c(flipperList);
        if (flipperList.size() <= 1) {
            adapterViewFlipper.stopFlipping();
        } else {
            adapterViewFlipper.setAutoStart(false);
            adapterViewFlipper.postDelayed(new b8.a(this, 5), 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupFlipper$lambda-4, reason: not valid java name */
    public static final void m897setupFlipper$lambda4(PlaceOrderHeaderView placeOrderHeaderView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916122858")) {
            iSurgeon.surgeon$dispatch("-1916122858", new Object[]{placeOrderHeaderView});
            return;
        }
        i.f(placeOrderHeaderView, "this$0");
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(placeOrderHeaderView.getContext(), 2130837537);
        ObjectAnimator objectAnimator = animatorLoadAnimator instanceof ObjectAnimator ? (ObjectAnimator) animatorLoadAnimator : null;
        AdapterViewFlipper adapterViewFlipper = placeOrderHeaderView.e;
        if (objectAnimator != null) {
            adapterViewFlipper.setInAnimation(objectAnimator);
        }
        Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(placeOrderHeaderView.getContext(), 2130837538);
        ObjectAnimator objectAnimator2 = animatorLoadAnimator2 instanceof ObjectAnimator ? (ObjectAnimator) animatorLoadAnimator2 : null;
        if (objectAnimator2 != null) {
            adapterViewFlipper.setOutAnimation(objectAnimator2);
        }
        adapterViewFlipper.startFlipping();
    }

    @Nullable
    public final a<l> getOnBackClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1832925678") ? (a) iSurgeon.surgeon$dispatch("-1832925678", new Object[]{this}) : this.onBackClickListener;
    }

    public final void initToolBar(@Nullable String titleStr, @Nullable String securityTitle, @Nullable List<FlipperItem> flipperList, @Nullable String stepMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010438141")) {
            iSurgeon.surgeon$dispatch("-2010438141", new Object[]{this, titleStr, securityTitle, flipperList, stepMode});
            return;
        }
        if (titleStr == null) {
            titleStr = InitSecurityBridge.BLANK_STRING;
        }
        TextView textView = this.a;
        textView.setText(titleStr);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1794676758");
        LinearLayout linearLayout = this.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1794676758", new Object[]{this, securityTitle, stepMode});
        } else {
            boolean zA = i.a(stepMode, STEP_MODE_TWO);
            boolean zA2 = i.a(stepMode, STEP_MODE_THREE);
            if (zA || zA2) {
                linearLayout.setVisibility(0);
                TextView textView2 = this.d;
                if (securityTitle != null && securityTitle.length() != 0) {
                    textView2.setText(securityTitle);
                }
                int i2 = zA ? h : i;
                this.c.setTextColor(i2);
                textView2.setTextColor(i2);
            } else {
                linearLayout.setVisibility(8);
            }
        }
        setupFlipper(flipperList);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "438171541")) {
            iSurgeon3.surgeon$dispatch("438171541", new Object[]{this});
        } else {
            textView.setTextSize(2, ((this.e.getVisibility() == 0) || (linearLayout.getVisibility() == 0)) ? 16.0f : 18.0f);
        }
    }

    public final void setOnBackClickListener(@Nullable a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033017406")) {
            iSurgeon.surgeon$dispatch("1033017406", new Object[]{this, aVar});
        } else {
            this.onBackClickListener = aVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceOrderHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ PlaceOrderHeaderView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceOrderHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        String string;
        super(context, attributeSet, i2);
        i.f(context, "context");
        b bVar = new b(context);
        this.f = bVar;
        View viewInflate = LayoutInflater.from(context).inflate(2131559533, (ViewGroup) this, true);
        AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131364109);
        i.e(appCompatTextViewFindViewById, "findViewById(R.id.iv_back_arrow)");
        AppCompatTextView appCompatTextView = appCompatTextViewFindViewById;
        View viewFindViewById = viewInflate.findViewById(2131367730);
        i.e(viewFindViewById, "findViewById(R.id.tv_po_title)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131366284);
        i.e(viewFindViewById2, "findViewById(R.id.security_container)");
        this.b = (LinearLayout) viewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById2 = viewInflate.findViewById(2131364385);
        i.e(appCompatTextViewFindViewById2, "findViewById(R.id.iv_security)");
        this.c = appCompatTextViewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131367875);
        i.e(viewFindViewById3, "findViewById(R.id.tv_security)");
        this.d = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131366875);
        i.e(viewFindViewById4, "findViewById(R.id.toolbar_flipper)");
        AdapterViewFlipper adapterViewFlipper = (AdapterViewFlipper) viewFindViewById4;
        this.e = adapterViewFlipper;
        adapterViewFlipper.setAdapter(bVar);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39674210")) {
            iSurgeon.surgeon$dispatch("39674210", new Object[]{this});
            return;
        }
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            string = getContext().getString(2131888419);
        } else {
            string = getContext().getString(2131888415);
        }
        appCompatTextView.setText(string);
        appCompatTextView.setOnClickListener(new f(this, 1));
    }
}
