package tj;

import androidx.credentials.d1;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoSpanStatus;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Map<String, String> a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "277538330") ? (Map) iSurgeon.surgeon$dispatch("277538330", new Object[]{this, str}) : d1.c("result", str);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-16535913")) {
            iSurgeon.surgeon$dispatch("-16535913", new Object[]{this});
        } else {
            p.b("getPage()", "gp2TokenGetResult", a(FalcoSpanStatus.CANCEL));
        }
    }

    public final void c(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "401487034")) {
            iSurgeon.surgeon$dispatch("401487034", new Object[]{this, Integer.valueOf(i12), str});
            return;
        }
        Map<String, String> mapA = a("error");
        kotlin.text.c.a(10);
        String string = Integer.toString(i12, 10);
        kotlin.jvm.internal.i.e(string, "toString(this, checkRadix(radix))");
        mapA.put("error_code", string);
        if (str != null) {
            mapA.put("error_msg", str);
        }
        p.b("getPage()", "gp2TokenGetResult", mapA);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323436856")) {
            iSurgeon.surgeon$dispatch("1323436856", new Object[]{this});
        } else {
            p.b("getPage()", "gp2TokenGetResult", a("ok"));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410192190")) {
            iSurgeon.surgeon$dispatch("-410192190", new Object[]{this});
        } else {
            p.b("getPage()", "gp2IPayTokenGetResult", a("error"));
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347004681")) {
            iSurgeon.surgeon$dispatch("1347004681", new Object[]{this});
        } else {
            p.b("getPage()", "gp2IPayTokenGetResult", a("ok"));
        }
    }
}
