package com.alibaba.felin.core.popup;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActivityChooserView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"NewApi"})
public class IcsListPopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PopupWindow f9828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListAdapter f9829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f9830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f9836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f9837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f9838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f9839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d f9840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f9841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f9842p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f9843q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9844r;

    public static class a extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f9846b;

        @Override // android.view.ViewGroup, android.view.View
        public final boolean hasFocus() {
            return this.f9846b || super.hasFocus();
        }

        @Override // android.view.View
        public final boolean hasWindowFocus() {
            return this.f9846b || super.hasWindowFocus();
        }

        @Override // android.view.View
        public final boolean isFocused() {
            return this.f9846b || super.isFocused();
        }

        @Override // android.view.View
        public final boolean isInTouchMode() {
            return (this.f9846b && this.f9845a) || super.isInTouchMode();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = IcsListPopupWindow.this.f9830d;
            if (aVar != null) {
                aVar.f9845a = true;
                aVar.requestLayout();
            }
        }
    }

    public class c extends DataSetObserver {
        public c() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
            if (icsListPopupWindow.f9828b.isShowing()) {
                icsListPopupWindow.c();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            IcsListPopupWindow.this.a();
        }
    }

    public class d implements AbsListView.OnScrollListener {
        public d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1) {
                IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
                if (icsListPopupWindow.f9828b.getInputMethodMode() == 2 || icsListPopupWindow.f9828b.getContentView() == null) {
                    return;
                }
                Handler handler = icsListPopupWindow.f9842p;
                f fVar = icsListPopupWindow.f9838l;
                handler.removeCallbacks(fVar);
                fVar.run();
            }
        }
    }

    public class e implements View.OnTouchListener {
        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
            if (action == 0 && (popupWindow = icsListPopupWindow.f9828b) != null && popupWindow.isShowing() && x10 >= 0 && x10 < icsListPopupWindow.f9828b.getWidth() && y10 >= 0 && y10 < icsListPopupWindow.f9828b.getHeight()) {
                icsListPopupWindow.f9842p.postDelayed(icsListPopupWindow.f9838l, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            icsListPopupWindow.f9842p.removeCallbacks(icsListPopupWindow.f9838l);
            return false;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
            a aVar = icsListPopupWindow.f9830d;
            if (aVar == null || aVar.getCount() <= icsListPopupWindow.f9830d.getChildCount() || icsListPopupWindow.f9830d.getChildCount() > icsListPopupWindow.f9835i) {
                return;
            }
            icsListPopupWindow.f9828b.setInputMethodMode(2);
            icsListPopupWindow.c();
        }
    }

    public IcsListPopupWindow(Activity activity) {
        this(activity, null, R.attr.listPopupWindowStyle);
    }

    public final void a() {
        PopupWindow popupWindow = this.f9828b;
        popupWindow.dismiss();
        popupWindow.setContentView(null);
        this.f9830d = null;
        this.f9842p.removeCallbacks(this.f9838l);
    }

    public final void b(ListAdapter listAdapter) {
        c cVar = this.f9836j;
        if (cVar == null) {
            this.f9836j = new c();
        } else {
            ListAdapter listAdapter2 = this.f9829c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(cVar);
            }
        }
        this.f9829c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f9836j);
        }
        a aVar = this.f9830d;
        if (aVar != null) {
            aVar.setAdapter(this.f9829c);
        }
    }

    public final void c() {
        int i10;
        int i11;
        int i12;
        int i13;
        a aVar;
        int i14;
        a aVar2 = this.f9830d;
        PopupWindow popupWindow = this.f9828b;
        View view = null;
        if (aVar2 == null) {
            boolean z10 = !this.f9844r;
            a aVar3 = new a(this.f9827a, null, R.attr.dropDownListViewStyle);
            aVar3.f9846b = z10;
            aVar3.setCacheColorHint(0);
            this.f9830d = aVar3;
            aVar3.setAdapter(this.f9829c);
            this.f9830d.setOnItemClickListener(null);
            this.f9830d.setFocusable(true);
            this.f9830d.setFocusableInTouchMode(true);
            this.f9830d.setOnItemSelectedListener(new com.alibaba.felin.core.popup.b(this));
            this.f9830d.setOnScrollListener(this.f9840n);
            popupWindow.setContentView(this.f9830d);
        }
        Drawable background = popupWindow.getBackground();
        Rect rect = this.f9843q;
        if (background != null) {
            background.getPadding(rect);
            int i15 = rect.top;
            i10 = rect.bottom + i15;
            if (!this.f9834h) {
                this.f9833g = -i15;
            }
        } else {
            i10 = 0;
        }
        boolean z11 = popupWindow.getInputMethodMode() == 2;
        View view2 = this.f9837k;
        int i16 = this.f9833g;
        Rect rect2 = new Rect();
        view2.getWindowVisibleDisplayFrame(rect2);
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i17 = rect2.bottom;
        if (z11) {
            i17 = com.alibaba.felin.core.popup.a.c(view2).heightPixels;
        }
        int iMax = Math.max((i17 - (view2.getHeight() + iArr[1])) - i16, (iArr[1] - rect2.top) + i16);
        if (popupWindow.getBackground() != null) {
            popupWindow.getBackground().getPadding(rect);
            iMax -= rect.top + rect.bottom;
        }
        int i18 = this.f9831e;
        int i19 = -2;
        if (i18 != -1) {
            ListAdapter listAdapter = this.f9829c;
            if (listAdapter != null) {
                int listPaddingBottom = this.f9830d.getListPaddingBottom() + this.f9830d.getListPaddingTop();
                int dividerHeight = (this.f9830d.getDividerHeight() <= 0 || this.f9830d.getDivider() == null) ? 0 : this.f9830d.getDividerHeight();
                int count = listAdapter.getCount() - 1;
                int i20 = 0;
                while (true) {
                    if (i20 > count) {
                        iMax = listPaddingBottom;
                        break;
                    }
                    View view3 = this.f9829c.getView(i20, view, this.f9830d);
                    if (this.f9830d.getCacheColorHint() != 0) {
                        view3.setDrawingCacheBackgroundColor(this.f9830d.getCacheColorHint());
                    }
                    AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) view3.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new AbsListView.LayoutParams(-1, i19, 0);
                        view3.setLayoutParams(layoutParams);
                    }
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, this.f9830d.getPaddingRight() + this.f9830d.getPaddingLeft(), layoutParams.width);
                    int i21 = layoutParams.height;
                    view3.measure(childMeasureSpec, i21 > 0 ? View.MeasureSpec.makeMeasureSpec(i21, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (i20 > 0) {
                        listPaddingBottom += dividerHeight;
                    }
                    listPaddingBottom += view3.getMeasuredHeight();
                    if (listPaddingBottom >= iMax) {
                        break;
                    }
                    i20++;
                    view = null;
                    i19 = -2;
                }
            } else {
                iMax = this.f9830d.getListPaddingTop() + this.f9830d.getListPaddingBottom();
            }
            if (iMax <= 0) {
                i10 = 0;
            }
        }
        int i22 = iMax + i10;
        boolean z12 = this.f9828b.getInputMethodMode() == 2;
        if (popupWindow.isShowing()) {
            int width = this.f9832f;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.f9837k.getWidth();
            }
            if (i18 != -1) {
                if (i18 == -2) {
                    i14 = i22;
                }
                popupWindow.setOutsideTouchable(true);
                popupWindow.update(this.f9837k, 0, this.f9833g, width, i14);
                return;
            }
            i18 = z12 ? i22 : -1;
            if (z12) {
                popupWindow.setWindowLayoutMode(this.f9832f != -1 ? 0 : -1, 0);
            } else {
                popupWindow.setWindowLayoutMode(this.f9832f == -1 ? -1 : 0, -1);
            }
            i14 = i18;
            popupWindow.setOutsideTouchable(true);
            popupWindow.update(this.f9837k, 0, this.f9833g, width, i14);
            return;
        }
        int i23 = this.f9832f;
        if (i23 == -1) {
            i12 = -1;
            i11 = -2;
        } else {
            i11 = -2;
            if (i23 == -2) {
                popupWindow.setWidth(this.f9837k.getWidth());
            } else {
                popupWindow.setWidth(i23);
            }
            i12 = 0;
        }
        if (i18 == -1) {
            i13 = -1;
        } else {
            if (i18 == i11) {
                popupWindow.setHeight(i22);
            } else {
                popupWindow.setHeight(i18);
            }
            i13 = 0;
        }
        popupWindow.setWindowLayoutMode(i12, i13);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchInterceptor(this.f9839m);
        popupWindow.showAsDropDown(this.f9837k, 0, this.f9833g);
        this.f9830d.setSelection(-1);
        if ((!this.f9844r || this.f9830d.isInTouchMode()) && (aVar = this.f9830d) != null) {
            aVar.f9845a = true;
            aVar.requestLayout();
        }
        if (this.f9844r) {
            return;
        }
        this.f9842p.post(this.f9841o);
    }

    public IcsListPopupWindow(Context context, AttributeSet attributeSet, int i10) {
        this.f9831e = -2;
        this.f9832f = -2;
        this.f9835i = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f9838l = new f();
        this.f9839m = new e();
        this.f9840n = new d();
        this.f9841o = new b();
        this.f9842p = new Handler();
        this.f9843q = new Rect();
        this.f9827a = context;
        PopupWindow popupWindow = new PopupWindow(context, attributeSet, i10);
        this.f9828b = popupWindow;
        popupWindow.setInputMethodMode(1);
    }
}
