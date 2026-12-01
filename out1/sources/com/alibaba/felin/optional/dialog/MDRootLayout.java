package com.alibaba.felin.optional.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDRootLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f10460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f10461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MDButton[] f10464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public GravityEnum f10472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f10474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f10475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f10476q;

    public class a implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f10477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f10478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f10479c;

        public a(ViewGroup viewGroup, boolean z10, boolean z11) {
            this.f10477a = viewGroup;
            this.f10478b = z10;
            this.f10479c = z11;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            MDRootLayout.access$000(MDRootLayout.this, this.f10477a, this.f10478b, this.f10479c);
        }
    }

    public MDRootLayout(Context context) {
        super(context);
        this.f10462c = false;
        this.f10463d = false;
        this.f10464e = new MDButton[3];
        this.f10465f = false;
        this.f10466g = false;
        this.f10467h = true;
        this.f10472m = GravityEnum.START;
        b(context, null, 0);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    public static void access$000(MDRootLayout mDRootLayout, ViewGroup viewGroup, boolean z10, boolean z11) {
        boolean z12;
        boolean z13 = false;
        boolean z14 = false;
        for (MDButton mDButton : mDRootLayout.f10464e) {
            if (mDButton != null && mDButton.getVisibility() != 8) {
                z14 = true;
            }
        }
        if ((!z11 || z10) && viewGroup.getChildCount() > 0) {
            View view = mDRootLayout.f10460a;
            if (view == null || view.getVisibility() == 8) {
                z12 = false;
            } else {
                if (viewGroup.getPaddingTop() + viewGroup.getScrollY() > viewGroup.getChildAt(0).getTop()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            mDRootLayout.f10462c = z12;
        }
        if ((z11 || z10) && viewGroup.getChildCount() > 0) {
            if (z14) {
                if ((viewGroup.getHeight() + viewGroup.getScrollY()) - viewGroup.getPaddingBottom() < viewGroup.getChildAt(viewGroup.getChildCount() - 1).getBottom()) {
                    z13 = true;
                }
            }
            mDRootLayout.f10463d = z13;
        }
        mDRootLayout.invalidate();
    }

    public static boolean c(View view) {
        boolean z10 = (view == null || view.getVisibility() == 8) ? false : true;
        if (z10 && (view instanceof MDButton)) {
            return ((MDButton) view).getText().toString().trim().length() > 0;
        }
        return z10;
    }

    public static boolean canRecyclerViewScroll(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int itemCount = recyclerView.getAdapter().getItemCount();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            throw new MaterialDialog.NotImplementedException("Material Dialogs currently only supports LinearLayoutManager. Please report any new layout managers.");
        }
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition == -1) {
            return false;
        }
        return iFindLastVisibleItemPosition != itemCount - 1 || (recyclerView.getChildCount() > 0 && recyclerView.getChildAt(recyclerView.getChildCount() - 1).getBottom() > recyclerView.getHeight() - recyclerView.getPaddingBottom());
    }

    public final void a(ViewGroup viewGroup, boolean z10, boolean z11) {
        if ((z11 || this.f10475p != null) && !(z11 && this.f10476q == null)) {
            return;
        }
        a aVar = new a(viewGroup, z10, z11);
        if (z11) {
            this.f10476q = aVar;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f10476q);
        } else {
            this.f10475p = aVar;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.f10475p);
        }
    }

    public final void b(Context context, AttributeSet attributeSet, int i10) {
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.a2, i10, 0);
        this.f10468i = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f10469j = resources.getDimensionPixelSize(2131165623);
        this.f10470k = resources.getDimensionPixelSize(2131165597);
        this.f10473n = resources.getDimensionPixelSize(2131165602);
        this.f10471l = resources.getDimensionPixelSize(2131165598);
        Paint paint = new Paint();
        this.f10474o = paint;
        paint.setStrokeWidth(resources.getDimensionPixelSize(2131165614));
        this.f10474o.setStyle(Paint.Style.STROKE);
        setWillNotDraw(false);
    }

    public final void d(View view, boolean z10, boolean z11) {
        View childAt;
        if (view == null) {
            return;
        }
        if (view instanceof ScrollView) {
            ViewGroup viewGroup = (ScrollView) view;
            if (viewGroup.getChildCount() != 0) {
                if ((viewGroup.getMeasuredHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom() < viewGroup.getChildAt(0).getMeasuredHeight()) {
                    a(viewGroup, z10, z11);
                    return;
                }
            }
            if (!z11 || z10) {
                this.f10462c = false;
            }
            if (z11 || z10) {
                this.f10463d = false;
                return;
            }
            return;
        }
        if (view instanceof AdapterView) {
            AdapterView adapterView = (AdapterView) view;
            if (adapterView.getLastVisiblePosition() != -1) {
                boolean z12 = adapterView.getFirstVisiblePosition() == 0;
                boolean z13 = adapterView.getLastVisiblePosition() == adapterView.getCount() - 1;
                if (!z12 || !z13 || adapterView.getChildCount() <= 0 || adapterView.getChildAt(0).getTop() < adapterView.getPaddingTop() || adapterView.getChildAt(adapterView.getChildCount() - 1).getBottom() > adapterView.getHeight() - adapterView.getPaddingBottom()) {
                    a(adapterView, z10, z11);
                    return;
                }
            }
            if (!z11 || z10) {
                this.f10462c = false;
            }
            if (z11 || z10) {
                this.f10463d = false;
                return;
            }
            return;
        }
        if (view instanceof WebView) {
            WebView webView = (WebView) view;
            boolean z14 = webView.getMeasuredHeight() > webView.getContentHeight();
            if (!z11 || z10) {
                this.f10462c = z14;
            }
            if (z11 || z10) {
                this.f10463d = z14;
                return;
            }
            return;
        }
        if (view instanceof RecyclerView) {
            boolean zCanRecyclerViewScroll = canRecyclerViewScroll((RecyclerView) view);
            if (!z11 || z10) {
                this.f10462c = zCanRecyclerViewScroll;
            }
            if (z11 || z10) {
                this.f10463d = zCanRecyclerViewScroll;
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            View view2 = null;
            if (viewGroup2.getChildCount() == 0) {
                childAt = null;
                break;
            }
            int childCount = viewGroup2.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    childAt = null;
                    break;
                }
                childAt = viewGroup2.getChildAt(childCount);
                if (childAt.getVisibility() == 0 && childAt.getTop() == 0) {
                    break;
                } else {
                    childCount--;
                }
            }
            d(childAt, z10, z11);
            if (viewGroup2.getChildCount() != 0) {
                for (int childCount2 = viewGroup2.getChildCount() - 1; childCount2 >= 0; childCount2--) {
                    View childAt2 = viewGroup2.getChildAt(childCount2);
                    if (childAt2.getVisibility() == 0 && childAt2.getBottom() == viewGroup2.getMeasuredHeight()) {
                        view2 = childAt2;
                        break;
                    }
                }
            }
            if (view2 != childAt) {
                d(view2, false, true);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        View view = this.f10461b;
        if (view != null) {
            if (this.f10462c) {
                float top = view.getTop();
                canvas2 = canvas;
                canvas2.drawLine(0.0f, top, getMeasuredWidth(), top, this.f10474o);
            } else {
                canvas2 = canvas;
            }
            if (this.f10463d) {
                float bottom = this.f10461b.getBottom();
                canvas2.drawLine(0.0f, bottom, getMeasuredWidth(), bottom, this.f10474o);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() == 2131366816) {
                this.f10460a = childAt;
            } else {
                int id = childAt.getId();
                MDButton[] mDButtonArr = this.f10464e;
                if (id == 2131362572) {
                    mDButtonArr[0] = (MDButton) childAt;
                } else if (childAt.getId() == 2131362571) {
                    mDButtonArr[1] = (MDButton) childAt;
                } else if (childAt.getId() == 2131362573) {
                    mDButtonArr[2] = (MDButton) childAt;
                } else {
                    this.f10461b = childAt;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        int measuredWidth5;
        int measuredWidth6;
        int measuredWidth7;
        int measuredWidth8;
        if (c(this.f10460a)) {
            int measuredHeight = this.f10460a.getMeasuredHeight() + i11;
            this.f10460a.layout(i10, i11, i12, measuredHeight);
            i11 = measuredHeight;
        } else if (this.f10467h) {
            i11 += this.f10469j;
        }
        if (c(this.f10461b)) {
            View view = this.f10461b;
            view.layout(i10, i11, i12, view.getMeasuredHeight() + i11);
        }
        boolean z11 = this.f10466g;
        MDButton[] mDButtonArr = this.f10464e;
        if (z11) {
            int measuredHeight2 = i13 - this.f10470k;
            for (MDButton mDButton : mDButtonArr) {
                if (c(mDButton)) {
                    mDButton.layout(i10, measuredHeight2 - mDButton.getMeasuredHeight(), i12, measuredHeight2);
                    measuredHeight2 -= mDButton.getMeasuredHeight();
                }
            }
        } else {
            if (this.f10467h) {
                i13 -= this.f10470k;
            }
            int i15 = i13 - this.f10471l;
            int measuredWidth9 = this.f10473n;
            if (c(mDButtonArr[2])) {
                if (this.f10472m == GravityEnum.END) {
                    measuredWidth7 = i10 + measuredWidth9;
                    measuredWidth8 = mDButtonArr[2].getMeasuredWidth() + measuredWidth7;
                    i14 = -1;
                } else {
                    int i16 = i12 - measuredWidth9;
                    measuredWidth7 = i16 - mDButtonArr[2].getMeasuredWidth();
                    measuredWidth8 = i16;
                    i14 = measuredWidth7;
                }
                mDButtonArr[2].layout(measuredWidth7, i15, measuredWidth8, i13);
                measuredWidth9 += mDButtonArr[2].getMeasuredWidth();
            } else {
                i14 = -1;
            }
            if (c(mDButtonArr[1])) {
                GravityEnum gravityEnum = this.f10472m;
                if (gravityEnum == GravityEnum.END) {
                    measuredWidth5 = measuredWidth9 + i10;
                    measuredWidth6 = mDButtonArr[1].getMeasuredWidth() + measuredWidth5;
                } else {
                    if (gravityEnum == GravityEnum.START) {
                        measuredWidth6 = i12 - measuredWidth9;
                        measuredWidth5 = measuredWidth6 - mDButtonArr[1].getMeasuredWidth();
                    } else {
                        measuredWidth5 = this.f10473n + i10;
                        measuredWidth6 = mDButtonArr[1].getMeasuredWidth() + measuredWidth5;
                        measuredWidth = measuredWidth6;
                    }
                    mDButtonArr[1].layout(measuredWidth5, i15, measuredWidth6, i13);
                }
                measuredWidth = -1;
                mDButtonArr[1].layout(measuredWidth5, i15, measuredWidth6, i13);
            } else {
                measuredWidth = -1;
            }
            if (c(mDButtonArr[0])) {
                GravityEnum gravityEnum2 = this.f10472m;
                if (gravityEnum2 == GravityEnum.END) {
                    measuredWidth3 = i12 - this.f10473n;
                    measuredWidth4 = measuredWidth3 - mDButtonArr[0].getMeasuredWidth();
                } else if (gravityEnum2 == GravityEnum.START) {
                    measuredWidth4 = i10 + this.f10473n;
                    measuredWidth3 = mDButtonArr[0].getMeasuredWidth() + measuredWidth4;
                } else {
                    if (measuredWidth != -1 || i14 == -1) {
                        if (i14 == -1 && measuredWidth != -1) {
                            measuredWidth2 = mDButtonArr[0].getMeasuredWidth();
                        } else if (i14 == -1) {
                            measuredWidth = ((i12 - i10) / 2) - (mDButtonArr[0].getMeasuredWidth() / 2);
                            measuredWidth2 = mDButtonArr[0].getMeasuredWidth();
                        }
                        i14 = measuredWidth2 + measuredWidth;
                    } else {
                        measuredWidth = i14 - mDButtonArr[0].getMeasuredWidth();
                    }
                    measuredWidth3 = i14;
                    measuredWidth4 = measuredWidth;
                }
                mDButtonArr[0].layout(measuredWidth4, i15, measuredWidth3, i13);
            }
        }
        d(this.f10461b, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        boolean z11;
        int measuredHeight;
        int i12;
        int measuredHeight2;
        int i13;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.f10467h = true;
        boolean z12 = this.f10465f;
        MDButton[] mDButtonArr = this.f10464e;
        int measuredHeight3 = 0;
        if (z12) {
            z10 = true;
            z11 = false;
        } else {
            int measuredWidth = 0;
            z11 = false;
            for (MDButton mDButton : mDButtonArr) {
                if (mDButton != null && c(mDButton)) {
                    mDButton.setStacked(false, false);
                    measureChild(mDButton, i10, i11);
                    measuredWidth += mDButton.getMeasuredWidth();
                    z11 = true;
                }
            }
            z10 = measuredWidth > size - (getContext().getResources().getDimensionPixelSize(2131165622) * 2);
        }
        this.f10466g = z10;
        if (z10) {
            measuredHeight = 0;
            for (MDButton mDButton2 : mDButtonArr) {
                if (mDButton2 != null && c(mDButton2)) {
                    mDButton2.setStacked(true, false);
                    measureChild(mDButton2, i10, i11);
                    measuredHeight += mDButton2.getMeasuredHeight();
                    z11 = true;
                }
            }
        } else {
            measuredHeight = 0;
        }
        if (z11) {
            if (this.f10466g) {
                measuredHeight2 = size2 - measuredHeight;
                int i14 = this.f10470k;
                i12 = i14 * 2;
                i13 = i14 * 2;
            } else {
                measuredHeight2 = size2 - this.f10471l;
                i12 = this.f10470k * 2;
            }
            if (c(this.f10460a)) {
                this.f10460a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                measuredHeight2 -= this.f10460a.getMeasuredHeight();
            } else {
                i12 += this.f10469j;
            }
            if (c(this.f10461b)) {
                this.f10461b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2 - i13, Integer.MIN_VALUE));
                if (this.f10461b.getMeasuredHeight() <= measuredHeight2 - i12) {
                    this.f10467h = false;
                } else if (this.f10468i || c(this.f10460a) || z11) {
                    this.f10467h = true;
                    measuredHeight3 = measuredHeight2 - (this.f10461b.getMeasuredHeight() + i12);
                } else {
                    this.f10467h = false;
                    measuredHeight3 = measuredHeight2 - (this.f10461b.getMeasuredHeight() + i13);
                }
            } else {
                measuredHeight3 = measuredHeight2;
            }
            setMeasuredDimension(size, size2 - measuredHeight3);
        }
        i12 = this.f10470k * 2;
        measuredHeight2 = size2;
        i13 = 0;
        if (c(this.f10460a)) {
            this.f10460a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            measuredHeight2 -= this.f10460a.getMeasuredHeight();
        } else {
            i12 += this.f10469j;
        }
        if (c(this.f10461b)) {
            this.f10461b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2 - i13, Integer.MIN_VALUE));
            if (this.f10461b.getMeasuredHeight() <= measuredHeight2 - i12) {
                this.f10467h = false;
            } else if (this.f10468i) {
                this.f10467h = true;
                measuredHeight3 = measuredHeight2 - (this.f10461b.getMeasuredHeight() + i12);
            } else {
                this.f10467h = true;
                measuredHeight3 = measuredHeight2 - (this.f10461b.getMeasuredHeight() + i12);
            }
        } else {
            measuredHeight3 = measuredHeight2;
        }
        setMeasuredDimension(size, size2 - measuredHeight3);
    }

    public void setButtonGravity(GravityEnum gravityEnum) {
        this.f10472m = gravityEnum;
    }

    public void setButtonStackedGravity(GravityEnum gravityEnum) {
        for (MDButton mDButton : this.f10464e) {
            if (mDButton != null) {
                mDButton.setStackedGravity(gravityEnum);
            }
        }
    }

    public void setDividerColor(int i10) {
        this.f10474o.setColor(i10);
        invalidate();
    }

    public void setForceStack(boolean z10) {
        this.f10465f = z10;
        invalidate();
    }

    public MDRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10462c = false;
        this.f10463d = false;
        this.f10464e = new MDButton[3];
        this.f10465f = false;
        this.f10466g = false;
        this.f10467h = true;
        this.f10472m = GravityEnum.START;
        b(context, attributeSet, 0);
    }

    @TargetApi(11)
    public MDRootLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10462c = false;
        this.f10463d = false;
        this.f10464e = new MDButton[3];
        this.f10465f = false;
        this.f10466g = false;
        this.f10467h = true;
        this.f10472m = GravityEnum.START;
        b(context, attributeSet, i10);
    }

    @TargetApi(JSONToken.SET)
    public MDRootLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10462c = false;
        this.f10463d = false;
        this.f10464e = new MDButton[3];
        this.f10465f = false;
        this.f10466g = false;
        this.f10467h = true;
        this.f10472m = GravityEnum.START;
        b(context, attributeSet, i10);
    }
}
