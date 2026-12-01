package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f43471e = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f43472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f43473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ComponentName f43474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43475d;

    public p0(ComponentName componentName) {
        this.f43472a = null;
        this.f43473b = null;
        g.i(componentName);
        this.f43474c = componentName;
        this.f43475d = false;
    }

    public final Intent a(Context context) {
        Bundle bundleCall;
        String str = this.f43472a;
        if (str == null) {
            return new Intent().setComponent(this.f43474c);
        }
        Intent intent = null;
        if (this.f43475d) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f43471e, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e12) {
                "Dynamic intent resolution failed: ".concat(e12.toString());
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f43473b) : intent;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return f.a(this.f43472a, p0Var.f43472a) && f.a(this.f43473b, p0Var.f43473b) && f.a(this.f43474c, p0Var.f43474c) && this.f43475d == p0Var.f43475d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f43472a, this.f43473b, this.f43474c, 4225, Boolean.valueOf(this.f43475d)});
    }

    public final String toString() {
        String str = this.f43472a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f43474c;
        g.i(componentName);
        return componentName.flattenToString();
    }

    public p0(String str, boolean z12) {
        g.e(str);
        this.f43472a = str;
        g.e("com.google.android.gms");
        this.f43473b = "com.google.android.gms";
        this.f43474c = null;
        this.f43475d = z12;
    }
}
