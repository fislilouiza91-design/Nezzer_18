package com.etao.feimagesearch.result;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.taobao.accs.ErrorCode;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScrollInterceptView extends FrameLayout {
    public static final int STATE_ANIM = 2;
    public static final int STATE_DOWN = 0;
    public static final int STATE_DRAG = 1;
    public static final int STATE_FULL_DOWN = -1;
    public static final int STATE_UP = 3;
    public int a;
    public int b;
    public int c;
    public androidx.core.widget.m d;
    public b e;
    public VelocityTracker f;
    public a g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public c m;

    public interface a {
        boolean a();
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScrollInterceptView scrollInterceptView = ScrollInterceptView.this;
            if (scrollInterceptView.d != null) {
                if (scrollInterceptView.d.a.computeScrollOffset()) {
                    int i = scrollInterceptView.c;
                    int currY = scrollInterceptView.d.a.getCurrY();
                    if (i != currY) {
                        scrollInterceptView.moveChildTo(currY, false);
                    }
                    WeakHashMap weakHashMap = ViewCompat.a;
                    ViewCompat.d.m(scrollInterceptView, this);
                    return;
                }
                if (scrollInterceptView.c == 0) {
                    scrollInterceptView.changeStateTo(3);
                    return;
                }
                if (scrollInterceptView.c == scrollInterceptView.getDownStateOffset()) {
                    scrollInterceptView.changeStateTo(0);
                } else if (scrollInterceptView.c == scrollInterceptView.getHeight()) {
                    scrollInterceptView.changeStateTo(-1);
                } else {
                    scrollInterceptView.changeStateTo(1);
                }
            }
        }
    }

    public interface c {
    }

    public ScrollInterceptView(@NonNull Context context) {
        super(context);
        this.a = -1;
        this.b = -1;
        this.c = 0;
        this.h = -1;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = ErrorCode.APP_NOT_BIND;
    }

    public final int a(int i) {
        if (i > getDownStateOffset()) {
            return getDownStateOffset();
        }
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public void appearAnim(boolean z) {
        b(this.c, z ? 0 : getDownStateOffset(), 600);
    }

    public final void b(int i, int i2, int i3) {
        b bVar = this.e;
        if (bVar != null) {
            removeCallbacks(bVar);
            this.e = null;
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
        this.d.a.startScroll(0, i, 0, i2 - i, i3);
        if (this.d.a.computeScrollOffset()) {
            b bVar2 = new b();
            this.e = bVar2;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.m(this, bVar2);
            changeStateTo(2);
            return;
        }
        int i4 = this.c;
        if (i4 == 0) {
            changeStateTo(3);
            return;
        }
        if (i4 == getDownStateOffset()) {
            changeStateTo(0);
        } else if (this.c == getHeight()) {
            changeStateTo(-1);
        } else {
            changeStateTo(1);
        }
    }

    public void changeStateTo(int i) {
        int i2;
        int i3;
        c cVar;
        if (this.a != -1 && i == -1 && (cVar = this.m) != null) {
            ((g) cVar).a.b.b.b();
        }
        int i4 = this.a;
        this.a = i;
        c cVar2 = this.m;
        if (cVar2 == null || i == i4) {
            return;
        }
        k kVar = ((g) cVar2).a;
        if (i == -1 && kVar.t != -1) {
            kVar.t = i;
            xf1.f.b(n.d, "ResultScrollOffScreen", new String[0]);
            return;
        }
        if (i == 0 && (i3 = kVar.t) != 0 && i3 != -1) {
            kVar.t = i;
            xf1.f.b(n.d, "ResultScrollDown", new String[0]);
            xf1.f.b(n.d, "Edit_Photo_Dragdown", new String[0]);
        } else if (i == 3 && (i2 = kVar.t) != 3 && i2 != -1) {
            kVar.t = i;
            xf1.f.b(n.d, "ResultScrollUp", new String[0]);
        } else if (i == -1 || i == 3 || i == 0) {
            kVar.t = i;
        }
    }

    public void disappearAnim() {
        b(this.c, getHeight(), ErrorCode.APP_NOT_BIND);
    }

    public void flyChildTo(int i) {
        b(this.c, a(i), ErrorCode.APP_NOT_BIND);
    }

    public int getChildState() {
        return this.a;
    }

    public int getDownStateOffset() {
        return Math.max(getHeight() - this.l, 0);
    }

    public void moveChildBy(int i) {
        View childAt = getChildAt(0);
        int iA = a(this.c + i);
        c cVar = this.m;
        if (cVar != null) {
            ((g) cVar).a(iA, getDownStateOffset(), getHeight());
        }
        ViewCompat.j(iA - this.c, childAt);
        this.c = iA;
    }

    public void moveChildTo(int i) {
        moveChildTo(i, true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        if (this.h < 0) {
            this.h = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
        if (motionEvent != null && this.a != -1 && motionEvent.getY() >= this.c) {
            int y = (int) motionEvent.getY();
            int i3 = this.a;
            if (i3 == 2 || i3 == 1) {
                this.j = y;
                this.b = motionEvent.getPointerId(0);
                if (this.f == null) {
                    this.f = VelocityTracker.obtain();
                }
                return true;
            }
            a aVar = this.g;
            boolean zA = aVar == null ? true : aVar.a();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.i = y;
                this.j = y;
                this.b = motionEvent.getPointerId(0);
                this.k = this.a;
                if (this.f == null) {
                    this.f = VelocityTracker.obtain();
                    return false;
                }
            } else if (action == 2) {
                int i4 = y - this.i;
                int i5 = this.h;
                if (i4 > i5 && (i2 = this.a) == 3 && zA) {
                    this.j = y;
                    this.k = i2;
                    return true;
                }
                if (i4 < (-i5) && (i = this.a) == 0) {
                    this.j = y;
                    this.k = i;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.a != -1) {
            ViewCompat.j(this.c, getChildAt(0));
        } else {
            int i5 = i4 - i2;
            ViewCompat.j(i5, getChildAt(0));
            this.c = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r4 != 3) goto L80;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.etao.feimagesearch.result.ScrollInterceptView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDownContentHeight(int i) {
        this.l = i;
    }

    public void setOffsetCallback(c cVar) {
        this.m = cVar;
    }

    public void setStateProvider(a aVar) {
        this.g = aVar;
    }

    public void moveChildTo(int i, boolean z) {
        if (z) {
            i = a(i);
        }
        View childAt = getChildAt(0);
        c cVar = this.m;
        if (cVar != null) {
            ((g) cVar).a(i, getDownStateOffset(), getHeight());
        }
        ViewCompat.j(i - this.c, childAt);
        this.c = i;
    }

    public void moveChildBy(int i, boolean z) {
        int iA = 0;
        View childAt = getChildAt(0);
        int i2 = this.c + i;
        if (!z) {
            iA = a(i2);
        } else if (i2 >= 0) {
            iA = i2;
        }
        c cVar = this.m;
        if (cVar != null) {
            ((g) cVar).a(iA, getDownStateOffset(), getHeight());
        }
        ViewCompat.j(iA - this.c, childAt);
        this.c = iA;
    }

    public ScrollInterceptView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = -1;
        this.c = 0;
        this.h = -1;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = ErrorCode.APP_NOT_BIND;
    }

    public ScrollInterceptView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = -1;
        this.b = -1;
        this.c = 0;
        this.h = -1;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = ErrorCode.APP_NOT_BIND;
    }
}
