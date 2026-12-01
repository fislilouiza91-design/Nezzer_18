package com.alibaba.felin.core.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b<T> extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<T> f11487a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutInflater f11488b;

    public b(Context context) {
        this.f11488b = LayoutInflater.from(context);
    }

    public final void e(Object obj) {
        this.f11487a.add(obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f11487a.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        return -2;
    }
}
