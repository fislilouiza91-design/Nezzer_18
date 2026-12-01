package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface x extends j, m {
    boolean R();

    boolean b0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    q getVisibility();

    boolean isExternal();

    @NotNull
    Modality p();
}
