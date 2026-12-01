package ec;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.s;
import okhttp3.v;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static j f13146b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f13147a;

    public class a implements HostnameVerifier {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "976116616")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("976116616", new Object[]{this, str, sSLSession})).booleanValue();
            }
            return true;
        }
    }

    public j() {
        if (this.f13147a == null) {
            x.a aVar = new x.a();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.b(8000L, timeUnit);
            aVar.f(FelinCountDownView.MIN_MILL, timeUnit);
            aVar.f = false;
            aVar.d(new a());
            this.f13147a = new x(aVar);
        }
    }

    public static j a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905229775")) {
            return (j) iSurgeon.surgeon$dispatch("-1905229775", new Object[0]);
        }
        if (f13146b == null) {
            synchronized (j.class) {
                try {
                    if (f13146b == null) {
                        f13146b = new j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13146b;
    }

    public final f b(String str, ArrayList arrayList, HashMap map, g gVar) {
        ArrayList arrayList2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015497363")) {
            return (f) iSurgeon.surgeon$dispatch("-1015497363", new Object[]{this, str, arrayList, map, gVar});
        }
        w.a aVar = new w.a();
        aVar.a(w.g);
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList2 = aVar.c;
            if (!zHasNext) {
                break;
            }
            NameValuePair nameValuePair = (NameValuePair) it.next();
            String name = nameValuePair.getName();
            String value = nameValuePair.getValue();
            kotlin.jvm.internal.i.f(name, WVPluginManager.KEY_NAME);
            kotlin.jvm.internal.i.f(value, "value");
            w.c.c.getClass();
            c0.a.getClass();
            arrayList2.add(w.c.a.b(name, (String) null, c0.a.a(value, (v) null)));
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    String str2 = ((File) entry.getValue()).getName().endsWith(".mp4") ? "video/mp4;charset=UTF-8" : "image/jpeg;charset=UTF-8";
                    v.f.getClass();
                    v vVarB = v.a.b(str2);
                    File file = (File) entry.getValue();
                    c0.a.getClass();
                    kotlin.jvm.internal.i.f(file, "file");
                    z zVar = new z(file, vVarB);
                    String str3 = (String) entry.getKey();
                    w.c.c.getClass();
                    arrayList2.add(w.c.a.b("file", str3, zVar));
                }
            }
        }
        s.a aVar2 = new s.a();
        if (gVar != null) {
            for (String str4 : gVar.c()) {
                aVar2.g(str4, gVar.a(str4));
            }
        }
        s sVarD = aVar2.d();
        if (sVarD.a("User-Agent") == null) {
            s.a aVarE = sVarD.e();
            aVarE.a("User-Agent", "Android AliExpress/" + com.aliexpress.service.utils.a.k(com.aidc.immortal.a.f6247a));
            sVarD = aVarE.d();
        }
        y.a aVar3 = new y.a();
        aVar3.g(str);
        aVar3.d(sVarD);
        if (arrayList2.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        aVar3.e("POST", new w(aVar.a, aVar.b, wy1.d.w(arrayList2)));
        try {
            d0 d0VarExecute = this.f13147a.a(aVar3.b()).execute();
            f fVar = new f(1, d0VarExecute.e, 0, CodeInputView.EMPTY_TEXT);
            fVar.f13134i = d0VarExecute.g;
            if (d0VarExecute.h()) {
                fVar.f13133h = d0VarExecute.h.r();
                return fVar;
            }
            com.aliexpress.service.utils.l.c("HttpUploadEngine", "Server status Error==" + d0VarExecute.toString(), new Object[0]);
            return fVar;
        } catch (IOException e10) {
            com.aliexpress.service.utils.l.c("HttpUploadEngine", "Server IO Error==" + e10.toString(), new Object[0]);
            return new f(1, 0, -20001, CodeInputView.EMPTY_TEXT);
        }
    }
}
