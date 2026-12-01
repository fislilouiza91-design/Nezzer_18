package x51;

import android.content.ContextWrapper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f72828a;

    public d(ContextWrapper contextWrapper) {
        this.f72828a = null;
        this.f72828a = new b(contextWrapper);
    }

    public static String b(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817228729")) {
            return (String) iSurgeon.surgeon$dispatch("1817228729", new Object[]{str, Integer.valueOf(i12)});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str + BaseParamBuilder.DIVIDER + i12;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666614248")) {
            iSurgeon.surgeon$dispatch("-1666614248", new Object[]{this});
            return;
        }
        b bVar = this.f72828a;
        if (bVar != null) {
            try {
                bVar.a();
            } catch (Exception e12) {
                j(e12);
            }
        }
    }

    public final String c(int i12, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1933526057") ? (String) iSurgeon.surgeon$dispatch("-1933526057", new Object[]{this, str, str2, Integer.valueOf(i12)}) : e(str, b(i12, str2));
    }

    public final String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524203149") ? (String) iSurgeon.surgeon$dispatch("524203149", new Object[]{this, str, 100}) : f(b(100, str));
    }

    public final String e(String str, String str2) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872013190")) {
            return (String) iSurgeon.surgeon$dispatch("872013190", new Object[]{this, str, str2});
        }
        b bVar = this.f72828a;
        if (bVar == null || str2 == null) {
            return null;
        }
        try {
            b.C1058b c1058bC = bVar.c(str, str2);
            if (c1058bC != null) {
                return new String(c1058bC.c(), "UTF-8");
            }
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public final String f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434178544")) {
            return (String) iSurgeon.surgeon$dispatch("-434178544", new Object[]{this, str});
        }
        b bVar = this.f72828a;
        if (bVar == null || str == null) {
            return null;
        }
        try {
            b.C1058b c1058bB = bVar.b(str);
            if (c1058bB != null) {
                return new String(c1058bB.c(), "UTF-8");
            }
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public final byte[] g(int i12, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "244883623") ? (byte[]) iSurgeon.surgeon$dispatch("244883623", new Object[]{this, str, str2, Integer.valueOf(i12)}) : h(str, b(i12, str2));
    }

    public final byte[] h(String str, String str2) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531890896")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1531890896", new Object[]{this, str, str2});
        }
        b bVar = this.f72828a;
        if (bVar != null && str2 != null) {
            try {
                b.C1058b c1058bC = bVar.c(str, str2);
                if (c1058bC != null) {
                    return c1058bC.c();
                }
            } catch (Exception e12) {
                j(e12);
            }
        }
        return null;
    }

    public final c i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1601291587") ? (c) iSurgeon.surgeon$dispatch("-1601291587", new Object[]{this}) : this.f72828a.d();
    }

    public final void j(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1419272259")) {
            iSurgeon.surgeon$dispatch("1419272259", new Object[]{this, exc});
        } else {
            l.c("CacheManager", exc.toString(), new Object[0]);
        }
    }

    public final void k(int i12, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22469544")) {
            iSurgeon.surgeon$dispatch("-22469544", new Object[]{this, str, str2, str3, Integer.valueOf(i12)});
            return;
        }
        b bVar = this.f72828a;
        if (bVar == null || str2 == null || str3 == null) {
            return;
        }
        try {
            bVar.e(str, b(i12, str2), str3.getBytes("UTF-8"));
        } catch (Exception e12) {
            j(e12);
        }
    }

    public final void l(int i12, String str, byte[] bArr, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904320763")) {
            iSurgeon.surgeon$dispatch("904320763", new Object[]{this, str, str2, bArr, Integer.valueOf(i12)});
            return;
        }
        b bVar = this.f72828a;
        if (bVar == null || str2 == null || bArr == null) {
            return;
        }
        try {
            bVar.e(str, b(i12, str2), bArr);
        } catch (Exception e12) {
            j(e12);
        }
    }

    public final void m(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395334818")) {
            iSurgeon.surgeon$dispatch("1395334818", new Object[]{this, str, str2, 100});
        } else {
            p(b(100, str), str2);
        }
    }

    public final void n(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830558219")) {
            iSurgeon.surgeon$dispatch("830558219", new Object[]{this, str, str2, str3});
            return;
        }
        b bVar = this.f72828a;
        if (bVar == null || str2 == null || str3 == null) {
            return;
        }
        try {
            bVar.e(str, str2, str3.getBytes("UTF-8"));
        } catch (Exception e12) {
            j(e12);
        }
    }

    public final void o(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306265352")) {
            iSurgeon.surgeon$dispatch("306265352", new Object[]{this, "reuse", str, bArr});
            return;
        }
        b bVar = this.f72828a;
        if (bVar == null || str == null || bArr == null) {
            return;
        }
        try {
            bVar.e("reuse", str, bArr);
        } catch (Exception e12) {
            j(e12);
        }
    }

    public final void p(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894652799")) {
            iSurgeon.surgeon$dispatch("-1894652799", new Object[]{this, str, str2});
            return;
        }
        b bVar = this.f72828a;
        if (bVar == null || str == null || str2 == null) {
            return;
        }
        try {
            bVar.f(str, str2.getBytes("UTF-8"));
        } catch (Exception e12) {
            j(e12);
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127283828")) {
            iSurgeon.surgeon$dispatch("127283828", new Object[]{this, "DnsDispatcher_server_dns"});
            return;
        }
        try {
            this.f72828a.g();
        } catch (Exception e12) {
            j(e12);
        }
    }

    public final void r(int i12, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682033787")) {
            iSurgeon.surgeon$dispatch("-1682033787", new Object[]{this, str, str2, Integer.valueOf(i12)});
        } else {
            if (this.f72828a == null || str2 == null) {
                return;
            }
            s(str, b(i12, str2));
        }
    }

    public final void s(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993922754")) {
            iSurgeon.surgeon$dispatch("-1993922754", new Object[]{this, str, str2});
            return;
        }
        try {
            this.f72828a.h(str, str2);
        } catch (Exception e12) {
            j(e12);
        }
    }
}
