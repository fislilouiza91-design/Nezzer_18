package anet.channel.strategy;

import android.content.Context;
import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import anet.channel.SessionCenter;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements f, r3.g.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4060a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StrategyInfoHolder f4061b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4062c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet<g> f4063d = new CopyOnWriteArraySet<>();

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4064a;

        public a(String str) {
            this.f4064a = str;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        public final void run() {
            char c10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1229592430")) {
                iSurgeon.surgeon$dispatch("1229592430", new Object[]{this});
                return;
            }
            p pVar = p.this;
            if (pVar.t()) {
                return;
            }
            HashSet hashSet = new HashSet();
            StringBuilder sb2 = new StringBuilder("onDomainVersionUpdate");
            try {
                JSONObject jSONObject = new JSONObject(this.f4064a);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                        try {
                            long j10 = Long.parseLong(string);
                            if (sb2.length() > 0) {
                                sb2.append("; ");
                            }
                            if (j10 > 0) {
                                c10 = 1;
                                try {
                                    Long lU = pVar.u(next);
                                    if (lU == null || lU.longValue() <= 0 || lU.equals(Long.valueOf(j10))) {
                                        sb2.append("host:");
                                        sb2.append(next);
                                        sb2.append(", version has match");
                                    } else {
                                        hashSet.add(next);
                                        sb2.append("host:");
                                        sb2.append(next);
                                        sb2.append(",orangeVersion:");
                                        sb2.append(string);
                                        sb2.append(",strategyVersion:");
                                        sb2.append(lU);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        ALog.d("awcn.StrategyCenter", "onDomainVersionUpdate error!", null, th, new Object[0]);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        ALog.d("awcn.StrategyCenter", "onDomainVersionUpdate error!", null, th, new Object[0]);
                                        String string2 = sb2.toString();
                                        Object[] objArr = new Object[2];
                                        objArr[0] = "needUpdateHost";
                                        objArr[c10] = hashSet;
                                        ALog.f("awcn.StrategyCenter", string2, null, objArr);
                                        if (hashSet.isEmpty()) {
                                        }
                                        pVar.f4061b.c().sendAmdcRequest(hashSet, null, "orange");
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c10 = 1;
                        }
                    }
                }
                c10 = 1;
            } catch (Throwable th5) {
                th = th5;
                c10 = 1;
            }
            String string3 = sb2.toString();
            Object[] objArr2 = new Object[2];
            objArr2[0] = "needUpdateHost";
            objArr2[c10] = hashSet;
            ALog.f("awcn.StrategyCenter", string3, null, objArr2);
            if (hashSet.isEmpty()) {
                pVar.f4061b.c().sendAmdcRequest(hashSet, null, "orange");
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-577862033")) {
                iSurgeon.surgeon$dispatch("-577862033", new Object[]{this});
                return;
            }
            p pVar = p.this;
            if (pVar.t()) {
                return;
            }
            pVar.f4061b.j();
        }
    }

    public static class c implements e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4067a;

        public c(String str) {
            this.f4067a = str;
        }

        @Override // anet.channel.strategy.e
        public final boolean a(d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1648713428")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1648713428", new Object[]{this, dVar})).booleanValue();
            }
            String str = dVar.getProtocol().protocol;
            if ("quic".equals(str) || "quicplain".equals(str)) {
                ALog.f("awcn.StrategyCenter", "gquic strategy disabled", null, "strategy", dVar);
                return false;
            }
            boolean zQ0 = anet.channel.b.q0();
            String str2 = this.f4067a;
            boolean z10 = zQ0 || anet.channel.b.p0(str2);
            boolean zF = k3.a.f(str2);
            if ((z10 && zF) || (!"http3".equals(str) && !"http3plain".equals(str) && !"http3_1rtt".equals(str))) {
                return true;
            }
            ALog.f("awcn.StrategyCenter", "http3 strategy disabled", null, "globalHttp3Enable", Boolean.valueOf(z10), "isHttp3HostEnable", Boolean.valueOf(zF), "strategy", dVar);
            return false;
        }
    }

    @Override // anet.channel.strategy.f
    public final String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859349507")) {
            return (String) iSurgeon.surgeon$dispatch("1859349507", new Object[]{this, str});
        }
        if (t()) {
            return null;
        }
        return this.f4061b.f4000b.getUnitByHost(str);
    }

    @Override // anet.channel.strategy.f
    public final String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331126289")) {
            return (String) iSurgeon.surgeon$dispatch("-1331126289", new Object[]{this, str});
        }
        if (t() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f4061b.c().getCnameByHost(str);
    }

    @Override // anet.channel.strategy.f
    public final void c(SessionCenter.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625550464")) {
            iSurgeon.surgeon$dispatch("625550464", new Object[]{this, eVar});
            return;
        }
        CopyOnWriteArraySet<g> copyOnWriteArraySet = this.f4063d;
        ALog.e("awcn.StrategyCenter", "unregisterListener", null, "listener", copyOnWriteArraySet);
        copyOnWriteArraySet.remove(eVar);
    }

    @Override // anet.channel.strategy.f
    public final void d(Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757797700")) {
            iSurgeon.surgeon$dispatch("1757797700", new Object[]{this, set});
        } else {
            if (t() || set == null) {
                return;
            }
            ALog.f("awcn.StrategyCenter", "force refresh strategy", null, "hosts", set);
            this.f4061b.c().sendAmdcRequest(set);
        }
    }

    @Override // anet.channel.strategy.f
    public final List<d> e(String str, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-288869503") ? (List) iSurgeon.surgeon$dispatch("-288869503", new Object[]{this, str, eVar}) : p(str, false, eVar);
    }

    @Override // anet.channel.strategy.f
    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568598821")) {
            iSurgeon.surgeon$dispatch("568598821", new Object[]{this, str});
        } else {
            if (t() || TextUtils.isEmpty(str)) {
                return;
            }
            ALog.f("awcn.StrategyCenter", "force refresh strategy", null, "host", str);
            this.f4061b.c().sendAmdcRequest(str, true);
        }
    }

    @Override // anet.channel.strategy.f
    @Deprecated
    public final String g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575663332") ? (String) iSurgeon.surgeon$dispatch("1575663332", new Object[]{this, str}) : i(str, null);
    }

    @Override // anet.channel.strategy.f
    public final List<d> h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003804451") ? (List) iSurgeon.surgeon$dispatch("1003804451", new Object[]{this, str}) : e(str, new c(str));
    }

    @Override // anet.channel.strategy.f
    public final String i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989242534")) {
            return (String) iSurgeon.surgeon$dispatch("-1989242534", new Object[]{this, str, str2});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!t()) {
            String safeAislesByHost = this.f4061b.f4000b.getSafeAislesByHost(str);
            if (safeAislesByHost != null || TextUtils.isEmpty(str2)) {
                str2 = safeAislesByHost;
            }
            if (str2 == null && (str2 = m.a().b(str)) == null) {
                str2 = "https";
            }
            if (!"http".equals(str2) || !r3.c.a().equals(str)) {
                ALog.c("awcn.StrategyCenter", "getSchemeByHost", null, "host", str, "scheme", str2);
                return str2;
            }
        } else if (str2 != null) {
            return str2;
        }
        return "https";
    }

    @Override // anet.channel.strategy.f
    public final synchronized void initialize(Context context) {
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "757097946")) {
                iSurgeon.surgeon$dispatch("757097946", new Object[]{this, context});
                return;
            }
            if (this.f4060a || context == null) {
                return;
            }
            try {
                ALog.f("awcn.StrategyCenter", "StrategyCenter initialize started.", null, new Object[0]);
                anet.channel.g.s(context.getApplicationContext());
                anet.channel.b.t(context);
                NetworkStatusHelper.h(context);
                r3.a.h(context);
                r.g(context);
                r3.g.f().b(this);
                this.f4061b = StrategyInfoHolder.h();
                this.f4060a = true;
                ALog.f("awcn.StrategyCenter", "StrategyCenter initialize finished.", null, new Object[0]);
            } catch (Exception e10) {
                ALog.d("awcn.StrategyCenter", "StrategyCenter initialize failed.", null, e10, new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // anet.channel.strategy.f
    public final void j(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338105127")) {
            iSurgeon.surgeon$dispatch("338105127", new Object[]{this, gVar});
            return;
        }
        CopyOnWriteArraySet<g> copyOnWriteArraySet = this.f4063d;
        ALog.e("awcn.StrategyCenter", "registerListener", null, "listener", copyOnWriteArraySet);
        if (gVar != null) {
            copyOnWriteArraySet.add(gVar);
        }
    }

    @Override // anet.channel.strategy.f
    public final synchronized void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155205933")) {
            iSurgeon.surgeon$dispatch("-155205933", new Object[]{this});
            return;
        }
        r.b();
        r3.g.f().m();
        StrategyInfoHolder strategyInfoHolder = this.f4061b;
        if (strategyInfoHolder != null) {
            strategyInfoHolder.b();
            this.f4061b = StrategyInfoHolder.h();
        }
        k.d().a();
    }

    @Override // anet.channel.strategy.f
    public final List<d> l(String str, e eVar) {
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671425306")) {
            return (List) iSurgeon.surgeon$dispatch("671425306", new Object[]{this, str2, eVar});
        }
        if (TextUtils.isEmpty(str2) || t()) {
            return Collections.EMPTY_LIST;
        }
        String cnameByHost = this.f4061b.c().getCnameByHost(str2);
        if (!TextUtils.isEmpty(cnameByHost)) {
            str2 = cnameByHost;
        }
        List listQueryByHostWithoutBan = this.f4061b.c().queryByHostWithoutBan(str2);
        if (listQueryByHostWithoutBan.isEmpty()) {
            ALog.f("awcn.StrategyCenter", "getConnStrategyListWithoutBanByHost currStrategyTable is empty", null, "host", str2);
            listQueryByHostWithoutBan = this.f4061b.f4001c.e(str2);
        }
        if (listQueryByHostWithoutBan.isEmpty()) {
            ALog.f("getConnStrategyListWithoutBanByHost localDnsStrategyTable is empty", null, "host", str2, "result", listQueryByHostWithoutBan);
            return listQueryByHostWithoutBan;
        }
        ListIterator<d> listIterator = listQueryByHostWithoutBan.listIterator();
        while (listIterator.hasNext()) {
            d next = listIterator.next();
            if (eVar != null && !eVar.a(next)) {
                listIterator.remove();
                ALog.f("awcn.StrategyCenter", "strategy filter removed", null, "host", str2, "strategy", next, "filter", eVar.toString());
            }
        }
        ALog.f("getConnStrategyListWithoutBanByHost", null, "host", str2, "result", listQueryByHostWithoutBan);
        return listQueryByHostWithoutBan;
    }

    @Override // anet.channel.strategy.f
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513206044")) {
            return (String) iSurgeon.surgeon$dispatch("1513206044", new Object[]{this});
        }
        return t() ? CodeInputView.EMPTY_TEXT : this.f4061b.c().clientIp;
    }

    @Override // anet.channel.strategy.f
    public final void n(String str, d dVar, anet.channel.strategy.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524318699")) {
            iSurgeon.surgeon$dispatch("1524318699", new Object[]{this, str, dVar, bVar});
            return;
        }
        if (t() || dVar == null || !(dVar instanceof IPConnStrategy)) {
            return;
        }
        IPConnStrategy iPConnStrategy = (IPConnStrategy) dVar;
        if (iPConnStrategy.ipSource == 1) {
            this.f4061b.f4001c.c(str, dVar, bVar);
        } else if (iPConnStrategy.ipSource == 0) {
            this.f4061b.c().notifyConnEvent(str, dVar, bVar);
        }
    }

    @Override // anet.channel.strategy.f
    public final List o(int i10, String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348889447")) {
            return (List) iSurgeon.surgeon$dispatch("-348889447", new Object[]{this, str, Boolean.valueOf(z10), Integer.valueOf(i10)});
        }
        List listG = this.f4061b.f4001c.g(i10, str, z10);
        if (!listG.isEmpty()) {
            ListIterator listIterator = listG.listIterator();
            while (listIterator.hasNext()) {
                if (!new c(str).a((d) listIterator.next())) {
                    listIterator.remove();
                }
            }
        }
        return listG;
    }

    @Override // r3.g.a
    public void onEvent(r3.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339145016")) {
            iSurgeon.surgeon$dispatch("339145016", new Object[]{this, eVar});
            return;
        }
        if (eVar.f15601a != 1 || this.f4061b == null) {
            return;
        }
        ALog.f("awcn.StrategyCenter", "receive amdc DNSSUCCESS event", null, new Object[0]);
        q.g gVarA = q.a(eVar.f15602b);
        if (gVarA == null) {
            return;
        }
        this.f4061b.k(gVarA);
        q();
        Iterator<g> it = this.f4063d.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(gVarA);
            } catch (Exception e10) {
                ALog.d("awcn.StrategyCenter", "onStrategyUpdated failed", null, e10, new Object[0]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x0142  */
    /* JADX WARN: Code duplicated, block: B:54:0x015e  */
    @Override // anet.channel.strategy.f
    public final List<d> p(String str, boolean z10, e eVar) {
        String cnameByHost;
        Object obj;
        char c10;
        boolean z11;
        ListIterator<d> listIterator;
        d next;
        int i10 = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389446797")) {
            return (List) iSurgeon.surgeon$dispatch("389446797", new Object[]{this, str, Boolean.valueOf(z10), eVar});
        }
        if (TextUtils.isEmpty(str) || t()) {
            return Collections.EMPTY_LIST;
        }
        if (z10) {
            cnameByHost = str;
        } else {
            cnameByHost = this.f4061b.c().getCnameByHost(str);
            if (TextUtils.isEmpty(cnameByHost)) {
                cnameByHost = str;
            }
        }
        List listQueryByHost = this.f4061b.c().queryByHost(cnameByHost);
        if (listQueryByHost.isEmpty()) {
            ALog.f("awcn.StrategyCenter", "getConnStrategyListByHost currStrategyTable is empty", null, "host", cnameByHost, "uniqueId", this.f4061b.d());
            listQueryByHost = this.f4061b.f4001c.e(cnameByHost);
        }
        if (listQueryByHost.isEmpty()) {
            ALog.f("getConnStrategyListByHost localDnsStrategyTable is empty", null, "host", cnameByHost, "result", listQueryByHost, "uniqueId", this.f4061b.d());
            return listQueryByHost;
        }
        if (anet.channel.b.E0()) {
            if (anet.channel.b.C0()) {
                obj = "host";
                c10 = 5;
                if (this.f4061b.c().isHostInIpv6BlackList(cnameByHost, anet.channel.b.h())) {
                }
                listIterator = listQueryByHost.listIterator();
                while (listIterator.hasNext()) {
                    next = listIterator.next();
                    if (eVar != null || eVar.a(next)) {
                        if (!z11 && s3.b.d(next.getIp())) {
                            Object[] objArr = new Object[i10];
                            objArr[0] = obj;
                            objArr[1] = cnameByHost;
                            objArr[2] = "strategy";
                            objArr[3] = next;
                            ALog.f("awcn.StrategyCenter", "ipv6 strategy disabled", null, objArr);
                            listIterator.remove();
                        } else if (("http3".equals(next.getProtocol().protocol) || "http3plain".equals(next.getProtocol().protocol) || "http3_1rtt".equals(next.getProtocol().protocol)) && anet.channel.b.o0(cnameByHost)) {
                            ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                            listIterator.remove();
                        }
                        i10 = 4;
                    } else {
                        listIterator.remove();
                        String string = eVar.toString();
                        Object[] objArr2 = new Object[6];
                        objArr2[0] = obj;
                        objArr2[1] = cnameByHost;
                        objArr2[2] = "strategy";
                        objArr2[3] = next;
                        objArr2[i10] = "filter";
                        objArr2[c10] = string;
                        ALog.f("awcn.StrategyCenter", "strategy filter removed", null, objArr2);
                    }
                    i10 = 4;
                }
                String strD = this.f4061b.d();
                Object[] objArr3 = new Object[6];
                objArr3[0] = obj;
                objArr3[1] = cnameByHost;
                objArr3[2] = "result";
                objArr3[3] = listQueryByHost;
                objArr3[4] = "uniqueId";
                objArr3[c10] = strD;
                ALog.f("awcn.StrategyCenter", "getConnStrategyListByHost", null, objArr3);
                return listQueryByHost;
            }
            obj = "host";
            c10 = 5;
            z11 = false;
            listIterator = listQueryByHost.listIterator();
            while (listIterator.hasNext()) {
                next = listIterator.next();
                if (eVar != null) {
                    if (!z11) {
                    }
                    if ("http3".equals(next.getProtocol().protocol)) {
                        ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                        listIterator.remove();
                    } else {
                        ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                        listIterator.remove();
                    }
                } else {
                    if (!z11) {
                    }
                    if ("http3".equals(next.getProtocol().protocol)) {
                        ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                        listIterator.remove();
                    } else {
                        ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                        listIterator.remove();
                    }
                }
                i10 = 4;
            }
            String strD2 = this.f4061b.d();
            Object[] objArr4 = new Object[6];
            objArr4[0] = obj;
            objArr4[1] = cnameByHost;
            objArr4[2] = "result";
            objArr4[3] = listQueryByHost;
            objArr4[4] = "uniqueId";
            objArr4[c10] = strD2;
            ALog.f("awcn.StrategyCenter", "getConnStrategyListByHost", null, objArr4);
            return listQueryByHost;
        }
        obj = "host";
        c10 = 5;
        z11 = true;
        listIterator = listQueryByHost.listIterator();
        while (listIterator.hasNext()) {
            next = listIterator.next();
            if (eVar != null) {
                if (!z11) {
                }
                if ("http3".equals(next.getProtocol().protocol)) {
                    ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                    listIterator.remove();
                } else {
                    ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                    listIterator.remove();
                }
            } else {
                if (!z11) {
                }
                if ("http3".equals(next.getProtocol().protocol)) {
                    ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                    listIterator.remove();
                } else {
                    ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, obj, cnameByHost);
                    listIterator.remove();
                }
            }
            i10 = 4;
        }
        String strD3 = this.f4061b.d();
        Object[] objArr5 = new Object[6];
        objArr5[0] = obj;
        objArr5[1] = cnameByHost;
        objArr5[2] = "result";
        objArr5[3] = listQueryByHost;
        objArr5[4] = "uniqueId";
        objArr5[c10] = strD3;
        ALog.f("awcn.StrategyCenter", "getConnStrategyListByHost", null, objArr5);
        return listQueryByHost;
    }

    @Override // anet.channel.strategy.f
    public final synchronized void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854880599")) {
            iSurgeon.surgeon$dispatch("854880599", new Object[]{this});
            return;
        }
        ALog.f("awcn.StrategyCenter", "saveData", null, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f4062c > WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            this.f4062c = jCurrentTimeMillis;
            s3.a.b(500L, new b());
        }
    }

    @Override // anet.channel.strategy.f
    public final List<d> r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070391255")) {
            return (List) iSurgeon.surgeon$dispatch("-2070391255", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || t()) {
            return Collections.EMPTY_LIST;
        }
        String cnameByHost = this.f4061b.c().getCnameByHost(str);
        if (!TextUtils.isEmpty(cnameByHost)) {
            str = cnameByHost;
        }
        List<d> listQueryByHost = this.f4061b.c().queryByHost(str);
        if (listQueryByHost.isEmpty()) {
            listQueryByHost = this.f4061b.f4001c.h(str);
        }
        ListIterator<d> listIterator = listQueryByHost.listIterator();
        while (listIterator.hasNext()) {
            if (!new c(str).a(listIterator.next())) {
                listIterator.remove();
            }
        }
        return listQueryByHost;
    }

    @Override // anet.channel.strategy.f
    public final List s(String str, k3.a.C0146a c0146a) {
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308077731")) {
            return (List) iSurgeon.surgeon$dispatch("308077731", new Object[]{this, str2, c0146a});
        }
        if (TextUtils.isEmpty(str2) || t()) {
            return Collections.EMPTY_LIST;
        }
        String cnameByHost = this.f4061b.c().getCnameByHost(str2);
        if (!TextUtils.isEmpty(cnameByHost)) {
            str2 = cnameByHost;
        }
        List listD = this.f4061b.f4001c.d(str2);
        ListIterator listIterator = listD.listIterator();
        while (listIterator.hasNext()) {
            d dVar = (d) listIterator.next();
            if (c0146a != null && !c0146a.a(dVar)) {
                listIterator.remove();
                ALog.f("awcn.StrategyCenter", "strategy filter removed", null, "host", str2, "strategy", dVar, "filter", c0146a.toString());
            } else if ("http3".equals(dVar.getProtocol().protocol) || "http3plain".equals(dVar.getProtocol().protocol) || "http3_1rtt".equals(dVar.getProtocol().protocol)) {
                if (anet.channel.b.o0(str2)) {
                    ALog.e("awcn.StrategyCenter", "the host in http3 strategy black list", null, "host", str2);
                    listIterator.remove();
                }
            }
        }
        ALog.f("awcn.StrategyCenter", "getConnLocalStrategyListByHost", null, "host", str2, "result", listD);
        return listD;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079321515")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2079321515", new Object[]{this})).booleanValue();
        }
        if (this.f4061b != null) {
            return false;
        }
        ALog.h("StrategyCenter not initialized", null, "isInitialized", Boolean.valueOf(this.f4060a));
        return true;
    }

    public final Long u(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947542190")) {
            return (Long) iSurgeon.surgeon$dispatch("1947542190", new Object[]{this, str});
        }
        if (t()) {
            return null;
        }
        return this.f4061b.f4000b.getVersionByHost(str);
    }

    public final boolean v(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423814924")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1423814924", new Object[]{this, str})).booleanValue();
        }
        StrategyInfoHolder strategyInfoHolder = this.f4061b;
        return strategyInfoHolder != null && strategyInfoHolder.c().isPolicyRace();
    }

    public final void w(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1901087896")) {
            iSurgeon.surgeon$dispatch("1901087896", new Object[]{this, str});
        } else if (anet.channel.b.j1()) {
            s3.a.c(new a(str));
        }
    }

    public final void x(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505061735")) {
            iSurgeon.surgeon$dispatch("-505061735", new Object[]{this, str});
        } else {
            if (this.f4061b.f4000b == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f4061b.f4000b.setUTAllowSampling(str);
            this.f4061b.j();
        }
    }

    public final void y(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880905711")) {
            iSurgeon.surgeon$dispatch("-880905711", new Object[]{this, str, map});
        } else {
            if (t() || TextUtils.isEmpty(str)) {
                return;
            }
            this.f4061b.c().updateCompeteScore(str, map);
        }
    }
}
