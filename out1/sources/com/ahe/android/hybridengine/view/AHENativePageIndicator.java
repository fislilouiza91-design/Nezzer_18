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
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativePageIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GradientDrawable f5434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GradientDrawable f5435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5440i;
    final a recycledPool;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<ArrayList<View>> f5441a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f5442b = new SparseIntArray();

        public final View a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456722667")) {
                return (View) iSurgeon.surgeon$dispatch("-456722667", new Object[]{this, 1});
            }
            ArrayList<View> arrayList = this.f5441a.get(1);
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
            SparseIntArray sparseIntArray = this.f5442b;
            if (zSupport) {
                arrayList = (ArrayList) iSurgeon2.surgeon$dispatch("1976589181", new Object[]{this, 1});
            } else {
                SparseArray<ArrayList<View>> sparseArray = this.f5441a;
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
        this.f5432a = -1;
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

    public void addChildViews(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414089293")) {
            iSurgeon.surgeon$dispatch("-414089293", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (getChildCount() > i10) {
            for (int childCount = getChildCount() - 1; childCount >= i10; childCount--) {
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
        int i12 = 0;
        while (i12 < i10) {
            ImageView imageView = i12 < getChildCount() ? (ImageView) getChildAt(i12) : null;
            if (imageView == null) {
                imageView = (ImageView) this.recycledPool.a();
                if (imageView == null) {
                    imageView = new ImageView(getContext());
                }
                addView(imageView);
            }
            if (i12 == i11) {
                imageView.setImageDrawable(this.f5434c);
                this.f5432a = i11;
            } else {
                imageView.setImageDrawable(this.f5435d);
            }
            int i13 = this.f5436e;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i13, i13);
            if (i12 != i10 - 1) {
                layoutParams.rightMargin = this.f5433b;
            } else {
                layoutParams.rightMargin = 0;
            }
            imageView.setLayoutParams(layoutParams);
            i12++;
        }
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124169430") ? ((Integer) iSurgeon.surgeon$dispatch("-2124169430", new Object[]{this})).intValue() : this.f5432a;
    }

    public int getItemMargin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1654245666") ? ((Integer) iSurgeon.surgeon$dispatch("1654245666", new Object[]{this})).intValue() : this.f5433b;
    }

    public int getItemRoundDiameter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1816640037") ? ((Integer) iSurgeon.surgeon$dispatch("1816640037", new Object[]{this})).intValue() : this.f5436e;
    }

    public int getItemSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1458203708") ? ((Integer) iSurgeon.surgeon$dispatch("-1458203708", new Object[]{this})).intValue() : this.f5437f;
    }

    public int getItemSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2078463617") ? ((Integer) iSurgeon.surgeon$dispatch("2078463617", new Object[]{this})).intValue() : this.f5438g;
    }

    public int getItemUnSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1765674941") ? ((Integer) iSurgeon.surgeon$dispatch("1765674941", new Object[]{this})).intValue() : this.f5439h;
    }

    public int getItemUnSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1007374970") ? ((Integer) iSurgeon.surgeon$dispatch("1007374970", new Object[]{this})).intValue() : this.f5440i;
    }

    public GradientDrawable getSelectedDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-160025901") ? (GradientDrawable) iSurgeon.surgeon$dispatch("-160025901", new Object[]{this}) : this.f5434c;
    }

    public GradientDrawable getUnselectedDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1952515692") ? (GradientDrawable) iSurgeon.surgeon$dispatch("1952515692", new Object[]{this}) : this.f5435d;
    }

    public void setItemMargin(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198114880")) {
            iSurgeon.surgeon$dispatch("-1198114880", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5433b = i10;
        }
    }

    public void setItemNormal(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130012551")) {
            iSurgeon.surgeon$dispatch("-130012551", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 >= getChildCount()) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 0.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 0.5f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(50L);
        animatorSet.start();
    }

    public void setItemRoundDiameter(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322784891")) {
            iSurgeon.surgeon$dispatch("-322784891", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5436e = i10;
        }
    }

    public void setItemSelectedBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118818618")) {
            iSurgeon.surgeon$dispatch("-2118818618", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5437f = i10;
        }
    }

    public void setItemSelectedBorderWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143686057")) {
            iSurgeon.surgeon$dispatch("143686057", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5438g = i10;
        }
    }

    public void setItemSmall(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756932527")) {
            iSurgeon.surgeon$dispatch("-756932527", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 >= getChildCount()) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 0.5f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(50L);
        animatorSet.start();
    }

    public void setItemUnSelectedBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549935853")) {
            iSurgeon.surgeon$dispatch("549935853", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5439h = i10;
        }
    }

    public void setItemUnSelectedBorderWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482526768")) {
            iSurgeon.surgeon$dispatch("-1482526768", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5440i = i10;
        }
    }

    public void setSelectedDrawable(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762557112")) {
            iSurgeon.surgeon$dispatch("1762557112", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        GradientDrawable gradientDrawable = this.f5434c;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i10);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i10);
        int i11 = this.f5436e;
        gradientDrawable2.setSize(i11, i11);
        gradientDrawable2.setCornerRadius(this.f5436e / 2);
        gradientDrawable2.setStroke(this.f5438g, this.f5437f);
        this.f5434c = gradientDrawable2;
    }

    public void setSelectedView(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859531071")) {
            iSurgeon.surgeon$dispatch("1859531071", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.f5432a != i10 && i10 < getChildCount()) {
            int i11 = this.f5432a;
            if (i11 != -1) {
                ((ImageView) getChildAt(i11)).setImageDrawable(this.f5435d);
            }
            ImageView imageView = (ImageView) getChildAt(i10);
            if (imageView != null) {
                imageView.setImageDrawable(this.f5434c);
            } else {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "Render_Fltten_Crash", 90005);
                aVar.f5163e = "this.getChildCount(): " + getChildCount() + " index: " + i10 + " currentIndex: " + this.f5432a;
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
            this.f5432a = i10;
        }
    }

    public void setUnselectedDrawable(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295787665")) {
            iSurgeon.surgeon$dispatch("295787665", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        GradientDrawable gradientDrawable = this.f5435d;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i10);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i10);
        int i11 = this.f5436e;
        gradientDrawable2.setSize(i11, i11);
        gradientDrawable2.setCornerRadius(this.f5436e / 2);
        gradientDrawable2.setStroke(this.f5440i, this.f5439h);
        this.f5435d = gradientDrawable2;
    }

    public AHENativePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5432a = -1;
        this.recycledPool = new a();
        a();
    }

    public AHENativePageIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5432a = -1;
        this.recycledPool = new a();
        a();
    }
}
