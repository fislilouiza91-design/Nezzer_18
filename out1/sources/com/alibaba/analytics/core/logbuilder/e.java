package com.alibaba.analytics.core.logbuilder;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f8964j = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8967c = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f8968d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f8969e = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f8970f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f8971g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, AtomicInteger> f8972h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f8973i = new AtomicInteger(0);

    public e() {
        b();
    }

    public final synchronized long a() {
        return this.f8965a;
    }

    public final synchronized void b() {
        try {
            this.f8965a = System.currentTimeMillis();
            String str = CodeInputView.EMPTY_TEXT + this.f8965a;
            this.f8966b = str;
            if (!TextUtils.isEmpty(str)) {
                if (this.f8966b.length() >= 2) {
                    String str2 = this.f8966b;
                    this.f8967c = str2.substring(str2.length() - 2);
                } else {
                    this.f8967c = this.f8966b;
                }
            }
            this.f8968d.set(0);
            this.f8969e.set(0);
            this.f8970f.clear();
            this.f8970f.add("65501");
            this.f8970f.add("65502");
            this.f8970f.add("65503");
            this.f8970f.add("19998");
            this.f8970f.add("19997");
            this.f8971g.clear();
            this.f8971g.add("1010");
            this.f8971g.add("1023");
            this.f8971g.add("2001");
            this.f8971g.add("2101");
            this.f8971g.add("2201");
            this.f8971g.add("2202");
            this.f8971g.add("65501");
            this.f8971g.add("65502");
            this.f8971g.add("65503");
            this.f8971g.add("19998");
            this.f8971g.add("19997");
            this.f8971g.add("2006");
            this.f8972h.clear();
            this.f8972h.put("1010", new AtomicInteger(0));
            this.f8972h.put("1023", new AtomicInteger(0));
            this.f8972h.put("2001", new AtomicInteger(0));
            this.f8972h.put("2101", new AtomicInteger(0));
            this.f8972h.put("2201", new AtomicInteger(0));
            this.f8972h.put("2202", new AtomicInteger(0));
            this.f8972h.put("65501", new AtomicInteger(0));
            this.f8972h.put("65502", new AtomicInteger(0));
            this.f8972h.put("65503", new AtomicInteger(0));
            this.f8972h.put("19998", new AtomicInteger(0));
            this.f8972h.put("19997", new AtomicInteger(0));
            this.f8972h.put("2006", new AtomicInteger(0));
            this.f8973i.set(0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(String str, Map<String, String> map) {
        int iIncrementAndGet;
        long j10;
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if ("1".equals(com.alibaba.analytics.core.config.f.g().f("ut_old_index"))) {
            map.put(LogField.RESERVE3.toString(), String.format("%s%06d", this.f8967c, Integer.valueOf(this.f8968d.incrementAndGet())));
            map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.f8966b);
            return;
        }
        long jIncrementAndGet = !this.f8970f.contains(str) ? this.f8969e.incrementAndGet() : this.f8969e.get();
        if (this.f8971g.contains(str)) {
            AtomicInteger atomicInteger = this.f8972h.get(str);
            if (atomicInteger != null) {
                iIncrementAndGet = atomicInteger.incrementAndGet();
            } else {
                j10 = 0;
            }
            map.put(LogField.RESERVE3.toString(), String.format("%s%06d,%s%06d", this.f8967c, Long.valueOf(jIncrementAndGet), this.f8967c, Long.valueOf(j10)));
            map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.f8966b);
        }
        iIncrementAndGet = this.f8973i.incrementAndGet();
        j10 = iIncrementAndGet;
        map.put(LogField.RESERVE3.toString(), String.format("%s%06d,%s%06d", this.f8967c, Long.valueOf(jIncrementAndGet), this.f8967c, Long.valueOf(j10)));
        map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.f8966b);
    }
}
