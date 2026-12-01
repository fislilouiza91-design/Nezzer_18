package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements U4Engine.Extractor {
    public Context a = null;
    public U4Engine.Extractor.Client b = null;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public File f = null;
    public File g = null;
    public UCKnownException h = null;

    public static void a(k kVar, UCKnownException uCKnownException) {
        U4Engine.Extractor.Client client;
        kVar.getClass();
        boolean z = uCKnownException == null;
        StringBuilder sbA = sf.g.a("doExtraction finish isSuccess:", ", exists:", z);
        sbA.append(kVar.c);
        sbA.append(", mClient:");
        sbA.append(kVar.b);
        Log.d("Setup.extract", sbA.toString(), uCKnownException);
        if (kVar.c || (client = kVar.b) == null) {
            return;
        }
        if (!z) {
            client.onFailed(uCKnownException);
        } else if (kVar.b()) {
            kVar.b.onSuccess(kVar.g);
        } else {
            kVar.b.onFailed(kVar.h);
        }
    }

    public final boolean b() {
        Method methodA;
        if (!this.e) {
            return true;
        }
        try {
            U4Engine.Extractor.Client client = this.b;
            if (client == null || (methodA = com.uc.webview.base.t.a(client.getClass(), "onVerification", File.class, File.class)) == null || methodA.getDeclaringClass().equals(U4Engine.Extractor.Client.class)) {
                Log.d("Setup.extract", "doU4Verification");
                a();
            } else {
                Log.d("Setup.extract", "doCustomVerification");
                if (!this.b.onVerification(this.f, this.g)) {
                    ErrorCode.DECOMPRESS_CUSTOM_VERIFICATION_FAILED.report();
                }
            }
        } catch (UCKnownException e) {
            this.h = e;
        } catch (Throwable th) {
            this.h = new UCKnownException(th);
        }
        boolean z = this.h == null;
        Log.d("Setup.extract", "doVerification ".concat(z ? "success" : "failed"));
        return z;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setASync(boolean z) {
        this.d = z;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setClient(U4Engine.Extractor.Client client) {
        this.b = client;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setCompressedFile(File file) {
        this.f = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setContext(Context context) {
        this.a = context;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setForceVerification(boolean z) {
        this.e = z;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setSpecifiedDir(File file) {
        this.g = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final void start() {
        if (this.a == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        if (EnvInfo.getContext() == null) {
            EnvInfo.b(this.a);
        }
        File file = this.f;
        if (file == null || !file.exists()) {
            StringBuilder sb = new StringBuilder("error compressed lib:");
            File file2 = this.f;
            sb.append(file2 != null ? file2.getAbsolutePath() : "null");
            Log.e("Setup.extract", sb.toString());
            ErrorCode.INVALID_COMPRESSED_LIB.report();
        }
        if (this.g == null) {
            File file3 = new File(PathUtils.a(this.a), PathUtils.generateName(this.f));
            this.g = file3;
            com.uc.webview.base.io.h.a(file3);
        }
        j jVar = new j(this);
        jVar.b = new i(this);
        jVar.d = this.d;
        jVar.a(0L);
    }

    public final void a() {
        if (com.uc.webview.internal.h.b()) {
            return;
        }
        Log.d("Setup.extract", "doU4Verification start");
        Context context = this.a;
        File file = this.f;
        v0 v0Var = new v0(1, EnvInfo.h());
        Context applicationContext = context.getApplicationContext();
        v0Var.c = applicationContext;
        v0Var.e = file;
        if (applicationContext == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        v0Var.a();
        d1.a.a(new s0(v0Var), GlobalSettings.getIntValue(188));
        Log.d("Setup.extract", "doU4Verification success");
    }
}
