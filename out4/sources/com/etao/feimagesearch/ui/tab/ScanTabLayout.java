package com.etao.feimagesearch.ui.tab;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScanTabLayout extends LinearLayout {
    public static String TAG = "com.etao.feimagesearch.ui.tab.ScanTabLayout";
    public final ArrayList a;
    public int b;
    public int c;
    public final ArrayList d;
    public final GestureDetector e;
    public final Scroller f;
    public int g;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ScanTabLayout scanTabLayout = ScanTabLayout.this;
            try {
                if (Math.abs(f) > 15.0f && scanTabLayout.f.isFinished()) {
                    if (f > BitmapDescriptorFactory.HUE_RED) {
                        if (scanTabLayout.getCurrentIndex() + 1 < scanTabLayout.getChildCount()) {
                            ScanTabLayout.access$100(scanTabLayout, scanTabLayout.getCurrentIndex() + 1);
                        }
                    } else if (scanTabLayout.getCurrentIndex() - 1 >= 0) {
                        ScanTabLayout.access$100(scanTabLayout, scanTabLayout.getCurrentIndex() - 1);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            ScanTabLayout scanTabLayout = ScanTabLayout.this;
            try {
                String str = ScanTabLayout.TAG;
                int x = ((int) motionEvent.getX()) + scanTabLayout.getScrollX();
                for (int i = 0; i < scanTabLayout.getChildCount(); i++) {
                    View childAt = scanTabLayout.getChildAt(i);
                    Rect rect = new Rect();
                    childAt.getHitRect(rect);
                    if (rect.contains(x, (int) motionEvent.getY()) && scanTabLayout.f.isFinished()) {
                        ScanTabLayout.access$100(scanTabLayout, i);
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    public interface b {
        void onTabReselected(c cVar);

        void onTabSelected(c cVar);

        void onTabUnselected(c cVar);
    }

    public static class c {
        public final int a;

        @DrawableRes
        public final int b;

        @DrawableRes
        public final int c;

        public c(int i, int i2, int i3, String str) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public ScanTabLayout(@NonNull Context context) {
        this(context, null);
    }

    public static void access$100(ScanTabLayout scanTabLayout, int i) {
        scanTabLayout.getClass();
        try {
            scanTabLayout.a(i, true);
        } catch (Throwable unused) {
            e.b(TAG, "moveTo error");
        }
    }

    public final void a(int i, boolean z) {
        ArrayList arrayList;
        boolean z2;
        if (i >= getChildCount() || (arrayList = this.d) == null || arrayList.size() != getChildCount()) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= getChildCount()) {
                z2 = true;
                break;
            } else {
                if (getChildAt(i2).getWidth() == 0) {
                    z2 = false;
                    break;
                }
                i2++;
            }
        }
        if (getMeasuredWidth() == 0) {
            z2 = false;
        }
        if (!z2) {
            this.c = i;
            return;
        }
        int i3 = this.b;
        ArrayList<b> arrayList2 = this.a;
        if (i == i3) {
            if (arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    try {
                        ((b) it.next()).onTabReselected((c) arrayList.get(i));
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return;
            }
            return;
        }
        View childAt = getChildAt(i);
        int left = (childAt.getLeft() + ((int) (((double) childAt.getWidth()) / 2.0d))) - getScrollX();
        if (z) {
            this.f.startScroll(getScrollX(), 0, -(this.g - left), 0, 400);
        } else {
            scrollTo(-(this.g - left), 0);
        }
        if (arrayList2.size() > 0) {
            for (b bVar : arrayList2) {
                try {
                    if (this.b > 0) {
                        bVar.onTabUnselected((c) arrayList.get(i));
                    }
                    bVar.onTabSelected((c) arrayList.get(i));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        this.b = i;
        int i4 = 0;
        while (i4 < getChildCount()) {
            if (getChildAt(i4) instanceof TabNameTextView) {
                ((TabNameTextView) getChildAt(i4)).setTabSelected(i4 == getCurrentIndex());
            }
            i4++;
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView, com.etao.feimagesearch.ui.tab.TabNameTextView] */
    public void addTab(int i, String str, @DrawableRes int i2, @DrawableRes int i3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c cVar = new c(i, i2, i3, str);
        ?? tabNameTextView = new TabNameTextView(getContext());
        tabNameTextView.setTextSize(0, getResources().getDimension(2131165692));
        tabNameTextView.updateColors(getResources().getColor(2131100179), getResources().getColor(2131100180), getResources().getColor(2131100178));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) getResources().getDimension(2131165693), -1);
        tabNameTextView.setGravity(17);
        tabNameTextView.setLayoutParams(layoutParams);
        tabNameTextView.setText(str);
        addView(tabNameTextView);
        this.d.add(cVar);
    }

    public void addTabSelectedListener(b bVar) {
        ArrayList arrayList = this.a;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    public void bindScanIcon(ScanIcon scanIcon) {
        scanIcon.bind(this);
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.f;
        if (scroller.computeScrollOffset()) {
            scrollTo(scroller.getCurrX(), scroller.getCurrY());
            invalidate();
        }
    }

    public int getCurrentIndex() {
        int i = this.b;
        return i < 0 ? this.c : i;
    }

    public c getCurrentTab() {
        int currentIndex = getCurrentIndex();
        if (getCurrentTabs().size() < currentIndex) {
            return null;
        }
        return getCurrentTabs().get(currentIndex);
    }

    public List<c> getCurrentTabs() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            this.a.clear();
            this.d.clear();
        } catch (Throwable unused) {
            e.b(TAG, "ScanTabLayout onDetachedFromWindow error ");
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        try {
            this.g = (int) (((double) (i3 - i)) / 2.0d);
            super.onLayout(z, i, i2, i3, i4);
            try {
                if (this.g <= 0 || (i5 = this.c) < 0 || i5 == this.b) {
                    return;
                }
                try {
                    a(i5, false);
                    this.c = -1;
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.e.onTouchEvent(motionEvent);
        return true;
    }

    public void setSelectedTabId(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (((c) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= getChildCount()) {
            return;
        }
        try {
            a(i2, false);
        } catch (Throwable unused) {
            e.b(TAG, "setSelectedTabId moveTo error");
        }
    }

    public void updateColors(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) instanceof TabNameTextView) {
                ((TabNameTextView) getChildAt(i4)).updateColors(i, i2, i3);
            }
        }
    }

    public ScanTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScanTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        this.b = -1;
        this.c = -1;
        this.d = new ArrayList();
        this.g = 0;
        this.e = new GestureDetector(context, new a());
        this.f = new Scroller(context);
        setOrientation(0);
        setGravity(17);
    }
}
