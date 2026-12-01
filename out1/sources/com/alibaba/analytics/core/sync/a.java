package com.alibaba.analytics.core.sync;

import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import oh.h;
import oh.j;
import oh.l;
import oh.o;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends UploadLog {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static a f8980h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8981d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f8982e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8983f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8984g = new ArrayList();

    public static a d() {
        if (f8980h == null) {
            synchronized (a.class) {
                try {
                    if (f8980h == null) {
                        f8980h = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f8980h;
    }

    public final void c(Log log) {
        synchronized (this) {
            try {
                if (this.f8983f.size() >= 300) {
                    for (int i10 = 99; i10 >= 0; i10--) {
                        this.f8983f.remove(i10);
                    }
                }
                this.f8983f.add(log);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        o.f15157c.getClass();
        o.a("r");
    }

    public final void e() {
        synchronized (this) {
            this.f8983f.removeAll(this.f8984g);
            this.f8984g.clear();
        }
    }

    public final boolean f() throws Exception {
        int length;
        char c10;
        char c11;
        char c12;
        HashMap map;
        byte[] bArrC;
        e.d();
        if (this.f8983f.size() == 0) {
            map = null;
            c10 = 5;
            c11 = 3;
            c12 = 4;
        } else {
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    this.f8984g.clear();
                    int i10 = com.alibaba.analytics.core.config.o.d().f8930b * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    length = 0;
                    c10 = 5;
                    for (int i11 = 0; i11 < this.f8983f.size(); i11++) {
                        Log log = (Log) this.f8983f.get(i11);
                        if (jCurrentTimeMillis - Long.parseLong(log.time) > i10) {
                            arrayList.add(log);
                        } else {
                            this.f8984g.add(log);
                            StringBuilder sb2 = (StringBuilder) map2.get(CodeInputView.EMPTY_TEXT + log.getTopicId());
                            if (sb2 == null) {
                                sb2 = new StringBuilder();
                                map2.put(CodeInputView.EMPTY_TEXT + log.getTopicId(), sb2);
                            } else {
                                sb2.append((char) 1);
                                length++;
                            }
                            String content = ((Log) this.f8983f.get(i11)).getContent();
                            sb2.append(content);
                            length += content.length();
                        }
                    }
                    c11 = 3;
                    c12 = 4;
                    if (!arrayList.isEmpty()) {
                        this.f8983f.removeAll(arrayList);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            map = new HashMap();
            this.f8981d = length;
            for (String str : map2.keySet()) {
                map.put(str, ((StringBuilder) map2.get(str)).toString());
            }
            if (e.f15322a) {
                e.f(CodeInputView.EMPTY_TEXT, "mUploadByteSize", Integer.valueOf(this.f8981d), "count", Integer.valueOf(this.f8984g.size()), "timeoutLogs count", Integer.valueOf(arrayList.size()));
            }
        }
        if (map == null || map.size() == 0) {
            this.f8982e = false;
            return true;
        }
        try {
            bArrC = oh.a.c(map, 2, false);
        } catch (Exception e10) {
            e.h(null, e10, new Object[0]);
            bArrC = null;
        }
        if (bArrC == null) {
            e.f(CodeInputView.EMPTY_TEXT, "packRequest is null");
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (l.f()) {
            h hVarC = j.a().c();
            String str2 = hVarC.f15114a;
            Integer numValueOf = Integer.valueOf(hVarC.f15115b);
            Integer numValueOf2 = Integer.valueOf(hVarC.f15116c);
            Object[] objArr = new Object[6];
            objArr[0] = "CreateSession tnet host";
            objArr[1] = str2;
            objArr[2] = "port";
            objArr[c11] = numValueOf;
            objArr[c12] = "type";
            objArr[c10] = numValueOf2;
            e.f("UploadLogFromCache", objArr);
            if (hVarC.f15116c == 1) {
                jh.e.a().f14250e = true;
            } else {
                jh.e.a().f14250e = false;
            }
        }
        oh.b bVarE = l.e(bArrC);
        boolean zA = bVarE.a();
        if (zA) {
            fh.c cVar = fh.c.E;
            e();
            try {
                UploadLog.b(bVarE.f15107e);
            } catch (Exception e11) {
                e.f(null, e11);
            }
        } else if (fh.c.E.j()) {
            return true;
        }
        if (e.f15322a) {
            Boolean boolValueOf = Boolean.valueOf(zA);
            Long lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2);
            Object[] objArr2 = new Object[4];
            objArr2[0] = "isSendSuccess";
            objArr2[1] = boolValueOf;
            objArr2[2] = "cost time";
            objArr2[c11] = lValueOf;
            e.f(CodeInputView.EMPTY_TEXT, objArr2);
        }
        try {
            Thread.sleep(100L);
        } catch (Throwable th3) {
            e.m(null, "thread sleep interrupted", th3);
        }
        return false;
    }

    public final void g() {
        e.d();
        if (kh.e.f(fh.c.E.f13359b)) {
            UploadLog.NetworkStatus networkStatus = UploadLog.NetworkStatus.ALL;
            UploadLog.NetworkStatus networkStatus2 = this.f8979c;
            if (networkStatus != networkStatus2 && networkStatus2 != UploadLog.a()) {
                e.m("network not match,return", "current networkstatus", UploadLog.a(), "mAllowedNetworkStatus", this.f8979c);
                return;
            }
            if (this.f8982e) {
                return;
            }
            this.f8982e = true;
            for (int i10 = 0; i10 < this.f8977a; i10++) {
                try {
                    if (this.f8983f.size() == 0) {
                        this.f8982e = false;
                        break;
                    } else {
                        if (f()) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        e.h(null, th2, new Object[0]);
                        return;
                    } finally {
                        this.f8982e = false;
                    }
                }
            }
            this.f8982e = false;
        }
    }
}
