package com.lazada.msg.ui.view;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static Integer f48490e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f48491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f48492b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f48493c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public a f48494d;

    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<h> f48495a;

        public a(@NonNull h hVar) {
            this.f48495a = new WeakReference<>(hVar);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1434937568")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1434937568", new Object[]{this})).booleanValue();
            }
            h hVar = this.f48495a.get();
            if (hVar != null) {
                hVar.a();
            }
            return true;
        }
    }

    public h(@NonNull ImageView imageView) {
        this.f48491a = new WeakReference<>(imageView);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438879411")) {
            iSurgeon.surgeon$dispatch("-438879411", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.f48492b;
        if (arrayList.isEmpty()) {
            return;
        }
        int iF = f();
        int iE = e();
        if (h(iF, iE)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "128185631")) {
                iSurgeon2.surgeon$dispatch("128185631", new Object[]{this, Integer.valueOf(iF), Integer.valueOf(iE)});
            } else {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((j) it.next()).b(iF, iE);
                }
            }
            b();
        }
    }

    public final void b() {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929417760")) {
            iSurgeon.surgeon$dispatch("929417760", new Object[]{this});
            return;
        }
        View view = this.f48491a.get();
        ViewTreeObserver viewTreeObserver = view != null ? view.getViewTreeObserver() : null;
        if (viewTreeObserver != null && viewTreeObserver.isAlive() && (aVar = this.f48494d) != null) {
            viewTreeObserver.removeOnPreDrawListener(aVar);
        }
        this.f48494d = null;
        this.f48492b.clear();
    }

    public final boolean c(@NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686640316")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-686640316", new Object[]{this, cVar})).booleanValue();
        }
        int iF = f();
        int iE = e();
        if (h(iF, iE)) {
            cVar.b(iF, iE);
            return false;
        }
        View view = this.f48491a.get();
        if (view == null) {
            return false;
        }
        ArrayList arrayList = this.f48492b;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
        if (this.f48494d == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            a aVar = new a(this);
            this.f48494d = aVar;
            viewTreeObserver.addOnPreDrawListener(aVar);
        }
        return true;
    }

    public final int d(View view, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455591270")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1455591270", new Object[]{this, view, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).intValue();
        }
        int i15 = i13 - i14;
        if (i15 > 0) {
            return i15;
        }
        if (!this.f48493c || !view.isLayoutRequested()) {
            int i16 = i12 - i14;
            if (i16 > 0) {
                return i16;
            }
            if (!view.isLayoutRequested() && i13 == -2) {
                Context context = view.getContext();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2102480043")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("2102480043", new Object[]{context})).intValue();
                }
                if (f48490e == null) {
                    Display defaultDisplay = ((WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getSize(point);
                    f48490e = Integer.valueOf(Math.max(point.x, point.y));
                }
                return f48490e.intValue();
            }
        }
        return 0;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592114385")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-592114385", new Object[]{this})).intValue();
        }
        View view = this.f48491a.get();
        if (view == null) {
            return Integer.MIN_VALUE;
        }
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return d(view, view.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107272748")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-107272748", new Object[]{this})).intValue();
        }
        View view = this.f48491a.get();
        if (view == null) {
            return Integer.MIN_VALUE;
        }
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return d(view, view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
    }

    public final boolean g(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733170681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-733170681", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return i12 > 0 || i12 == Integer.MIN_VALUE;
    }

    public final boolean h(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607087304")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1607087304", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
        }
        return g(i12) && g(i13);
    }
}
