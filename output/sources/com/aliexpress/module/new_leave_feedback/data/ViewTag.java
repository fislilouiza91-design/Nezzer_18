package com.aliexpress.module.new_leave_feedback.data;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ViewTag {
    public int id;
    public int seq;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    public TextView f33218tv;
    public View view;
    public ViewData viewData;

    public ViewTag(int i12, int i13, TextView textView, View view) {
        this.id = i12;
        this.seq = i13;
        this.f33218tv = textView;
        this.view = view;
    }

    public ViewTag(int i12, int i13, TextView textView, View view, ViewData viewData) {
        this(i12, i13, textView, view);
        this.viewData = viewData;
    }
}
