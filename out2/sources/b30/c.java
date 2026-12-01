package b30;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import t30.f;
import t30.i;
import t30.j;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final ThreadPoolExecutor b;

    public c(String str) {
        this.a = str;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        String strConcat = "PopFileHelperThread-".concat(str);
        i iVar = new i();
        iVar.a = new AtomicInteger(0);
        iVar.b = strConcat;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, timeUnit, linkedBlockingDeque, iVar);
        this.b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void a(c cVar) {
        synchronized (cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-262785247")) {
                iSurgeon.surgeon$dispatch("-262785247", new Object[]{cVar});
            } else {
                cVar.c(new JSONObject().toJSONString());
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933054316")) {
            iSurgeon.surgeon$dispatch("933054316", new Object[]{this});
        } else {
            this.b.execute(new androidx.profileinstaller.i(this, 1));
        }
    }

    public final synchronized void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691505739")) {
            iSurgeon.surgeon$dispatch("1691505739", new Object[]{this, str});
            return;
        }
        try {
            k.q(d(), str);
        } catch (Throwable th) {
            f.h("PopFileHelper.saveStringToFile.error.", th);
        }
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153750387")) {
            return (String) iSurgeon.surgeon$dispatch("-1153750387", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        sb.append(PopLayer.m().c().getFilesDir().getAbsolutePath());
        String str = File.separator;
        ah0.a.a(str, "global_houyi", str, sb);
        sb.append(this.a);
        return sb.toString();
    }

    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908402052")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("908402052", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2030364999")) {
            return (JSONObject) iSurgeon2.surgeon$dispatch("-2030364999", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject(new ConcurrentHashMap());
        try {
            String strF = k.f(d());
            if (!TextUtils.isEmpty(strF)) {
                try {
                    jSONObject.putAll(JSON.parseObject(strF));
                    return jSONObject;
                } catch (Throwable th) {
                    l30.d.a(strF);
                    f.e("pageLifeCycle", "PopFileHelper.doReadAndSetup.parseObject.");
                    j.b("PopFileHelper_doReadAndSetup_parseObject", th);
                }
            }
        } catch (Throwable th2) {
            f.h("PopFileHelper.doReadAndSetup.error.", th2);
        }
        return jSONObject;
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862915795")) {
            return (String) iSurgeon.surgeon$dispatch("-862915795", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-897263016")) {
            return (String) iSurgeon2.surgeon$dispatch("-897263016", new Object[]{this});
        }
        try {
            return k.f(d());
        } catch (Throwable th) {
            f.h("PopFileHelper.doReadStringAndSetup.error.", th);
            return "{}";
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101260010")) {
            iSurgeon.surgeon$dispatch("-2101260010", new Object[]{this, str});
        } else {
            this.b.execute(new b(this, str, 0));
        }
    }
}
