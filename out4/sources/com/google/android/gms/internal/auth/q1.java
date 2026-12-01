package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.q1;
import com.google.android.gms.internal.auth.s1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class q1<MessageType extends s1<MessageType, BuilderType>, BuilderType extends q1<MessageType, BuilderType>> extends w0<MessageType, BuilderType> {
    public final y3 a;
    public s1 b;

    public q1(y3 y3Var) {
        this.a = y3Var;
        if (y3Var.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.b = y3Var.b();
    }

    public final Object clone() throws CloneNotSupportedException {
        s1 s1Var;
        q1 q1Var = (q1) this.a.h(5);
        if (this.b.g()) {
            s1 s1Var2 = this.b;
            s1Var2.getClass();
            t2.c.a(s1Var2.getClass()).a(s1Var2);
            s1Var2.d();
            s1Var = this.b;
        } else {
            s1Var = this.b;
        }
        q1Var.b = s1Var;
        return q1Var;
    }
}
