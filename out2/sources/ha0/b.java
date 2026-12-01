package ha0;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final l b;
    public final m c;
    public Looper d;
    public f e;
    public HashMap f;

    public b(String str) {
        l lVar = l.b;
        this.a = str;
        this.b = lVar;
        this.c = new m();
        UUID.randomUUID().toString().replace("-", InitSecurityBridge.BLANK_STRING).toLowerCase();
    }

    public final f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237439474") ? (f) iSurgeon.surgeon$dispatch("-237439474", new Object[]{this}) : this.e;
    }

    public final Handler b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245212746")) {
            return (Handler) iSurgeon.surgeon$dispatch("1245212746", new Object[]{this});
        }
        Looper looper = this.d;
        if (looper == null || !looper.getThread().isAlive()) {
            return null;
        }
        return new Handler(this.d);
    }

    public Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1295621960") ? (Map) iSurgeon.surgeon$dispatch("-1295621960", new Object[]{this}) : this.f;
    }

    public final l d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524159910") ? (l) iSurgeon.surgeon$dispatch("524159910", new Object[]{this}) : this.b;
    }

    public final m e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "923333446") ? (m) iSurgeon.surgeon$dispatch("923333446", new Object[]{this}) : this.c;
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "324585931") ? (String) iSurgeon.surgeon$dispatch("324585931", new Object[]{this}) : this.a;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547275373")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-547275373", new Object[]{this})).booleanValue();
        }
        return this.d != null;
    }

    public abstract boolean h(String str);

    public final void i(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215720542")) {
            iSurgeon.surgeon$dispatch("-215720542", new Object[]{this, fVar});
        } else {
            this.e = fVar;
        }
    }

    public final void j(Looper looper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862507646")) {
            iSurgeon.surgeon$dispatch("1862507646", new Object[]{this, looper});
        } else {
            this.d = looper;
        }
    }
}
