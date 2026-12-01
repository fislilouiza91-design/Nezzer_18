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
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"NewApi"})
public class IcsListPopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PopupWindow f11937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListAdapter f11938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f11939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f11945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f11946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f11947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f11948m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d f11949n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f11950o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f11951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f11952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11953r;

    public static class a extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11955b;

        @Override // android.view.ViewGroup, android.view.View
        public final boolean hasFocus() {
            return this.f11955b || super.hasFocus();
        }

        @Override // android.view.View
        public final boolean hasWindowFocus() {
            return this.f11955b || super.hasWindowFocus();
        }

        @Override // android.view.View
        public final boolean isFocused() {
            return this.f11955b || super.isFocused();
        }

        @Override // android.view.View
        public final boolean isInTouchMode() {
            return (this.f11955b && this.f11954a) || super.isInTouchMode();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = IcsListPopupWindow.this.f11939d;
            if (aVar != null) {
                aVar.f11954a = true;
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
            if (icsListPopupWindow.f11937b.isShowing()) {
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
        public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i12) {
            if (i12 == 1) {
                IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
                if (icsListPopupWindow.f11937b.getInputMethodMode() == 2 || icsListPopupWindow.f11937b.getContentView() == null) {
                    return;
                }
                Handler handler = icsListPopupWindow.f11951p;
                f fVar = icsListPopupWindow.f11947l;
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
            int x12 = (int) motionEvent.getX();
            int y12 = (int) motionEvent.getY();
            IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
            if (action == 0 && (popupWindow = icsListPopupWindow.f11937b) != null && popupWindow.isShowing() && x12 >= 0 && x12 < icsListPopupWindow.f11937b.getWidth() && y12 >= 0 && y12 < icsListPopupWindow.f11937b.getHeight()) {
                icsListPopupWindow.f11951p.postDelayed(icsListPopupWindow.f11947l, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            icsListPopupWindow.f11951p.removeCallbacks(icsListPopupWindow.f11947l);
            return false;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            IcsListPopupWindow icsListPopupWindow = IcsListPopupWindow.this;
            a aVar = icsListPopupWindow.f11939d;
            if (aVar == null || aVar.getCount() <= icsListPopupWindow.f11939d.getChildCount() || icsListPopupWindow.f11939d.getChildCount() > icsListPopupWindow.f11944i) {
                return;
            }
            icsListPopupWindow.f11937b.setInputMethodMode(2);
            icsListPopupWindow.c();
        }
    }

    public IcsListPopupWindow(Activity activity) {
        this(activity, null, R.attr.listPopupWindowStyle);
    }

    public final void a() {
        PopupWindow popupWindow = this.f11937b;
        popupWindow.dismiss();
        popupWindow.setContentView(null);
        this.f11939d = null;
        this.f11951p.removeCallbacks(this.f11947l);
    }

    public final void b(ListAdapter listAdapter) {
        c cVar = this.f11945j;
        if (cVar == null) {
            this.f11945j = new c();
        } else {
            ListAdapter listAdapter2 = this.f11938c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(cVar);
            }
        }
        this.f11938c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f11945j);
        }
        a aVar = this.f11939d;
        if (aVar != null) {
            aVar.setAdapter(this.f11938c);
        }
    }

    public final void c() {
        int i12;
        int i13;
        int i14;
        int i15;
        a aVar;
        int i16;
        a aVar2 = this.f11939d;
        PopupWindow popupWindow = this.f11937b;
        View view = null;
        if (aVar2 == null) {
            boolean z12 = !this.f11953r;
            a aVar3 = new a(this.f11936a, null, R.attr.dropDownListViewStyle);
            aVar3.f11955b = z12;
            aVar3.setCacheColorHint(0);
            this.f11939d = aVar3;
            aVar3.setAdapter(this.f11938c);
            this.f11939d.setOnItemClickListener(null);
            this.f11939d.setFocusable(true);
            this.f11939d.setFocusableInTouchMode(true);
            this.f11939d.setOnItemSelectedListener(new com.alibaba.felin.core.popup.b(this));
            this.f11939d.setOnScrollListener(this.f11949n);
            popupWindow.setContentView(this.f11939d);
        }
        Drawable background = popupWindow.getBackground();
        Rect rect = this.f11952q;
        if (background != null) {
            background.getPadding(rect);
            int i17 = rect.top;
            i12 = rect.bottom + i17;
            if (!this.f11943h) {
                this.f11942g = -i17;
            }
        } else {
            i12 = 0;
        }
        boolean z13 = popupWindow.getInputMethodMode() == 2;
        View view2 = this.f11946k;
        int i18 = this.f11942g;
        Rect rect2 = new Rect();
        view2.getWindowVisibleDisplayFrame(rect2);
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i19 = rect2.bottom;
        if (z13) {
            i19 = com.alibaba.felin.core.popup.a.c(view2).heightPixels;
        }
        int iMax = Math.max((i19 - (view2.getHeight() + iArr[1])) - i18, (iArr[1] - rect2.top) + i18);
        if (popupWindow.getBackground() != null) {
            popupWindow.getBackground().getPadding(rect);
            iMax -= rect.top + rect.bottom;
        }
        int i22 = this.f11940e;
        int i23 = -2;
        if (i22 != -1) {
            ListAdapter listAdapter = this.f11938c;
            if (listAdapter != null) {
                int listPaddingBottom = this.f11939d.getListPaddingBottom() + this.f11939d.getListPaddingTop();
                int dividerHeight = (this.f11939d.getDividerHeight() <= 0 || this.f11939d.getDivider() == null) ? 0 : this.f11939d.getDividerHeight();
                int count = listAdapter.getCount() - 1;
                int i24 = 0;
                while (true) {
                    if (i24 > count) {
                        iMax = listPaddingBottom;
                        break;
                    }
                    View view3 = this.f11938c.getView(i24, view, this.f11939d);
                    if (this.f11939d.getCacheColorHint() != 0) {
                        view3.setDrawingCacheBackgroundColor(this.f11939d.getCacheColorHint());
                    }
                    AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) view3.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new AbsListView.LayoutParams(-1, i23, 0);
                        view3.setLayoutParams(layoutParams);
                    }
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, this.f11939d.getPaddingRight() + this.f11939d.getPaddingLeft(), layoutParams.width);
                    int i25 = layoutParams.height;
                    view3.measure(childMeasureSpec, i25 > 0 ? View.MeasureSpec.makeMeasureSpec(i25, UCCore.VERIFY_POLICY_QUICK) : View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (i24 > 0) {
                        listPaddingBottom += dividerHeight;
                    }
                    listPaddingBottom += view3.getMeasuredHeight();
                    if (listPaddingBottom >= iMax) {
                        break;
                    }
                    i24++;
                    view = null;
                    i23 = -2;
                }
            } else {
                iMax = this.f11939d.getListPaddingTop() + this.f11939d.getListPaddingBottom();
            }
            if (iMax <= 0) {
                i12 = 0;
            }
        }
        int i26 = iMax + i12;
        boolean z14 = this.f11937b.getInputMethodMode() == 2;
        if (popupWindow.isShowing()) {
            int width = this.f11941f;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.f11946k.getWidth();
            }
            if (i22 != -1) {
                if (i22 == -2) {
                    i16 = i26;
                }
                popupWindow.setOutsideTouchable(true);
                popupWindow.update(this.f11946k, 0, this.f11942g, width, i16);
                return;
            }
            i22 = z14 ? i26 : -1;
            if (z14) {
                popupWindow.setWindowLayoutMode(this.f11941f != -1 ? 0 : -1, 0);
            } else {
                popupWindow.setWindowLayoutMode(this.f11941f == -1 ? -1 : 0, -1);
            }
            i16 = i22;
            popupWindow.setOutsideTouchable(true);
            popupWindow.update(this.f11946k, 0, this.f11942g, width, i16);
            return;
        }
        int i27 = this.f11941f;
        if (i27 == -1) {
            i14 = -1;
            i13 = -2;
        } else {
            i13 = -2;
            if (i27 == -2) {
                popupWindow.setWidth(this.f11946k.getWidth());
            } else {
                popupWindow.setWidth(i27);
            }
            i14 = 0;
        }
        if (i22 == -1) {
            i15 = -1;
        } else {
            if (i22 == i13) {
                popupWindow.setHeight(i26);
            } else {
                popupWindow.setHeight(i22);
            }
            i15 = 0;
        }
        popupWindow.setWindowLayoutMode(i14, i15);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchInterceptor(this.f11948m);
        popupWindow.showAsDropDown(this.f11946k, 0, this.f11942g);
        this.f11939d.setSelection(-1);
        if ((!this.f11953r || this.f11939d.isInTouchMode()) && (aVar = this.f11939d) != null) {
            aVar.f11954a = true;
            aVar.requestLayout();
        }
        if (this.f11953r) {
            return;
        }
        this.f11951p.post(this.f11950o);
    }

    public IcsListPopupWindow(Context context, AttributeSet attributeSet, int i12) {
        this.f11940e = -2;
        this.f11941f = -2;
        this.f11944i = Integer.MAX_VALUE;
        this.f11947l = new f();
        this.f11948m = new e();
        this.f11949n = new d();
        this.f11950o = new b();
        this.f11951p = new Handler();
        this.f11952q = new Rect();
        this.f11936a = context;
        PopupWindow popupWindow = new PopupWindow(context, attributeSet, i12);
        this.f11937b = popupWindow;
        popupWindow.setInputMethodMode(1);
    }
}
