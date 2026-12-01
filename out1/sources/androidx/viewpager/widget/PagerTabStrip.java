package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3562l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3563m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3565o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3566p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f3567q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f3568r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3569s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3570t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3571u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3572v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3573w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f3574x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3575y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3576z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.mPager;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.mPager;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(@NonNull Context context) {
        this(context, null);
    }

    public boolean getDrawFullUnderline() {
        return this.f3570t;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f3565o);
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.f3561k;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.mCurrText.getLeft();
        int i10 = this.f3566p;
        int i11 = left - i10;
        int right = this.mCurrText.getRight() + i10;
        int i12 = height - this.f3562l;
        Paint paint = this.f3567q;
        paint.setColor((this.f3569s << 24) | (this.f3561k & AHEWidgetNode.MEASURED_SIZE_MASK));
        float f10 = height;
        canvas.drawRect(i11, i12, right, f10, paint);
        if (this.f3570t) {
            paint.setColor((this.f3561k & AHEWidgetNode.MEASURED_SIZE_MASK) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.f3572v, getWidth() - getPaddingRight(), f10, paint);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f3573w) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            this.f3574x = x10;
            this.f3575y = y10;
            this.f3573w = false;
            return true;
        }
        if (action == 1) {
            int left = this.mCurrText.getLeft();
            int i10 = this.f3566p;
            if (x10 < left - i10) {
                ViewPager viewPager = this.mPager;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
                return true;
            }
            if (x10 > this.mCurrText.getRight() + i10) {
                ViewPager viewPager2 = this.mPager;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x10 - this.f3574x);
            float f10 = this.f3576z;
            if (fAbs > f10 || Math.abs(y10 - this.f3575y) > f10) {
                this.f3573w = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i10) {
        super.setBackgroundColor(i10);
        if (this.f3571u) {
            return;
        }
        this.f3570t = (i10 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f3571u) {
            return;
        }
        this.f3570t = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        if (this.f3571u) {
            return;
        }
        this.f3570t = i10 == 0;
    }

    public void setDrawFullUnderline(boolean z10) {
        this.f3570t = z10;
        this.f3571u = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        int i14 = this.f3563m;
        if (i13 < i14) {
            i13 = i14;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setTabIndicatorColor(@ColorInt int i10) {
        this.f3561k = i10;
        this.f3567q.setColor(i10);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i10) {
        setTabIndicatorColor(ContextCompat.b(getContext(), i10));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i10) {
        int i11 = this.f3564n;
        if (i10 < i11) {
            i10 = i11;
        }
        super.setTextSpacing(i10);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void updateTextPositions(int i10, float f10, boolean z10) {
        int height = getHeight();
        int left = this.mCurrText.getLeft();
        int i11 = this.f3566p;
        int right = this.mCurrText.getRight() + i11;
        int i12 = height - this.f3562l;
        Rect rect = this.f3568r;
        rect.set(left - i11, i12, right, height);
        super.updateTextPositions(i10, f10, z10);
        this.f3569s = (int) (Math.abs(f10 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.mCurrText.getLeft() - i11, i12, this.mCurrText.getRight() + i11, height);
        invalidate(rect);
    }

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f3567q = paint;
        this.f3568r = new Rect();
        this.f3569s = 255;
        this.f3570t = false;
        this.f3571u = false;
        int i10 = this.mTextColor;
        this.f3561k = i10;
        paint.setColor(i10);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f3562l = (int) ((3.0f * f10) + 0.5f);
        this.f3563m = (int) ((6.0f * f10) + 0.5f);
        this.f3564n = (int) (64.0f * f10);
        this.f3566p = (int) ((16.0f * f10) + 0.5f);
        this.f3572v = (int) ((1.0f * f10) + 0.5f);
        this.f3565o = (int) ((f10 * 32.0f) + 0.5f);
        this.f3576z = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.mPrevText.setFocusable(true);
        this.mPrevText.setOnClickListener(new a());
        this.mNextText.setFocusable(true);
        this.mNextText.setOnClickListener(new b());
        if (getBackground() == null) {
            this.f3570t = true;
        }
    }
}
