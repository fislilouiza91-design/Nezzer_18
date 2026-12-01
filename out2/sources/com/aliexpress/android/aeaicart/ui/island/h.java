package com.aliexpress.android.aeaicart.ui.island;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.payment.ui.widgets.s0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeaicart.types.island.IslandAtmos;
import com.aliexpress.android.aeaicart.types.island.IslandButton;
import com.aliexpress.android.aeaicart.types.island.IslandControl;
import com.aliexpress.android.aeaicart.types.island.ProgressRing;
import com.aliexpress.android.aeaicart.types.island.RingProgressStyle;
import com.aliexpress.android.aeaicart.ui.widget.island.CircularProgressBar;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;
    public final boolean b;

    @NotNull
    public final ke.f c;

    @NotNull
    public final Map<String, String> d;

    @NotNull
    public final Handler e;

    @Nullable
    public f f;
    public final Context g;

    @NotNull
    public final TextView h;

    @NotNull
    public final TextView i;

    @NotNull
    public final ViewGroup j;
    public int k;

    public h(@NotNull View view, boolean z, @NotNull ke.f fVar, @NotNull Map map) {
        kotlin.jvm.internal.i.f(view, "rootView");
        kotlin.jvm.internal.i.f(fVar, "pageTrack");
        this.a = view;
        this.b = z;
        this.c = fVar;
        this.d = map;
        this.e = new Handler(Looper.getMainLooper());
        this.g = view.getContext();
        View viewFindViewById = view.findViewById(2131367315);
        kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.…v_dynamic_island_content)");
        this.h = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131368074);
        kotlin.jvm.internal.i.e(viewFindViewById2, "rootView.findViewById(R.id.tv_to_cart)");
        this.i = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363531);
        kotlin.jvm.internal.i.e(viewFindViewById3, "rootView.findViewById(R.id.fl_progress_list)");
        this.j = (ViewGroup) viewFindViewById3;
        this.k = -1;
    }

    public static void a(h hVar, List list, IslandControl islandControl, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872931032")) {
            iSurgeon.surgeon$dispatch("-1872931032", new Object[]{hVar, list, islandControl, Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(hVar, "this$0");
            hVar.u(list, islandControl, z);
        }
    }

    public static void b(h hVar, List list, IslandControl islandControl, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656137895")) {
            iSurgeon.surgeon$dispatch("656137895", new Object[]{hVar, list, islandControl, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        kotlin.jvm.internal.i.f(list, "$list");
        hVar.s(list, islandControl, z);
    }

    public static void c(CircularProgressBar circularProgressBar, final ProgressRing progressRing, final RemoteImageView remoteImageView, final h hVar, final FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-542882257")) {
            iSurgeon.surgeon$dispatch("-542882257", new Object[]{circularProgressBar, progressRing, remoteImageView, hVar, frameLayout});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        circularProgressBar.setProgressWithoutAnim((int) progressRing.getLastStageProgress());
        remoteImageView.load(progressRing.ringIcon);
        circularProgressBar.setProgress((int) progressRing.getStageProgress(), new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.island.IslandViewHolder$bindProgressAndIcon$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m116invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m116invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1294484233")) {
                    iSurgeon2.surgeon$dispatch("-1294484233", new Object[]{this});
                    return;
                }
                this.this$0.v(progressRing, frameLayout);
                ScaleAnimation scaleAnimation = new ScaleAnimation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(200L);
                scaleAnimation.setRepeatCount(0);
                remoteImageView.startAnimation(scaleAnimation);
            }
        });
    }

    public static void d(h hVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-399099586")) {
            iSurgeon.surgeon$dispatch("-399099586", new Object[]{hVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        try {
            String page = hVar.c.getPage();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(hVar.d);
            l lVar = l.a;
            ke.i.F(page, "Click_island", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        boolean z = hVar.b;
        Context context = hVar.g;
        if (z) {
            hVar.i(context);
        } else {
            Nav.d(context).z("https://m.aliexpress.com/shopcart/detail.htm");
        }
    }

    public final void e(@Nullable final List<? extends IslandAtmos> list, @Nullable final IslandControl islandControl, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245026018")) {
            iSurgeon.surgeon$dispatch("-245026018", new Object[]{this, list, islandControl, Boolean.valueOf(z)});
            return;
        }
        this.k = -1;
        List<? extends IslandAtmos> list2 = list;
        View view = this.a;
        if (list2 == null || list2.isEmpty()) {
            view.setVisibility(8);
            return;
        }
        t();
        if (view.getVisibility() != 8) {
            view.setVisibility(0);
            u(list, islandControl, z);
        } else {
            view.setVisibility(0);
            this.h.setText("   ");
            view.postDelayed(new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.island.e
                @Override // java.lang.Runnable
                public final void run() {
                    h.a(this.a, list, islandControl, z);
                }
            }, 10L);
        }
    }

    public final void f(final CircularProgressBar circularProgressBar, final ProgressRing progressRing, boolean z, final FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-680358854")) {
            iSurgeon.surgeon$dispatch("-680358854", new Object[]{this, circularProgressBar, progressRing, Boolean.valueOf(z), frameLayout});
            return;
        }
        RingProgressStyle ringProgressStyle = progressRing.ringProgressStyle;
        circularProgressBar.setBackgroundPaintColor(i.a(ringProgressStyle != null ? ringProgressStyle.backgroundColor : null, "#000000"));
        RingProgressStyle ringProgressStyle2 = progressRing.ringProgressStyle;
        int iA = i.a(ringProgressStyle2 != null ? ringProgressStyle2.startColor : null, "#000000");
        RingProgressStyle ringProgressStyle3 = progressRing.ringProgressStyle;
        circularProgressBar.setProgressGradientColors(new int[]{iA, i.a(ringProgressStyle3 != null ? ringProgressStyle3.endColor : null, "#000000")});
        final RemoteImageView remoteImageViewFindViewById = frameLayout.findViewById(2131365848);
        remoteImageViewFindViewById.setVisibility(8);
        if (!z) {
            circularProgressBar.postDelayed(new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.island.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.c(circularProgressBar, progressRing, remoteImageViewFindViewById, this, frameLayout);
                }
            }, 400L);
        } else {
            circularProgressBar.setProgressWithoutAnim((int) progressRing.getStageProgress());
            v(progressRing, frameLayout);
        }
    }

    public final void g(@NotNull TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391655162")) {
            iSurgeon.surgeon$dispatch("-1391655162", new Object[]{this, textView});
            return;
        }
        kotlin.jvm.internal.i.f(textView, "button");
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.95f, 1.0f, 0.95f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(1000L);
        scaleAnimation.setRepeatCount(Integer.MAX_VALUE);
        scaleAnimation.setRepeatMode(2);
        textView.startAnimation(scaleAnimation);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401416773")) {
            iSurgeon.surgeon$dispatch("1401416773", new Object[]{this});
        } else {
            this.e.removeCallbacksAndMessages(null);
        }
    }

    public final void i(@Nullable Context context) {
        Object obj;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentNameA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573955632")) {
            iSurgeon.surgeon$dispatch("-573955632", new Object[]{this, context});
            return;
        }
        if (context == null) {
            return;
        }
        try {
            String className = null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.finish();
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager != null ? activityManager.getRunningTasks(1) : null;
            if (runningTasks != null && (runningTaskInfo = (ActivityManager.RunningTaskInfo) y.J(0, runningTasks)) != null && (componentNameA = com.alibaba.aliexpresshd.home.ui.c.a(runningTaskInfo)) != null) {
                className = componentNameA.getClassName();
            }
            if (!kotlin.jvm.internal.i.a(className, "com.alibaba.aliexpresshd.home.ui.MainActivity") && !kotlin.jvm.internal.i.a(className, "com.aliexpress.app.FirstActivity")) {
                Nav.d(context).z("https://m.aliexpress.com/shopcart/detail.htm");
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.d("IslandViewHolder", th2, new Object[0]);
        }
    }

    @NotNull
    public final TextView j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1735809973") ? (TextView) iSurgeon.surgeon$dispatch("-1735809973", new Object[]{this}) : this.i;
    }

    @NotNull
    public final TextView k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "899395964") ? (TextView) iSurgeon.surgeon$dispatch("899395964", new Object[]{this}) : this.h;
    }

    public final Context l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2042516746") ? (Context) iSurgeon.surgeon$dispatch("2042516746", new Object[]{this}) : this.g;
    }

    @NotNull
    public final ke.f m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1618644064") ? (ke.f) iSurgeon.surgeon$dispatch("-1618644064", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Map<String, String> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453342456") ? (Map) iSurgeon.surgeon$dispatch("1453342456", new Object[]{this}) : this.d;
    }

    @NotNull
    public final View o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1351417860") ? (View) iSurgeon.surgeon$dispatch("1351417860", new Object[]{this}) : this.a;
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012422064")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1012422064", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void q(@Nullable IslandAtmos islandAtmos) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583406999")) {
            iSurgeon.surgeon$dispatch("1583406999", new Object[]{this, islandAtmos});
            return;
        }
        if (islandAtmos == null) {
            return;
        }
        View.OnClickListener s0Var = new s0(this, 1);
        View view = this.a;
        view.setOnClickListener(s0Var);
        View viewFindViewById = view.findViewById(2131368326);
        viewFindViewById.setVisibility(8);
        viewFindViewById.setVisibility(0);
        String str = islandAtmos.text;
        TextView textView = this.h;
        textView.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView, str) : null);
        IslandButton islandButton = islandAtmos.button;
        TextView textView2 = this.i;
        if (islandButton == null || !islandButton.showButton) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        Drawable background = textView2.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            IslandButton islandButton2 = islandAtmos.button;
            gradientDrawable.setColor(i.a(islandButton2 != null ? islandButton2.bgColor : null, "#fa70a6"));
        }
        IslandButton islandButton3 = islandAtmos.button;
        textView2.setText(islandButton3 != null ? islandButton3.text : null);
        ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = d.a(6);
        }
        textView2.setTextSize(1, 14.0f);
        textView.setTextSize(1, 14.0f);
        int iMeasureText = (int) (textView2.getPaint().measureText(textView2.getText().toString()) + d.a(36));
        textView2.setMinWidth(iMeasureText);
        textView2.getLayoutParams().width = iMeasureText;
        g(textView2);
        textView.setMaxWidth((com.aliexpress.service.utils.a.i(this.g) - iMeasureText) - d.a(SecExceptionCode.SEC_ERROR_INIT_SO_NOT_EXIST));
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816141211") ? ((Boolean) iSurgeon.surgeon$dispatch("-1816141211", new Object[]{this})).booleanValue() : this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.aliexpress.android.aeaicart.ui.island.f, java.lang.Runnable] */
    public final void s(final List<? extends IslandAtmos> list, final IslandControl islandControl, final boolean z) {
        IslandAtmos islandAtmos;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462918309")) {
            iSurgeon.surgeon$dispatch("-1462918309", new Object[]{this, list, islandControl, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-17188631")) {
            islandAtmos = (IslandAtmos) iSurgeon2.surgeon$dispatch("-17188631", new Object[]{this, list, islandControl, Boolean.valueOf(z)});
        } else if (list == null) {
            islandAtmos = null;
        } else if (islandControl == null || islandControl.carouselCount == 0 || list.size() == 1) {
            islandAtmos = list.get(0);
        } else {
            int i2 = this.k;
            this.k = i2 + 1;
            if ((i2 + 2) / list.size() < islandControl.carouselCount) {
                ?? r0 = new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.island.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.b(this.a, list, islandControl, z);
                    }
                };
                this.f = r0;
                Handler handler = this.e;
                long jB = d.b(islandControl.showDuration);
                Long lValueOf = Long.valueOf(jB);
                if (jB <= 0) {
                    lValueOf = null;
                }
                handler.postDelayed(r0, (lValueOf != null ? lValueOf.longValue() : 3L) * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC));
            }
            islandAtmos = list.get(this.k % list.size());
        }
        ArrayList<ProgressRing> arrayList = islandAtmos != null ? islandAtmos.progressRingList : null;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "532542106")) {
            iSurgeon3.surgeon$dispatch("532542106", new Object[]{this, arrayList, Boolean.valueOf(z)});
        } else {
            ViewGroup viewGroup = this.j;
            if (arrayList == null || arrayList.isEmpty()) {
                viewGroup.removeAllViews();
                viewGroup.setVisibility(8);
            } else {
                viewGroup.setVisibility(0);
                if (viewGroup.getChildCount() != arrayList.size()) {
                    viewGroup.removeAllViews();
                    int i3 = 0;
                    for (Object obj : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            r.l();
                            throw null;
                        }
                        ProgressRing progressRing = (ProgressRing) obj;
                        if (progressRing.showRingProgress) {
                            View viewInflate = LayoutInflater.from(this.g).inflate(2131559458, (ViewGroup) null, false);
                            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                            FrameLayout frameLayout = (FrameLayout) viewInflate;
                            frameLayout.findViewById(2131368368).setVisibility(i3 == 0 ? 8 : 0);
                            View viewFindViewById = frameLayout.findViewById(2131362773);
                            kotlin.jvm.internal.i.e(viewFindViewById, "pbContainer.findViewById(R.id.circle_progress_bar)");
                            f((CircularProgressBar) viewFindViewById, progressRing, z, frameLayout);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams.setMarginStart(d.a(8) * i3);
                            l lVar = l.a;
                            viewGroup.addView(frameLayout, 0, layoutParams);
                        }
                        i3 = i4;
                    }
                } else {
                    for (Object obj2 : arrayList) {
                        int i5 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        ProgressRing progressRing2 = (ProgressRing) obj2;
                        View childAt = viewGroup.getChildAt((arrayList.size() - i) - 1);
                        FrameLayout frameLayout2 = childAt instanceof FrameLayout ? (FrameLayout) childAt : null;
                        CircularProgressBar circularProgressBar = frameLayout2 != null ? (CircularProgressBar) frameLayout2.findViewById(2131362773) : null;
                        if (circularProgressBar != null) {
                            if (progressRing2.showRingProgress) {
                                kotlin.jvm.internal.i.c(frameLayout2);
                                f(circularProgressBar, progressRing2, z, frameLayout2);
                            } else {
                                circularProgressBar.setVisibility(8);
                            }
                        }
                        i = i5;
                    }
                }
            }
        }
        q(islandAtmos);
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734894452")) {
            iSurgeon.surgeon$dispatch("-734894452", new Object[]{this});
            return;
        }
        f fVar = this.f;
        if (fVar != null) {
            this.e.removeCallbacks(fVar);
        }
    }

    public final void u(List<? extends IslandAtmos> list, IslandControl islandControl, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325524691")) {
            iSurgeon.surgeon$dispatch("325524691", new Object[]{this, list, islandControl, Boolean.valueOf(z)});
            return;
        }
        xm.a aVar = new xm.a();
        aVar.a = "AECartIslandViewDidShow";
        vm.e.a().e(aVar, EventMode.BROADCAST);
        ju.a.a.a(new LinkedHashMap(), "AECartIslandViewDidShow");
        try {
            String page = this.c.getPage();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.d);
            l lVar = l.a;
            ke.i.f(page, "Show_island", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        s(list, islandControl, z);
    }

    public final void v(ProgressRing progressRing, FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085172409")) {
            iSurgeon.surgeon$dispatch("-1085172409", new Object[]{this, progressRing, frameLayout});
            return;
        }
        RemoteImageView remoteImageViewFindViewById = frameLayout.findViewById(2131365848);
        String str = progressRing.ringIcon;
        if (str == null || str.length() == 0) {
            remoteImageViewFindViewById.setVisibility(8);
        } else {
            remoteImageViewFindViewById.load(progressRing.ringIcon);
            remoteImageViewFindViewById.setVisibility(0);
        }
    }
}
