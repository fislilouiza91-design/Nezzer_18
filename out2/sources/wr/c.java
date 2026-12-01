package wr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.protodb.Config;
import com.taobao.android.protodb.Key;
import com.taobao.android.protodb.LSDB;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public LSDB b;

    public c(String str) {
        this.a = str;
        b();
    }

    @Override // wr.b
    public final boolean a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869210662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1869210662", new Object[]{this, str, str2})).booleanValue();
        }
        i.f(str, "key");
        i.f(str2, "value");
        b();
        LSDB lsdb = this.b;
        if (lsdb != null) {
            return lsdb.insertString(new Key(str), str2);
        }
        return false;
    }

    public final void b() {
        Object obj;
        String str = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-474432012")) {
            iSurgeon.surgeon$dispatch("-474432012", new Object[]{this});
            return;
        }
        if (this.b == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Config config = new Config();
            config.walSize = 20971520;
            try {
                this.b = LSDB.open(str, config);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.utils.d.l("initLSDB failed " + th2);
            }
            StringBuilder sbA = androidx.appcompat.view.a.a("initLSDB cost ", str, ": ");
            sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
            com.aliexpress.adc.utils.d.c("initLSDB", sbA.toString());
        }
    }

    @Override // wr.b
    @Nullable
    public final String read(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588151335")) {
            return (String) iSurgeon.surgeon$dispatch("-1588151335", new Object[]{this, str, null});
        }
        i.f(str, "key");
        b();
        LSDB lsdb = this.b;
        if (lsdb != null) {
            return lsdb.getString(new Key(str));
        }
        return null;
    }
}
