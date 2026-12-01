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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ViewTooltip$TooltipView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f10267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f10268c;
    protected View childView;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewTooltip$Position f10269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewTooltip$ALIGN f10270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.alibaba.felin.core.tips.f f10274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f10280o;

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
        public final /* synthetic */ Animator.AnimatorListener f10282a;

        public b(Animator.AnimatorListener animatorListener) {
            this.f10282a = animatorListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f10282a.onAnimationEnd(animator);
            ViewTooltip$TooltipView.access$700(ViewTooltip$TooltipView.this);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewTooltip$TooltipView viewTooltip$TooltipView = ViewTooltip$TooltipView.this;
            if (viewTooltip$TooltipView.f10271f) {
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
        public final /* synthetic */ Rect f10287a;

        public f(Rect rect) {
            this.f10287a = rect;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            Rect rect = this.f10287a;
            ViewTooltip$TooltipView viewTooltip$TooltipView = ViewTooltip$TooltipView.this;
            viewTooltip$TooltipView.b(rect);
            viewTooltip$TooltipView.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    public ViewTooltip$TooltipView(Context context) {
        super(context);
        this.f10266a = Color.parseColor("#1F7C82");
        this.f10269d = ViewTooltip$Position.BOTTOM;
        this.f10270e = ViewTooltip$ALIGN.CENTER;
        this.f10272g = true;
        this.f10273h = 4000L;
        this.f10274i = new com.alibaba.felin.core.tips.c();
        this.f10275j = 30;
        this.f10276k = 20;
        this.f10277l = 30;
        this.f10278m = 30;
        this.f10279n = 30;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.childView = textView;
        textView.setTextColor(-1);
        addView(this.childView, -2, -2);
        this.childView.setPadding(0, 0, 0, 0);
        Paint paint = new Paint(1);
        this.f10268c = paint;
        paint.setColor(this.f10266a);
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

    public final Path a(RectF rectF, float f10, float f11, float f12, float f13) {
        Path path = new Path();
        Rect rect = this.f10280o;
        if (rect == null) {
            return path;
        }
        float f14 = f10 < 0.0f ? 0.0f : f10;
        float f15 = f11 < 0.0f ? 0.0f : f11;
        float f16 = f13 < 0.0f ? 0.0f : f13;
        float f17 = f12 < 0.0f ? 0.0f : f12;
        ViewTooltip$Position viewTooltip$Position = this.f10269d;
        ViewTooltip$Position viewTooltip$Position2 = ViewTooltip$Position.RIGHT;
        float f18 = viewTooltip$Position == viewTooltip$Position2 ? 15.0f : 0.0f;
        ViewTooltip$Position viewTooltip$Position3 = ViewTooltip$Position.BOTTOM;
        float f19 = viewTooltip$Position == viewTooltip$Position3 ? 15.0f : 0.0f;
        ViewTooltip$Position viewTooltip$Position4 = ViewTooltip$Position.LEFT;
        float f20 = viewTooltip$Position == viewTooltip$Position4 ? 15.0f : 0.0f;
        ViewTooltip$Position viewTooltip$Position5 = ViewTooltip$Position.TOP;
        float f21 = viewTooltip$Position == viewTooltip$Position5 ? 15.0f : 0.0f;
        float f22 = f18 + rectF.left;
        float f23 = f19 + rectF.top;
        float f24 = rectF.right - f20;
        float f25 = rectF.bottom - f21;
        float fCenterX = rect.centerX() - getX();
        float f26 = f14 / 2.0f;
        float f27 = f22 + f26;
        path.moveTo(f27, f23);
        float f28 = f15;
        if (this.f10269d == viewTooltip$Position3) {
            path.lineTo(fCenterX - 15.0f, f23);
            path.lineTo(fCenterX, rectF.top);
            path.lineTo(fCenterX + 15.0f, f23);
        }
        float f29 = f28 / 2.0f;
        path.lineTo(f24 - f29, f23);
        path.quadTo(f24, f23, f24, f29 + f23);
        if (this.f10269d == viewTooltip$Position4) {
            float f30 = f25 / 2.0f;
            path.lineTo(f24, f30 - 15.0f);
            path.lineTo(rectF.right, f30);
            path.lineTo(f24, f30 + 15.0f);
        }
        float f31 = f17 / 2.0f;
        path.lineTo(f24, f25 - f31);
        path.quadTo(f24, f25, f24 - f31, f25);
        if (this.f10269d == viewTooltip$Position5) {
            path.lineTo(fCenterX + 15.0f, f25);
            path.lineTo(fCenterX, rectF.bottom);
            path.lineTo(fCenterX - 15.0f, f25);
        }
        float f32 = f16 / 2.0f;
        path.lineTo(f22 + f32, f25);
        path.quadTo(f22, f25, f22, f25 - f32);
        if (this.f10269d == viewTooltip$Position2) {
            float f33 = f25 / 2.0f;
            path.lineTo(f22, f33 + 15.0f);
            path.lineTo(rectF.left, f33);
            path.lineTo(f22, f33 - 15.0f);
        }
        path.lineTo(f22, f23 + f26);
        path.quadTo(f22, f23, f27, f23);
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
    public boolean adjustSize(Rect rect, int i10) {
        ViewTooltip$Position viewTooltip$Position;
        float width;
        int i11;
        float f10;
        int i12;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        boolean z10 = true;
        if (this.f10269d == ViewTooltip$Position.LEFT) {
            int width2 = getWidth();
            int i13 = rect.left;
            if (width2 > i13) {
                layoutParams.width = i13 - 30;
            } else if (this.f10269d == ViewTooltip$Position.RIGHT) {
                if (getWidth() + rect.right > i10) {
                    layoutParams.width = (i10 - rect.right) - 30;
                } else {
                    viewTooltip$Position = this.f10269d;
                    if (viewTooltip$Position != ViewTooltip$Position.TOP || viewTooltip$Position == ViewTooltip$Position.BOTTOM) {
                        width = (getWidth() - rect.width()) / 2.0f;
                        i11 = rect.right;
                        f10 = i10;
                        if (i11 + width > f10) {
                            float f11 = ((i11 + width) - f10) + 30.0f;
                            rect.left = (int) (rect.left - f11);
                            rect.right = (int) (i11 - f11);
                        } else {
                            i12 = rect.left;
                            if (i12 - width < 0.0f) {
                                float f12 = (0.0f - (i12 - width)) + 30.0f;
                                rect.left = (int) (i12 + f12);
                                rect.right = (int) (i11 + f12);
                            } else {
                                z10 = false;
                            }
                        }
                    } else {
                        z10 = false;
                    }
                }
            } else {
                viewTooltip$Position = this.f10269d;
                if (viewTooltip$Position != ViewTooltip$Position.TOP) {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i11 = rect.right;
                    f10 = i10;
                    if (i11 + width > f10) {
                        float f13 = ((i11 + width) - f10) + 30.0f;
                        rect.left = (int) (rect.left - f13);
                        rect.right = (int) (i11 - f13);
                    } else {
                        i12 = rect.left;
                        if (i12 - width < 0.0f) {
                            float f14 = (0.0f - (i12 - width)) + 30.0f;
                            rect.left = (int) (i12 + f14);
                            rect.right = (int) (i11 + f14);
                        } else {
                            z10 = false;
                        }
                    }
                } else {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i11 = rect.right;
                    f10 = i10;
                    if (i11 + width > f10) {
                        float f15 = ((i11 + width) - f10) + 30.0f;
                        rect.left = (int) (rect.left - f15);
                        rect.right = (int) (i11 - f15);
                    } else {
                        i12 = rect.left;
                        if (i12 - width < 0.0f) {
                            float f16 = (0.0f - (i12 - width)) + 30.0f;
                            rect.left = (int) (i12 + f16);
                            rect.right = (int) (i11 + f16);
                        } else {
                            z10 = false;
                        }
                    }
                }
            }
        } else if (this.f10269d == ViewTooltip$Position.RIGHT) {
            if (getWidth() + rect.right > i10) {
                layoutParams.width = (i10 - rect.right) - 30;
            } else {
                viewTooltip$Position = this.f10269d;
                if (viewTooltip$Position != ViewTooltip$Position.TOP) {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i11 = rect.right;
                    f10 = i10;
                    if (i11 + width > f10) {
                        float f17 = ((i11 + width) - f10) + 30.0f;
                        rect.left = (int) (rect.left - f17);
                        rect.right = (int) (i11 - f17);
                    } else {
                        i12 = rect.left;
                        if (i12 - width < 0.0f) {
                            float f18 = (0.0f - (i12 - width)) + 30.0f;
                            rect.left = (int) (i12 + f18);
                            rect.right = (int) (i11 + f18);
                        } else {
                            z10 = false;
                        }
                    }
                } else {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i11 = rect.right;
                    f10 = i10;
                    if (i11 + width > f10) {
                        float f19 = ((i11 + width) - f10) + 30.0f;
                        rect.left = (int) (rect.left - f19);
                        rect.right = (int) (i11 - f19);
                    } else {
                        i12 = rect.left;
                        if (i12 - width < 0.0f) {
                            float f110 = (0.0f - (i12 - width)) + 30.0f;
                            rect.left = (int) (i12 + f110);
                            rect.right = (int) (i11 + f110);
                        } else {
                            z10 = false;
                        }
                    }
                }
            }
        } else {
            viewTooltip$Position = this.f10269d;
            if (viewTooltip$Position != ViewTooltip$Position.TOP) {
                width = (getWidth() - rect.width()) / 2.0f;
                i11 = rect.right;
                f10 = i10;
                if (i11 + width > f10) {
                    float f111 = ((i11 + width) - f10) + 30.0f;
                    rect.left = (int) (rect.left - f111);
                    rect.right = (int) (i11 - f111);
                } else {
                    i12 = rect.left;
                    if (i12 - width < 0.0f) {
                        float f112 = (0.0f - (i12 - width)) + 30.0f;
                        rect.left = (int) (i12 + f112);
                        rect.right = (int) (i11 + f112);
                    } else {
                        z10 = false;
                    }
                }
            } else {
                width = (getWidth() - rect.width()) / 2.0f;
                i11 = rect.right;
                f10 = i10;
                if (i11 + width > f10) {
                    float f113 = ((i11 + width) - f10) + 30.0f;
                    rect.left = (int) (rect.left - f113);
                    rect.right = (int) (i11 - f113);
                } else {
                    i12 = rect.left;
                    if (i12 - width < 0.0f) {
                        float f114 = (0.0f - (i12 - width)) + 30.0f;
                        rect.left = (int) (i12 + f114);
                        rect.right = (int) (i11 + f114);
                    } else {
                        z10 = false;
                    }
                }
            }
        }
        setLayoutParams(layoutParams);
        postInvalidate();
        return z10;
    }

    public final void b(Rect rect) {
        setupPosition(rect);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        int i10 = this.f10275j;
        this.f10267b = a(rectF, i10, i10, i10, i10);
        startEnterAnimation();
        handleAutoRemove();
    }

    public void close() {
        remove();
    }

    public void handleAutoRemove() {
        if (this.f10271f) {
            setOnClickListener(new c());
        }
        if (this.f10272g) {
            postDelayed(new d(), this.f10273h);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f10267b;
        if (path != null) {
            canvas.drawPath(path, this.f10268c);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        RectF rectF = new RectF(0.0f, 0.0f, i10, i11);
        int i14 = this.f10275j;
        this.f10267b = a(rectF, i14, i14, i14, i14);
    }

    public void remove() {
        startExitAnimation(new e());
    }

    public void setAlign(ViewTooltip$ALIGN viewTooltip$ALIGN) {
        this.f10270e = viewTooltip$ALIGN;
        postInvalidate();
    }

    public void setAutoHide(boolean z10) {
        this.f10272g = z10;
    }

    public void setClickToHide(boolean z10) {
        this.f10271f = z10;
    }

    public void setColor(int i10) {
        this.f10266a = i10;
        this.f10268c.setColor(i10);
        postInvalidate();
    }

    public void setCorner(int i10) {
        this.f10275j = i10;
    }

    public void setCustomView(View view) {
        removeView(this.childView);
        this.childView = view;
        addView(view, -2, -2);
    }

    public void setDuration(long j10) {
        this.f10273h = j10;
    }

    public void setListenerDisplay(com.alibaba.felin.core.tips.d dVar) {
    }

    public void setListenerHide(com.alibaba.felin.core.tips.e eVar) {
    }

    public void setPosition(ViewTooltip$Position viewTooltip$Position) {
        this.f10269d = viewTooltip$Position;
        int i10 = com.alibaba.felin.core.tips.b.f10295a[viewTooltip$Position.ordinal()];
        if (i10 == 1) {
            setPadding(this.f10279n, this.f10276k, this.f10278m, this.f10277l + 15);
        } else if (i10 == 2) {
            setPadding(this.f10279n, this.f10276k + 15, this.f10278m, this.f10277l);
        } else if (i10 == 3) {
            setPadding(this.f10279n, this.f10276k, this.f10278m + 15, this.f10277l);
        } else if (i10 == 4) {
            setPadding(this.f10279n + 15, this.f10276k, this.f10278m, this.f10277l);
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

    public void setTextColor(int i10) {
        View view = this.childView;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i10);
        }
        postInvalidate();
    }

    public void setTextSize(int i10, float f10) {
        View view = this.childView;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(i10, f10);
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
        this.f10274i = fVar;
    }

    public void setup(Rect rect, int i10) {
        this.f10280o = new Rect(rect);
        Rect rect2 = new Rect(rect);
        if (adjustSize(rect2, i10)) {
            getViewTreeObserver().addOnPreDrawListener(new f(rect2));
        } else {
            b(rect2);
        }
    }

    public void setupPosition(Rect rect) {
        ViewTooltip$Position viewTooltip$Position = this.f10269d;
        ViewTooltip$Position viewTooltip$Position2 = ViewTooltip$Position.LEFT;
        int iWidth = 0;
        if (viewTooltip$Position != viewTooltip$Position2 && viewTooltip$Position != ViewTooltip$Position.RIGHT) {
            iWidth = this.f10270e == ViewTooltip$ALIGN.CENTER ? (int) ((rect.width() / 2.0f) - ((getWidth() * 1.0f) / 2.0f)) : 0;
            if (this.f10269d == ViewTooltip$Position.BOTTOM) {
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
        int i10 = com.alibaba.felin.core.tips.b.f10296b[this.f10270e.ordinal()];
        if (i10 != 1 && i10 == 2) {
            iWidth = (int) ((iMin / 2.0f) + ((iMax * (-1.0f)) / 2.0f));
        }
        if (this.f10269d == viewTooltip$Position2) {
            setTranslationY(rect.top + iWidth);
            setTranslationX(rect.left - getWidth());
        } else {
            setTranslationY(rect.top + iWidth);
            setTranslationX(rect.right);
        }
    }

    public void startEnterAnimation() {
        com.alibaba.felin.core.tips.f fVar = this.f10274i;
        a aVar = new a();
        ((com.alibaba.felin.core.tips.c) fVar).getClass();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(400L).setListener(aVar);
    }

    public void startExitAnimation(Animator.AnimatorListener animatorListener) {
        com.alibaba.felin.core.tips.f fVar = this.f10274i;
        b bVar = new b(animatorListener);
        ((com.alibaba.felin.core.tips.c) fVar).getClass();
        animate().alpha(0.0f).setDuration(400L).setListener(bVar);
    }
}
