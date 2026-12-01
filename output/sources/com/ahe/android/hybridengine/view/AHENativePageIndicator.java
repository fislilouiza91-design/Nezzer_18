package com.ahe.android.hybridengine.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.constant.MessageConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativePageIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GradientDrawable f7537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GradientDrawable f7538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7543i;
    final a recycledPool;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<ArrayList<View>> f7544a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f7545b = new SparseIntArray();

        public final View a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456722667")) {
                return (View) iSurgeon.surgeon$dispatch("-456722667", new Object[]{this, 1});
            }
            ArrayList<View> arrayList = this.f7544a.get(1);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            int size = arrayList.size() - 1;
            View view = arrayList.get(size);
            arrayList.remove(size);
            return view;
        }

        public final void b(View view) {
            ArrayList<View> arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-588845562")) {
                iSurgeon.surgeon$dispatch("-588845562", new Object[]{this, 1, view});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "1976589181");
            SparseIntArray sparseIntArray = this.f7545b;
            if (zSupport) {
                arrayList = (ArrayList) iSurgeon2.surgeon$dispatch("1976589181", new Object[]{this, 1});
            } else {
                SparseArray<ArrayList<View>> sparseArray = this.f7544a;
                ArrayList<View> arrayList2 = sparseArray.get(1);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    sparseArray.put(1, arrayList2);
                    if (sparseIntArray.indexOfKey(1) < 0) {
                        sparseIntArray.put(1, 10);
                    }
                }
                arrayList = arrayList2;
            }
            if (sparseIntArray.get(1) <= arrayList.size()) {
                return;
            }
            arrayList.add(view);
        }
    }

    public AHENativePageIndicator(Context context) {
        super(context);
        this.f7535a = -1;
        this.recycledPool = new a();
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848604564")) {
            iSurgeon.surgeon$dispatch("848604564", new Object[]{this});
        } else {
            setOrientation(0);
            setGravity(17);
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
    public void addChildViews(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414089293")) {
            iSurgeon.surgeon$dispatch("-414089293", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (getChildCount() > i12) {
            for (int childCount = getChildCount() - 1; childCount >= i12; childCount--) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1467345973")) {
                    iSurgeon2.surgeon$dispatch("1467345973", new Object[]{this, Integer.valueOf(childCount)});
                } else if (childCount < super.getChildCount()) {
                    View childAt = super.getChildAt(childCount);
                    super.removeViewAt(childCount);
                    this.recycledPool.b(childAt);
                }
            }
        }
        int i14 = 0;
        while (i14 < i12) {
            ImageView imageView = i14 < getChildCount() ? (ImageView) getChildAt(i14) : null;
            if (imageView == null) {
                imageView = (ImageView) this.recycledPool.a();
                if (imageView == null) {
                    imageView = new ImageView(getContext());
                }
                addView(imageView);
            }
            if (i14 == i13) {
                imageView.setImageDrawable(this.f7537c);
                this.f7535a = i13;
            } else {
                imageView.setImageDrawable(this.f7538d);
            }
            int i15 = this.f7539e;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i15, i15);
            if (i14 != i12 - 1) {
                layoutParams.rightMargin = this.f7536b;
            } else {
                layoutParams.rightMargin = 0;
            }
            imageView.setLayoutParams(layoutParams);
            i14++;
        }
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124169430") ? ((Integer) iSurgeon.surgeon$dispatch("-2124169430", new Object[]{this})).intValue() : this.f7535a;
    }

    public int getItemMargin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1654245666") ? ((Integer) iSurgeon.surgeon$dispatch("1654245666", new Object[]{this})).intValue() : this.f7536b;
    }

    public int getItemRoundDiameter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1816640037") ? ((Integer) iSurgeon.surgeon$dispatch("1816640037", new Object[]{this})).intValue() : this.f7539e;
    }

    public int getItemSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1458203708") ? ((Integer) iSurgeon.surgeon$dispatch("-1458203708", new Object[]{this})).intValue() : this.f7540f;
    }

    public int getItemSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2078463617") ? ((Integer) iSurgeon.surgeon$dispatch("2078463617", new Object[]{this})).intValue() : this.f7541g;
    }

    public int getItemUnSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1765674941") ? ((Integer) iSurgeon.surgeon$dispatch("1765674941", new Object[]{this})).intValue() : this.f7542h;
    }

    public int getItemUnSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1007374970") ? ((Integer) iSurgeon.surgeon$dispatch("1007374970", new Object[]{this})).intValue() : this.f7543i;
    }

    public GradientDrawable getSelectedDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-160025901") ? (GradientDrawable) iSurgeon.surgeon$dispatch("-160025901", new Object[]{this}) : this.f7537c;
    }

    public GradientDrawable getUnselectedDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1952515692") ? (GradientDrawable) iSurgeon.surgeon$dispatch("1952515692", new Object[]{this}) : this.f7538d;
    }

    public void setItemMargin(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198114880")) {
            iSurgeon.surgeon$dispatch("-1198114880", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7536b = i12;
        }
    }

    public void setItemNormal(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130012551")) {
            iSurgeon.surgeon$dispatch("-130012551", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 >= getChildCount()) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i12);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 0.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 0.5f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(50L);
        animatorSet.start();
    }

    public void setItemRoundDiameter(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322784891")) {
            iSurgeon.surgeon$dispatch("-322784891", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7539e = i12;
        }
    }

    public void setItemSelectedBorderColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118818618")) {
            iSurgeon.surgeon$dispatch("-2118818618", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7540f = i12;
        }
    }

    public void setItemSelectedBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143686057")) {
            iSurgeon.surgeon$dispatch("143686057", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7541g = i12;
        }
    }

    public void setItemSmall(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756932527")) {
            iSurgeon.surgeon$dispatch("-756932527", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 >= getChildCount()) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i12);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 0.5f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(50L);
        animatorSet.start();
    }

    public void setItemUnSelectedBorderColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549935853")) {
            iSurgeon.surgeon$dispatch("549935853", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7542h = i12;
        }
    }

    public void setItemUnSelectedBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482526768")) {
            iSurgeon.surgeon$dispatch("-1482526768", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7543i = i12;
        }
    }

    public void setSelectedDrawable(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762557112")) {
            iSurgeon.surgeon$dispatch("1762557112", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        GradientDrawable gradientDrawable = this.f7537c;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i12);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i12);
        int i13 = this.f7539e;
        gradientDrawable2.setSize(i13, i13);
        gradientDrawable2.setCornerRadius(this.f7539e / 2);
        gradientDrawable2.setStroke(this.f7541g, this.f7540f);
        this.f7537c = gradientDrawable2;
    }

    public void setSelectedView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859531071")) {
            iSurgeon.surgeon$dispatch("1859531071", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.f7535a != i12 && i12 < getChildCount()) {
            int i13 = this.f7535a;
            if (i13 != -1) {
                ((ImageView) getChildAt(i13)).setImageDrawable(this.f7538d);
            }
            ImageView imageView = (ImageView) getChildAt(i12);
            if (imageView != null) {
                imageView.setImageDrawable(this.f7537c);
            } else {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "Render_Fltten_Crash", MessageConstants.MESSAGE_TEMPLATE_TYPE_OTHER_ENTER);
                aVar.f7266e = "this.getChildCount(): " + getChildCount() + " index: " + i12 + " currentIndex: " + this.f7535a;
                hVar.f7259c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
            this.f7535a = i12;
        }
    }

    public void setUnselectedDrawable(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295787665")) {
            iSurgeon.surgeon$dispatch("295787665", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        GradientDrawable gradientDrawable = this.f7538d;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i12);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i12);
        int i13 = this.f7539e;
        gradientDrawable2.setSize(i13, i13);
        gradientDrawable2.setCornerRadius(this.f7539e / 2);
        gradientDrawable2.setStroke(this.f7543i, this.f7542h);
        this.f7538d = gradientDrawable2;
    }

    public AHENativePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7535a = -1;
        this.recycledPool = new a();
        a();
    }

    public AHENativePageIndicator(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f7535a = -1;
        this.recycledPool = new a();
        a();
    }
}
