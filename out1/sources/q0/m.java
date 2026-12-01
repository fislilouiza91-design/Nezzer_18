package q0;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.taobao.windvane.config.EnvEnum;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class m implements r, d, c, n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15372b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f15378h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15371a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15373c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15374d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15375e = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet<String> f15376f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap<String, l> f15377g = new ConcurrentHashMap<>();

    public m() {
        this.f15372b = 0L;
        this.f15378h = false;
        this.f15372b = System.currentTimeMillis();
        this.f15378h = true;
    }

    public static boolean b(Integer num, String str, String str2) {
        boolean z10 = j.getInstance().config.isErrorBlacklist;
        for (i.a aVar : j.getInstance().config.errorRule) {
            String str3 = aVar.url;
            if (str3 != null) {
                if (aVar.urlPattern == null) {
                    aVar.urlPattern = Pattern.compile(str3);
                }
                if (!aVar.urlPattern.matcher(str).matches()) {
                    continue;
                }
            }
            String str4 = aVar.msg;
            if (str4 != null) {
                if (aVar.msgPattern == null) {
                    aVar.msgPattern = Pattern.compile(str4);
                }
                if (!aVar.msgPattern.matcher(str2).matches()) {
                    continue;
                }
            }
            if (TextUtils.isEmpty(aVar.code) || num == null || aVar.code.equals(num.toString())) {
                return !z10;
            }
        }
        return z10;
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf <= 0) {
            iIndexOf = str.length();
        }
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 <= 0) {
            iIndexOf2 = str.length();
        }
        if (iIndexOf >= iIndexOf2) {
            iIndexOf = iIndexOf2;
        }
        return str.substring(0, iIndexOf);
    }

    @Override // q0.n
    public void WebViewWrapType(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "UnKnow";
        }
        a.commitWVWrapType(str);
    }

    public final boolean a(String str) {
        return (!f() || str == null || g(str)) ? false : true;
    }

    @Override // q0.n
    public void commitCoreInitTime(long j10, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "UnKnow";
        }
        a.commitCoreInitTime(j10, str);
    }

    @Override // q0.n
    public void commitCoreTypeByPV(String str, String str2) {
        if (TextUtils.isEmpty("UnKnow")) {
            str = "UnKnow";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "UnKnow";
        }
        a.commitCoreTypeByPV(str, str2);
    }

    @Override // q0.n
    public void commitRenderType(String str, String str2, int i10) {
        String strValueOf = String.valueOf(i10);
        EnvEnum envEnum = y.a.f16947l;
        a.commitRenderType(str, str2, strValueOf, String.valueOf(false));
    }

    public final l.b d(String str) {
        l lVar;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f15377g;
        if (concurrentHashMap == null || (lVar = concurrentHashMap.get(this.f15375e)) == null) {
            return null;
        }
        l.b bVar = lVar.args.resStat.get(str);
        if (bVar != null) {
            return bVar;
        }
        l.b bVarCreateNewResStatInstance = l.createNewResStatInstance();
        lVar.args.resStat.put(str, bVarCreateNewResStatInstance);
        return bVarCreateNewResStatInstance;
    }

    @Override // q0.r
    public void didExitAtTime(String str, long j10) {
        h(j10, str, false);
    }

    @Override // q0.r
    public void didGetPageStatusCode(String str, int i10, int i11, String str2, String str3, String str4, Map<String, String> map, r.a aVar) {
        l lVarE;
        if (!f() || str == null || (lVarE = e(str)) == null) {
            return;
        }
        l.a aVar2 = lVarE.args;
        aVar2.netStat = aVar;
        if (i10 > 0) {
            aVar2.statusCode = i10;
        }
        if (i11 > 1) {
            l.c cVar = lVarE.stat;
            if (cVar.fromType <= 1) {
                cVar.fromType = i11;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            lVarE.stat.packageAppVersion = str2;
        }
        if (map != null) {
            lVarE.args.via = map.get("via");
        }
        if (!TextUtils.isEmpty(str3)) {
            lVarE.stat.packageAppName = str3;
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        lVarE.stat.appSeq = str4;
    }

    @Override // q0.r
    public void didGetResourceStatusCode(String str, int i10, int i11, Map<String, String> map, r.a aVar) {
        l.b bVarD;
        if (g(str)) {
            didGetPageStatusCode(str, i10, i11, null, null, null, map, aVar);
            return;
        }
        if (!a(str) || (bVarD = d(str)) == null) {
            return;
        }
        bVarD.fromType = i11;
        bVarD.statusCode = i10;
        bVarD.via = map != null ? map.get("Via") : CodeInputView.EMPTY_TEXT;
        if (aVar == null || !j.getInstance().config.stat.netstat) {
            return;
        }
        bVarD.netStat = aVar;
    }

    @Override // q0.r
    public void didGetResourceVerifyCode(String str, long j10, long j11, int i10, int i11) {
        l lVar;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f15377g;
        if (concurrentHashMap == null || (lVar = concurrentHashMap.get(this.f15375e)) == null) {
            return;
        }
        if (g(str)) {
            if (!f() || str == null) {
                return;
            }
            l.c cVar = lVar.stat;
            cVar.verifyResTime = j10;
            cVar.verifyTime = j11;
            cVar.verifyError = i10;
        } else if (a(str)) {
            l.b bVarD = d(str);
            bVarD.verifyResTime = j10;
            bVarD.verifyTime = j11;
            bVarD.verifyError = i10;
        }
        l.c cVar2 = lVar.stat;
        cVar2.allVerifyTime += j11;
        cVar2.verifyCacheSize = i11;
    }

    @Override // q0.d
    public void didOccurJSError(String str, String str2, String str3, String str4) {
        if (!f() || str == null || str2 == null || str4 == null || str3 == null) {
            return;
        }
        c1.n.a();
        if (b(null, str, str2)) {
            StringBuilder sbC = ag0.i.c("message=", str2, "\nline=", str4, "\nfile=");
            sbC.append(str3);
            a.commitFail(a.JS_ERROR_POINT, 1, sbC.toString(), str);
        }
    }

    @Override // q0.d
    @SuppressLint({"DefaultLocale"})
    public void didOccurNativeError(String str, int i10, String str2) {
        if (!f() || str == null || str2 == null) {
            return;
        }
        String.format("reportNativeError: %s ///// %s ///// %d", str, str2, Integer.valueOf(i10));
        c1.n.a();
        if (f() && b(Integer.valueOf(i10), str, str2)) {
            a.commitFail(a.NATIVE_ERROR_POINT, i10, String.format("message=%s\ncode=%d", str2, Integer.valueOf(i10)), str);
        }
    }

    @Override // q0.c
    public void didOccurUpdateConfigError(String str, int i10, String str2) {
        if (!f() || str2 == null) {
            return;
        }
        a.commitConifgUpdateError(str, i10, str2);
    }

    @Override // q0.c
    public void didOccurUpdateConfigSuccess(String str) {
        if (!f() || str == null) {
            return;
        }
        a.commitConifgUpdateSuccess(str);
    }

    @Override // q0.r
    public void didPageDomLoadAtTime(String str, long j10) {
        ConcurrentHashMap<String, l> concurrentHashMap;
        l lVar;
        if (!f() || str == null || (concurrentHashMap = this.f15377g) == null || (lVar = concurrentHashMap.get(str)) == null) {
            return;
        }
        long j11 = lVar.startTime;
        if (j11 > 0) {
            long j12 = j10 - j11;
            if (j12 >= j.getInstance().config.stat.onDomLoad) {
                lVar.stat.onDomLoad = j12;
            }
        }
    }

    @Override // q0.r
    public void didPageFinishLoadAtTime(String str, long j10) {
        if (str == null || Uri.parse(str) == null || !Uri.parse(str).isHierarchical()) {
            return;
        }
        h(j10, str, true);
    }

    @Override // q0.r
    public void didPageOccurSelfDefinedEvent(String str, String str2, long j10) {
        ConcurrentHashMap<String, l> concurrentHashMap;
        l lVar;
        if (!f() || str == null || (concurrentHashMap = this.f15377g) == null || (lVar = concurrentHashMap.get(str)) == null) {
            return;
        }
        "domLoad: ".concat(str);
        c1.n.a();
        if (lVar.startTime > 0) {
            Map<String, Long> map = lVar.args.selfDefine;
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                map.put(entry.getKey(), Long.valueOf(entry.getValue().longValue() - lVar.startTime));
            }
        }
    }

    @Override // q0.r
    public void didPagePerformanceInfo(String str, String str2) {
        l lVar;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f15377g;
        if (concurrentHashMap == null || (lVar = concurrentHashMap.get(str)) == null) {
            return;
        }
        lVar.performanceInfo = str2;
    }

    @Override // q0.r
    public void didPageReceiveFirstByteAtTime(String str, long j10) {
        ConcurrentHashMap<String, l> concurrentHashMap;
        l lVar;
        if (!f() || str == null || (concurrentHashMap = this.f15377g) == null || (lVar = concurrentHashMap.get(str)) == null) {
            return;
        }
        "domLoad: ".concat(str);
        c1.n.a();
        long j11 = lVar.startTime;
        if (j11 > 0) {
            lVar.stat.firstByteTime = j10 - j11;
        }
    }

    @Override // q0.r
    public void didPageStartLoadAtTime(String str, long j10) {
        if (!f() || str == null || Uri.parse(str) == null || !Uri.parse(str).isHierarchical()) {
            return;
        }
        "pageStart: ".concat(str);
        c1.n.a();
        l lVarE = e(str);
        if (lVarE == null) {
            return;
        }
        lVarE.startTime = j10;
        lVarE.url = str;
    }

    @Override // q0.r
    public void didPerformanceCheckResult(String str, long j10, String str2, String str3, String str4) {
        a.commitWebPerfCheckInfo(str, j10, str2, str3, str4);
    }

    @Override // q0.r
    public void didResourceFinishLoadAtTime(String str, long j10, String str2, long j11) {
        l lVar;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f15377g;
        if (concurrentHashMap == null || (lVar = concurrentHashMap.get(this.f15375e)) == null) {
            return;
        }
        try {
            if (!a(str)) {
                if (g(str)) {
                    lVar.protocolType = str2;
                }
            } else {
                l.b bVarD = d(str);
                bVarD.end = j10 - lVar.startTime;
                bVarD.protocolType = str2;
                bVarD.tcpTime = j11;
            }
        } catch (Exception e10) {
            e10.getMessage();
            c1.n.h();
        }
    }

    @Override // q0.r
    public void didResourceStartLoadAtTime(String str, long j10) {
        l lVar;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f15377g;
        if (concurrentHashMap == null || (lVar = concurrentHashMap.get(this.f15375e)) == null) {
            return;
        }
        try {
            if (a(str)) {
                d(str).start = j10 - lVar.startTime;
            }
        } catch (Exception e10) {
            e10.getMessage();
            c1.n.h();
        }
    }

    @Override // q0.c
    public void didUpdateConfig(String str, int i10, long j10, int i11, int i12) {
        if (!f() || str == null) {
            return;
        }
        a.commitConifgUpdateInfo(str, i10, j10, i11, i12);
        c1.n.f();
    }

    @Override // q0.r
    public void didWebViewInitAtTime(long j10) {
        if (f()) {
            this.f15374d = true;
            this.f15373c = j10;
        }
    }

    public final l e(String str) {
        ConcurrentHashMap<String, l> concurrentHashMap = this.f15377g;
        if (concurrentHashMap == null) {
            return null;
        }
        l lVar = concurrentHashMap.get(str);
        if (lVar != null) {
            return lVar;
        }
        synchronized (m.class) {
            if (lVar == null) {
                try {
                    c1.n.f();
                    lVar = new l();
                    this.f15375e = str;
                    this.f15377g.put(str, lVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return lVar;
    }

    public final boolean f() {
        if (y.a.f16949n == null) {
            return false;
        }
        return this.f15378h;
    }

    public final boolean g(String str) {
        if (this.f15377g == null) {
            return false;
        }
        return c(this.f15375e).equals(c(str));
    }

    public final void h(long j10, String str, boolean z10) {
        ConcurrentHashMap<String, l> concurrentHashMap;
        l lVar;
        if (!f() || str == null || (concurrentHashMap = this.f15377g) == null || (lVar = concurrentHashMap.get(str)) == null) {
            return;
        }
        "pageFinish: ".concat(str);
        c1.n.a();
        long j11 = lVar.startTime;
        if (j11 > 0) {
            long j12 = j10 - j11;
            try {
                "url: ".concat(str);
                c1.n.a();
                i iVar = j.getInstance().config;
                if (iVar != null && f() && j12 >= iVar.stat.onLoad) {
                    l.c cVar = lVar.stat;
                    cVar.onLoad = j12;
                    cVar.finish = z10 ? 1 : 0;
                    try {
                        Uri uri = Uri.parse(str);
                        if (uri != null && uri.isHierarchical()) {
                            String queryParameter = uri.getQueryParameter("wvAppMonitor");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                lVar.wvAppMonitor = Integer.valueOf(queryParameter).intValue();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    i(str);
                }
            } catch (Exception unused2) {
            }
        }
        concurrentHashMap.remove(str);
    }

    public final void i(String str) {
        ConcurrentHashMap<String, l> concurrentHashMap;
        l lVar;
        String str2;
        if (!f() || (concurrentHashMap = this.f15377g) == null || (lVar = concurrentHashMap.get(str)) == null) {
            return;
        }
        long j10 = lVar.stat.onLoad;
        Object objValueOf = CodeInputView.EMPTY_TEXT;
        if (j10 == 0) {
            str2 = CodeInputView.EMPTY_TEXT;
        } else {
            str2 = CodeInputView.EMPTY_TEXT + lVar.stat.onLoad;
        }
        StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
        l.c cVar = lVar.stat;
        if (cVar.onDomLoad != 0 || cVar.onLoad != 0) {
            objValueOf = Integer.valueOf(cVar.finish);
        }
        sb2.append(objValueOf);
        b.commitEvent(b.EVENTID_MONITOR, str, str2, sb2.toString(), lVar.toJsonStringDict());
        if (this.f15374d) {
            long j11 = lVar.startTime;
            long j12 = this.f15373c;
            if (j11 > j12) {
                this.f15374d = false;
                lVar.isInit = true;
                lVar.init = j11 - j12;
            }
        }
        a.commitPerformanceInfo(lVar);
        String str3 = lVar.stat.packageAppName;
        HashSet<String> hashSet = this.f15376f;
        long j13 = this.f15372b;
        if (hashSet != null && !TextUtils.isEmpty(str3) && !hashSet.contains(str3)) {
            a.commitPackageVisitStartInfo(str3, System.currentTimeMillis() - j13);
            hashSet.add(str3);
        }
        if (this.f15371a && j13 != 0) {
            long j14 = lVar.startTime;
            if (j13 < j14) {
                a.commitStartTimeInfo(lVar.url, j14 - j13);
                this.f15371a = false;
            }
        }
        l.c cVar2 = lVar.stat;
        int i10 = cVar2.fromType;
        String str4 = cVar2.packageAppName;
        c1.n.f();
    }
}
