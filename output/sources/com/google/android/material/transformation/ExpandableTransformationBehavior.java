package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AnimatorSet f46132b;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    public void y(View view, View view2, boolean z12, boolean z13) {
        AnimatorSet animatorSet = this.f46132b;
        boolean z14 = animatorSet != null;
        if (z14) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetZ = z(view, view2, z12, z14);
        this.f46132b = animatorSetZ;
        animatorSetZ.addListener(new sj1.a(this));
        this.f46132b.start();
        if (z13) {
            return;
        }
        this.f46132b.end();
    }

    @NonNull
    public abstract AnimatorSet z(View view, View view2, boolean z12, boolean z13);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
