package com.braintreepayments.api;

import android.util.Base64;
import androidx.fragment.app.FragmentActivity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r0 {

    @NotNull
    public final c0 a;

    @NotNull
    public final p0 b;

    public static final class a {
        public static final String a(n nVar, String str) {
            StringBuilder sbA = m0.b.a(str);
            sbA.append(nVar.a());
            byte[] bytes = sbA.toString().getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            kotlin.jvm.internal.i.e(strEncodeToString, "encodeToString(\"$configU…earer}\".toByteArray(), 0)");
            return strEncodeToString;
        }
    }

    public r0(@NotNull FragmentActivity fragmentActivity, @NotNull c0 c0Var) {
        p0.a aVar = p0.b;
        p0 p0Var = p0.d;
        if (p0Var == null) {
            synchronized (aVar) {
                p0Var = p0.d;
                if (p0Var == null) {
                    e0 e0VarA = e0.a(fragmentActivity);
                    kotlin.jvm.internal.i.e(e0VarA, "getInstance(context)");
                    p0Var = new p0(e0VarA);
                    p0.d = p0Var;
                }
            }
        }
        this.a = c0Var;
        this.b = p0Var;
    }
}
