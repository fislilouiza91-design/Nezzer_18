package com.alibaba.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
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
import android.widget.ImageView;
import android.widget.TextView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class IconToolTip {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f14966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TooltipView f14967b;

    public enum ALIGN {
        START,
        CENTER
    }

    public enum Position {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    public static class TooltipView extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14970c;
        protected View childView;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Path f14971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Paint f14972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Position f14973f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ALIGN f14974g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f14975h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f14976i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f14977j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f14978k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public e f14979l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f14980m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f14981n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f14982o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f14983p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f14984q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Rect f14985r;

        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                TooltipView.access$800(TooltipView.this);
            }
        }

        public class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Animator.AnimatorListener f14987a;

            public b(Animator.AnimatorListener animatorListener) {
                this.f14987a = animatorListener;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.f14987a.onAnimationEnd(animator);
                TooltipView.access$900(TooltipView.this);
            }
        }

        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TooltipView tooltipView = TooltipView.this;
                if (tooltipView.f14975h) {
                    tooltipView.remove();
                }
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                TooltipView.this.remove();
            }
        }

        public class e extends AnimatorListenerAdapter {
            public e() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                TooltipView tooltipView = TooltipView.this;
                if (tooltipView.getParent() != null) {
                    ((ViewGroup) tooltipView.getParent()).removeView(tooltipView);
                }
            }
        }

        public class f implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Rect f14992a;

            public f(Rect rect) {
                this.f14992a = rect;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Rect rect = this.f14992a;
                TooltipView tooltipView = TooltipView.this;
                tooltipView.b(rect);
                tooltipView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            }
        }

        public TooltipView(Context context) {
            super(context);
            this.f14968a = 0;
            this.f14969b = 0;
            this.f14970c = Color.parseColor("#1F7C82");
            this.f14973f = Position.BOTTOM;
            this.f14974g = ALIGN.CENTER;
            this.f14976i = true;
            this.f14977j = AEDetailVideoControllerView.ControllAutoHideDuration;
            this.f14978k = 0;
            this.f14979l = new b();
            this.f14980m = 90;
            this.f14981n = 5;
            this.f14982o = 5;
            this.f14983p = 30;
            this.f14984q = 30;
            setWillNotDraw(false);
            TextView textView = new TextView(context);
            this.childView = textView;
            textView.setTextColor(-1);
            addView(this.childView, -2, -2);
            this.childView.setPadding(0, 0, 0, 0);
            Paint paint = new Paint(1);
            this.f14972e = paint;
            paint.setColor(this.f14970c);
            paint.setStyle(Paint.Style.FILL);
        }

        public static /* synthetic */ c access$800(TooltipView tooltipView) {
            tooltipView.getClass();
            return null;
        }

        public static /* synthetic */ d access$900(TooltipView tooltipView) {
            tooltipView.getClass();
            return null;
        }

        public final Path a(RectF rectF, float f12, float f13, float f14, float f15) {
            Path path = new Path();
            Rect rect = this.f14985r;
            if (rect == null) {
                return path;
            }
            float f16 = f12 < 0.0f ? 0.0f : f12;
            float f17 = f13 < 0.0f ? 0.0f : f13;
            float f18 = f15 < 0.0f ? 0.0f : f15;
            float f19 = f14 < 0.0f ? 0.0f : f14;
            Position position = this.f14973f;
            Position position2 = Position.RIGHT;
            float f22 = position == position2 ? this.f14968a : 0.0f;
            Position position3 = Position.BOTTOM;
            float f23 = position == position3 ? this.f14968a : 0.0f;
            Position position4 = Position.LEFT;
            float f24 = position == position4 ? this.f14968a : 0.0f;
            Position position5 = Position.TOP;
            float f25 = position == position5 ? this.f14968a : 0.0f;
            float f26 = f22 + rectF.left;
            float f27 = f23 + rectF.top;
            float f28 = rectF.right - f24;
            float f29 = rectF.bottom - f25;
            float fCenterX = rect.centerX() - getX();
            float f32 = f16 / 2.0f;
            float f33 = f26 + f32;
            path.moveTo(f33, f27);
            float f34 = f17;
            if (this.f14973f == position3) {
                path.lineTo(fCenterX - this.f14969b, f27);
                path.lineTo(fCenterX, rectF.top);
                path.lineTo(this.f14969b + fCenterX, f27);
            }
            float f35 = f34 / 2.0f;
            path.lineTo(f28 - f35, f27);
            path.quadTo(f28, f27, f28, f35 + f27);
            if (this.f14973f == position4) {
                float f36 = f29 / 2.0f;
                path.lineTo(f28, f36 - this.f14969b);
                path.lineTo(rectF.right, f36);
                path.lineTo(f28, f36 + this.f14969b);
            }
            float f37 = f19 / 2.0f;
            path.lineTo(f28, f29 - f37);
            path.quadTo(f28, f29, f28 - f37, f29);
            if (this.f14973f == position5) {
                path.lineTo(this.f14969b + fCenterX, f29);
                path.lineTo(fCenterX, rectF.bottom);
                path.lineTo(fCenterX - this.f14969b, f29);
            }
            float f38 = f18 / 2.0f;
            path.lineTo(f26 + f38, f29);
            path.quadTo(f26, f29, f26, f29 - f38);
            if (this.f14973f == position2) {
                float f39 = f29 / 2.0f;
                path.lineTo(f26, this.f14969b + f39);
                path.lineTo(rectF.left, f39);
                path.lineTo(f26, f39 - this.f14969b);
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
            Position position;
            float width;
            int i13;
            float f12;
            int i14;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            boolean z12 = true;
            if (this.f14973f == Position.LEFT) {
                int width2 = getWidth();
                int i15 = rect.left;
                if (width2 > i15) {
                    layoutParams.width = i15 - 30;
                } else if (this.f14973f == Position.RIGHT) {
                    if (getWidth() + rect.right > i12) {
                        layoutParams.width = (i12 - rect.right) - 30;
                    } else {
                        position = this.f14973f;
                        if (position != Position.TOP || position == Position.BOTTOM) {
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
                    position = this.f14973f;
                    if (position != Position.TOP) {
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
            } else if (this.f14973f == Position.RIGHT) {
                if (getWidth() + rect.right > i12) {
                    layoutParams.width = (i12 - rect.right) - 30;
                } else {
                    position = this.f14973f;
                    if (position != Position.TOP) {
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
                position = this.f14973f;
                if (position != Position.TOP) {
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
            int i12 = this.f14980m;
            this.f14971d = a(rectF, i12, i12, i12, i12);
            startEnterAnimation();
            handleAutoRemove();
        }

        public void close() {
            remove();
        }

        public void handleAutoRemove() {
            if (this.f14975h) {
                setOnClickListener(new c());
            }
            if (this.f14976i) {
                postDelayed(new d(), this.f14977j);
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Path path = this.f14971d;
            if (path != null) {
                canvas.drawPath(path, this.f14972e);
            }
        }

        @Override // android.view.View
        public void onSizeChanged(int i12, int i13, int i14, int i15) {
            super.onSizeChanged(i12, i13, i14, i15);
            RectF rectF = new RectF(0.0f, 0.0f, i12, i13);
            int i16 = this.f14980m;
            this.f14971d = a(rectF, i16, i16, i16, i16);
        }

        public void remove() {
            startExitAnimation(new e());
        }

        public void setAlign(ALIGN align) {
            this.f14974g = align;
            postInvalidate();
        }

        public void setAutoHide(boolean z12) {
            this.f14976i = z12;
        }

        public void setClickToHide(boolean z12) {
            this.f14975h = z12;
        }

        public void setColor(int i12) {
            this.f14970c = i12;
            this.f14972e.setColor(i12);
            postInvalidate();
        }

        public void setCorner(int i12) {
            this.f14980m = i12;
        }

        public void setCustomView(View view) {
            removeView(this.childView);
            this.childView = view;
            addView(view, -2, -2);
        }

        public void setDuration(long j12) {
            this.f14977j = j12;
        }

        public void setListenerDisplay(c cVar) {
        }

        public void setListenerHide(d dVar) {
        }

        public void setPosition(Position position) {
            this.f14973f = position;
            int i12 = a.f14994a[position.ordinal()];
            if (i12 == 1) {
                setPadding(this.f14984q, this.f14981n, this.f14983p, this.f14982o - 10);
            } else if (i12 == 2) {
                setPadding(this.f14984q, this.f14981n + this.f14968a, this.f14983p, this.f14982o);
            } else if (i12 == 3) {
                setPadding(this.f14984q, this.f14981n, this.f14983p + this.f14968a, this.f14982o);
            } else if (i12 == 4) {
                setPadding(this.f14984q + this.f14968a, this.f14981n, this.f14983p, this.f14982o);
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

        public void setTooltipAnimation(e eVar) {
            this.f14979l = eVar;
        }

        public void setTopOfOffset(int i12) {
            this.f14978k = i12;
        }

        public void setup(Rect rect, int i12) {
            this.f14985r = new Rect(rect);
            Rect rect2 = new Rect(rect);
            if (adjustSize(rect2, i12)) {
                getViewTreeObserver().addOnPreDrawListener(new f(rect2));
            } else {
                b(rect2);
            }
        }

        public void setupPosition(Rect rect) {
            Position position = this.f14973f;
            Position position2 = Position.LEFT;
            int iWidth = 0;
            if (position != position2 && position != Position.RIGHT) {
                iWidth = this.f14974g == ALIGN.CENTER ? (int) ((rect.width() / 2.0f) - ((getWidth() * 1.0f) / 2.0f)) : 0;
                if (this.f14973f == Position.BOTTOM) {
                    setTranslationY(rect.bottom);
                    setTranslationX(rect.left + iWidth);
                    return;
                } else {
                    setTranslationY((rect.top - getHeight()) + this.f14978k);
                    setTranslationX(rect.left + iWidth);
                    return;
                }
            }
            int height = getHeight();
            int iHeight = rect.height();
            int iMax = Math.max(iHeight, height);
            int iMin = Math.min(iHeight, height);
            int i12 = a.f14995b[this.f14974g.ordinal()];
            if (i12 != 1 && i12 == 2) {
                iWidth = (int) ((iMin / 2.0f) + ((iMax * (-1.0f)) / 2.0f));
            }
            if (this.f14973f == position2) {
                setTranslationY(rect.top + iWidth);
                setTranslationX(rect.left - getWidth());
            } else {
                setTranslationY(rect.top + iWidth);
                setTranslationX(rect.right);
            }
        }

        public void startEnterAnimation() {
            e eVar = this.f14979l;
            a aVar = new a();
            ((b) eVar).getClass();
            setAlpha(0.0f);
            animate().alpha(1.0f).setDuration(400L).setListener(aVar);
        }

        public void startExitAnimation(Animator.AnimatorListener animatorListener) {
            e eVar = this.f14979l;
            b bVar = new b(animatorListener);
            ((b) eVar).getClass();
            animate().alpha(0.0f).setDuration(400L).setListener(bVar);
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f14995b;

        static {
            int[] iArr = new int[ALIGN.values().length];
            f14995b = iArr;
            try {
                iArr[ALIGN.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14995b[ALIGN.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Position.values().length];
            f14994a = iArr2;
            try {
                iArr2[Position.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14994a[Position.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14994a[Position.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14994a[Position.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class b implements e {
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
    }

    public IconToolTip(ImageView imageView) {
        Activity activity;
        this.f14966a = imageView;
        for (Context context = imageView.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                this.f14967b = new TooltipView(activity);
            }
        }
        activity = null;
        this.f14967b = new TooltipView(activity);
    }
}
