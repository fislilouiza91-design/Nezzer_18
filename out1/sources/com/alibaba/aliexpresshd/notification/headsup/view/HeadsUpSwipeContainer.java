package com.alibaba.aliexpresshd.notification.headsup.view;

import aj1.j;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.q;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HeadsUpSwipeContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public c2.c f8602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f8603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public b f8604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public c f8605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8607g;

    public class a extends c2.c.AbstractC0048c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // c2.c.AbstractC0048c
        public final int a(int i10, int i11, @NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-133256047")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-133256047", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
            }
            sf.a.a("push_flow_headsUp", "clampViewPositionHorizontal: child.left = " + view.getLeft() + " ,left = " + i10 + " , dx = " + i11);
            int top = view.getTop();
            HeadsUpSwipeContainer headsUpSwipeContainer = HeadsUpSwipeContainer.this;
            return Math.abs(top - headsUpSwipeContainer.f8603c.y) > headsUpSwipeContainer.f8606f ? view.getLeft() : i10;
        }

        @Override // c2.c.AbstractC0048c
        public final int b(int i10, int i11, @NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1419995869")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1419995869", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
            }
            sf.a.a("push_flow_headsUp", "clampViewPositionVertical: child.top = " + view.getTop() + " ,top = " + i10 + " , dy = " + i11);
            int left = view.getLeft();
            HeadsUpSwipeContainer headsUpSwipeContainer = HeadsUpSwipeContainer.this;
            return Math.abs(left - headsUpSwipeContainer.f8603c.x) > headsUpSwipeContainer.f8606f ? view.getTop() : Math.min(i10, headsUpSwipeContainer.f8603c.y);
        }

        @Override // c2.c.AbstractC0048c
        public final int c(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1669526842") ? ((Integer) iSurgeon.surgeon$dispatch("-1669526842", new Object[]{this, view})).intValue() : HeadsUpSwipeContainer.this.getWidth();
        }

        @Override // c2.c.AbstractC0048c
        public final int d(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "216972660") ? ((Integer) iSurgeon.surgeon$dispatch("216972660", new Object[]{this, view})).intValue() : HeadsUpSwipeContainer.this.getHeight();
        }

        @Override // c2.c.AbstractC0048c
        public final void g(int i10, @NonNull View view) {
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "317949944")) {
                iSurgeon.surgeon$dispatch("317949944", new Object[]{this, view, Integer.valueOf(i10)});
                return;
            }
            sf.a.a("push_flow_headsUp", "onViewCaptured: left = " + view.getLeft() + ", top = " + view.getTop());
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-482811269");
            HeadsUpSwipeContainer headsUpSwipeContainer = HeadsUpSwipeContainer.this;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-482811269", new Object[]{this})).booleanValue();
            } else if (headsUpSwipeContainer.f8603c.x != -1 || headsUpSwipeContainer.f8603c.y != -1) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                headsUpSwipeContainer.f8603c.x = view.getLeft();
                headsUpSwipeContainer.f8603c.y = view.getTop();
            }
        }

        @Override // c2.c.AbstractC0048c
        public final void h(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-742374219")) {
                iSurgeon.surgeon$dispatch("-742374219", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            sf.a.a("push_flow_headsUp", "onViewDragStateChanged: state = " + i10);
            HeadsUpSwipeContainer headsUpSwipeContainer = HeadsUpSwipeContainer.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    if (headsUpSwipeContainer.f8605e != null) {
                        ((com.alibaba.aliexpresshd.notification.headsup.view.b) headsUpSwipeContainer.f8605e).a();
                        return;
                    }
                    return;
                } else {
                    if (i10 != 2 || headsUpSwipeContainer.f8605e == null) {
                        return;
                    }
                    ((com.alibaba.aliexpresshd.notification.headsup.view.b) headsUpSwipeContainer.f8605e).c();
                    return;
                }
            }
            View childAt = headsUpSwipeContainer.getChildAt(0);
            if (childAt == null) {
                return;
            }
            boolean zC = headsUpSwipeContainer.c(childAt);
            if (headsUpSwipeContainer.f8604d != null && zC) {
                ((com.alibaba.aliexpresshd.notification.headsup.view.a) headsUpSwipeContainer.f8604d).a(childAt);
            }
            if (headsUpSwipeContainer.f8605e != null) {
                ((com.alibaba.aliexpresshd.notification.headsup.view.b) headsUpSwipeContainer.f8605e).b(zC);
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x008a  */
        @Override // c2.c.AbstractC0048c
        public final void j(@NonNull View view, float f10, float f11) {
            int width;
            int i10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1802580982")) {
                iSurgeon.surgeon$dispatch("-1802580982", new Object[]{this, view, Float.valueOf(f10), Float.valueOf(f11)});
                return;
            }
            sf.a.a("push_flow_headsUp", "onViewReleased: xvel = " + f10 + ",yvel = " + f11);
            int left = view.getLeft();
            HeadsUpSwipeContainer headsUpSwipeContainer = HeadsUpSwipeContainer.this;
            int i11 = left - headsUpSwipeContainer.f8603c.x;
            if (Math.abs(i11) <= headsUpSwipeContainer.f8606f) {
                int top = view.getTop() - headsUpSwipeContainer.f8603c.y;
                if (top < (-headsUpSwipeContainer.f8606f)) {
                    int height = view.getHeight();
                    HeadsUpSwipeContainer.access$700(headsUpSwipeContainer, view, headsUpSwipeContainer.f8603c.x, (((float) Math.abs(top)) >= headsUpSwipeContainer.f8601a * ((float) height) || f11 < ((float) (-headsUpSwipeContainer.f8607g))) ? (-height) - 20 : headsUpSwipeContainer.f8603c.y);
                    return;
                } else {
                    if (i11 == 0 && top == 0) {
                        return;
                    }
                    HeadsUpSwipeContainer.access$700(headsUpSwipeContainer, view, headsUpSwipeContainer.f8603c.x, headsUpSwipeContainer.f8603c.y);
                    return;
                }
            }
            int width2 = view.getWidth();
            if (Math.abs(i11) < headsUpSwipeContainer.f8601a * width2) {
                if (i11 > 0 && f10 > headsUpSwipeContainer.f8607g) {
                    width = headsUpSwipeContainer.getWidth();
                    i10 = width + 2;
                } else if (i11 >= 0 || f10 >= (-headsUpSwipeContainer.f8607g)) {
                    i10 = headsUpSwipeContainer.f8603c.x;
                } else {
                    i10 = (-width2) - 2;
                }
            } else if (i11 > 0) {
                width = headsUpSwipeContainer.getWidth();
                i10 = width + 2;
            } else {
                i10 = (-width2) - 2;
            }
            HeadsUpSwipeContainer.access$700(headsUpSwipeContainer, view, i10, headsUpSwipeContainer.f8603c.y);
        }

        @Override // c2.c.AbstractC0048c
        public final boolean k(int i10, @NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1987660530")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1987660530", new Object[]{this, view, Integer.valueOf(i10)})).booleanValue();
            }
            return true;
        }
    }

    public interface b {
    }

    public interface c {
    }

    public final class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final HeadsUpSwipeContainer f8609a;

        public d(HeadsUpSwipeContainer headsUpSwipeContainer) {
            this.f8609a = headsUpSwipeContainer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-983946375")) {
                iSurgeon.surgeon$dispatch("-983946375", new Object[]{this});
                return;
            }
            HeadsUpSwipeContainer headsUpSwipeContainer = HeadsUpSwipeContainer.this;
            if (headsUpSwipeContainer.f8602b == null || !headsUpSwipeContainer.f8602b.h()) {
                return;
            }
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.m(this.f8609a, this);
        }
    }

    public HeadsUpSwipeContainer(@NonNull Context context) {
        super(context);
        this.f8601a = 0.5f;
        this.f8603c = new Point(-1, -1);
        this.f8607g = 1000;
        b();
    }

    public static void access$700(HeadsUpSwipeContainer headsUpSwipeContainer, View view, int i10, int i11) {
        headsUpSwipeContainer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967703377")) {
            iSurgeon.surgeon$dispatch("967703377", new Object[]{headsUpSwipeContainer, view, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (headsUpSwipeContainer.f8602b.s(i10, i11)) {
            d dVar = headsUpSwipeContainer.new d(headsUpSwipeContainer);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.m(headsUpSwipeContainer, dVar);
        } else {
            if (headsUpSwipeContainer.f8604d == null || !headsUpSwipeContainer.c(view)) {
                return;
            }
            ((com.alibaba.aliexpresshd.notification.headsup.view.a) headsUpSwipeContainer.f8604d).a(view);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232036922")) {
            iSurgeon.surgeon$dispatch("-1232036922", new Object[]{this});
        } else {
            this.f8602b = new c2.c(getContext(), this, new a());
            this.f8606f = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503290046")) {
            iSurgeon.surgeon$dispatch("503290046", new Object[]{this, view, Integer.valueOf(i10), layoutParams});
        } else {
            if (getChildCount() >= 1) {
                throw new IllegalStateException("Can't add more than 1 view to a HeadsUpSwipeContainer");
            }
            super.addView(view, i10, layoutParams);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083083980")) {
            iSurgeon.surgeon$dispatch("2083083980", new Object[]{this});
            return;
        }
        try {
            a();
        } catch (Exception e10) {
            HashMap map = new HashMap();
            q.d(e10, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
            j.f("Page_Push", "HeadsUpSwipeContainer_Init_Error", map);
        }
    }

    public final boolean c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140290200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1140290200", new Object[]{this, view})).booleanValue();
        }
        int left = view.getLeft();
        boolean z10 = left <= (-view.getWidth()) || left >= getWidth();
        if (z10) {
            return z10;
        }
        return view.getTop() <= (-view.getHeight());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1265081199") ? ((Boolean) iSurgeon.surgeon$dispatch("1265081199", new Object[]{this, motionEvent})).booleanValue() : this.f8602b.t(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296958165")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("296958165", new Object[]{this, motionEvent})).booleanValue();
        }
        this.f8602b.m(motionEvent);
        return true;
    }

    public void resetChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066511337")) {
            iSurgeon.surgeon$dispatch("2066511337", new Object[]{this});
            return;
        }
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        Point point = this.f8603c;
        int left = point.x - childAt.getLeft();
        int top = point.y - childAt.getTop();
        if (left != 0) {
            ViewCompat.i(left, childAt);
        }
        if (top != 0) {
            ViewCompat.j(top, childAt);
        }
    }

    public void setDragDismissThresholdRatio(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235217694")) {
            iSurgeon.surgeon$dispatch("1235217694", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f8601a = f10;
        }
    }

    public void setMinimumFlingVelocity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736585468")) {
            iSurgeon.surgeon$dispatch("1736585468", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8607g = i10;
        }
    }

    public void setOnDismissListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387433725")) {
            iSurgeon.surgeon$dispatch("387433725", new Object[]{this, bVar});
        } else {
            this.f8604d = bVar;
        }
    }

    public void setOnStateChangedListener(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947853211")) {
            iSurgeon.surgeon$dispatch("1947853211", new Object[]{this, cVar});
        } else {
            this.f8605e = cVar;
        }
    }

    public HeadsUpSwipeContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8601a = 0.5f;
        this.f8603c = new Point(-1, -1);
        this.f8607g = 1000;
        b();
    }

    public HeadsUpSwipeContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8601a = 0.5f;
        this.f8603c = new Point(-1, -1);
        this.f8607g = 1000;
        b();
    }
}
