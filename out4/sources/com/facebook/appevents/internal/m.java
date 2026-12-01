package com.facebook.appevents.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {

    @Nullable
    public final String a;
    public final boolean b;

    public m(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @NotNull
    public final String toString() {
        String str = this.b ? "Applink" : "Unclassified";
        String str2 = this.a;
        if (str2 == null) {
            return str;
        }
        return str + '(' + ((Object) str2) + ')';
    }
}
