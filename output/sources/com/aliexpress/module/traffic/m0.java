package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile m0 f38671c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f38672a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j0 f38673b;

    public class a implements n0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.module.traffic.n0
        public final void a(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "531011770")) {
                iSurgeon.surgeon$dispatch("531011770", new Object[]{this, str, map});
                return;
            }
            try {
                aj1.j.e(str, map);
            } catch (Exception e12) {
                HashMap map2 = new HashMap();
                androidx.core.app.q.d(e12, new StringBuilder(), "", map2, "errorMsg");
                aj1.j.g("TrafficTrack_onCommitEvent", map2);
                c0.a(e12, new Object[0]);
            }
        }
    }

    public static m0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097157532")) {
            return (m0) iSurgeon.surgeon$dispatch("-1097157532", new Object[0]);
        }
        if (f38671c == null) {
            synchronized (m0.class) {
                try {
                    if (f38671c == null) {
                        f38671c = new m0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38671c;
    }

    public static void b(String str, Map<String, String> map) {
        n0 n0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523977191")) {
            iSurgeon.surgeon$dispatch("523977191", new Object[]{str, map});
            return;
        }
        m0 m0VarA = a();
        m0VarA.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1159569185")) {
            n0Var = (n0) iSurgeon2.surgeon$dispatch("-1159569185", new Object[]{m0VarA});
        } else {
            n0Var = m0VarA.f38673b;
            if (n0Var == null) {
                n0Var = m0VarA.f38672a;
            }
        }
        if (n0Var != null) {
            n0Var.a(str, map);
        }
    }

    public final void c(j0 j0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183122029")) {
            iSurgeon.surgeon$dispatch("-183122029", new Object[]{this, j0Var});
        } else {
            this.f38673b = j0Var;
        }
    }
}
