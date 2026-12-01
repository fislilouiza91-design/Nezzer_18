package com.huawei.hms.hatool;

import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f47204a = 1800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f47205b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f47206c = null;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f47207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47208b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f47209c;

        public a(long j12) {
            this.f47207a = UUID.randomUUID().toString().replace("-", "");
            this.f47207a = com.aliexpress.framework.pojo.b.c(new StringBuilder(), this.f47207a, BaseParamBuilder.DIVIDER, j12);
            this.f47209c = j12;
            g0.this.f47205b = false;
        }

        public void a(long j12) {
            if (g0.this.f47205b) {
                g0.this.f47205b = false;
                b(j12);
            } else if (b(this.f47209c, j12) || a(this.f47209c, j12)) {
                b(j12);
            } else {
                this.f47209c = j12;
                this.f47208b = false;
            }
        }

        public final void b(long j12) {
            z.c("hmsSdk", "getNewSession() session is flush!");
            String string = UUID.randomUUID().toString();
            this.f47207a = string;
            this.f47207a = string.replace("-", "");
            this.f47207a = com.aliexpress.framework.pojo.b.c(new StringBuilder(), this.f47207a, BaseParamBuilder.DIVIDER, j12);
            this.f47209c = j12;
            this.f47208b = true;
        }

        public final boolean a(long j12, long j13) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j12);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j13);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        public final boolean b(long j12, long j13) {
            return j13 - j12 >= g0.this.f47204a;
        }
    }

    public String a() {
        a aVar = this.f47206c;
        if (aVar != null) {
            return aVar.f47207a;
        }
        z.f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public void a(long j12) {
        a aVar = this.f47206c;
        if (aVar != null) {
            aVar.a(j12);
        } else {
            z.c("hmsSdk", "Session is first flush");
            this.f47206c = new a(j12);
        }
    }

    public boolean b() {
        a aVar = this.f47206c;
        if (aVar != null) {
            return aVar.f47208b;
        }
        z.f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
