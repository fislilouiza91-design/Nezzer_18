package com.alibaba.felin.core.tips;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ViewTooltip$TooltipView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f12376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f12377c;
    protected View childView;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewTooltip$Position f12378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewTooltip$ALIGN f12379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.alibaba.felin.core.tips.f f12383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f12389o;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewTooltip$TooltipView.access$600(ViewTooltip$TooltipView.this);
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Animator.AnimatorListener f12391a;

        public b(Animator.AnimatorListener animatorListener) {
            this.f12391a = animatorListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f12391a.onAnimationEnd(animator);
            ViewTooltip$TooltipView.access$700(ViewTooltip$TooltipView.this);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewTooltip$TooltipView viewTooltip$TooltipView = ViewTooltip$TooltipView.this;
            if (viewTooltip$TooltipView.f12380f) {
                viewTooltip$TooltipView.remove();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewTooltip$TooltipView.this.remove();
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewTooltip$TooltipView viewTooltip$TooltipView = ViewTooltip$TooltipView.this;
            if (viewTooltip$TooltipView.getParent() != null) {
                ((ViewGroup) viewTooltip$TooltipView.getParent()).removeView(viewTooltip$TooltipView);
            }
        }
    }

    public class f implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Rect f12396a;

        public f(Rect rect) {
            this.f12396a = rect;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            Rect rect = this.f12396a;
            ViewTooltip$TooltipView viewTooltip$TooltipView = ViewTooltip$TooltipView.this;
            viewTooltip$TooltipView.b(rect);
            viewTooltip$TooltipView.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    public ViewTooltip$TooltipView(Context context) {
        super(context);
        this.f12375a = Color.parseColor("#1F7C82");
        this.f12378d = ViewTooltip$Position.BOTTOM;
        this.f12379e = ViewTooltip$ALIGN.CENTER;
        this.f12381g = true;
        this.f12382h = AEDetailVideoControllerView.ControllAutoHideDuration;
        this.f12383i = new com.alibaba.felin.core.tips.c();
        this.f12384j = 30;
        this.f12385k = 20;
        this.f12386l = 30;
        this.f12387m = 30;
        this.f12388n = 30;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.childView = textView;
        textView.setTextColor(-1);
        addView(this.childView, -2, -2);
        this.childView.setPadding(0, 0, 0, 0);
        Paint paint = new Paint(1);
        this.f12377c = paint;
        paint.setColor(this.f12375a);
        paint.setStyle(Paint.Style.FILL);
    }

    public static /* synthetic */ com.alibaba.felin.core.tips.d access$600(ViewTooltip$TooltipView viewTooltip$TooltipView) {
        viewTooltip$TooltipView.getClass();
        return null;
    }

    public static /* synthetic */ com.alibaba.felin.core.tips.e access$700(ViewTooltip$TooltipView viewTooltip$TooltipView) {
        viewTooltip$TooltipView.getClass();
        return null;
    }

    public final Path a(RectF rectF, float f12, float f13, float f14, float f15) {
        Path path = new Path();
        Rect rect = this.f12389o;
        if (rect == null) {
            return path;
        }
        float f16 = f12 < 0.0f ? 0.0f : f12;
        float f17 = f13 < 0.0f ? 0.0f : f13;
        float f18 = f15 < 0.0f ? 0.0f : f15;
        float f19 = f14 < 0.0f ? 0.0f : f14;
        ViewTooltip$Position viewTooltip$Position = this.f12378d;
        ViewTooltip$Position viewTooltip$Position2 = ViewTooltip$Position.RIGHT;
        float f22 = viewTooltip$Position == viewTooltip$Position2 ? 15.0f : 0.0f;
        ViewTooltip$Position viewTooltip$Position3 = ViewTooltip$Position.BOTTOM;
        float f23 = viewTooltip$Position == viewTooltip$Position3 ? 15.0f : 0.0f;
        ViewTooltip$Position viewTooltip$Position4 = ViewTooltip$Position.LEFT;
        float f24 = viewTooltip$Position == viewTooltip$Position4 ? 15.0f : 0.0f;
        ViewTooltip$Position viewTooltip$Position5 = ViewTooltip$Position.TOP;
        float f25 = viewTooltip$Position == viewTooltip$Position5 ? 15.0f : 0.0f;
        float f26 = f22 + rectF.left;
        float f27 = f23 + rectF.top;
        float f28 = rectF.right - f24;
        float f29 = rectF.bottom - f25;
        float fCenterX = rect.centerX() - getX();
        float f32 = f16 / 2.0f;
        float f33 = f26 + f32;
        path.moveTo(f33, f27);
        float f34 = f17;
        if (this.f12378d == viewTooltip$Position3) {
            path.lineTo(fCenterX - 15.0f, f27);
            path.lineTo(fCenterX, rectF.top);
            path.lineTo(fCenterX + 15.0f, f27);
        }
        float f35 = f34 / 2.0f;
        path.lineTo(f28 - f35, f27);
        path.quadTo(f28, f27, f28, f35 + f27);
        if (this.f12378d == viewTooltip$Position4) {
            float f36 = f29 / 2.0f;
            path.lineTo(f28, f36 - 15.0f);
            path.lineTo(rectF.right, f36);
            path.lineTo(f28, f36 + 15.0f);
        }
        float f37 = f19 / 2.0f;
        path.lineTo(f28, f29 - f37);
        path.quadTo(f28, f29, f28 - f37, f29);
        if (this.f12378d == viewTooltip$Position5) {
            path.lineTo(fCenterX + 15.0f, f29);
            path.lineTo(fCenterX, rectF.bottom);
            path.lineTo(fCenterX - 15.0f, f29);
        }
        float f38 = f18 / 2.0f;
        path.lineTo(f26 + f38, f29);
        path.quadTo(f26, f29, f26, f29 - f38);
        if (this.f12378d == viewTooltip$Position2) {
            float f39 = f29 / 2.0f;
            path.lineTo(f26, f39 + 15.0f);
            path.lineTo(rectF.left, f39);
            path.lineTo(f26, f39 - 15.0f);
        }
        path.lineTo(f26, f27 + f32);
        path.quadTo(f26, f27, f33, f27);
        path.close();
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public boolean adjustSize(Rect rect, int i12) {
        ViewTooltip$Position viewTooltip$Position;
        float width;
        int i13;
        float f12;
        int i14;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        boolean z12 = true;
        if (this.f12378d == ViewTooltip$Position.LEFT) {
            int width2 = getWidth();
            int i15 = rect.left;
            if (width2 > i15) {
                layoutParams.width = i15 - 30;
            } else if (this.f12378d == ViewTooltip$Position.RIGHT) {
                if (getWidth() + rect.right > i12) {
                    layoutParams.width = (i12 - rect.right) - 30;
                } else {
                    viewTooltip$Position = this.f12378d;
                    if (viewTooltip$Position != ViewTooltip$Position.TOP || viewTooltip$Position == ViewTooltip$Position.BOTTOM) {
                        width = (getWidth() - rect.width()) / 2.0f;
                        i13 = rect.right;
                        f12 = i12;
                        if (i13 + width > f12) {
                            float f13 = ((i13 + width) - f12) + 30.0f;
                            rect.left = (int) (rect.left - f13);
                            rect.right = (int) (i13 - f13);
                        } else {
                            i14 = rect.left;
                            if (i14 - width < 0.0f) {
                                float f14 = (0.0f - (i14 - width)) + 30.0f;
                                rect.left = (int) (i14 + f14);
                                rect.right = (int) (i13 + f14);
                            } else {
                                z12 = false;
                            }
                        }
                    } else {
                        z12 = false;
                    }
                }
            } else {
                viewTooltip$Position = this.f12378d;
                if (viewTooltip$Position != ViewTooltip$Position.TOP) {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i13 = rect.right;
                    f12 = i12;
                    if (i13 + width > f12) {
                        float f15 = ((i13 + width) - f12) + 30.0f;
                        rect.left = (int) (rect.left - f15);
                        rect.right = (int) (i13 - f15);
                    } else {
                        i14 = rect.left;
                        if (i14 - width < 0.0f) {
                            float f16 = (0.0f - (i14 - width)) + 30.0f;
                            rect.left = (int) (i14 + f16);
                            rect.right = (int) (i13 + f16);
                        } else {
                            z12 = false;
                        }
                    }
                } else {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i13 = rect.right;
                    f12 = i12;
                    if (i13 + width > f12) {
                        float f17 = ((i13 + width) - f12) + 30.0f;
                        rect.left = (int) (rect.left - f17);
                        rect.right = (int) (i13 - f17);
                    } else {
                        i14 = rect.left;
                        if (i14 - width < 0.0f) {
                            float f18 = (0.0f - (i14 - width)) + 30.0f;
                            rect.left = (int) (i14 + f18);
                            rect.right = (int) (i13 + f18);
                        } else {
                            z12 = false;
                        }
                    }
                }
            }
        } else if (this.f12378d == ViewTooltip$Position.RIGHT) {
            if (getWidth() + rect.right > i12) {
                layoutParams.width = (i12 - rect.right) - 30;
            } else {
                viewTooltip$Position = this.f12378d;
                if (viewTooltip$Position != ViewTooltip$Position.TOP) {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i13 = rect.right;
                    f12 = i12;
                    if (i13 + width > f12) {
                        float f19 = ((i13 + width) - f12) + 30.0f;
                        rect.left = (int) (rect.left - f19);
                        rect.right = (int) (i13 - f19);
                    } else {
                        i14 = rect.left;
                        if (i14 - width < 0.0f) {
                            float f110 = (0.0f - (i14 - width)) + 30.0f;
                            rect.left = (int) (i14 + f110);
                            rect.right = (int) (i13 + f110);
                        } else {
                            z12 = false;
                        }
                    }
                } else {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i13 = rect.right;
                    f12 = i12;
                    if (i13 + width > f12) {
                        float f111 = ((i13 + width) - f12) + 30.0f;
                        rect.left = (int) (rect.left - f111);
                        rect.right = (int) (i13 - f111);
                    } else {
                        i14 = rect.left;
                        if (i14 - width < 0.0f) {
                            float f112 = (0.0f - (i14 - width)) + 30.0f;
                            rect.left = (int) (i14 + f112);
                            rect.right = (int) (i13 + f112);
                        } else {
                            z12 = false;
                        }
                    }
                }
            }
        } else {
            viewTooltip$Position = this.f12378d;
            if (viewTooltip$Position != ViewTooltip$Position.TOP) {
                width = (getWidth() - rect.width()) / 2.0f;
                i13 = rect.right;
                f12 = i12;
                if (i13 + width > f12) {
                    float f113 = ((i13 + width) - f12) + 30.0f;
                    rect.left = (int) (rect.left - f113);
                    rect.right = (int) (i13 - f113);
                } else {
                    i14 = rect.left;
                    if (i14 - width < 0.0f) {
                        float f114 = (0.0f - (i14 - width)) + 30.0f;
                        rect.left = (int) (i14 + f114);
                        rect.right = (int) (i13 + f114);
                    } else {
                        z12 = false;
                    }
                }
            } else {
                width = (getWidth() - rect.width()) / 2.0f;
                i13 = rect.right;
                f12 = i12;
                if (i13 + width > f12) {
                    float f115 = ((i13 + width) - f12) + 30.0f;
                    rect.left = (int) (rect.left - f115);
                    rect.right = (int) (i13 - f115);
                } else {
                    i14 = rect.left;
                    if (i14 - width < 0.0f) {
                        float f116 = (0.0f - (i14 - width)) + 30.0f;
                        rect.left = (int) (i14 + f116);
                        rect.right = (int) (i13 + f116);
                    } else {
                        z12 = false;
                    }
                }
            }
        }
        setLayoutParams(layoutParams);
        postInvalidate();
        return z12;
    }

    public final void b(Rect rect) {
        setupPosition(rect);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        int i12 = this.f12384j;
        this.f12376b = a(rectF, i12, i12, i12, i12);
        startEnterAnimation();
        handleAutoRemove();
    }

    public void close() {
        remove();
    }

    public void handleAutoRemove() {
        if (this.f12380f) {
            setOnClickListener(new c());
        }
        if (this.f12381g) {
            postDelayed(new d(), this.f12382h);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f12376b;
        if (path != null) {
            canvas.drawPath(path, this.f12377c);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        RectF rectF = new RectF(0.0f, 0.0f, i12, i13);
        int i16 = this.f12384j;
        this.f12376b = a(rectF, i16, i16, i16, i16);
    }

    public void remove() {
        startExitAnimation(new e());
    }

    public void setAlign(ViewTooltip$ALIGN viewTooltip$ALIGN) {
        this.f12379e = viewTooltip$ALIGN;
        postInvalidate();
    }

    public void setAutoHide(boolean z12) {
        this.f12381g = z12;
    }

    public void setClickToHide(boolean z12) {
        this.f12380f = z12;
    }

    public void setColor(int i12) {
        this.f12375a = i12;
        this.f12377c.setColor(i12);
        postInvalidate();
    }

    public void setCorner(int i12) {
        this.f12384j = i12;
    }

    public void setCustomView(View view) {
        removeView(this.childView);
        this.childView = view;
        addView(view, -2, -2);
    }

    public void setDuration(long j12) {
        this.f12382h = j12;
    }

    public void setListenerDisplay(com.alibaba.felin.core.tips.d dVar) {
    }

    public void setListenerHide(com.alibaba.felin.core.tips.e eVar) {
    }

    public void setPosition(ViewTooltip$Position viewTooltip$Position) {
        this.f12378d = viewTooltip$Position;
        int i12 = com.alibaba.felin.core.tips.b.f12404a[viewTooltip$Position.ordinal()];
        if (i12 == 1) {
            setPadding(this.f12388n, this.f12385k, this.f12387m, this.f12386l + 15);
        } else if (i12 == 2) {
            setPadding(this.f12388n, this.f12385k + 15, this.f12387m, this.f12386l);
        } else if (i12 == 3) {
            setPadding(this.f12388n, this.f12385k, this.f12387m + 15, this.f12386l);
        } else if (i12 == 4) {
            setPadding(this.f12388n + 15, this.f12385k, this.f12387m, this.f12386l);
        }
        postInvalidate();
    }

    public void setText(String str) {
        View view = this.childView;
        if (view instanceof TextView) {
            ((TextView) view).setText(Html.fromHtml(str));
        }
        postInvalidate();
    }

    public void setTextColor(int i12) {
        View view = this.childView;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i12);
        }
        postInvalidate();
    }

    public void setTextSize(int i12, float f12) {
        View view = this.childView;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(i12, f12);
        }
        postInvalidate();
    }

    public void setTextTypeFace(Typeface typeface) {
        View view = this.childView;
        if (view instanceof TextView) {
            ((TextView) view).setTypeface(typeface);
        }
        postInvalidate();
    }

    public void setTooltipAnimation(com.alibaba.felin.core.tips.f fVar) {
        this.f12383i = fVar;
    }

    public void setup(Rect rect, int i12) {
        this.f12389o = new Rect(rect);
        Rect rect2 = new Rect(rect);
        if (adjustSize(rect2, i12)) {
            getViewTreeObserver().addOnPreDrawListener(new f(rect2));
        } else {
            b(rect2);
        }
    }

    public void setupPosition(Rect rect) {
        ViewTooltip$Position viewTooltip$Position = this.f12378d;
        ViewTooltip$Position viewTooltip$Position2 = ViewTooltip$Position.LEFT;
        int iWidth = 0;
        if (viewTooltip$Position != viewTooltip$Position2 && viewTooltip$Position != ViewTooltip$Position.RIGHT) {
            iWidth = this.f12379e == ViewTooltip$ALIGN.CENTER ? (int) ((rect.width() / 2.0f) - ((getWidth() * 1.0f) / 2.0f)) : 0;
            if (this.f12378d == ViewTooltip$Position.BOTTOM) {
                setTranslationY(rect.bottom);
                setTranslationX(rect.left + iWidth);
                return;
            } else {
                setTranslationY(rect.top - getHeight());
                setTranslationX(rect.left + iWidth);
                return;
            }
        }
        int height = getHeight();
        int iHeight = rect.height();
        int iMax = Math.max(iHeight, height);
        int iMin = Math.min(iHeight, height);
        int i12 = com.alibaba.felin.core.tips.b.f12405b[this.f12379e.ordinal()];
        if (i12 != 1 && i12 == 2) {
            iWidth = (int) ((iMin / 2.0f) + ((iMax * (-1.0f)) / 2.0f));
        }
        if (this.f12378d == viewTooltip$Position2) {
            setTranslationY(rect.top + iWidth);
            setTranslationX(rect.left - getWidth());
        } else {
            setTranslationY(rect.top + iWidth);
            setTranslationX(rect.right);
        }
    }

    public void startEnterAnimation() {
        com.alibaba.felin.core.tips.f fVar = this.f12383i;
        a aVar = new a();
        ((com.alibaba.felin.core.tips.c) fVar).getClass();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(400L).setListener(aVar);
    }

    public void startExitAnimation(Animator.AnimatorListener animatorListener) {
        com.alibaba.felin.core.tips.f fVar = this.f12383i;
        b bVar = new b(animatorListener);
        ((com.alibaba.felin.core.tips.c) fVar).getClass();
        animate().alpha(0.0f).setDuration(400L).setListener(bVar);
    }
}
