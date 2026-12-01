package com.airbnb.lottie.model.animatable;

import e7.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
abstract class BaseAnimatableValue<V, O> implements AnimatableValue<V, O> {
    final List<a<V>> keyframes;

    public BaseAnimatableValue(V v12) {
        this(Collections.singletonList(new a(v12)));
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List<a<V>> getKeyframes() {
        return this.keyframes;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
        return this.keyframes.isEmpty() || (this.keyframes.size() == 1 && this.keyframes.get(0).c());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.keyframes.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.keyframes.toArray()));
        }
        return sb2.toString();
    }

    public BaseAnimatableValue(List<a<V>> list) {
        this.keyframes = list;
    }
}
