package b30;

import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import java.io.File;
import t30.f;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile JSONObject a;
    public volatile boolean b = false;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132688044")) {
            iSurgeon.surgeon$dispatch("2132688044", new Object[]{this});
            return;
        }
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                k.p(new a5.c(this, 1));
            } else {
                i();
            }
        } catch (Throwable th) {
            f.h("PopFileHelper.readAndSetup.error.", th);
        }
    }

    public final synchronized void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090526132")) {
            iSurgeon.surgeon$dispatch("2090526132", new Object[]{this});
        } else {
            this.a.clear();
            j();
        }
    }

    public abstract String f();

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841113899")) {
            return (String) iSurgeon.surgeon$dispatch("-1841113899", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        sb.append(PopLayer.m().c().getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("global_houyi");
        sb.append(str);
        sb.append(f());
        return sb.toString();
    }

    public final JSONObject h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715428933")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("715428933", new Object[]{this});
        }
        if (this.a == null) {
            this.a = new JSONObject();
        }
        return this.a;
    }

    public final synchronized void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690465066")) {
            iSurgeon.surgeon$dispatch("-1690465066", new Object[]{this});
            return;
        }
        try {
            String strF = k.f(g());
            if (!TextUtils.isEmpty(strF)) {
                this.a = JSON.parseObject(strF);
            }
            if (this.a == null) {
                this.a = new JSONObject();
            }
            this.b = true;
        } catch (Throwable th) {
            f.h("PopFileHelper.readFile.error.", th);
        }
    }

    public final synchronized void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019217044")) {
            iSurgeon.surgeon$dispatch("2019217044", new Object[]{this});
            return;
        }
        try {
            k.p(new a5.b(this, 2));
        } catch (Throwable th) {
            f.h("PopFileHelper.readAndSetup.error.", th);
        }
    }
}
