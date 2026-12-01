package za0;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.j0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.env.RuntimeManager$1;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static volatile boolean c = false;
    public BaseInitApplication a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public static class a {
        public static final k a = new k();
    }

    public static k c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2034404492") ? (k) iSurgeon.surgeon$dispatch("-2034404492", new Object[0]) : a.a;
    }

    public static <T extends c> T d(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526706501")) {
            return (T) iSurgeon.surgeon$dispatch("1526706501", new Object[]{cls});
        }
        if (!c) {
            throw new RuntimeException("please call init first!!!!");
        }
        if (cls != c.class) {
            return (T) c().b.get(cls);
        }
        throw new RuntimeException("clz should be extended from IEnvProvider");
    }

    public final Application a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "252613839") ? (Application) iSurgeon.surgeon$dispatch("252613839", new Object[]{this}) : this.a;
    }

    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784192583") ? (Context) iSurgeon.surgeon$dispatch("-1784192583", new Object[]{this}) : this.a.getApplicationContext();
    }

    public final void e(BaseInitApplication baseInitApplication, c... cVarArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465040387")) {
            iSurgeon.surgeon$dispatch("1465040387", new Object[]{this, baseInitApplication, cVarArr});
            return;
        }
        if (c) {
            return;
        }
        this.a = baseInitApplication;
        c = true;
        this.b.clear();
        BaseInitApplication baseInitApplication2 = this.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1895505357")) {
            iSurgeon2.surgeon$dispatch("1895505357", new Object[]{this, baseInitApplication2});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1990171292")) {
                iSurgeon3.surgeon$dispatch("1990171292", new Object[]{this, baseInitApplication2});
            } else {
                j0.i.f.a(new RuntimeManager$1());
                f(new j());
            }
        }
        if (cVarArr.length > 0) {
            for (c cVar : cVarArr) {
                f(cVar);
            }
        }
    }

    public final void f(c cVar) {
        Class<?>[] interfaces;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633646854")) {
            iSurgeon.surgeon$dispatch("-1633646854", new Object[]{this, cVar});
        } else {
            if (cVar == null || (interfaces = cVar.getClass().getInterfaces()) == null || interfaces.length <= 0) {
                return;
            }
            this.b.put(interfaces[0], cVar);
        }
    }
}
