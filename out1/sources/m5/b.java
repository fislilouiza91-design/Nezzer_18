package m5;

import android.text.TextUtils;
import android.util.LruCache;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache<String, byte[]> f14662a = new LruCache<>(500);

    public static class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AHERuntimeContext f14663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f14665c;

        public a(AHERuntimeContext aHERuntimeContext, boolean z10) {
            this.f14663a = aHERuntimeContext;
            this.f14664b = z10;
        }

        public final byte[] a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "606061786") ? (byte[]) iSurgeon.surgeon$dispatch("606061786", new Object[]{this}) : this.f14665c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashMap map;
            String str;
            AHERuntimeContext aHERuntimeContext = this.f14663a;
            boolean z10 = this.f14664b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1883063952")) {
                iSurgeon.surgeon$dispatch("-1883063952", new Object[]{this});
                return;
            }
            try {
                AHETemplateItem aHETemplateItemK = aHERuntimeContext.k();
                b5.a.a("isMainTemplate:" + z10 + ":" + JSON.toJSONString(aHETemplateItemK) + " pack " + JSON.toJSONString(aHETemplateItemK.packageInfo));
                o5.h hVar = aHETemplateItemK.packageInfo;
                if (hVar != null && (map = hVar.f15034b) != null) {
                    if (z10) {
                        str = (String) map.get(AHETemplateItem.JS_FILE_NAME);
                    } else {
                        str = (String) map.get(aHETemplateItemK.name + "_" + aHETemplateItemK.version + "_index.js");
                    }
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    b5.a.a(str);
                    byte[] bArrF = p5.b.d().f(str, aHERuntimeContext);
                    this.f14665c = bArrF;
                    if (bArrF != null) {
                        b5.a.a("isMainTemplate:" + z10 + ": 设置对应模版的js信息" + str);
                        b.b().d(this.f14665c);
                    }
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    /* JADX INFO: renamed from: m5.b$b, reason: collision with other inner class name */
    public static class C0159b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14666a = new b();
    }

    public static b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "259023503") ? (b) iSurgeon.surgeon$dispatch("259023503", new Object[0]) : C0159b.f14666a;
    }

    public final byte[] a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812801197")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1812801197", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b().f14662a.get(str);
    }

    public final void c(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592982736")) {
            iSurgeon.surgeon$dispatch("-592982736", new Object[]{this, str, bArr});
        } else {
            if (TextUtils.isEmpty(str) || bArr == null) {
                return;
            }
            b().f14662a.put(str, bArr);
        }
    }

    public final void d(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730858318")) {
            iSurgeon.surgeon$dispatch("1730858318", new Object[]{this, null, bArr});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            c(InstrumentAPI.support(iSurgeon2, "-2112560060") ? (String) iSurgeon2.surgeon$dispatch("-2112560060", new Object[]{this, null}) : null, bArr);
        }
    }
}
