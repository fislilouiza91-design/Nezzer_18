package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.play.core.install.InstallException;
import com.google.android.play.core.install.model.AppUpdateType;
import tj1.s;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements b {
    public final m a;
    public final e b;
    public final Context c;

    public g(m mVar, e eVar, Context context) {
        new Handler(Looper.getMainLooper());
        this.a = mVar;
        this.b = eVar;
        this.c = context;
    }

    @Override // com.google.android.play.core.appupdate.b
    public final synchronized void a(n51.a.a aVar) {
        this.b.a(aVar);
    }

    @Override // com.google.android.play.core.appupdate.b
    public final boolean b(a aVar, @AppUpdateType int i, Activity activity) throws IntentSender.SendIntentException {
        byte b = (byte) (((byte) 1) | 2);
        if (b != 3) {
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" appUpdateType");
            }
            if ((b & 2) == 0) {
                sb.append(" allowAssetPackDeletion");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        q qVar = new q(i);
        if (activity == null || aVar == null || aVar.b(qVar) == null || aVar.h) {
            return false;
        }
        aVar.h = true;
        activity.startIntentSenderForResult(aVar.b(qVar).getIntentSender(), 63123, null, 0, 0, 0, null);
        return true;
    }

    @Override // com.google.android.play.core.appupdate.b
    public final b0 c() {
        String packageName = this.c.getPackageName();
        m mVar = this.a;
        s sVar = mVar.a;
        if (sVar != null) {
            m.e.c("completeUpdate(%s)", packageName);
            xi1.h hVar = new xi1.h();
            sVar.a().post(new tj1.m(sVar, hVar, hVar, new l(mVar, packageName, hVar, hVar)));
            return hVar.a;
        }
        Object[] objArr = {-9};
        boolean zIsLoggable = Log.isLoggable("PlayCore", 6);
        tj1.i iVar = m.e;
        if (zIsLoggable) {
            tj1.i.d(iVar.a, "onError(%d)", objArr);
        } else {
            iVar.getClass();
        }
        return xi1.j.d(new InstallException(-9));
    }

    @Override // com.google.android.play.core.appupdate.b
    public final b0 d() {
        String packageName = this.c.getPackageName();
        m mVar = this.a;
        s sVar = mVar.a;
        if (sVar != null) {
            m.e.c("requestUpdateInfo(%s)", packageName);
            xi1.h hVar = new xi1.h();
            sVar.a().post(new tj1.m(sVar, hVar, hVar, new k(mVar, packageName, hVar, hVar)));
            return hVar.a;
        }
        Object[] objArr = {-9};
        boolean zIsLoggable = Log.isLoggable("PlayCore", 6);
        tj1.i iVar = m.e;
        if (zIsLoggable) {
            tj1.i.d(iVar.a, "onError(%d)", objArr);
        } else {
            iVar.getClass();
        }
        return xi1.j.d(new InstallException(-9));
    }

    @Override // com.google.android.play.core.appupdate.b
    public final synchronized void e(n51.a.a aVar) {
        this.b.b(aVar);
    }
}
