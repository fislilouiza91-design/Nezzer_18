package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeBouncePageIndicator extends HorizontalScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    AHENativePageIndicator AHENativePageIndicator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5395j;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1424851488")) {
                iSurgeon.surgeon$dispatch("-1424851488", new Object[]{this});
            } else {
                AHENativeBouncePageIndicator aHENativeBouncePageIndicator = AHENativeBouncePageIndicator.this;
                aHENativeBouncePageIndicator.scrollTo(aHENativeBouncePageIndicator.f5394i * (aHENativeBouncePageIndicator.f5387b + aHENativeBouncePageIndicator.f5386a), aHENativeBouncePageIndicator.getScrollY());
            }
        }
    }

    public AHENativeBouncePageIndicator(Context context) {
        super(context);
        this.f5394i = -1;
        this.f5395j = -1;
        this.AHENativePageIndicator = null;
        b(context);
    }

    public final void a(int i10) {
        boolean zBooleanValue;
        int i11;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250908252")) {
            iSurgeon.surgeon$dispatch("1250908252", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "528191393")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("528191393", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        } else {
            zBooleanValue = i10 > this.f5394i && i10 < this.f5395j;
        }
        if (zBooleanValue || (i11 = this.f5389d) >= (i12 = this.f5388c)) {
            return;
        }
        int i13 = i11 - 1;
        int iMin = i10 >= i13 ? Math.min(i12 - i11, Math.max((i10 - i13) + 1, this.f5394i - 1)) : Math.max(0, Math.min(i10 - 1, this.f5394i - 1));
        int i14 = (this.f5389d + iMin) - 1;
        int i15 = this.f5394i;
        if (iMin == i15 && i14 == this.f5395j) {
            return;
        }
        boolean z10 = i15 == -1 && this.f5395j == -1;
        this.f5394i = iMin;
        this.f5395j = i14;
        if (z10) {
            post(new a());
        } else {
            smoothScrollTo((this.f5386a + this.f5387b) * iMin, getScrollY());
        }
        int i16 = this.f5394i;
        if (i16 == 0) {
            setInitWindowDisplay(0);
        } else if (this.f5395j == this.f5388c - 1) {
            setLastWindowDisplay(i16);
        } else {
            setMiddleWindowDisplay(i16);
        }
    }

    public void addChildViews(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1332663797")) {
            iSurgeon.surgeon$dispatch("-1332663797", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.f5388c = i10;
        this.AHENativePageIndicator.addChildViews(i10, i11);
        this.AHENativePageIndicator.getCurrentIndex();
        a(i11);
    }

    public final void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415920908")) {
            iSurgeon.surgeon$dispatch("1415920908", new Object[]{this, context});
            return;
        }
        setHorizontalScrollBarEnabled(false);
        AHENativePageIndicator aHENativePageIndicator = new AHENativePageIndicator(context);
        this.AHENativePageIndicator = aHENativePageIndicator;
        addView(aHENativePageIndicator);
        this.AHENativePageIndicator.getCurrentIndex();
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1252223362") ? ((Integer) iSurgeon.surgeon$dispatch("1252223362", new Object[]{this})).intValue() : this.AHENativePageIndicator.getCurrentIndex();
    }

    public int getItemMargin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "670050682") ? ((Integer) iSurgeon.surgeon$dispatch("670050682", new Object[]{this})).intValue() : this.f5386a;
    }

    public int getItemRoundDiameter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1080870605") ? ((Integer) iSurgeon.surgeon$dispatch("1080870605", new Object[]{this})).intValue() : this.f5387b;
    }

    public int getItemSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1890024852") ? ((Integer) iSurgeon.surgeon$dispatch("-1890024852", new Object[]{this})).intValue() : this.f5390e;
    }

    public int getItemSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1646642473") ? ((Integer) iSurgeon.surgeon$dispatch("1646642473", new Object[]{this})).intValue() : this.f5391f;
    }

    public int getItemUnSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-897584027") ? ((Integer) iSurgeon.surgeon$dispatch("-897584027", new Object[]{this})).intValue() : this.f5392g;
    }

    public int getItemUnSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1655883998") ? ((Integer) iSurgeon.surgeon$dispatch("-1655883998", new Object[]{this})).intValue() : this.f5393h;
    }

    public int getMaxDisplayCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1351270500") ? ((Integer) iSurgeon.surgeon$dispatch("1351270500", new Object[]{this})).intValue() : this.f5389d;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341835577")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("341835577", new Object[]{this, motionEvent})).booleanValue();
        }
        return true;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658353205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1658353205", new Object[]{this, motionEvent})).booleanValue();
        }
        return true;
    }

    public void setCurrentIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379479456")) {
            iSurgeon.surgeon$dispatch("-1379479456", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public void setInitWindowDisplay(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264298377")) {
            iSurgeon.surgeon$dispatch("-264298377", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = this.f5389d + i10;
        while (i10 < i11) {
            this.AHENativePageIndicator.setItemNormal(i10);
            if (i10 == i11 - 1) {
                this.AHENativePageIndicator.setItemSmall(i10);
            }
            i10++;
        }
    }

    public void setItemMargin(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643388312")) {
            iSurgeon.surgeon$dispatch("-1643388312", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setItemMargin(i10);
            this.f5386a = i10;
        }
    }

    public void setItemRoundDiameter(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656800803")) {
            iSurgeon.surgeon$dispatch("-1656800803", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setItemRoundDiameter(i10);
            this.f5387b = i10;
        }
    }

    public void setItemSelectedBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674595102")) {
            iSurgeon.surgeon$dispatch("1674595102", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setItemSelectedBorderColor(i10);
            this.f5390e = i10;
        }
    }

    public void setItemSelectedBorderWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357867519")) {
            iSurgeon.surgeon$dispatch("-357867519", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setItemSelectedBorderWidth(i10);
            this.f5391f = i10;
        }
    }

    public void setItemUnSelectedBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406713531")) {
            iSurgeon.surgeon$dispatch("-406713531", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setItemUnSelectedBorderColor(i10);
            this.f5392g = i10;
        }
    }

    public void setItemUnSelectedBorderWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855791144")) {
            iSurgeon.surgeon$dispatch("1855791144", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5393h = i10;
        }
    }

    public void setLastWindowDisplay(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534717873")) {
            iSurgeon.surgeon$dispatch("1534717873", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = this.f5389d + i10;
        this.AHENativePageIndicator.setItemSmall(i10);
        while (true) {
            i10++;
            if (i10 >= i11) {
                return;
            } else {
                this.AHENativePageIndicator.setItemNormal(i10);
            }
        }
    }

    public void setMaxDisplayCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252870694")) {
            iSurgeon.surgeon$dispatch("252870694", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5389d = i10;
        }
    }

    public void setMiddleWindowDisplay(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738078510")) {
            iSurgeon.surgeon$dispatch("-738078510", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = this.f5389d + i10;
        this.AHENativePageIndicator.setItemSmall(i10);
        while (true) {
            i10++;
            if (i10 >= i11) {
                return;
            }
            this.AHENativePageIndicator.setItemNormal(i10);
            if (i10 == i11 - 1) {
                this.AHENativePageIndicator.setItemSmall(i10);
            }
        }
    }

    public void setSelectedDrawable(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026787680")) {
            iSurgeon.surgeon$dispatch("1026787680", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setSelectedDrawable(i10);
        }
    }

    public void setSelectedView(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846474777")) {
            iSurgeon.surgeon$dispatch("-846474777", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (i10 >= this.f5388c) {
                return;
            }
            this.AHENativePageIndicator.getCurrentIndex();
            this.AHENativePageIndicator.setSelectedView(i10);
            a(this.AHENativePageIndicator.getCurrentIndex());
        }
    }

    public void setUnselectedDrawable(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890967353")) {
            iSurgeon.surgeon$dispatch("1890967353", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.AHENativePageIndicator.setUnselectedDrawable(i10);
        }
    }

    public AHENativeBouncePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5394i = -1;
        this.f5395j = -1;
        this.AHENativePageIndicator = null;
        b(context);
    }

    public AHENativeBouncePageIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5394i = -1;
        this.f5395j = -1;
        this.AHENativePageIndicator = null;
        b(context);
    }
}
