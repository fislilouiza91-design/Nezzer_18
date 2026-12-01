package ti1;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.measurement.internal.f7;
import com.google.android.gms.measurement.internal.l6;
import com.google.android.gms.measurement.internal.l7;
import com.google.android.gms.measurement.internal.n6;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.s9;
import com.google.android.gms.measurement.internal.v4;
import com.google.android.gms.measurement.internal.w5;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.z1;
import com.google.android.gms.measurement.internal.z6;
import com.google.android.gms.measurement.internal.zzlk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends c {
    public final x4 a;
    public final z6 b;

    public a(@NonNull x4 x4Var) {
        g.i(x4Var);
        this.a = x4Var;
        z6 z6Var = x4Var.p;
        x4.j(z6Var);
        this.b = z6Var;
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final int zza(String str) {
        z6 z6Var = this.b;
        z6Var.getClass();
        g.e(str);
        z6Var.a.getClass();
        return 25;
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final long zzb() {
        s9 s9Var = this.a.l;
        x4.i(s9Var);
        return s9Var.j0();
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final String zzh() {
        return this.b.z();
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final String zzi() {
        l7 l7Var = this.b.a.o;
        x4.j(l7Var);
        f7 f7Var = l7Var.c;
        if (f7Var != null) {
            return f7Var.b;
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final String zzj() {
        l7 l7Var = this.b.a.o;
        x4.j(l7Var);
        f7 f7Var = l7Var.c;
        if (f7Var != null) {
            return f7Var.a;
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final String zzk() {
        return this.b.z();
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final List zzm(String str, String str2) {
        z6 z6Var = this.b;
        x4 x4Var = z6Var.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        boolean zQ = v4Var.q();
        p3 p3Var = x4Var.i;
        if (zQ) {
            x4.k(p3Var);
            p3Var.f.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (w5.a()) {
            x4.k(p3Var);
            p3Var.f.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        v4 v4Var2 = x4Var.j;
        x4.k(v4Var2);
        v4Var2.l(atomicReference, 5000L, "get conditional user properties", new l6(z6Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return s9.p(list);
        }
        x4.k(p3Var);
        p3Var.f.b(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final Map zzo(String str, String str2, boolean z) {
        z6 z6Var = this.b;
        x4 x4Var = z6Var.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        boolean zQ = v4Var.q();
        p3 p3Var = x4Var.i;
        if (zQ) {
            x4.k(p3Var);
            p3Var.f.a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (w5.a()) {
            x4.k(p3Var);
            p3Var.f.a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        v4 v4Var2 = x4Var.j;
        x4.k(v4Var2);
        v4Var2.l(atomicReference, 5000L, "get user properties", new n6(z6Var, atomicReference, str, str2, z));
        List<zzlk> list = (List) atomicReference.get();
        if (list == null) {
            x4.k(p3Var);
            p3Var.f.b(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        androidx.collection.a aVar = new androidx.collection.a(list.size());
        for (zzlk zzlkVar : list) {
            Object objZza = zzlkVar.zza();
            if (objZza != null) {
                aVar.put(zzlkVar.zzb, objZza);
            }
        }
        return aVar;
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final void zzp(String str) {
        x4 x4Var = this.a;
        z1 z1VarM = x4Var.m();
        x4Var.n.getClass();
        z1VarM.h(SystemClock.elapsedRealtime(), str);
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final void zzq(String str, String str2, Bundle bundle) {
        z6 z6Var = this.a.p;
        x4.j(z6Var);
        z6Var.k(bundle, str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final void zzr(String str) {
        x4 x4Var = this.a;
        z1 z1VarM = x4Var.m();
        x4Var.n.getClass();
        z1VarM.i(SystemClock.elapsedRealtime(), str);
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final void zzs(String str, String str2, Bundle bundle) {
        z6 z6Var = this.b;
        z6Var.a.n.getClass();
        z6Var.m(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // com.google.android.gms.measurement.internal.a7
    public final void zzv(Bundle bundle) {
        z6 z6Var = this.b;
        z6Var.a.n.getClass();
        z6Var.r(bundle, System.currentTimeMillis());
    }
}
