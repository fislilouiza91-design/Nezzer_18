package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import e7.a;
import java.util.Collections;
import java.util.List;
import z6.i;
import z6.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {
    private final List<a<PointF>> keyframes;

    public AnimatablePathValue() {
        this.keyframes = Collections.singletonList(new a(new PointF(0.0f, 0.0f)));
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public z6.a<PointF, PointF> createAnimation() {
        return this.keyframes.get(0).c() ? new j(this.keyframes) : new i(this.keyframes);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List<a<PointF>> getKeyframes() {
        return this.keyframes;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
        return this.keyframes.size() == 1 && this.keyframes.get(0).c();
    }

    public AnimatablePathValue(List<a<PointF>> list) {
        this.keyframes = list;
    }
}
