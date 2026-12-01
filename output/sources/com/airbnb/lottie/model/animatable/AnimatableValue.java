package com.airbnb.lottie.model.animatable;

import java.util.List;
import z6.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface AnimatableValue<K, A> {
    a<K, A> createAnimation();

    List<e7.a<K>> getKeyframes();

    boolean isStatic();
}
