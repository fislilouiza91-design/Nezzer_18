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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f49705a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public U4Engine.Extractor.Client f49706b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49707c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49708d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f49709e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f49710f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public File f49711g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public UCKnownException f49712h = null;

    public static void a(k kVar, UCKnownException uCKnownException) {
        U4Engine.Extractor.Client client;
        kVar.getClass();
        boolean z12 = uCKnownException == null;
        StringBuilder sbA = sf.g.a("doExtraction finish isSuccess:", ", exists:", z12);
        sbA.append(kVar.f49707c);
        sbA.append(", mClient:");
        sbA.append(kVar.f49706b);
        Log.d("Setup.extract", sbA.toString(), uCKnownException);
        if (kVar.f49707c || (client = kVar.f49706b) == null) {
            return;
        }
        if (!z12) {
            client.onFailed(uCKnownException);
        } else if (kVar.b()) {
            kVar.f49706b.onSuccess(kVar.f49711g);
        } else {
            kVar.f49706b.onFailed(kVar.f49712h);
        }
    }

    public final boolean b() {
        Method methodA;
        if (!this.f49709e) {
            return true;
        }
        try {
            U4Engine.Extractor.Client client = this.f49706b;
            if (client == null || (methodA = com.uc.webview.base.t.a(client.getClass(), "onVerification", File.class, File.class)) == null || methodA.getDeclaringClass().equals(U4Engine.Extractor.Client.class)) {
                Log.d("Setup.extract", "doU4Verification");
                a();
            } else {
                Log.d("Setup.extract", "doCustomVerification");
                if (!this.f49706b.onVerification(this.f49710f, this.f49711g)) {
                    ErrorCode.DECOMPRESS_CUSTOM_VERIFICATION_FAILED.report();
                }
            }
        } catch (UCKnownException e12) {
            this.f49712h = e12;
        } catch (Throwable th2) {
            this.f49712h = new UCKnownException(th2);
        }
        boolean z12 = this.f49712h == null;
        Log.d("Setup.extract", "doVerification ".concat(z12 ? "success" : "failed"));
        return z12;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setASync(boolean z12) {
        this.f49708d = z12;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setClient(U4Engine.Extractor.Client client) {
        this.f49706b = client;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setCompressedFile(File file) {
        this.f49710f = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setContext(Context context) {
        this.f49705a = context;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setForceVerification(boolean z12) {
        this.f49709e = z12;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final U4Engine.Extractor setSpecifiedDir(File file) {
        this.f49711g = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Extractor
    public final void start() {
        if (this.f49705a == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        if (EnvInfo.getContext() == null) {
            EnvInfo.b(this.f49705a);
        }
        File file = this.f49710f;
        if (file == null || !file.exists()) {
            StringBuilder sb2 = new StringBuilder("error compressed lib:");
            File file2 = this.f49710f;
            sb2.append(file2 != null ? file2.getAbsolutePath() : "null");
            Log.e("Setup.extract", sb2.toString());
            ErrorCode.INVALID_COMPRESSED_LIB.report();
        }
        if (this.f49711g == null) {
            File file3 = new File(PathUtils.a(this.f49705a), PathUtils.generateName(this.f49710f));
            this.f49711g = file3;
            com.uc.webview.base.io.h.a(file3);
        }
        j jVar = new j(this);
        jVar.f49253b = new i(this);
        jVar.f49255d = this.f49708d;
        jVar.a(0L);
    }

    public final void a() {
        if (com.uc.webview.internal.h.b()) {
            return;
        }
        Log.d("Setup.extract", "doU4Verification start");
        Context context = this.f49705a;
        File file = this.f49710f;
        v0 v0Var = new v0(1, EnvInfo.h());
        Context applicationContext = context.getApplicationContext();
        v0Var.f49789c = applicationContext;
        v0Var.f49791e = file;
        if (applicationContext == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        v0Var.a();
        d1.f49647a.a(new s0(v0Var), GlobalSettings.getIntValue(188));
        Log.d("Setup.extract", "doU4Verification success");
    }
}
