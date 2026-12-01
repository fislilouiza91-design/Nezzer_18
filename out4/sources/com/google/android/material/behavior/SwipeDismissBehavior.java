package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import c2.c;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.h;
import com.google.android.material.snackbar.i;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public c a;
    public h b;
    public boolean c;
    public int d = 2;
    public final float e = 0.5f;
    public float f = BitmapDescriptorFactory.HUE_RED;
    public float g = 0.5f;
    public final a h = new a();

    public class a extends c.c {
        public int a;
        public int b = -1;

        public a() {
        }

        public final int a(int i, int i2, @NonNull View view) {
            int width;
            int width2;
            int width3;
            WeakHashMap weakHashMap = ViewCompat.a;
            boolean z = ViewCompat.e.d(view) == 1;
            int i3 = SwipeDismissBehavior.this.d;
            if (i3 == 0) {
                if (z) {
                    width = this.a - view.getWidth();
                    width2 = this.a;
                } else {
                    width = this.a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.a - view.getWidth();
                width2 = view.getWidth() + this.a;
            } else if (z) {
                width = this.a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.a - view.getWidth();
                width2 = this.a;
            }
            return Math.min(Math.max(width, i), width2);
        }

        public final int b(int i, int i2, @NonNull View view) {
            return view.getTop();
        }

        public final int c(@NonNull View view) {
            return view.getWidth();
        }

        public final void g(int i, @NonNull View view) {
            this.b = i;
            this.a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        public final void h(int i) {
            h hVar = SwipeDismissBehavior.this.b;
            if (hVar != null) {
                BaseTransientBottomBar baseTransientBottomBar = hVar.a;
                if (i == 0) {
                    i.b().e(baseTransientBottomBar.m);
                } else if (i == 1 || i == 2) {
                    i.b().d(baseTransientBottomBar.m);
                }
            }
        }

        public final void i(int i, int i2, @NonNull View view) {
            float f = this.a;
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f2 = (width * swipeDismissBehavior.f) + f;
            float width2 = (view.getWidth() * swipeDismissBehavior.g) + this.a;
            float f3 = i;
            if (f3 <= f2) {
                view.setAlpha(1.0f);
            } else if (f3 >= width2) {
                view.setAlpha(BitmapDescriptorFactory.HUE_RED);
            } else {
                view.setAlpha(Math.min(Math.max(BitmapDescriptorFactory.HUE_RED, 1.0f - ((f3 - f2) / (width2 - f2))), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0053  */
        /* JADX WARN: Code duplicated, block: B:29:0x005b  */
        /* JADX WARN: Code duplicated, block: B:30:0x005d  */
        /* JADX WARN: Code duplicated, block: B:31:0x005f  */
        public final void j(@NonNull View view, float f, float f2) {
            int left;
            int i;
            int i2;
            h hVar;
            this.b = -1;
            int width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            boolean z = true;
            if (f != BitmapDescriptorFactory.HUE_RED) {
                WeakHashMap weakHashMap = ViewCompat.a;
                boolean z2 = ViewCompat.e.d(view) == 1;
                int i3 = swipeDismissBehavior.d;
                if (i3 != 2 && (i3 != 0 ? i3 != 1 || (!z2 ? f < BitmapDescriptorFactory.HUE_RED : f > BitmapDescriptorFactory.HUE_RED) : !z2 ? f > BitmapDescriptorFactory.HUE_RED : f < BitmapDescriptorFactory.HUE_RED)) {
                    i2 = this.a;
                    z = false;
                } else {
                    left = view.getLeft();
                    i = this.a;
                    if (left < i) {
                        i2 = i - width;
                    } else {
                        i2 = i + width;
                    }
                }
            } else {
                if (Math.abs(view.getLeft() - this.a) >= Math.round(view.getWidth() * swipeDismissBehavior.e)) {
                    left = view.getLeft();
                    i = this.a;
                    if (left < i) {
                        i2 = i - width;
                    } else {
                        i2 = i + width;
                    }
                } else {
                    i2 = this.a;
                    z = false;
                }
            }
            if (swipeDismissBehavior.a.s(i2, view.getTop())) {
                b bVar = new b(view, z);
                WeakHashMap weakHashMap2 = ViewCompat.a;
                ViewCompat.d.m(view, bVar);
            } else {
                if (!z || (hVar = swipeDismissBehavior.b) == null) {
                    return;
                }
                hVar.a(view);
            }
        }

        public final boolean k(int i, View view) {
            int i2 = this.b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.y(view);
        }
    }

    public class b implements Runnable {
        public final View a;
        public final boolean b;

        public b(View view, boolean z) {
            this.a = view;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h hVar;
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            c cVar = swipeDismissBehavior.a;
            View view = this.a;
            if (cVar != null && cVar.h()) {
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.d.m(view, this);
            } else {
                if (!this.b || (hVar = swipeDismissBehavior.b) == null) {
                    return;
                }
                hVar.a(view);
            }
        }
    }

    public boolean g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        if (!zIsPointInChildBounds) {
            return false;
        }
        if (this.a == null) {
            this.a = new c(coordinatorLayout.getContext(), coordinatorLayout, this.h);
        }
        return this.a.t(motionEvent);
    }

    public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        WeakHashMap weakHashMap = ViewCompat.a;
        if (ViewCompat.d.c(v) == 0) {
            ViewCompat.d.s(v, 1);
            ViewCompat.m(1048576, v);
            ViewCompat.h(0, v);
            if (y(v)) {
                ViewCompat.n(v, w.a.l, new bj1.b(this));
            }
        }
        return false;
    }

    public final boolean x(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        c cVar = this.a;
        if (cVar == null) {
            return false;
        }
        cVar.m(motionEvent);
        return true;
    }

    public boolean y(@NonNull View view) {
        return true;
    }
}
