package com.google.android.gms.measurement.internal;

import android.os.Message;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a5 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public a5(zzgv zzgvVar, zzac zzacVar) {
        this.c = zzgvVar;
        this.b = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zzgv zzgvVar = (zzgv) this.c;
                zzgvVar.a.e();
                zzac zzacVar = (zzac) this.b;
                if (zzacVar.zzc.zza() != null) {
                    m9 m9Var = zzgvVar.a;
                    m9Var.getClass();
                    String str = zzacVar.zza;
                    com.google.android.gms.common.internal.g.i(str);
                    zzq zzqVarZ = m9Var.z(str);
                    if (zzqVarZ != null) {
                        m9Var.r(zzacVar, zzqVarZ);
                    }
                } else {
                    m9 m9Var2 = zzgvVar.a;
                    m9Var2.getClass();
                    String str2 = zzacVar.zza;
                    com.google.android.gms.common.internal.g.i(str2);
                    zzq zzqVarZ2 = m9Var2.z(str2);
                    if (zzqVarZ2 != null) {
                        m9Var2.o(zzacVar, zzqVarZ2);
                    }
                }
                break;
            default:
                wf1.b bVar = (wf1.b) this.b;
                Object obj = this.c;
                bVar.c = obj;
                eg1.c.a aVar = bVar.i;
                if (aVar != null) {
                    eg1.e eVar = eg1.c.this.a;
                    Message messageObtainMessage = eVar.a.obtainMessage();
                    messageObtainMessage.what = 30001;
                    messageObtainMessage.obj = ((Pair) obj).b;
                    eVar.a.sendMessage(messageObtainMessage);
                }
                break;
        }
    }

    public a5(wf1.b bVar, Object obj) {
        this.b = bVar;
        this.c = obj;
    }
}
