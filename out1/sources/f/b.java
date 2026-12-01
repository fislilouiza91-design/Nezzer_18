package f;

import a.a.a.a.d.c;
import android.content.Context;
import d.d;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13237a;

    /* JADX WARN: Code duplicated, block: B:101:0x019f  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b3 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:132:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:90:0x017d A[Catch: all -> 0x0182, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:87:0x0160, B:90:0x017d), top: B:128:0x0160, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0191 A[DONT_GENERATE] */
    public final boolean a(String str, Map map) {
        boolean z10;
        String str2;
        boolean zEquals;
        Context context;
        long j10;
        long j11;
        long jCurrentTimeMillis;
        String strA;
        String strA2;
        long j12;
        String str3;
        String str4;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        int i10 = 0;
        while (true) {
            if (i10 < 3) {
                try {
                    String[] strArrSplit = strArr[i10].split(" ");
                    if (strArrSplit != null && strArrSplit.length == 2) {
                        Date date = new Date();
                        Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                        Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                        simpleDateFormat.format(date2);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date3);
                        calendar.add(13, iRandom);
                        Date time = calendar.getTime();
                        simpleDateFormat.format(time);
                        if (date.after(date2) && date.before(time)) {
                            simpleDateFormat.format(date);
                            z10 = true;
                            break;
                        }
                        simpleDateFormat.format(date);
                    }
                    i10++;
                } catch (Throwable th2) {
                    o.b.d("SEC_SDK-apdid", "Unexpected error happened while judge whether now is in rush hour.", th2);
                    z10 = false;
                    break;
                }
            }
            z10 = false;
            break;
        }
        Context context2 = this.f13237a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(p.a.a(context2, "vkeyid_settings", "apse_degrade"));
        boolean z11 = d.n(arrayList) || d.n(new c());
        if (z10 || z11) {
            return d.y(a.c(this.f13237a, str)) || d.y(a.b(this.f13237a));
        }
        synchronized (g.c.class) {
            g.c.f13415a = null;
        }
        String strA3 = g.c.a(this.f13237a, map);
        synchronized (k.d.class) {
            str2 = k.d.f14264b;
        }
        if (strA3 == null) {
            zEquals = str2 == null;
        } else {
            zEquals = strA3.equals(str2);
        }
        if (zEquals) {
            String strH = d.h("tid", map);
            String strH2 = d.h("utdid", map);
            if (d.A(strH)) {
                synchronized (k.d.class) {
                    str4 = k.d.f14266d;
                }
                if (strH.equals(str4)) {
                    if (d.A(strH2)) {
                        synchronized (k.d.class) {
                            str3 = k.d.f14267e;
                        }
                        if (strH2.equals(str3)) {
                            context = this.f13237a;
                            synchronized (k.d.class) {
                                j10 = 0;
                                j11 = 86400000;
                                try {
                                    strA2 = p.a.a(context, "vkeyid_settings", "update_time_interval");
                                    if (d.A(strA2)) {
                                        try {
                                            j12 = Long.parseLong(strA2);
                                        } catch (Exception e10) {
                                            o.b.e("SEC_SDK-tool", e10);
                                            j12 = 86400000;
                                            if (j12 >= 0) {
                                                j11 = j12;
                                            }
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            try {
                                                strA = p.a.a(context, "vkeyid_settings", "vkey_valid" + str);
                                                if (!d.y(strA)) {
                                                    j10 = Long.parseLong(strA);
                                                }
                                            } catch (Throwable th3) {
                                                o.b.e("SEC_SDK-tool", th3);
                                            }
                                            if (Math.abs(jCurrentTimeMillis - j10) < j11) {
                                                if (!d.y(a.c(this.f13237a, str))) {
                                                    return false;
                                                }
                                            }
                                            return true;
                                        }
                                    } else {
                                        j12 = 86400000;
                                    }
                                    if (j12 >= 0) {
                                        j11 = j12;
                                    }
                                } catch (Throwable unused) {
                                }
                                try {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    strA = p.a.a(context, "vkeyid_settings", "vkey_valid" + str);
                                    if (!d.y(strA)) {
                                        j10 = Long.parseLong(strA);
                                    }
                                    if (Math.abs(jCurrentTimeMillis - j10) < j11) {
                                        if (!d.y(a.c(this.f13237a, str)) && !d.y(a.b(this.f13237a))) {
                                            return false;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    o.b.e("SEC_SDK-apdid", th4);
                                }
                            }
                        }
                    } else {
                        context = this.f13237a;
                        synchronized (k.d.class) {
                            j10 = 0;
                            j11 = 86400000;
                            strA2 = p.a.a(context, "vkeyid_settings", "update_time_interval");
                            if (d.A(strA2)) {
                                j12 = Long.parseLong(strA2);
                            } else {
                                j12 = 86400000;
                            }
                            if (j12 >= 0) {
                                j11 = j12;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            strA = p.a.a(context, "vkeyid_settings", "vkey_valid" + str);
                            if (!d.y(strA)) {
                                j10 = Long.parseLong(strA);
                            }
                            if (Math.abs(jCurrentTimeMillis - j10) < j11) {
                                if (!d.y(a.c(this.f13237a, str))) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            } else if (d.A(strH2)) {
                synchronized (k.d.class) {
                    str3 = k.d.f14267e;
                    if (strH2.equals(str3)) {
                        context = this.f13237a;
                        synchronized (k.d.class) {
                            j10 = 0;
                            j11 = 86400000;
                            strA2 = p.a.a(context, "vkeyid_settings", "update_time_interval");
                            if (d.A(strA2)) {
                                j12 = Long.parseLong(strA2);
                            } else {
                                j12 = 86400000;
                            }
                            if (j12 >= 0) {
                                j11 = j12;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            strA = p.a.a(context, "vkeyid_settings", "vkey_valid" + str);
                            if (!d.y(strA)) {
                                j10 = Long.parseLong(strA);
                            }
                            if (Math.abs(jCurrentTimeMillis - j10) < j11) {
                                if (!d.y(a.c(this.f13237a, str))) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            } else {
                context = this.f13237a;
                synchronized (k.d.class) {
                    j10 = 0;
                    j11 = 86400000;
                    strA2 = p.a.a(context, "vkeyid_settings", "update_time_interval");
                    if (d.A(strA2)) {
                        j12 = Long.parseLong(strA2);
                    } else {
                        j12 = 86400000;
                    }
                    if (j12 >= 0) {
                        j11 = j12;
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    strA = p.a.a(context, "vkeyid_settings", "vkey_valid" + str);
                    if (!d.y(strA)) {
                        j10 = Long.parseLong(strA);
                    }
                    if (Math.abs(jCurrentTimeMillis - j10) < j11) {
                        if (!d.y(a.c(this.f13237a, str))) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
