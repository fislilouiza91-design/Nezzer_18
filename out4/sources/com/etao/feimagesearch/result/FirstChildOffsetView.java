package com.etao.feimagesearch.result;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.taobao.accs.ErrorCode;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FirstChildOffsetView extends FrameLayout {
    public int a;
    public boolean b;
    public a c;
    public androidx.core.widget.m d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FirstChildOffsetView firstChildOffsetView = FirstChildOffsetView.this;
            if (firstChildOffsetView.d == null || !firstChildOffsetView.d.a.computeScrollOffset()) {
                return;
            }
            int i = firstChildOffsetView.a;
            int currY = firstChildOffsetView.d.a.getCurrY();
            if (i != currY) {
                firstChildOffsetView.moveChildTo(currY);
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.m(firstChildOffsetView, this);
        }
    }

    public FirstChildOffsetView(@NonNull Context context) {
        super(context);
        this.a = 0;
        this.b = false;
    }

    private int getDownStateOffset() {
        return 1700;
    }

    public final int a(int i) {
        int measuredHeight = getChildAt(0).getMeasuredHeight();
        if (measuredHeight <= getMeasuredHeight()) {
            return this.a;
        }
        if (i > 0) {
            return 0;
        }
        return i < getMeasuredHeight() - measuredHeight ? getMeasuredHeight() - measuredHeight : i;
    }

    public void appearAnim(boolean z) {
        b(this.a, z ? 0 : getDownStateOffset());
    }

    public final void b(int i, int i2) {
        a aVar = this.c;
        if (aVar != null) {
            removeCallbacks(aVar);
            this.c = null;
        }
        if (this.d == null) {
            Context context = getContext();
            androidx.core.widget.m mVar = new androidx.core.widget.m();
            mVar.a = new OverScroller(context);
            this.d = mVar;
        }
        if (!this.d.a.isFinished()) {
            this.d.a.abortAnimation();
        }
        this.d.a.startScroll(0, i, 0, i2 - i, ErrorCode.APP_NOT_BIND);
        if (this.d.a.computeScrollOffset()) {
            a aVar2 = new a();
            this.c = aVar2;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.m(this, aVar2);
        }
    }

    public void flyChildTo(int i) {
        b(this.a, a(i));
    }

    public int getChildState() {
        return this.a;
    }

    public int getOffset() {
        return this.a;
    }

    public boolean isCenter() {
        return this.b;
    }

    public void moveChildBy(int i) {
        View childAt = getChildAt(0);
        int iA = a(this.a + i);
        ViewCompat.j(iA - this.a, childAt);
        this.a = iA;
    }

    public void moveChildTo(int i) {
        View childAt = getChildAt(0);
        int iA = a(i);
        ViewCompat.j(iA - this.a, childAt);
        this.a = iA;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = i4 - i2;
        if (isCenter()) {
            this.a = (i5 - measuredHeight) / 2;
        }
        ViewCompat.j(this.a, childAt);
    }

    public void setCenter(boolean z) {
        this.b = z;
    }

    public FirstChildOffsetView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.b = false;
    }

    public FirstChildOffsetView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = false;
    }
}
