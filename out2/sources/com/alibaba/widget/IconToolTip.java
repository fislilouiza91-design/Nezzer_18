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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class IconToolTip {
    public final ImageView a;
    public final TooltipView b;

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
        public int a;
        public int b;
        public int c;
        protected View childView;
        public Path d;
        public final Paint e;
        public Position f;
        public ALIGN g;
        public boolean h;
        public boolean i;
        public long j;
        public int k;
        public e l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public Rect r;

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
            public final /* synthetic */ Animator.AnimatorListener a;

            public b(Animator.AnimatorListener animatorListener) {
                this.a = animatorListener;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.onAnimationEnd(animator);
                TooltipView.access$900(TooltipView.this);
            }
        }

        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TooltipView tooltipView = TooltipView.this;
                if (tooltipView.h) {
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
            public final /* synthetic */ Rect a;

            public f(Rect rect) {
                this.a = rect;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Rect rect = this.a;
                TooltipView tooltipView = TooltipView.this;
                tooltipView.b(rect);
                tooltipView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            }
        }

        public TooltipView(Context context) {
            super(context);
            this.a = 0;
            this.b = 0;
            this.c = Color.parseColor("#1F7C82");
            this.f = Position.BOTTOM;
            this.g = ALIGN.CENTER;
            this.i = true;
            this.j = AEDetailVideoControllerView.ControllAutoHideDuration;
            this.k = 0;
            this.l = new b();
            this.m = 90;
            this.n = 5;
            this.o = 5;
            this.p = 30;
            this.q = 30;
            setWillNotDraw(false);
            TextView textView = new TextView(context);
            this.childView = textView;
            textView.setTextColor(-1);
            addView(this.childView, -2, -2);
            this.childView.setPadding(0, 0, 0, 0);
            Paint paint = new Paint(1);
            this.e = paint;
            paint.setColor(this.c);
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

        public final Path a(RectF rectF, float f2, float f3, float f4, float f5) {
            Path path = new Path();
            Rect rect = this.r;
            if (rect == null) {
                return path;
            }
            float f6 = f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f2;
            float f7 = f3 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f3;
            float f8 = f5 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f5;
            float f9 = f4 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f4;
            Position position = this.f;
            Position position2 = Position.RIGHT;
            float f11 = position == position2 ? this.a : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            Position position3 = Position.BOTTOM;
            float f12 = position == position3 ? this.a : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            Position position4 = Position.LEFT;
            float f13 = position == position4 ? this.a : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            Position position5 = Position.TOP;
            float f14 = position == position5 ? this.a : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            float f15 = f11 + rectF.left;
            float f16 = f12 + rectF.top;
            float f17 = rectF.right - f13;
            float f18 = rectF.bottom - f14;
            float fCenterX = rect.centerX() - getX();
            float f19 = f6 / 2.0f;
            float f21 = f15 + f19;
            path.moveTo(f21, f16);
            float f22 = f7;
            if (this.f == position3) {
                path.lineTo(fCenterX - this.b, f16);
                path.lineTo(fCenterX, rectF.top);
                path.lineTo(this.b + fCenterX, f16);
            }
            float f23 = f22 / 2.0f;
            path.lineTo(f17 - f23, f16);
            path.quadTo(f17, f16, f17, f23 + f16);
            if (this.f == position4) {
                float f24 = f18 / 2.0f;
                path.lineTo(f17, f24 - this.b);
                path.lineTo(rectF.right, f24);
                path.lineTo(f17, f24 + this.b);
            }
            float f25 = f9 / 2.0f;
            path.lineTo(f17, f18 - f25);
            path.quadTo(f17, f18, f17 - f25, f18);
            if (this.f == position5) {
                path.lineTo(this.b + fCenterX, f18);
                path.lineTo(fCenterX, rectF.bottom);
                path.lineTo(fCenterX - this.b, f18);
            }
            float f26 = f8 / 2.0f;
            path.lineTo(f15 + f26, f18);
            path.quadTo(f15, f18, f15, f18 - f26);
            if (this.f == position2) {
                float f27 = f18 / 2.0f;
                path.lineTo(f15, this.b + f27);
                path.lineTo(rectF.left, f27);
                path.lineTo(f15, f27 - this.b);
            }
            path.lineTo(f15, f16 + f19);
            path.quadTo(f15, f16, f21, f16);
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
        public boolean adjustSize(Rect rect, int i) {
            Position position;
            float width;
            int i2;
            float f2;
            int i3;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            boolean z = true;
            if (this.f == Position.LEFT) {
                int width2 = getWidth();
                int i4 = rect.left;
                if (width2 > i4) {
                    layoutParams.width = i4 - 30;
                } else if (this.f == Position.RIGHT) {
                    if (getWidth() + rect.right > i) {
                        layoutParams.width = (i - rect.right) - 30;
                    } else {
                        position = this.f;
                        if (position != Position.TOP || position == Position.BOTTOM) {
                            width = (getWidth() - rect.width()) / 2.0f;
                            i2 = rect.right;
                            f2 = i;
                            if (i2 + width > f2) {
                                float f3 = ((i2 + width) - f2) + 30.0f;
                                rect.left = (int) (rect.left - f3);
                                rect.right = (int) (i2 - f3);
                            } else {
                                i3 = rect.left;
                                if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                    float f4 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                                    rect.left = (int) (i3 + f4);
                                    rect.right = (int) (i2 + f4);
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            z = false;
                        }
                    }
                } else {
                    position = this.f;
                    if (position != Position.TOP) {
                        width = (getWidth() - rect.width()) / 2.0f;
                        i2 = rect.right;
                        f2 = i;
                        if (i2 + width > f2) {
                            float f5 = ((i2 + width) - f2) + 30.0f;
                            rect.left = (int) (rect.left - f5);
                            rect.right = (int) (i2 - f5);
                        } else {
                            i3 = rect.left;
                            if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                float f6 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                                rect.left = (int) (i3 + f6);
                                rect.right = (int) (i2 + f6);
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        width = (getWidth() - rect.width()) / 2.0f;
                        i2 = rect.right;
                        f2 = i;
                        if (i2 + width > f2) {
                            float f7 = ((i2 + width) - f2) + 30.0f;
                            rect.left = (int) (rect.left - f7);
                            rect.right = (int) (i2 - f7);
                        } else {
                            i3 = rect.left;
                            if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                float f8 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                                rect.left = (int) (i3 + f8);
                                rect.right = (int) (i2 + f8);
                            } else {
                                z = false;
                            }
                        }
                    }
                }
            } else if (this.f == Position.RIGHT) {
                if (getWidth() + rect.right > i) {
                    layoutParams.width = (i - rect.right) - 30;
                } else {
                    position = this.f;
                    if (position != Position.TOP) {
                        width = (getWidth() - rect.width()) / 2.0f;
                        i2 = rect.right;
                        f2 = i;
                        if (i2 + width > f2) {
                            float f9 = ((i2 + width) - f2) + 30.0f;
                            rect.left = (int) (rect.left - f9);
                            rect.right = (int) (i2 - f9);
                        } else {
                            i3 = rect.left;
                            if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                float f11 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                                rect.left = (int) (i3 + f11);
                                rect.right = (int) (i2 + f11);
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        width = (getWidth() - rect.width()) / 2.0f;
                        i2 = rect.right;
                        f2 = i;
                        if (i2 + width > f2) {
                            float f12 = ((i2 + width) - f2) + 30.0f;
                            rect.left = (int) (rect.left - f12);
                            rect.right = (int) (i2 - f12);
                        } else {
                            i3 = rect.left;
                            if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                float f13 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                                rect.left = (int) (i3 + f13);
                                rect.right = (int) (i2 + f13);
                            } else {
                                z = false;
                            }
                        }
                    }
                }
            } else {
                position = this.f;
                if (position != Position.TOP) {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i2 = rect.right;
                    f2 = i;
                    if (i2 + width > f2) {
                        float f14 = ((i2 + width) - f2) + 30.0f;
                        rect.left = (int) (rect.left - f14);
                        rect.right = (int) (i2 - f14);
                    } else {
                        i3 = rect.left;
                        if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                            float f15 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                            rect.left = (int) (i3 + f15);
                            rect.right = (int) (i2 + f15);
                        } else {
                            z = false;
                        }
                    }
                } else {
                    width = (getWidth() - rect.width()) / 2.0f;
                    i2 = rect.right;
                    f2 = i;
                    if (i2 + width > f2) {
                        float f16 = ((i2 + width) - f2) + 30.0f;
                        rect.left = (int) (rect.left - f16);
                        rect.right = (int) (i2 - f16);
                    } else {
                        i3 = rect.left;
                        if (i3 - width < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                            float f17 = (CommonSearchBar.STYLE_ALPHA_TRANSPARENT - (i3 - width)) + 30.0f;
                            rect.left = (int) (i3 + f17);
                            rect.right = (int) (i2 + f17);
                        } else {
                            z = false;
                        }
                    }
                }
            }
            setLayoutParams(layoutParams);
            postInvalidate();
            return z;
        }

        public final void b(Rect rect) {
            setupPosition(rect);
            RectF rectF = new RectF(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, getWidth(), getHeight());
            int i = this.m;
            this.d = a(rectF, i, i, i, i);
            startEnterAnimation();
            handleAutoRemove();
        }

        public void close() {
            remove();
        }

        public void handleAutoRemove() {
            if (this.h) {
                setOnClickListener(new c());
            }
            if (this.i) {
                postDelayed(new d(), this.j);
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Path path = this.d;
            if (path != null) {
                canvas.drawPath(path, this.e);
            }
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            RectF rectF = new RectF(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, i, i2);
            int i5 = this.m;
            this.d = a(rectF, i5, i5, i5, i5);
        }

        public void remove() {
            startExitAnimation(new e());
        }

        public void setAlign(ALIGN align) {
            this.g = align;
            postInvalidate();
        }

        public void setAutoHide(boolean z) {
            this.i = z;
        }

        public void setClickToHide(boolean z) {
            this.h = z;
        }

        public void setColor(int i) {
            this.c = i;
            this.e.setColor(i);
            postInvalidate();
        }

        public void setCorner(int i) {
            this.m = i;
        }

        public void setCustomView(View view) {
            removeView(this.childView);
            this.childView = view;
            addView(view, -2, -2);
        }

        public void setDuration(long j) {
            this.j = j;
        }

        public void setListenerDisplay(c cVar) {
        }

        public void setListenerHide(d dVar) {
        }

        public void setPosition(Position position) {
            this.f = position;
            int i = a.a[position.ordinal()];
            if (i == 1) {
                setPadding(this.q, this.n, this.p, this.o - 10);
            } else if (i == 2) {
                setPadding(this.q, this.n + this.a, this.p, this.o);
            } else if (i == 3) {
                setPadding(this.q, this.n, this.p + this.a, this.o);
            } else if (i == 4) {
                setPadding(this.q + this.a, this.n, this.p, this.o);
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

        public void setTextColor(int i) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i);
            }
            postInvalidate();
        }

        public void setTextSize(int i, float f2) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setTextSize(i, f2);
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
            this.l = eVar;
        }

        public void setTopOfOffset(int i) {
            this.k = i;
        }

        public void setup(Rect rect, int i) {
            this.r = new Rect(rect);
            Rect rect2 = new Rect(rect);
            if (adjustSize(rect2, i)) {
                getViewTreeObserver().addOnPreDrawListener(new f(rect2));
            } else {
                b(rect2);
            }
        }

        public void setupPosition(Rect rect) {
            Position position = this.f;
            Position position2 = Position.LEFT;
            int iWidth = 0;
            if (position != position2 && position != Position.RIGHT) {
                iWidth = this.g == ALIGN.CENTER ? (int) ((rect.width() / 2.0f) - ((getWidth() * 1.0f) / 2.0f)) : 0;
                if (this.f == Position.BOTTOM) {
                    setTranslationY(rect.bottom);
                    setTranslationX(rect.left + iWidth);
                    return;
                } else {
                    setTranslationY((rect.top - getHeight()) + this.k);
                    setTranslationX(rect.left + iWidth);
                    return;
                }
            }
            int height = getHeight();
            int iHeight = rect.height();
            int iMax = Math.max(iHeight, height);
            int iMin = Math.min(iHeight, height);
            int i = a.b[this.g.ordinal()];
            if (i != 1 && i == 2) {
                iWidth = (int) ((iMin / 2.0f) + ((iMax * (-1.0f)) / 2.0f));
            }
            if (this.f == position2) {
                setTranslationY(rect.top + iWidth);
                setTranslationX(rect.left - getWidth());
            } else {
                setTranslationY(rect.top + iWidth);
                setTranslationX(rect.right);
            }
        }

        public void startEnterAnimation() {
            e eVar = this.l;
            a aVar = new a();
            ((b) eVar).getClass();
            setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            animate().alpha(1.0f).setDuration(400L).setListener(aVar);
        }

        public void startExitAnimation(Animator.AnimatorListener animatorListener) {
            e eVar = this.l;
            b bVar = new b(animatorListener);
            ((b) eVar).getClass();
            animate().alpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT).setDuration(400L).setListener(bVar);
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ALIGN.values().length];
            b = iArr;
            try {
                iArr[ALIGN.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[ALIGN.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Position.values().length];
            a = iArr2;
            try {
                iArr2[Position.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Position.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Position.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Position.RIGHT.ordinal()] = 4;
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
        this.a = imageView;
        for (Context context = imageView.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                this.b = new TooltipView(activity);
            }
        }
        activity = null;
        this.b = new TooltipView(activity);
    }
}
