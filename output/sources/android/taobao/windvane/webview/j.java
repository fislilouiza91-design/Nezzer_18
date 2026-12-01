package android.taobao.windvane.webview;

import android.content.Context;
import android.taobao.windvane.view.AbstractNaviBar;
import android.taobao.windvane.view.WebErrorView;
import android.taobao.windvane.view.WebWaitingView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f1119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f1120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f1121f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f1116a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1117b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractNaviBar f1118c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1122g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f1123h = new AtomicBoolean(false);

    public j(Context context, View view) {
        this.f1121f = context;
        this.f1120e = view;
        this.f1119d = new LinearLayout(context);
    }

    public final void a() {
        View view = this.f1116a;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f1116a.setVisibility(8);
    }

    public final void b() {
        if (this.f1117b == null) {
            WebErrorView webErrorView = new WebErrorView(this.f1121f);
            this.f1117b = webErrorView;
            c(webErrorView);
        }
        LinearLayout linearLayout = this.f1119d;
        linearLayout.bringToFront();
        if (linearLayout.getVisibility() != 0) {
            linearLayout.setVisibility(0);
        }
    }

    public final void c(View view) {
        if (view != null) {
            AtomicBoolean atomicBoolean = this.f1123h;
            if (atomicBoolean.compareAndSet(false, true)) {
                this.f1117b = view;
                LinearLayout linearLayout = this.f1119d;
                linearLayout.setVisibility(8);
                ViewParent parent = this.f1117b.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(this.f1117b);
                }
                View view2 = this.f1120e;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                }
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams).addRule(14, 1);
                }
                linearLayout.addView(this.f1117b, layoutParams);
                linearLayout.setBackgroundColor(-1);
                linearLayout.setAlpha(1.0f);
                ViewParent parent2 = view2.getParent();
                if (parent2 != null) {
                    try {
                        if (linearLayout.getParent() == null) {
                            ((ViewGroup) parent2).addView(linearLayout, layoutParams);
                        }
                        atomicBoolean.set(false);
                    } catch (Exception unused) {
                        ViewParent parent3 = parent2.getParent();
                        if (parent3 != null && linearLayout.getParent() == null) {
                            ((ViewGroup) parent3).addView(linearLayout, layoutParams);
                        }
                        atomicBoolean.set(false);
                    }
                }
            }
        }
    }

    public final void d(View view) {
        if (view != null) {
            this.f1116a = view;
            view.setVisibility(8);
            ViewParent parent = this.f1116a.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.f1116a);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(14, 1);
            ViewParent parent2 = this.f1120e.getParent();
            if (parent2 != null) {
                try {
                    ((ViewGroup) parent2).addView(this.f1116a, layoutParams);
                } catch (Exception unused) {
                    ViewParent parent3 = parent2.getParent();
                    if (parent3 != null) {
                        ((ViewGroup) parent3).addView(this.f1116a, layoutParams);
                    }
                }
            }
        }
    }

    public final void e() {
        if (this.f1116a == null) {
            WebWaitingView webWaitingView = new WebWaitingView(this.f1121f);
            this.f1116a = webWaitingView;
            d(webWaitingView);
        }
        this.f1116a.bringToFront();
        if (this.f1116a.getVisibility() != 0) {
            this.f1116a.setVisibility(0);
        }
    }
}
