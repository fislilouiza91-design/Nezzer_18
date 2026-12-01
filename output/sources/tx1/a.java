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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f70068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mtop f70069b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f70072e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f70075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f70076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile ey1.b f70077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f70078k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f70079l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f70080m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f70081n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile long f70082o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d4.a f70084q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public e f70085r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ox1.a f70086s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile vx1.c f70087t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnvModeEnum f70070c = EnvModeEnum.ONLINE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EntranceEnum f70071d = EntranceEnum.GW_INNER;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70073f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f70074g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final byte[] f70083p = new byte[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicBoolean f70088u = new AtomicBoolean(true);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f70089v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CopyOnWriteArraySet f70090w = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConcurrentHashMap f70091x = new ConcurrentHashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ConcurrentHashMap f70092y = new ConcurrentHashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ConcurrentHashMap f70093z = new ConcurrentHashMap();
    public final ConcurrentHashMap A = new ConcurrentHashMap();
    public final AtomicBoolean B = new AtomicBoolean(false);
    public by1.c.a C = null;
    public mx1.b D = null;
    public g E = null;
    public final b F = new b();

    /* JADX INFO: renamed from: tx1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0971a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70094a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f70094a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70094a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70094a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70094a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f70095a = {"acs.m.taobao.com", "acs.wapa.taobao.com", "acs.waptest.taobao.com", "api.waptest2nd.taobao.com"};

        public final String a(EnvModeEnum envModeEnum) {
            int i12 = C0971a.f70094a[envModeEnum.ordinal()];
            String[] strArr = this.f70095a;
            if (i12 == 1) {
                return strArr[0];
            }
            if (i12 == 2) {
                return strArr[1];
            }
            if (i12 != 3) {
                return i12 != 4 ? strArr[0] : strArr[3];
            }
            return strArr[2];
        }

        public final void b(EnvModeEnum envModeEnum, String str) {
            int i12 = C0971a.f70094a[envModeEnum.ordinal()];
            String[] strArr = this.f70095a;
            if (i12 == 1) {
                strArr[0] = str;
                return;
            }
            if (i12 == 2) {
                strArr[1] = str;
            } else if (i12 == 3) {
                strArr[2] = str;
            } else {
                if (i12 != 4) {
                    return;
                }
                strArr[3] = str;
            }
        }
    }

    public a(String str) {
        this.f70068a = str;
    }
}
