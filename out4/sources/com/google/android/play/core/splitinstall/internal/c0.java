package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 implements m {
    @Override // com.google.android.play.core.splitinstall.internal.m
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return t.d(classLoader, file, file2, z, new u(), "path", new com.alibaba.aliexpress.featuremanager.t());
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public final void b(ClassLoader classLoader, HashSet hashSet) {
        x.d(classLoader, hashSet, new b0());
    }
}
