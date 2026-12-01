package com.alibaba.analytics.core.logbuilder;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f11071j = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11074c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f11075d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f11076e = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f11077f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f11078g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, AtomicInteger> f11079h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f11080i = new AtomicInteger(0);

    public e() {
        b();
    }

    public final synchronized long a() {
        return this.f11072a;
    }

    public final synchronized void b() {
        try {
            this.f11072a = System.currentTimeMillis();
            String str = "" + this.f11072a;
            this.f11073b = str;
            if (!TextUtils.isEmpty(str)) {
                if (this.f11073b.length() >= 2) {
                    String str2 = this.f11073b;
                    this.f11074c = str2.substring(str2.length() - 2);
                } else {
                    this.f11074c = this.f11073b;
                }
            }
            this.f11075d.set(0);
            this.f11076e.set(0);
            this.f11077f.clear();
            this.f11077f.add("65501");
            this.f11077f.add("65502");
            this.f11077f.add("65503");
            this.f11077f.add("19998");
            this.f11077f.add("19997");
            this.f11078g.clear();
            this.f11078g.add("1010");
            this.f11078g.add("1023");
            this.f11078g.add("2001");
            this.f11078g.add("2101");
            this.f11078g.add("2201");
            this.f11078g.add("2202");
            this.f11078g.add("65501");
            this.f11078g.add("65502");
            this.f11078g.add("65503");
            this.f11078g.add("19998");
            this.f11078g.add("19997");
            this.f11078g.add("2006");
            this.f11079h.clear();
            this.f11079h.put("1010", new AtomicInteger(0));
            this.f11079h.put("1023", new AtomicInteger(0));
            this.f11079h.put("2001", new AtomicInteger(0));
            this.f11079h.put("2101", new AtomicInteger(0));
            this.f11079h.put("2201", new AtomicInteger(0));
            this.f11079h.put("2202", new AtomicInteger(0));
            this.f11079h.put("65501", new AtomicInteger(0));
            this.f11079h.put("65502", new AtomicInteger(0));
            this.f11079h.put("65503", new AtomicInteger(0));
            this.f11079h.put("19998", new AtomicInteger(0));
            this.f11079h.put("19997", new AtomicInteger(0));
            this.f11079h.put("2006", new AtomicInteger(0));
            this.f11080i.set(0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(String str, Map<String, String> map) {
        int iIncrementAndGet;
        long j12;
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if ("1".equals(com.alibaba.analytics.core.config.f.g().f("ut_old_index"))) {
            map.put(LogField.RESERVE3.toString(), String.format("%s%06d", this.f11074c, Integer.valueOf(this.f11075d.incrementAndGet())));
            map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.f11073b);
            return;
        }
        long jIncrementAndGet = !this.f11077f.contains(str) ? this.f11076e.incrementAndGet() : this.f11076e.get();
        if (this.f11078g.contains(str)) {
            AtomicInteger atomicInteger = this.f11079h.get(str);
            if (atomicInteger != null) {
                iIncrementAndGet = atomicInteger.incrementAndGet();
            } else {
                j12 = 0;
            }
            map.put(LogField.RESERVE3.toString(), String.format("%s%06d,%s%06d", this.f11074c, Long.valueOf(jIncrementAndGet), this.f11074c, Long.valueOf(j12)));
            map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.f11073b);
        }
        iIncrementAndGet = this.f11080i.incrementAndGet();
        j12 = iIncrementAndGet;
        map.put(LogField.RESERVE3.toString(), String.format("%s%06d,%s%06d", this.f11074c, Long.valueOf(jIncrementAndGet), this.f11074c, Long.valueOf(j12)));
        map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.f11073b);
    }
}
