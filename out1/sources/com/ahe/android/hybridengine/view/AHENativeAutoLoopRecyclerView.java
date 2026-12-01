package com.ahe.android.hybridengine.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.p002lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHESliderLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeAutoLoopRecyclerView extends AHENativeRecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_NESTED_HORIZONTAL = 1;
    public static final int TYPE_NESTED_NONE = 0;
    public static final int TYPE_NESTED_VERTICAL = 2;
    public boolean A;
    public boolean B;
    public boolean C;
    public AHENativeAutoLoopLifecycleObserver D;
    public WeakReference<AHEngine> E;
    public AHEngine F;
    public final AHEBroadcastReceiver G;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f5370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f5376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f5377t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f5378u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Boolean f5379v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5380w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5381x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5382y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5383z;

    public static class AHEBroadcastReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<AHENativeAutoLoopRecyclerView> f5384a;

        public AHEBroadcastReceiver(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView) {
            this.f5384a = new WeakReference<>(aHENativeAutoLoopRecyclerView);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-801127388")) {
                iSurgeon.surgeon$dispatch("-801127388", new Object[]{this, context, intent});
                return;
            }
            String action = intent.getAction();
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = this.f5384a.get();
            if (aHENativeAutoLoopRecyclerView == null) {
                return;
            }
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                aHENativeAutoLoopRecyclerView.stopTimer();
            } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (aHENativeAutoLoopRecyclerView.isShown()) {
                    aHENativeAutoLoopRecyclerView.startTimer();
                } else {
                    aHENativeAutoLoopRecyclerView.stopTimer();
                }
            }
        }
    }

    public static class a implements t5.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<AHENativeAutoLoopRecyclerView> f5385a;

        @Override // t5.a
        public final void onTimerCallback() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1349684970")) {
                iSurgeon.surgeon$dispatch("-1349684970", new Object[]{this});
                return;
            }
            b5.b.c("AHENativeAutoLoopRecyclerView", "AHENativeAutoLoopRecyclerView", "timer callback");
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = this.f5385a.get();
            if (aHENativeAutoLoopRecyclerView == null) {
                return;
            }
            if (aHENativeAutoLoopRecyclerView.getAvoidIncessantScroll()) {
                try {
                    int iIncreaseCurrentIndex = aHENativeAutoLoopRecyclerView.increaseCurrentIndex();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    int iIntValue = InstrumentAPI.support(iSurgeon2, "1205169166") ? ((Integer) iSurgeon2.surgeon$dispatch("1205169166", new Object[]{this, aHENativeAutoLoopRecyclerView})).intValue() : ((LinearLayoutManager) aHENativeAutoLoopRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                    int i10 = iIncreaseCurrentIndex - iIntValue;
                    if (Math.abs(i10) > 10) {
                        aHENativeAutoLoopRecyclerView.scrollToPosition(iIncreaseCurrentIndex);
                        TextUtils.isEmpty("AHE");
                        ArrayList arrayList = new ArrayList();
                        System.nanoTime();
                        com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200002);
                        aVar.f5163e = "nextPosition = " + iIncreaseCurrentIndex + ";nowPosition = " + iIntValue + ";Math.abs(nextPosition - nowPosition) > ： " + i10 + ";interval = " + aHENativeAutoLoopRecyclerView.f5372o + ";needProcessViewLifeCycle = " + aHENativeAutoLoopRecyclerView.f5375r;
                        arrayList.add(aVar);
                    } else {
                        aHENativeAutoLoopRecyclerView.smoothScrollToPosition(iIncreaseCurrentIndex);
                    }
                } catch (Throwable th2) {
                    b5.b.c("AHENativeAutoLoopRecyclerView", "AHENativeAutoLoopRecyclerView", "unexpected exception." + th2.getMessage());
                }
            } else {
                aHENativeAutoLoopRecyclerView.smoothScrollToPosition(aHENativeAutoLoopRecyclerView.increaseCurrentIndex());
            }
            b onPageChangeListener = aHENativeAutoLoopRecyclerView.getOnPageChangeListener();
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(aHENativeAutoLoopRecyclerView.getCurrentIndex());
            }
        }
    }

    public interface b {
        void onPageSelected(int i10);
    }

    public AHENativeAutoLoopRecyclerView(@NonNull Context context) {
        super(context);
        this.f5374q = true;
        this.f5375r = true;
        this.f5377t = 0.0f;
        this.f5378u = 0.0f;
        this.f5379v = null;
        this.f5380w = 0;
        this.f5381x = false;
        this.f5382y = true;
        this.f5383z = false;
        this.A = true;
        this.B = false;
        this.C = true;
        this.G = new AHEBroadcastReceiver(this);
        new PagerSnapHelper().attachToRecyclerView(this);
        this.f5380w = 1;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061801878")) {
            iSurgeon.surgeon$dispatch("1061801878", new Object[]{this});
            return;
        }
        if (this.f5375r && this.f5373p) {
            startTimer();
            if (!this.C) {
                if (getContext() instanceof x) {
                    if (this.D == null) {
                        this.D = new AHENativeAutoLoopLifecycleObserver(this);
                    }
                    ((x) getContext()).getLifecycle().a(this.D);
                    b5.b.a("AHENativeAutoLoopRecyclerView registerLifecycle mObserver" + this.D);
                    return;
                }
                if ((getContext() instanceof i4.e) && (((i4.e) getContext()).a() instanceof x)) {
                    if (this.D == null) {
                        this.D = new AHENativeAutoLoopLifecycleObserver(this);
                    }
                    ((x) ((i4.e) getContext()).a()).getLifecycle().a(this.D);
                    b5.b.a("AHENativeAutoLoopRecyclerView registerLifecycle mObserver" + this.D);
                    return;
                }
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            Context context = getContext();
            AHEBroadcastReceiver aHEBroadcastReceiver = this.G;
            context.registerReceiver(aHEBroadcastReceiver, intentFilter);
            b5.b.a("AHENativeAutoLoopRecyclerView registerReceiver mReceiver" + aHEBroadcastReceiver);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352194511")) {
            iSurgeon.surgeon$dispatch("1352194511", new Object[]{this});
            return;
        }
        if (this.f5375r && this.f5373p) {
            stopTimer();
            if (!this.C) {
                if (getContext() instanceof x) {
                    if (this.D == null) {
                        return;
                    }
                    ((x) getContext()).getLifecycle().c(this.D);
                    b5.b.a("AHENativeAutoLoopRecyclerView unRegisterLifecycle mObserver" + this.D);
                    return;
                }
                if ((getContext() instanceof i4.e) && (((i4.e) getContext()).a() instanceof x)) {
                    if (this.D == null) {
                        return;
                    }
                    ((x) ((i4.e) getContext()).a()).getLifecycle().c(this.D);
                    b5.b.a("AHENativeAutoLoopRecyclerView unRegisterLifecycle mObserver" + this.D);
                    return;
                }
            }
            Context context = getContext();
            AHEBroadcastReceiver aHEBroadcastReceiver = this.G;
            context.unregisterReceiver(aHEBroadcastReceiver);
            b5.b.a("AHENativeAutoLoopRecyclerView unregisterReceiver mReceiver" + aHEBroadcastReceiver);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689207288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("689207288", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        boolean zCanScrollHorizontally = super.canScrollHorizontally(i10);
        if (!this.B) {
            return zCanScrollHorizontally;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if ((getAdapter() instanceof AHESliderLayout.h) && layoutManager != null) {
            zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        }
        return zCanScrollHorizontally & this.f5374q;
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeRecyclerView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324008374")) {
            iSurgeon.surgeon$dispatch("1324008374", new Object[]{this, canvas});
            return;
        }
        boolean z10 = canvas instanceof z4.b;
        if (z10) {
            ((z4.b) canvas).c(true);
        }
        super.dispatchDraw(canvas);
        if (z10) {
            ((z4.b) canvas).c(false);
        }
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeRecyclerView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1895265935")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1895265935", new Object[]{this, motionEvent})).booleanValue();
        }
        if (!this.A) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.f5382y) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                this.f5383z = false;
            } else if (actionMasked == 5) {
                this.f5383z = true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.f5373p) {
            return super.dispatchTouchEvent(motionEvent);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.f5374q) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f5377t = motionEvent.getX();
                this.f5378u = motionEvent.getY();
                this.f5379v = null;
                stopTimer();
            } else {
                if (action == 1) {
                    this.f5377t = 0.0f;
                    this.f5378u = 0.0f;
                    this.f5379v = null;
                    startTimer();
                    return zDispatchTouchEvent;
                }
                if (action != 2) {
                    if (action == 3) {
                        this.f5377t = 0.0f;
                        this.f5378u = 0.0f;
                        this.f5379v = null;
                        startTimer();
                        return zDispatchTouchEvent;
                    }
                } else if (this.f5380w != 0) {
                    Boolean bool = this.f5379v;
                    if ((bool != null && bool.booleanValue()) || (this.f5379v == null && Math.abs(motionEvent.getX() - this.f5377t) > 10.0f)) {
                        this.f5379v = Boolean.TRUE;
                        if (this.f5380w == 1) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            zDispatchTouchEvent = true;
                        } else {
                            zDispatchTouchEvent = false;
                        }
                    }
                    Boolean bool2 = this.f5379v;
                    if ((bool2 == null || bool2.booleanValue()) && (this.f5379v != null || Math.abs(motionEvent.getY() - this.f5378u) <= 10.0f)) {
                        return zDispatchTouchEvent;
                    }
                    this.f5379v = Boolean.FALSE;
                    if (this.f5380w != 2) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
        }
        return zDispatchTouchEvent;
    }

    public boolean getAvoidIncessantScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "39045683") ? ((Boolean) iSurgeon.surgeon$dispatch("39045683", new Object[]{this})).booleanValue() : this.f5381x;
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406583297") ? ((Integer) iSurgeon.surgeon$dispatch("1406583297", new Object[]{this})).intValue() : this.f5371n;
    }

    public int getInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-81273451") ? ((Integer) iSurgeon.surgeon$dispatch("-81273451", new Object[]{this})).intValue() : this.f5372o;
    }

    public b getOnPageChangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1772922414") ? (b) iSurgeon.surgeon$dispatch("1772922414", new Object[]{this}) : this.f5370m;
    }

    public int increaseCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405049851")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-405049851", new Object[]{this})).intValue();
        }
        int i10 = this.f5371n + 1;
        this.f5371n = i10;
        return i10;
    }

    public boolean isAutoPlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1355086916") ? ((Boolean) iSurgeon.surgeon$dispatch("1355086916", new Object[]{this})).booleanValue() : this.f5373p;
    }

    public boolean isInterceptMultipointTouch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1949470337") ? ((Boolean) iSurgeon.surgeon$dispatch("1949470337", new Object[]{this})).booleanValue() : this.f5382y;
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeRecyclerView
    public boolean isSlider() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372162650")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-372162650", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590098593")) {
            iSurgeon.surgeon$dispatch("-1590098593", new Object[]{this});
            return;
        }
        try {
            super.onAttachedToWindow();
            b5.b.a("AHENativeAutoLoopRecyclerView onAttachedToWindow" + getCurrentIndex());
            a();
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14057666")) {
            iSurgeon.surgeon$dispatch("14057666", new Object[]{this});
            return;
        }
        try {
            super.onDetachedFromWindow();
            b5.b.a("AHENativeAutoLoopRecyclerView onDetachedFromWindow" + getCurrentIndex());
            b();
        } catch (Throwable unused) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "Render_Fltten_Crash", 90006);
            aVar.f5163e = "mReceiver : " + this.G;
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674864056")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("674864056", new Object[]{this, motionEvent})).booleanValue();
        }
        if (this.A) {
            if (!this.f5382y) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1) {
                    this.f5383z = false;
                } else if (actionMasked == 5) {
                    this.f5383z = true;
                }
                if (!this.f5383z) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
            } else if (this.f5374q && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021069420")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2021069420", new Object[]{this, motionEvent})).booleanValue();
        }
        if (this.A && this.f5374q) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943012935")) {
            iSurgeon.surgeon$dispatch("-1943012935", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.onWindowVisibilityChanged(i10);
        b5.b.a("AHENativeAutoLoopRecyclerView onWindowVisibilityChanged visibility" + i10);
        if (this.f5375r && this.f5373p) {
            if (i10 == 0) {
                startTimer();
            } else {
                stopTimer();
            }
        }
    }

    public void setAEHybridXEngine(AHEngine aHEngine) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "506123793")) {
            iSurgeon.surgeon$dispatch("506123793", new Object[]{this, aHEngine});
        } else if (m4.a.v()) {
            this.E = new WeakReference<>(aHEngine);
        } else {
            this.F = aHEngine;
        }
    }

    public void setAutoPlay(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666088508")) {
            iSurgeon.surgeon$dispatch("1666088508", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5373p = z10;
        }
    }

    public void setAvoidIncessantScroll(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135071855")) {
            iSurgeon.surgeon$dispatch("-135071855", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5381x = z10;
        }
    }

    public void setCurrentIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889288767")) {
            iSurgeon.surgeon$dispatch("-889288767", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5371n = i10;
        }
    }

    public void setInterceptMultipointTouch(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615441311")) {
            iSurgeon.surgeon$dispatch("615441311", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5382y = z10;
        }
    }

    public void setInterval(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608694611")) {
            iSurgeon.surgeon$dispatch("-1608694611", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5372o = i10;
        }
    }

    public void setIsUseBroadcastReceiver(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707984756")) {
            iSurgeon.surgeon$dispatch("-707984756", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.C = z10;
        }
    }

    public void setManualSwitchEnabled(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455341900")) {
            iSurgeon.surgeon$dispatch("1455341900", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5374q = z10;
        }
    }

    public void setNeedProcessViewLifeCycle(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048246757")) {
            iSurgeon.surgeon$dispatch("1048246757", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5375r = z10;
        }
    }

    public void setNestedType(@IntRange(from = 0, to = 2) int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-680827847")) {
            iSurgeon.surgeon$dispatch("-680827847", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5380w = i10;
        }
    }

    public void setOnPageChangeListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898904022")) {
            iSurgeon.surgeon$dispatch("898904022", new Object[]{this, bVar});
        } else {
            this.f5370m = bVar;
        }
    }

    public void setOverrideCanScrollHorizontal(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217226662")) {
            iSurgeon.surgeon$dispatch("-1217226662", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.B = z10;
        }
    }

    public void setScrollAble(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182657024")) {
            iSurgeon.surgeon$dispatch("1182657024", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.A = z10;
        }
    }

    public void startTimer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594557110")) {
            iSurgeon.surgeon$dispatch("-1594557110", new Object[]{this});
            return;
        }
        if (this.f5373p) {
            if (this.f5376s == null) {
                a aVar = new a();
                aVar.f5385a = new WeakReference<>(this);
                this.f5376s = aVar;
            }
            AHEngine aHEngine = this.F;
            if (aHEngine == null) {
                WeakReference<AHEngine> weakReference = this.E;
                aHEngine = (weakReference == null || weakReference.get() == null) ? null : this.E.get();
            }
            if (aHEngine != null) {
                b5.b.a("AHENativeAutoLoopRecyclerView startTimer");
                aHEngine.V(this.f5376s, this.f5372o);
            }
        }
    }

    public void stopTimer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883056518")) {
            iSurgeon.surgeon$dispatch("-883056518", new Object[]{this});
            return;
        }
        if (this.f5373p) {
            AHEngine aHEngine = this.F;
            if (aHEngine == null) {
                WeakReference<AHEngine> weakReference = this.E;
                aHEngine = (weakReference == null || weakReference.get() == null) ? null : this.E.get();
            }
            if (aHEngine != null) {
                b5.b.a("AHENativeAutoLoopRecyclerView stopTimer" + getCurrentIndex());
                aHEngine.i0(this.f5376s);
            }
            try {
                b5.b.a("AHENativeAutoLoopRecyclerView stopTimer   scrollToPosition(getCurrentIndex())" + getCurrentIndex());
                scrollToPosition(getCurrentIndex());
            } catch (Throwable unused) {
                b5.b.a("AHENativeAutoLoopRecyclerView exception method=stopTimer,action=scrollToPosition,position=" + getCurrentIndex());
            }
        }
    }
}
