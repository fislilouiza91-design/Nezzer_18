package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.q1;
import com.google.android.gms.internal.auth.s1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class q1<MessageType extends s1<MessageType, BuilderType>, BuilderType extends q1<MessageType, BuilderType>> extends w0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y3 f43702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f43703b;

    public q1(y3 y3Var) {
        this.f43702a = y3Var;
        if (y3Var.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f43703b = y3Var.b();
    }

    public final Object clone() throws CloneNotSupportedException {
        s1 s1Var;
        q1 q1Var = (q1) this.f43702a.h(5);
        if (this.f43703b.g()) {
            s1 s1Var2 = this.f43703b;
            s1Var2.getClass();
            t2.f43728c.a(s1Var2.getClass()).a(s1Var2);
            s1Var2.d();
            s1Var = this.f43703b;
        } else {
            s1Var = this.f43703b;
        }
        q1Var.f43703b = s1Var;
        return q1Var;
    }
}
