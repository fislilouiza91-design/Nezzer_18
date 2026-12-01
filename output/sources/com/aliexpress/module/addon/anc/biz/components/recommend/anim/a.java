package com.aliexpress.module.addon.anc.biz.components.recommend.anim;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f28063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Point f28064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Point f28065c = new Point();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f28066d;

    public a(@NotNull Activity activity) {
        this.f28063a = activity;
    }

    public final void a(@Nullable Point point, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886122149")) {
            iSurgeon.surgeon$dispatch("-886122149", new Object[]{this, point, str});
        } else {
            if (point == null) {
                return;
            }
            this.f28064b = point;
            this.f28066d = str;
        }
    }

    public final void b() {
        View decorView;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984535636")) {
            iSurgeon.surgeon$dispatch("-984535636", new Object[]{this});
            return;
        }
        if (this.f28064b == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-51363320");
        Point point = this.f28065c;
        Activity activity = this.f28063a;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-51363320", new Object[]{this, Boolean.FALSE})).booleanValue();
        } else {
            Window window = activity.getWindow();
            View viewFindViewWithTag = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewWithTag("tag_dynamic_island");
            if (viewFindViewWithTag == null) {
                point.x = com.aliexpress.service.utils.a.a(activity, 30.0f);
                point.y = activity.getResources().getDisplayMetrics().heightPixels - point.x;
                if (com.aliexpress.service.utils.a.p(activity)) {
                    point.x = activity.getResources().getDisplayMetrics().widthPixels - point.x;
                }
            } else {
                int[] iArr = new int[2];
                viewFindViewWithTag.getLocationOnScreen(iArr);
                if (viewFindViewWithTag.getHeight() == 0 || viewFindViewWithTag.getWidth() == 0) {
                    point.x = (activity.getResources().getDisplayMetrics().widthPixels / 2) - com.aliexpress.service.utils.a.a(activity, 10.0f);
                    point.y = iArr[1] - com.aliexpress.service.utils.a.a(activity, 45.0f);
                } else {
                    point.x = ((viewFindViewWithTag.getWidth() / 2) + iArr[0]) - com.aliexpress.service.utils.a.a(activity, 5.0f);
                    point.y = iArr[1] - com.aliexpress.service.utils.a.a(activity, 5.0f);
                }
            }
        }
        if (!zBooleanValue) {
            this.f28064b = null;
            return;
        }
        Point point2 = this.f28064b;
        if (point2 != null) {
            BezierAnimatorView bezierAnimatorView = new BezierAnimatorView(activity);
            bezierAnimatorView.setLayoutParams(new ViewGroup.LayoutParams(com.aliexpress.service.utils.a.a(activity, 24.0f), com.aliexpress.service.utils.a.a(activity, 24.0f)));
            String str = this.f28066d;
            if (str != null) {
                bezierAnimatorView.load(str);
            }
            bezierAnimatorView.setStartPosition(point2);
            Window window2 = activity.getWindow();
            View decorView2 = window2 != null ? window2.getDecorView() : null;
            ViewGroup viewGroup = decorView2 instanceof ViewGroup ? (ViewGroup) decorView2 : null;
            if (viewGroup != null) {
                viewGroup.addView(bezierAnimatorView);
            }
            bezierAnimatorView.setEndPosition(point);
            bezierAnimatorView.startBeizerAnimation();
        }
        this.f28064b = null;
    }
}
