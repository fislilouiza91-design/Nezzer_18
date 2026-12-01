package com.facebook.appevents.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f42430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f42431b;

    public m(String str, boolean z12) {
        this.f42430a = str;
        this.f42431b = z12;
    }

    @NotNull
    public final String toString() {
        String str = this.f42431b ? "Applink" : "Unclassified";
        String str2 = this.f42430a;
        if (str2 == null) {
            return str;
        }
        return str + '(' + ((Object) str2) + ')';
    }
}
