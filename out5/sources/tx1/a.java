package tx1;

import android.content.Context;
import androidx.annotation.NonNull;
import dc.h;
import hy1.g;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.mtop.domain.EntranceEnum;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public h G;

    @NonNull
    public final String a;
    public Mtop b;
    public Context e;
    public String h;
    public int i;
    public volatile ey1.b j;
    public String k;
    public String l;
    public String m;
    public int n;
    public volatile long o;
    public d4.a q;
    public e r;
    public ox1.a s;
    public volatile vx1.c t;
    public EnvModeEnum c = EnvModeEnum.ONLINE;
    public EntranceEnum d = EntranceEnum.GW_INNER;
    public int f = 0;
    public int g = 0;
    public final byte[] p = new byte[0];
    public final AtomicBoolean u = new AtomicBoolean(true);
    public volatile boolean v = true;
    public final CopyOnWriteArraySet w = new CopyOnWriteArraySet();
    public final ConcurrentHashMap x = new ConcurrentHashMap();
    public final ConcurrentHashMap y = new ConcurrentHashMap();
    public final ConcurrentHashMap z = new ConcurrentHashMap();
    public final ConcurrentHashMap A = new ConcurrentHashMap();
    public final AtomicBoolean B = new AtomicBoolean(false);
    public by1.c.a C = null;
    public mx1.b D = null;
    public g E = null;
    public final b F = new b();

    /* JADX INFO: renamed from: tx1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0158a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class b {
        public final String[] a = {"acs.m.taobao.com", "acs.wapa.taobao.com", "acs.waptest.taobao.com", "api.waptest2nd.taobao.com"};

        public final String a(EnvModeEnum envModeEnum) {
            int i = C0158a.a[envModeEnum.ordinal()];
            String[] strArr = this.a;
            if (i == 1) {
                return strArr[0];
            }
            if (i == 2) {
                return strArr[1];
            }
            if (i != 3) {
                return i != 4 ? strArr[0] : strArr[3];
            }
            return strArr[2];
        }

        public final void b(EnvModeEnum envModeEnum, String str) {
            int i = C0158a.a[envModeEnum.ordinal()];
            String[] strArr = this.a;
            if (i == 1) {
                strArr[0] = str;
                return;
            }
            if (i == 2) {
                strArr[1] = str;
            } else if (i == 3) {
                strArr[2] = str;
            } else {
                if (i != 4) {
                    return;
                }
                strArr[3] = str;
            }
        }
    }

    public a(String str) {
        this.a = str;
    }
}
