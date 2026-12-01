package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.h0;
import com.google.android.gms.common.api.internal.n;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.common.internal.w;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zbt extends zbo {
    public final Context a;

    public zbt(Context context) {
        this.a = context;
    }

    public final void a() {
        if (!ei1.l.a(Binder.getCallingUid(), this.a)) {
            throw new SecurityException(androidx.core.os.l.c(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zbp
    public final void zbb() {
        a();
        k.a(this.a).b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.auth.api.signin.internal.zbp
    public final void zbc() throws JSONException {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        String strC;
        a();
        a aVarA = a.a(this.a);
        GoogleSignInAccount googleSignInAccountB = aVarA.b();
        GoogleSignInOptions googleSignInOptionsZab = GoogleSignInOptions.DEFAULT_SIGN_IN;
        if (googleSignInAccountB != null) {
            String strC2 = aVarA.c("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strC2) || (strC = aVarA.c(a.e("googleSignInOptions", strC2))) == null) {
                googleSignInOptionsZab = null;
            } else {
                try {
                    googleSignInOptionsZab = GoogleSignInOptions.zab(strC);
                } catch (JSONException unused) {
                    googleSignInOptionsZab = null;
                }
            }
        }
        GoogleSignInOptions googleSignInOptions = googleSignInOptionsZab;
        com.google.android.gms.common.internal.g.i(googleSignInOptions);
        com.google.android.gms.auth.api.signin.a aVar = new com.google.android.gms.auth.api.signin.a(this.a, null, yh1.a.a, googleSignInOptions, new com.google.android.gms.common.api.d.a(new com.google.android.gms.common.api.internal.a(), Looper.getMainLooper()));
        Context context = aVar.a;
        h0 h0Var = aVar.h;
        if (googleSignInAccountB == null) {
            boolean z = aVar.c() == 3;
            Object[] objArr = new Object[0];
            bi1.a aVar2 = j.a;
            if (aVar2.c <= 3) {
                aVar2.a("Signing out", objArr);
            }
            j.a(context);
            if (z) {
                Status status = Status.RESULT_SUCCESS;
                com.google.android.gms.common.internal.g.j(status, "Result must not be null");
                n nVar = new n(h0Var);
                nVar.a(status);
                basePendingResult = nVar;
            } else {
                g gVar = new g(h0Var);
                h0Var.a(gVar);
                basePendingResult = gVar;
            }
            basePendingResult.b(new v(basePendingResult, new xi1.h(), new w()));
            return;
        }
        boolean z2 = aVar.c() == 3;
        Object[] objArr2 = new Object[0];
        bi1.a aVar3 = j.a;
        if (aVar3.c <= 3) {
            aVar3.a("Revoking access", objArr2);
        }
        String strC3 = a.a(context).c("refreshToken");
        j.a(context);
        if (!z2) {
            h hVar = new h(h0Var);
            h0Var.a(hVar);
            basePendingResult2 = hVar;
        } else if (strC3 == null) {
            bi1.a aVar4 = c.c;
            Status status2 = new Status(4);
            com.google.android.gms.common.internal.g.a("Status code must not be SUCCESS", !status2.getStatus().isSuccess());
            com.google.android.gms.common.api.l lVar = new com.google.android.gms.common.api.l(status2);
            lVar.a(status2);
            basePendingResult2 = lVar;
        } else {
            c cVar = new c(strC3);
            new Thread(cVar).start();
            basePendingResult2 = cVar.b;
        }
        basePendingResult2.b(new v(basePendingResult2, new xi1.h(), new w()));
    }
}
