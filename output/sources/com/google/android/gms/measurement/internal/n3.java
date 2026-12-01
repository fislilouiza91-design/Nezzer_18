package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f44348d;

    public n3(p3 p3Var, int i12, boolean z12, boolean z13) {
        this.f44348d = p3Var;
        this.f44345a = i12;
        this.f44346b = z12;
        this.f44347c = z13;
    }

    public final void a(String str) {
        this.f44348d.s(this.f44345a, this.f44346b, this.f44347c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.f44348d.s(this.f44345a, this.f44346b, this.f44347c, str, obj, null, null);
    }

    public final void c(Object obj, Object obj2, String str) {
        this.f44348d.s(this.f44345a, this.f44346b, this.f44347c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f44348d.s(this.f44345a, this.f44346b, this.f44347c, str, obj, obj2, obj3);
    }
}
