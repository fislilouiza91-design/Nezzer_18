package com.airbnb.lottie.model.animatable;

import e7.d;
import java.util.List;
import z6.a;
import z6.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AnimatableScaleValue extends BaseAnimatableValue<d, d> {
    public AnimatableScaleValue() {
        this(new d(1.0f, 1.0f));
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public a<d, d> createAnimation() {
        return new k(this.keyframes);
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue, com.airbnb.lottie.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue, com.airbnb.lottie.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public AnimatableScaleValue(d dVar) {
        super(dVar);
    }

    public AnimatableScaleValue(List<e7.a<d>> list) {
        super((List) list);
    }
}
