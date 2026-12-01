package com.airbnb.lottie.model;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.a;
import androidx.recyclerview.widget.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class KeyPath {
    public static final KeyPath COMPOSITION = new KeyPath("COMPOSITION");
    private final List<String> keys;

    @Nullable
    private KeyPathElement resolvedElement;

    public KeyPath(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    private boolean endsWithGlobstar() {
        return ((String) a.a(1, this.keys)).equals("**");
    }

    private boolean isContainer(String str) {
        return "__container".equals(str);
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public KeyPath addKey(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.keys.add(str);
        return keyPath;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean fullyResolvesTo(String str, int i10) {
        if (i10 >= this.keys.size()) {
            return false;
        }
        boolean z10 = i10 == this.keys.size() - 1;
        String str2 = this.keys.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.keys.size() + (-2) && endsWithGlobstar())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.keys.get(i10 + 1).equals(str)) {
            return i10 == this.keys.size() + (-2) || (i10 == this.keys.size() + (-3) && endsWithGlobstar());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.keys.size() - 1) {
            return false;
        }
        return this.keys.get(i11).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public KeyPathElement getResolvedElement() {
        return this.resolvedElement;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int incrementDepthBy(String str, int i10) {
        if (isContainer(str)) {
            return 0;
        }
        if (this.keys.get(i10).equals("**")) {
            return (i10 != this.keys.size() - 1 && this.keys.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public String keysToString() {
        return this.keys.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean matches(String str, int i10) {
        if (isContainer(str)) {
            return true;
        }
        if (i10 >= this.keys.size()) {
            return false;
        }
        return this.keys.get(i10).equals(str) || this.keys.get(i10).equals("**") || this.keys.get(i10).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean propagateToChildren(String str, int i10) {
        return "__container".equals(str) || i10 < this.keys.size() - 1 || this.keys.get(i10).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public KeyPath resolve(KeyPathElement keyPathElement) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.resolvedElement = keyPathElement;
        return keyPath;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.keys);
        sb2.append(",resolved=");
        return c.c(sb2, this.resolvedElement != null, '}');
    }

    private KeyPath(KeyPath keyPath) {
        this.keys = new ArrayList(keyPath.keys);
        this.resolvedElement = keyPath.resolvedElement;
    }
}
