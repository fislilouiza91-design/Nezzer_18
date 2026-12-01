package anetwork.channel.cache;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import u3.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f4287a = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<SimpleDateFormat> f4288b = new ThreadLocal<>();

    public static Cache.Entry a(Map<String, List<String>> map) {
        long j10;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strC = h.c("Cache-Control", map);
        int i10 = 0;
        if (strC != null) {
            String[] strArrSplit = strC.toLowerCase().split(",");
            j10 = 0;
            while (i10 < strArrSplit.length) {
                String strTrim = strArrSplit[i10].trim();
                if (strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.equals("no-cache")) {
                    j10 = 0;
                    break;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j10 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                }
                i10++;
            }
            i10 = 1;
        } else {
            j10 = 0;
        }
        String strC2 = h.c("Date", map);
        long jB = strC2 != null ? b(strC2) : 0L;
        String strC3 = h.c("Expires", map);
        long jB2 = strC3 != null ? b(strC3) : 0L;
        String strC4 = h.c("Last-Modified", map);
        long jB3 = strC4 != null ? b(strC4) : 0L;
        String strC5 = h.c("ETag", map);
        if (i10 != 0) {
            jCurrentTimeMillis += j10 * 1000;
        } else if (jB > 0 && jB2 >= jB) {
            jCurrentTimeMillis += jB2 - jB;
        } else if (jB3 <= 0) {
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0 && strC5 == null) {
            return null;
        }
        Cache.Entry entry = new Cache.Entry();
        entry.etag = strC5;
        entry.ttl = jCurrentTimeMillis;
        entry.serverDate = jB;
        entry.lastModified = jB3;
        entry.responseHeaders = map;
        return entry;
    }

    public static long b(String str) {
        if (str.length() == 0) {
            return 0L;
        }
        try {
            ParsePosition parsePosition = new ParsePosition(0);
            ThreadLocal<SimpleDateFormat> threadLocal = f4288b;
            SimpleDateFormat simpleDateFormat = threadLocal.get();
            if (simpleDateFormat == null) {
                simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setTimeZone(f4287a);
                threadLocal.set(simpleDateFormat);
            }
            Date date = simpleDateFormat.parse(str, parsePosition);
            if (parsePosition.getIndex() == str.length()) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }
}
