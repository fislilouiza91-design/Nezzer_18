package com.huawei.hms.ui;

import android.os.Bundle;
import com.huawei.hms.base.ui.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SafeBundle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f47681a;

    public SafeBundle() {
        this(new Bundle());
    }

    public boolean containsKey(String str) {
        try {
            return this.f47681a.containsKey(str);
        } catch (Exception unused) {
            a.a("SafeBundle", "containsKey exception. key:");
            return false;
        }
    }

    public Object get(String str) {
        try {
            return this.f47681a.get(str);
        } catch (Exception e12) {
            a.a("SafeBundle", "get exception: " + e12.getMessage(), true);
            return null;
        }
    }

    public Bundle getBundle() {
        return this.f47681a;
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public String getString(String str) {
        try {
            return this.f47681a.getString(str);
        } catch (Exception e12) {
            a.a("SafeBundle", "getString exception: " + e12.getMessage(), true);
            return "";
        }
    }

    public boolean isEmpty() {
        try {
            return this.f47681a.isEmpty();
        } catch (Exception unused) {
            a.a("SafeBundle", "isEmpty exception");
            return true;
        }
    }

    public int size() {
        try {
            return this.f47681a.size();
        } catch (Exception unused) {
            a.a("SafeBundle", "size exception");
            return 0;
        }
    }

    public String toString() {
        return this.f47681a.toString();
    }

    public SafeBundle(Bundle bundle) {
        this.f47681a = bundle == null ? new Bundle() : bundle;
    }

    public int getInt(String str, int i12) {
        try {
            return this.f47681a.getInt(str, i12);
        } catch (Exception e12) {
            a.a("SafeBundle", "getInt exception: " + e12.getMessage(), true);
            return i12;
        }
    }

    public String getString(String str, String str2) {
        try {
            return this.f47681a.getString(str, str2);
        } catch (Exception e12) {
            a.a("SafeBundle", "getString exception: " + e12.getMessage(), true);
            return str2;
        }
    }
}
