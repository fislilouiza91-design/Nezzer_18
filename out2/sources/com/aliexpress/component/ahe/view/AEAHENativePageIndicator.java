package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHENativePageIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AEAHENativePageIndicator extends AHENativePageIndicator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int j;
    public int k;
    public GradientDrawable l;
    public GradientDrawable m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    final AHENativePageIndicator.a recycledPool;

    public AEAHENativePageIndicator(Context context) {
        super(context);
        this.j = -1;
        this.recycledPool = new AHENativePageIndicator.a();
        b();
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
    public void addChildViews(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2145116475")) {
            iSurgeon.surgeon$dispatch("2145116475", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (getChildCount() > i) {
            for (int childCount = getChildCount() - 1; childCount >= i; childCount--) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-356894803")) {
                    iSurgeon2.surgeon$dispatch("-356894803", new Object[]{this, Integer.valueOf(childCount)});
                } else if (childCount < super/*android.widget.LinearLayout*/.getChildCount()) {
                    View childAt = super/*android.widget.LinearLayout*/.getChildAt(childCount);
                    super/*android.widget.LinearLayout*/.removeViewAt(childCount);
                    this.recycledPool.b(childAt);
                }
            }
        }
        int i3 = 0;
        while (i3 < i) {
            ImageView imageView = i3 < getChildCount() ? (ImageView) getChildAt(i3) : null;
            if (imageView == null) {
                imageView = (ImageView) this.recycledPool.a();
                if (imageView == null) {
                    imageView = new ImageView(getContext());
                }
                addView(imageView);
            }
            if (i3 == i2) {
                imageView.setImageDrawable(this.l);
                this.j = i2;
            } else {
                imageView.setImageDrawable(this.m);
            }
            int i4 = this.n;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i4);
            if (i3 != i - 1) {
                layoutParams.setMarginEnd(this.k);
            } else {
                layoutParams.setMarginStart(0);
            }
            imageView.setLayoutParams(layoutParams);
            i3++;
        }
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
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800583948")) {
            iSurgeon.surgeon$dispatch("800583948", new Object[]{this});
        } else {
            setOrientation(0);
            setGravity(17);
        }
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435036338") ? ((Integer) iSurgeon.surgeon$dispatch("435036338", new Object[]{this})).intValue() : this.j;
    }

    public int getItemMargin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "937356458") ? ((Integer) iSurgeon.surgeon$dispatch("937356458", new Object[]{this})).intValue() : this.k;
    }

    public int getItemRoundDiameter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "136646045") ? ((Integer) iSurgeon.surgeon$dispatch("136646045", new Object[]{this})).intValue() : this.n;
    }

    public int getItemSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1672188612") ? ((Integer) iSurgeon.surgeon$dispatch("-1672188612", new Object[]{this})).intValue() : this.o;
    }

    public int getItemSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1864478713") ? ((Integer) iSurgeon.surgeon$dispatch("1864478713", new Object[]{this})).intValue() : this.p;
    }

    public int getItemUnSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2010354891") ? ((Integer) iSurgeon.surgeon$dispatch("-2010354891", new Object[]{this})).intValue() : this.q;
    }

    public int getItemUnSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1526312434") ? ((Integer) iSurgeon.surgeon$dispatch("1526312434", new Object[]{this})).intValue() : this.r;
    }

    public GradientDrawable getSelectedDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "463974475") ? (GradientDrawable) iSurgeon.surgeon$dispatch("463974475", new Object[]{this}) : this.l;
    }

    public GradientDrawable getUnselectedDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "321455588") ? (GradientDrawable) iSurgeon.surgeon$dispatch("321455588", new Object[]{this}) : this.m;
    }

    public void setItemMargin(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946843848")) {
            iSurgeon.surgeon$dispatch("-1946843848", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.k = i;
        }
    }

    public void setItemRoundDiameter(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862991091")) {
            iSurgeon.surgeon$dispatch("-862991091", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.n = i;
        }
    }

    public void setItemSelectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162416050")) {
            iSurgeon.surgeon$dispatch("-162416050", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.o = i;
        }
    }

    public void setItemSelectedBorderWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100088625")) {
            iSurgeon.surgeon$dispatch("2100088625", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.p = i;
        }
    }

    public void setItemUnSelectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-542871947")) {
            iSurgeon.surgeon$dispatch("-542871947", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.q = i;
        }
    }

    public void setItemUnSelectedBorderWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719632728")) {
            iSurgeon.surgeon$dispatch("1719632728", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.r = i;
        }
    }

    public void setSelectedDrawable(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82563120")) {
            iSurgeon.surgeon$dispatch("82563120", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        GradientDrawable gradientDrawable = this.l;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i);
        int i2 = this.n;
        gradientDrawable2.setSize(i2, i2);
        gradientDrawable2.setCornerRadius(this.n / 2);
        gradientDrawable2.setStroke(this.p, this.o);
        this.l = gradientDrawable2;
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
    public void setSelectedView(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409468745")) {
            iSurgeon.surgeon$dispatch("-409468745", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (this.j != i && i < getChildCount()) {
            int i2 = this.j;
            if (i2 != -1) {
                ((ImageView) getChildAt(i2)).setImageDrawable(this.m);
            }
            ImageView imageView = (ImageView) getChildAt(i);
            if (imageView != null) {
                imageView.setImageDrawable(this.l);
            } else {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "Render_Fltten_Crash", 90005);
                aVar.e = "this.getChildCount(): " + getChildCount() + " index: " + i + " currentIndex: " + this.j;
                hVar.c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
            this.j = i;
        }
    }

    public void setUnselectedDrawable(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729264649")) {
            iSurgeon.surgeon$dispatch("729264649", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        GradientDrawable gradientDrawable = this.m;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i);
        int i2 = this.n;
        gradientDrawable2.setSize(i2, i2);
        gradientDrawable2.setCornerRadius(this.n / 2);
        gradientDrawable2.setStroke(this.r, this.q);
        this.m = gradientDrawable2;
    }

    public AEAHENativePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = -1;
        this.recycledPool = new AHENativePageIndicator.a();
        b();
    }

    public AEAHENativePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = -1;
        this.recycledPool = new AHENativePageIndicator.a();
        b();
    }
}
