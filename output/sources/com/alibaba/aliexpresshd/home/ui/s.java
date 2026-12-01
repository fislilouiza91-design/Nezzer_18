package com.alibaba.aliexpresshd.home.ui;

import anetwork.channel.aidl.DefaultFinishEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10657c;

    public /* synthetic */ s(Object obj, Object obj2, int i12) {
        this.f10655a = i12;
        this.f10656b = obj;
        this.f10657c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10655a) {
            case 0:
                MainActivity.p((MainActivity) this.f10656b, (String) this.f10657c);
                break;
            default:
                ur.a.b.a((ur.a.b) this.f10656b, (DefaultFinishEvent) this.f10657c);
                break;
        }
    }
}
