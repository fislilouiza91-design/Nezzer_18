package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(z6 z6Var, Bundle bundle) {
        this.a = 1;
        this.b = z6Var;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((r5) this.b).b();
                if (w5.a()) {
                    ((r5) this.b).f().o(this);
                } else {
                    boolean z = ((m) this.c).c != 0;
                    ((m) this.c).c = 0L;
                    if (z) {
                        ((m) this.c).b();
                    }
                }
                break;
            case 1:
                z6 z6Var = (z6) this.b;
                x4 x4Var = z6Var.a;
                Bundle bundle = (Bundle) this.c;
                if (bundle == null) {
                    d4 d4Var = x4Var.h;
                    x4.i(d4Var);
                    d4Var.w.b(new Bundle());
                    break;
                } else {
                    d4 d4Var2 = x4Var.h;
                    x4.i(d4Var2);
                    Bundle bundleA = d4Var2.w.a();
                    Iterator<String> it = bundle.keySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        p6 p6Var = z6Var.n;
                        p3 p3Var = x4Var.i;
                        s9 s9Var = x4Var.l;
                        if (!zHasNext) {
                            x4.i(s9Var);
                            s9 s9Var2 = x4Var.g.a.l;
                            x4.i(s9Var2);
                            int i = s9Var2.Q(201500000) ? 100 : 25;
                            if (bundleA.size() > i) {
                                int i2 = 0;
                                for (String str : new TreeSet(bundleA.keySet())) {
                                    i2++;
                                    if (i2 > i) {
                                        bundleA.remove(str);
                                    }
                                }
                                x4.i(s9Var);
                                s9.w(p6Var, null, 26, null, null, 0);
                                x4.k(p3Var);
                                p3Var.k.a("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                            d4 d4Var3 = x4Var.h;
                            x4.i(d4Var3);
                            d4Var3.w.b(bundleA);
                            g8 g8VarS = x4Var.s();
                            g8VarS.g();
                            g8VarS.h();
                            g8VarS.s(new com.google.android.gms.common.api.internal.e1(1, g8VarS, g8VarS.p(false), bundleA));
                            break;
                        } else {
                            String next = it.next();
                            Object obj = bundle.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                x4.i(s9Var);
                                if (s9.O(obj)) {
                                    s9.w(p6Var, null, 27, null, null, 0);
                                }
                                x4.k(p3Var);
                                p3Var.k.c(next, obj, "Invalid default event parameter type. Name, value");
                            } else if (s9.R(next)) {
                                x4.k(p3Var);
                                p3Var.k.b(next, "Invalid default event parameter name. Name");
                            } else if (obj == null) {
                                bundleA.remove(next);
                            } else {
                                x4.i(s9Var);
                                if (s9Var.K(100, RemoteMessageConst.MessageBody.PARAM, next, obj)) {
                                    s9Var.x(next, bundleA, obj);
                                }
                            }
                        }
                    }
                }
                break;
            default:
                xi1.v vVar = (xi1.v) this.c;
                try {
                    xi1.g gVarA = vVar.b.a(((xi1.g) this.b).k());
                    if (gVarA == null) {
                        vVar.onFailure(new NullPointerException("Continuation returned null"));
                    } else {
                        xi1.y yVar = xi1.i.b;
                        gVarA.f(yVar, vVar);
                        gVarA.d(yVar, vVar);
                        gVarA.a(yVar, vVar);
                    }
                } catch (RuntimeExecutionException e) {
                    if (e.getCause() instanceof Exception) {
                        vVar.onFailure((Exception) e.getCause());
                        return;
                    }
                    vVar.onFailure(e);
                } catch (CancellationException unused) {
                    vVar.b();
                    return;
                } catch (Exception e2) {
                    vVar.onFailure(e2);
                    return;
                }
                break;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }
}
