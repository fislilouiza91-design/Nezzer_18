package com.etao.feimagesearch.result;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.JSON;
import com.etao.feimagesearch.ui.CornerView;
import com.etao.feimagesearch.ui.DetectView;
import com.etao.feimagesearch.ui.IntelliLoadingView;
import com.etao.feimagesearch.ui.e.a;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements View.OnClickListener, bg1.b.a {
    public static final Rect w;
    public final Activity a;
    public final IrpPresenter b;
    public FirstChildOffsetView c;
    public ImageView d;
    public View e;
    public View f;
    public CornerView g;
    public RelativeLayout h;
    public IntelliLoadingView i;
    public View j;
    public LinearLayout k;
    public View l;
    public ScrollInterceptView m;
    public o n;
    public ig1.a o;
    public com.etao.feimagesearch.ui.e p;
    public bg1.b q;
    public bg1.a s;
    public final com.aliexpress.module.imagesearch.irp.a v;
    public boolean r = false;
    public int t = -1;
    public boolean u = true;

    static {
        new RectF();
        w = new Rect();
    }

    public k(Activity activity, IrpPresenter irpPresenter, com.aliexpress.module.imagesearch.irp.a aVar) {
        this.b = irpPresenter;
        this.a = activity;
        this.v = aVar;
    }

    public final void a(String str, HashMap map) {
        ig1.a aVar;
        WVUCWebView wVUCWebView;
        if (this.v == null && (aVar = this.o) != null && aVar.c == null && aVar.e == null && (wVUCWebView = aVar.d) != null) {
            wVUCWebView.fireEvent(str, map == null ? "" : JSON.toJSONString(map));
        }
    }

    public final DetectView b() {
        bg1.b bVar = this.q;
        if (bVar == null) {
            return null;
        }
        return bVar.a;
    }

    public final void c(Rect rect) {
        int offset = this.c.getOffset();
        View childAt = this.c.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        int measuredWidth = childAt.getMeasuredWidth();
        rect.top = offset;
        rect.bottom = offset + measuredHeight;
        rect.left = 0;
        rect.right = measuredWidth;
    }

    public final void d() {
        this.h.setVisibility(8);
        this.p.a();
        if (this.u) {
            this.q.a.setEditable(true);
        } else {
            this.q.a.setEditable(false);
        }
        this.g.setVisibility(8);
    }

    public final void e(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        this.d.setImageBitmap(bitmap);
        this.n.f = bitmap;
        Activity activity = this.a;
        float fC = (am1.d.c(activity) * 1.0f) / bitmap.getWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.width = am1.d.c(activity);
        layoutParams.height = (int) (bitmap.getHeight() * fC);
        this.d.setLayoutParams(layoutParams);
        this.c.setCenter(true);
    }

    public final void f(String str, boolean z) {
        this.h.setVisibility(0);
        if (z) {
            this.e.setVisibility(8);
            this.i.setVisibility(0);
            this.i.setText(str);
            this.p.a();
            this.j.setVisibility(8);
        } else {
            this.i.setVisibility(8);
            com.etao.feimagesearch.ui.e eVar = this.p;
            if (eVar.e == null) {
                eVar.a = com.google.android.play.core.splitinstall.internal.p.b(eVar.a);
                eVar.b = com.google.android.play.core.splitinstall.internal.p.b(eVar.b);
                ViewGroup viewGroup = eVar.h;
                Context context = viewGroup.getContext();
                FrameLayout frameLayout = new FrameLayout(context);
                eVar.e = frameLayout;
                frameLayout.setVisibility(8);
                FrameLayout frameLayout2 = eVar.e;
                int i = eVar.b;
                int i2 = eVar.a;
                frameLayout2.setLayoutParams(new ViewGroup.LayoutParams((i + i2) * 2, i2));
                eVar.c = new View(context);
                eVar.d = new View(context);
                eVar.e.addView(eVar.c);
                eVar.e.addView(eVar.d);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eVar.c.getLayoutParams();
                int i3 = eVar.a;
                layoutParams.width = i3;
                layoutParams.height = i3;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) eVar.d.getLayoutParams();
                int i4 = eVar.a;
                layoutParams2.width = i4;
                layoutParams2.height = i4;
                eVar.c.setX(eVar.b);
                eVar.d.setX(eVar.b + eVar.a);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(eVar.a / 2);
                gradientDrawable.setColor(Color.parseColor("#FF8A1D"));
                eVar.c.setBackgroundDrawable(gradientDrawable);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(eVar.a / 2);
                gradientDrawable2.setColor(Color.parseColor("#FA3245"));
                eVar.d.setBackgroundDrawable(gradientDrawable2);
                viewGroup.addView(eVar.e);
                eVar.f = new AnimatorSet();
                View view = eVar.d;
                ObjectAnimator duration = ObjectAnimator.ofFloat(view, "X", view.getX(), (eVar.b * 2) + eVar.a).setDuration(300L);
                duration.setInterpolator(new DecelerateInterpolator());
                duration.setRepeatCount(1);
                duration.setRepeatMode(2);
                View view2 = eVar.c;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(view2, "X", view2.getX(), BitmapDescriptorFactory.HUE_RED).setDuration(300L);
                duration2.setInterpolator(new DecelerateInterpolator());
                duration2.setRepeatCount(1);
                duration2.setRepeatMode(2);
                eVar.f.playSequentially(duration, duration2);
                com.etao.feimagesearch.ui.e.a aVar = eVar.new a();
                eVar.g = aVar;
                eVar.f.addListener(aVar);
            }
            eVar.e.setVisibility(0);
            if (eVar.f.isRunning()) {
                eVar.f.removeAllListeners();
                eVar.f.end();
            }
            eVar.f.addListener(eVar.g);
            eVar.f.start();
            this.j.setVisibility(0);
        }
        this.q.a.setEditable(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.l) {
            IrpPresenter irpPresenter = this.b;
            irpPresenter.d.getClass();
            xf1.f.a.g(n.d, "Cancel", xf1.f.a(new String[0]));
            xf1.f.a.a("cancelled", "user cancelled");
            irpPresenter.b.b();
        }
    }
}
