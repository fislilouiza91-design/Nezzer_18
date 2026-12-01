package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.StackLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeRecyclerView extends RecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Parcelable f5447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f5448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5454l;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1783690164")) {
                iSurgeon.surgeon$dispatch("-1783690164", new Object[]{this});
            } else {
                AHENativeRecyclerView.this.scrollToPosition(0);
            }
        }
    }

    public AHENativeRecyclerView(Context context) {
        super(context);
        this.f5452j = 0;
        this.f5453k = 0;
        this.f5454l = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560577821")) {
            iSurgeon.surgeon$dispatch("-560577821", new Object[]{this, canvas});
            return;
        }
        i iVar = this.f5448f;
        if (iVar == null) {
            super.dispatchDraw(canvas);
        } else {
            if (iVar.d()) {
                super.dispatchDraw(canvas);
                return;
            }
            this.f5448f.b(this, canvas);
            super.dispatchDraw(canvas);
            this.f5448f.a(this, canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282398116")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("282398116", new Object[]{this, motionEvent})).booleanValue();
        }
        if (this.f5452j != 0) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 2) {
                int iAbs = Math.abs(rawX - this.f5453k);
                int iAbs2 = Math.abs(rawY - this.f5454l);
                if (this.f5452j == 1) {
                    RecyclerView.LayoutManager layoutManager = getLayoutManager();
                    if (layoutManager instanceof StackLayoutManager) {
                        boolean z11 = ((StackLayoutManager) layoutManager).l() != 0.0f;
                        ViewParent parent = getParent();
                        if (iAbs < iAbs2 && !z11) {
                            z10 = false;
                        }
                        parent.requestDisallowInterceptTouchEvent(z10);
                    } else if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getOrientation() == 1) {
                        getParent().requestDisallowInterceptTouchEvent(iAbs2 > iAbs);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(iAbs >= iAbs2);
                    }
                }
                this.f5453k = rawX;
                this.f5454l = rawY;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public i getCLipRadiusHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1020511313") ? (i) iSurgeon.surgeon$dispatch("-1020511313", new Object[]{this}) : this.f5448f;
    }

    public Parcelable getSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "614144186") ? (Parcelable) iSurgeon.surgeon$dispatch("614144186", new Object[]{this}) : this.f5447e;
    }

    public int getScrolledX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1968124829") ? ((Integer) iSurgeon.surgeon$dispatch("1968124829", new Object[]{this})).intValue() : this.f5443a;
    }

    public int getScrolledY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1968154620") ? ((Integer) iSurgeon.surgeon$dispatch("1968154620", new Object[]{this})).intValue() : this.f5444b;
    }

    public boolean isNeedScrollAfterLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "397935349") ? ((Boolean) iSurgeon.surgeon$dispatch("397935349", new Object[]{this})).booleanValue() : this.f5449g;
    }

    public boolean isRTL() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-944578034")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-944578034", new Object[]{this})).booleanValue();
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return ViewCompat.e.d(this) == 1;
    }

    public boolean isSlider() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486448807")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-486448807", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void needScrollAfterLayout(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949570599")) {
            iSurgeon.surgeon$dispatch("1949570599", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            needScrollAfterLayout(i10, i11, i12, i13, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682359965")) {
            iSurgeon.surgeon$dispatch("1682359965", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            super.onLayout(z10, i10, i11, i12, i13);
            if (this.f5449g) {
                if (isRTL()) {
                    scrollBy(-this.f5450h, this.f5451i);
                } else {
                    scrollBy(this.f5450h, this.f5451i);
                }
                this.f5450h = 0;
                this.f5451i = 0;
                this.f5449g = false;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718246091")) {
            iSurgeon.surgeon$dispatch("-1718246091", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        super.onScrolled(i10, i11);
        this.f5443a += i10;
        this.f5444b += i11;
    }

    public void setClipRadiusHandler(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576339401")) {
            iSurgeon.surgeon$dispatch("-1576339401", new Object[]{this, iVar});
        } else {
            this.f5448f = iVar;
        }
    }

    public void setContentHorizontalLength(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883916956")) {
            iSurgeon.surgeon$dispatch("-883916956", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5445c = i10;
        }
    }

    public void setContentVerticalLength(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960032566")) {
            iSurgeon.surgeon$dispatch("960032566", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5446d = i10;
        }
    }

    public void setNeedFixScrollConflict(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393061601")) {
            iSurgeon.surgeon$dispatch("-393061601", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5452j = i10;
        }
    }

    public void setSaveInstanceState(Parcelable parcelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568064112")) {
            iSurgeon.surgeon$dispatch("1568064112", new Object[]{this, parcelable});
        } else {
            this.f5447e = parcelable;
        }
    }

    public void setScrolledX(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949085427")) {
            iSurgeon.surgeon$dispatch("-949085427", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5443a = i10;
        }
    }

    public void setScrolledY(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948161906")) {
            iSurgeon.surgeon$dispatch("-948161906", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5444b = i10;
        }
    }

    public void needScrollAfterLayout(int i10, int i11, int i12, int i13, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307192205")) {
            iSurgeon.surgeon$dispatch("307192205", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z10)});
            return;
        }
        this.f5449g = true;
        if (i12 < this.f5445c) {
            this.f5450h = i10;
            this.f5443a = 0;
            if (z10) {
                s5.c.m(new a());
            } else {
                scrollToPosition(0);
            }
        } else if (isRTL()) {
            this.f5450h = i10 + this.f5443a;
        } else {
            this.f5450h = i10 - this.f5443a;
        }
        if (i13 < this.f5446d) {
            this.f5451i = i11;
            this.f5444b = 0;
            scrollToPosition(0);
        } else {
            this.f5451i = i11 - this.f5444b;
        }
        this.f5445c = i12;
        this.f5446d = i13;
    }

    public AHENativeRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5452j = 0;
        this.f5453k = 0;
        this.f5454l = 0;
    }

    public AHENativeRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5452j = 0;
        this.f5453k = 0;
        this.f5454l = 0;
    }
}
