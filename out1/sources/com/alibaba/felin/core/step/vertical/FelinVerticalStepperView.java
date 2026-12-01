package com.alibaba.felin.core.step.vertical;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinVerticalStepperView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f10110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f10119j;

    public class a extends RecyclerView.Adapter<C0089a> {

        /* JADX INFO: renamed from: com.alibaba.felin.core.step.vertical.FelinVerticalStepperView$a$a, reason: collision with other inner class name */
        public class C0089a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public FelinVerticalStepperItemView f10121a;
        }

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return FelinVerticalStepperView.this.getStepCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            C0089a c0089a = (C0089a) viewHolder;
            c0089a.f10121a.setIndex(i10 + 1);
            FelinVerticalStepperView felinVerticalStepperView = FelinVerticalStepperView.this;
            c0089a.f10121a.setIsLastStep(i10 == felinVerticalStepperView.getStepCount() - 1);
            felinVerticalStepperView.getStepperAdapter();
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            FelinVerticalStepperItemView felinVerticalStepperItemView = new FelinVerticalStepperItemView(viewGroup.getContext());
            C0089a c0089a = new C0089a(felinVerticalStepperItemView);
            c0089a.f10121a = felinVerticalStepperItemView;
            felinVerticalStepperItemView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            return c0089a;
        }
    }

    public FelinVerticalStepperView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ String[] access$700(FelinVerticalStepperView felinVerticalStepperView) {
        felinVerticalStepperView.getClass();
        return null;
    }

    public boolean canNext() {
        return false;
    }

    public boolean canPrev() {
        return false;
    }

    public int getActivatedColor() {
        return this.f10116g;
    }

    public int getAnimationDuration() {
        return this.f10114e;
    }

    public int getCurrentStep() {
        return this.f10112c;
    }

    public Drawable getDoneIcon() {
        return this.f10119j;
    }

    public int getErrorColor() {
        return this.f10118i;
    }

    @Nullable
    public String getErrorText(int i10) {
        return null;
    }

    public int getLineColor() {
        return this.f10117h;
    }

    public int getNormalColor() {
        return this.f10115f;
    }

    public int getStepCount() {
        return 0;
    }

    public b getStepperAdapter() {
        return null;
    }

    public boolean isAnimationEnabled() {
        return this.f10113d;
    }

    public boolean nextStep() {
        if (canNext()) {
            throw null;
        }
        return false;
    }

    public boolean prevStep() {
        if (canPrev()) {
            throw null;
        }
        return false;
    }

    public void setActivatedColor(@ColorInt int i10) {
        this.f10116g = i10;
        this.f10111b.notifyDataSetChanged();
    }

    public void setActivatedColorResource(@ColorRes int i10) {
        setActivatedColor(getResources().getColor(i10));
    }

    public void setAnimationEnabled(boolean z10) {
        this.f10113d = z10;
    }

    public void setCurrentStep(int i10) {
        int iMin = Math.min(i10, this.f10112c);
        int iAbs = Math.abs(this.f10112c - i10) + 1;
        this.f10112c = i10;
        if (this.f10113d) {
            this.f10111b.notifyItemRangeChanged(iMin, iAbs);
        } else {
            this.f10111b.notifyDataSetChanged();
        }
    }

    public void setErrorColor(@ColorInt int i10) {
        this.f10118i = i10;
        this.f10111b.notifyDataSetChanged();
    }

    public void setErrorColorResource(@ColorRes int i10) {
        setErrorColor(getResources().getColor(i10));
    }

    public void setErrorText(int i10, @Nullable String str) {
        throw null;
    }

    public void setLineColor(@ColorInt int i10) {
        this.f10117h = i10;
        this.f10111b.notifyDataSetChanged();
    }

    public void setLineColorResource(@ColorRes int i10) {
        setLineColor(getResources().getColor(i10));
    }

    public void setNormalColor(@ColorInt int i10) {
        this.f10115f = i10;
        this.f10111b.notifyDataSetChanged();
    }

    public void setNormalColorResource(@ColorRes int i10) {
        setNormalColor(getResources().getColor(i10));
    }

    public void setStepperAdapter(b bVar) {
        updateSteppers();
    }

    public void updateSteppers() {
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public FelinVerticalStepperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinVerticalStepperView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10112c = 0;
        this.f10110a = new RecyclerView(context);
        this.f10111b = new a();
        this.f10110a.setClipToPadding(false);
        this.f10110a.setPadding(0, getResources().getDimensionPixelSize(2131165810), 0, 0);
        this.f10110a.addItemDecoration(new c(getResources().getDimensionPixelSize(2131165813)));
        this.f10110a.setLayoutManager(new LinearLayoutManager(context));
        this.f10110a.setAdapter(this.f10111b);
        addView(this.f10110a, new FrameLayout.LayoutParams(-1, -1));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Z0, i10, 2131952878);
            this.f10115f = typedArrayObtainStyledAttributes.getColor(6, this.f10115f);
            this.f10116g = typedArrayObtainStyledAttributes.getColor(0, this.f10116g);
            this.f10114e = typedArrayObtainStyledAttributes.getInt(1, this.f10114e);
            this.f10113d = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.f10117h = typedArrayObtainStyledAttributes.getColor(5, this.f10117h);
            this.f10118i = typedArrayObtainStyledAttributes.getColor(4, this.f10118i);
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.f10119j = typedArrayObtainStyledAttributes.getDrawable(2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setAnimationEnabled(this.f10113d);
    }
}
