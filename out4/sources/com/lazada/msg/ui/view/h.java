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

    @Nullable
    public static Integer e;
    public final WeakReference<View> a;
    public final ArrayList b = new ArrayList();
    public final boolean c = true;

    @Nullable
    public a d;

    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<h> a;

        public a(@NonNull h hVar) {
            this.a = new WeakReference<>(hVar);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1434937568")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1434937568", new Object[]{this})).booleanValue();
            }
            h hVar = this.a.get();
            if (hVar != null) {
                hVar.a();
            }
            return true;
        }
    }

    public h(@NonNull ImageView imageView) {
        this.a = new WeakReference<>(imageView);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438879411")) {
            iSurgeon.surgeon$dispatch("-438879411", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.b;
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
        View view = this.a.get();
        ViewTreeObserver viewTreeObserver = view != null ? view.getViewTreeObserver() : null;
        if (viewTreeObserver != null && viewTreeObserver.isAlive() && (aVar = this.d) != null) {
            viewTreeObserver.removeOnPreDrawListener(aVar);
        }
        this.d = null;
        this.b.clear();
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
        View view = this.a.get();
        if (view == null) {
            return false;
        }
        ArrayList arrayList = this.b;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
        if (this.d == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            a aVar = new a(this);
            this.d = aVar;
            viewTreeObserver.addOnPreDrawListener(aVar);
        }
        return true;
    }

    public final int d(View view, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455591270")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1455591270", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue();
        }
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        if (!this.c || !view.isLayoutRequested()) {
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (!view.isLayoutRequested() && i2 == -2) {
                Context context = view.getContext();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2102480043")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("2102480043", new Object[]{context})).intValue();
                }
                if (e == null) {
                    Display defaultDisplay = ((WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getSize(point);
                    e = Integer.valueOf(Math.max(point.x, point.y));
                }
                return e.intValue();
            }
        }
        return 0;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592114385")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-592114385", new Object[]{this})).intValue();
        }
        View view = this.a.get();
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
        View view = this.a.get();
        if (view == null) {
            return Integer.MIN_VALUE;
        }
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return d(view, view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
    }

    public final boolean g(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733170681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-733170681", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return i > 0 || i == Integer.MIN_VALUE;
    }

    public final boolean h(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607087304")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1607087304", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return g(i) && g(i2);
    }
}
