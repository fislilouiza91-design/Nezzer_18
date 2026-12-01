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
    public int f7489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7498j;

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
                aHENativeBouncePageIndicator.scrollTo(aHENativeBouncePageIndicator.f7497i * (aHENativeBouncePageIndicator.f7490b + aHENativeBouncePageIndicator.f7489a), aHENativeBouncePageIndicator.getScrollY());
            }
        }
    }

    public AHENativeBouncePageIndicator(Context context) {
        super(context);
        this.f7497i = -1;
        this.f7498j = -1;
        this.AHENativePageIndicator = null;
        b(context);
    }

    public final void a(int i12) {
        boolean zBooleanValue;
        int i13;
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250908252")) {
            iSurgeon.surgeon$dispatch("1250908252", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "528191393")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("528191393", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        } else {
            zBooleanValue = i12 > this.f7497i && i12 < this.f7498j;
        }
        if (zBooleanValue || (i13 = this.f7492d) >= (i14 = this.f7491c)) {
            return;
        }
        int i15 = i13 - 1;
        int iMin = i12 >= i15 ? Math.min(i14 - i13, Math.max((i12 - i15) + 1, this.f7497i - 1)) : Math.max(0, Math.min(i12 - 1, this.f7497i - 1));
        int i16 = (this.f7492d + iMin) - 1;
        int i17 = this.f7497i;
        if (iMin == i17 && i16 == this.f7498j) {
            return;
        }
        boolean z12 = i17 == -1 && this.f7498j == -1;
        this.f7497i = iMin;
        this.f7498j = i16;
        if (z12) {
            post(new a());
        } else {
            smoothScrollTo((this.f7489a + this.f7490b) * iMin, getScrollY());
        }
        int i18 = this.f7497i;
        if (i18 == 0) {
            setInitWindowDisplay(0);
        } else if (this.f7498j == this.f7491c - 1) {
            setLastWindowDisplay(i18);
        } else {
            setMiddleWindowDisplay(i18);
        }
    }

    public void addChildViews(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1332663797")) {
            iSurgeon.surgeon$dispatch("-1332663797", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f7491c = i12;
        this.AHENativePageIndicator.addChildViews(i12, i13);
        this.AHENativePageIndicator.getCurrentIndex();
        a(i13);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
        return InstrumentAPI.support(iSurgeon, "670050682") ? ((Integer) iSurgeon.surgeon$dispatch("670050682", new Object[]{this})).intValue() : this.f7489a;
    }

    public int getItemRoundDiameter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1080870605") ? ((Integer) iSurgeon.surgeon$dispatch("1080870605", new Object[]{this})).intValue() : this.f7490b;
    }

    public int getItemSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1890024852") ? ((Integer) iSurgeon.surgeon$dispatch("-1890024852", new Object[]{this})).intValue() : this.f7493e;
    }

    public int getItemSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1646642473") ? ((Integer) iSurgeon.surgeon$dispatch("1646642473", new Object[]{this})).intValue() : this.f7494f;
    }

    public int getItemUnSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-897584027") ? ((Integer) iSurgeon.surgeon$dispatch("-897584027", new Object[]{this})).intValue() : this.f7495g;
    }

    public int getItemUnSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1655883998") ? ((Integer) iSurgeon.surgeon$dispatch("-1655883998", new Object[]{this})).intValue() : this.f7496h;
    }

    public int getMaxDisplayCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1351270500") ? ((Integer) iSurgeon.surgeon$dispatch("1351270500", new Object[]{this})).intValue() : this.f7492d;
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

    public void setCurrentIndex(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379479456")) {
            iSurgeon.surgeon$dispatch("-1379479456", new Object[]{this, Integer.valueOf(i12)});
        }
    }

    public void setInitWindowDisplay(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264298377")) {
            iSurgeon.surgeon$dispatch("-264298377", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i13 = this.f7492d + i12;
        while (i12 < i13) {
            this.AHENativePageIndicator.setItemNormal(i12);
            if (i12 == i13 - 1) {
                this.AHENativePageIndicator.setItemSmall(i12);
            }
            i12++;
        }
    }

    public void setItemMargin(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643388312")) {
            iSurgeon.surgeon$dispatch("-1643388312", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setItemMargin(i12);
            this.f7489a = i12;
        }
    }

    public void setItemRoundDiameter(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656800803")) {
            iSurgeon.surgeon$dispatch("-1656800803", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setItemRoundDiameter(i12);
            this.f7490b = i12;
        }
    }

    public void setItemSelectedBorderColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674595102")) {
            iSurgeon.surgeon$dispatch("1674595102", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setItemSelectedBorderColor(i12);
            this.f7493e = i12;
        }
    }

    public void setItemSelectedBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357867519")) {
            iSurgeon.surgeon$dispatch("-357867519", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setItemSelectedBorderWidth(i12);
            this.f7494f = i12;
        }
    }

    public void setItemUnSelectedBorderColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406713531")) {
            iSurgeon.surgeon$dispatch("-406713531", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setItemUnSelectedBorderColor(i12);
            this.f7495g = i12;
        }
    }

    public void setItemUnSelectedBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855791144")) {
            iSurgeon.surgeon$dispatch("1855791144", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7496h = i12;
        }
    }

    public void setLastWindowDisplay(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534717873")) {
            iSurgeon.surgeon$dispatch("1534717873", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i13 = this.f7492d + i12;
        this.AHENativePageIndicator.setItemSmall(i12);
        while (true) {
            i12++;
            if (i12 >= i13) {
                return;
            } else {
                this.AHENativePageIndicator.setItemNormal(i12);
            }
        }
    }

    public void setMaxDisplayCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252870694")) {
            iSurgeon.surgeon$dispatch("252870694", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7492d = i12;
        }
    }

    public void setMiddleWindowDisplay(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738078510")) {
            iSurgeon.surgeon$dispatch("-738078510", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i13 = this.f7492d + i12;
        this.AHENativePageIndicator.setItemSmall(i12);
        while (true) {
            i12++;
            if (i12 >= i13) {
                return;
            }
            this.AHENativePageIndicator.setItemNormal(i12);
            if (i12 == i13 - 1) {
                this.AHENativePageIndicator.setItemSmall(i12);
            }
        }
    }

    public void setSelectedDrawable(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026787680")) {
            iSurgeon.surgeon$dispatch("1026787680", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setSelectedDrawable(i12);
        }
    }

    public void setSelectedView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846474777")) {
            iSurgeon.surgeon$dispatch("-846474777", new Object[]{this, Integer.valueOf(i12)});
        } else {
            if (i12 >= this.f7491c) {
                return;
            }
            this.AHENativePageIndicator.getCurrentIndex();
            this.AHENativePageIndicator.setSelectedView(i12);
            a(this.AHENativePageIndicator.getCurrentIndex());
        }
    }

    public void setUnselectedDrawable(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890967353")) {
            iSurgeon.surgeon$dispatch("1890967353", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.AHENativePageIndicator.setUnselectedDrawable(i12);
        }
    }

    public AHENativeBouncePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7497i = -1;
        this.f7498j = -1;
        this.AHENativePageIndicator = null;
        b(context);
    }

    public AHENativeBouncePageIndicator(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f7497i = -1;
        this.f7498j = -1;
        this.AHENativePageIndicator = null;
        b(context);
    }
}
