package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import e7.c;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface KeyPathElement {
    <T> void addValueCallback(T t7, @Nullable c<T> cVar);

    void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2);
}
