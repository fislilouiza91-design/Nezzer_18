package pc;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f15296c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w51.a f15297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f15298b;

    public static void b(w51.a.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1631543854")) {
            iSurgeon.surgeon$dispatch("1631543854", new Object[]{dVar});
            return;
        }
        try {
            dVar.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static a d(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076902278")) {
            return (a) iSurgeon.surgeon$dispatch("1076902278", new Object[]{aEApp});
        }
        if (f15296c == null) {
            synchronized (a.class) {
                try {
                    if (f15296c == null) {
                        a aVar = new a();
                        aVar.f15298b = aEApp.getApplicationContext();
                        aVar.e();
                        f15296c = aVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15296c;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129085495")) {
            iSurgeon.surgeon$dispatch("1129085495", new Object[]{this});
            return;
        }
        w51.a aVar = this.f15297a;
        if (aVar == null) {
            return;
        }
        try {
            aVar.r();
        } catch (Exception unused) {
        } finally {
            e();
        }
    }

    public final String c(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087039382")) {
            return (String) iSurgeon.surgeon$dispatch("1087039382", new Object[]{this, gdmOceanNetScene});
        }
        if (this.f15297a != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            try {
                w51.a.d dVarA = this.f15297a.A(InstrumentAPI.support(iSurgeon2, "595680499") ? (String) iSurgeon2.surgeon$dispatch("595680499", new Object[]{gdmOceanNetScene}) : CodeInputView.EMPTY_TEXT);
                try {
                    if (dVarA != null) {
                        try {
                            if (System.currentTimeMillis() > Long.parseLong(dVarA.getString(0))) {
                                b(dVarA);
                                return null;
                            }
                            String string = dVarA.getString(1);
                            b(dVarA);
                            return string;
                        } catch (Exception e10) {
                            e10.toString();
                            b(dVarA);
                            return null;
                        }
                    }
                } catch (Throwable unused) {
                    b(dVarA);
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058664362")) {
            iSurgeon.surgeon$dispatch("-2058664362", new Object[]{this});
        } else {
            try {
                this.f15297a = w51.a.C(new File(this.f15298b.getCacheDir(), "diskCache"), 20161209, 2, 10485760L);
            } catch (IOException unused) {
            }
        }
    }

    public final void f(GdmOceanNetScene gdmOceanNetScene, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690270395")) {
            iSurgeon.surgeon$dispatch("690270395", new Object[]{this, gdmOceanNetScene, str});
            return;
        }
        if (this.f15297a == null) {
            return;
        }
        long cacheTTL = gdmOceanNetScene.getCacheTTL() + System.currentTimeMillis();
        try {
            w51.a aVar = this.f15297a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            w51.a.b bVarZ = aVar.z(InstrumentAPI.support(iSurgeon2, "595680499") ? (String) iSurgeon2.surgeon$dispatch("595680499", new Object[]{gdmOceanNetScene}) : CodeInputView.EMPTY_TEXT);
            if (bVarZ == null) {
                return;
            }
            bVarZ.d(0, String.valueOf(cacheTTL));
            bVarZ.d(1, str);
            bVarZ.b();
        } catch (Exception unused) {
        }
    }
}
