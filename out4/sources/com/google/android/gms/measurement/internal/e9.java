package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzrd;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e9 extends b9 {
    public final d9 h(String str) {
        zzrd.zzc();
        x4 x4Var = this.a;
        d9 d9Var = null;
        if (x4Var.g.o(null, g3.m0)) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.a("sgtm feature flag enabled.");
            m9 m9Var = this.b;
            j jVar = m9Var.c;
            m9.I(jVar);
            t5 t5VarZ = jVar.z(str);
            if (t5VarZ == null) {
                return new d9(i(str));
            }
            if (t5VarZ.E()) {
                x4.k(p3Var);
                p3Var.n.a("sgtm upload enabled in manifest.");
                q4 q4Var = m9Var.a;
                m9.I(q4Var);
                zzff zzffVarQ = q4Var.q(t5VarZ.J());
                if (zzffVarQ != null) {
                    String strZzj = zzffVarQ.zzj();
                    if (!TextUtils.isEmpty(strZzj)) {
                        String strZzi = zzffVarQ.zzi();
                        x4.k(p3Var);
                        p3Var.n.c(strZzj, true != TextUtils.isEmpty(strZzi) ? "N" : "Y", "sgtm configured with upload_url, server_info");
                        d9Var = TextUtils.isEmpty(strZzi) ? new d9(strZzj) : new d9(strZzj, androidx.appcompat.widget.k.b("x-google-sgtm-server-info", strZzi));
                    }
                }
            }
            if (d9Var != null) {
                return d9Var;
            }
        }
        return new d9(i(str));
    }

    public final String i(String str) {
        q4 q4Var = this.b.a;
        m9.I(q4Var);
        q4Var.g();
        q4Var.m(str);
        String str2 = (String) q4Var.l.get(str);
        if (TextUtils.isEmpty(str2)) {
            return (String) g3.r.a(null);
        }
        Uri uri = Uri.parse((String) g3.r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(str2 + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
