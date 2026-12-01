package nm;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final f b;
    public final Class<?> c;

    /* JADX INFO: renamed from: nm.a$a, reason: collision with other inner class name */
    public class RunnableC0168a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ IOException a;

        public RunnableC0168a(IOException iOException) {
            this.a = iOException;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "883671594")) {
                iSurgeon.surgeon$dispatch("883671594", new Object[]{this});
            } else {
                a.this.b.a(new d(-1, this.a.toString()));
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-923782869")) {
                iSurgeon.surgeon$dispatch("-923782869", new Object[]{this});
            } else {
                a.c(a.this, this.a);
            }
        }
    }

    public a(nm.b bVar) {
        this.b = bVar.a;
        this.c = bVar.b;
    }

    public static void c(a aVar, Object obj) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828867061")) {
            iSurgeon.surgeon$dispatch("1828867061", new Object[]{aVar, obj});
            return;
        }
        f fVar = aVar.b;
        if (obj == null || obj.toString().trim().equals(InitSecurityBridge.BLANK_STRING)) {
            fVar.a(new d(-1, InitSecurityBridge.BLANK_STRING));
            return;
        }
        try {
            String string = obj.toString();
            if (string.contains("OAuthAccessTokenException")) {
                fVar.a(new d(-107, "OAuthAccessTokenException"));
                return;
            }
            Class<?> cls = aVar.c;
            if (cls == null) {
                fVar.onSuccess(string);
                return;
            }
            Object object = JSON.parseObject(string, cls);
            if (object != null) {
                fVar.onSuccess(object);
            } else {
                fVar.a(new d(-2, InitSecurityBridge.BLANK_STRING));
            }
        } catch (Exception e) {
            tm.b.c("CommonJsonCallback", e);
            fVar.a(new d(-3, e.getMessage()));
            e.printStackTrace();
        }
    }

    public final void a(okhttp3.f fVar, IOException iOException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322740102")) {
            iSurgeon.surgeon$dispatch("1322740102", new Object[]{this, fVar, iOException});
        } else {
            this.a.post(new RunnableC0168a(iOException));
        }
    }

    public final void b(okhttp3.f fVar, d0 d0Var) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403014433")) {
            iSurgeon.surgeon$dispatch("403014433", new Object[]{this, fVar, d0Var});
        } else {
            this.a.post(new b(d0Var.h.r()));
        }
    }
}
