package xs1;

import com.taobao.powermsg.common.protocol.MsgSubType;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.export.CustomInfo;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final int a;
    public final Object[] b;

    public d(int i) {
        this.a = i;
        this.b = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:281:0x05d6 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x04ca, code lost:
    
        if (xs1.f.j(r2, xs1.g.a(r6.values(), false, true).toString()) != false) goto L242;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xs1.d.a():boolean");
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.a;
        if (i == 10) {
            e.d(i, this.b);
            return;
        }
        if (i == 500) {
            if (i != 500) {
                return;
            }
            synchronized (c.b) {
                try {
                    c.d = null;
                    c.b(!ws1.b.b());
                    if (f.m(c.d)) {
                        g.h(c.d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (i == 700) {
            if (i != 700) {
                Object obj = ws1.f.a;
                return;
            } else {
                ws1.f.l(false);
                return;
            }
        }
        if (i == 800) {
            if (i != 800) {
                return;
            }
            f.s();
            return;
        }
        if (i != 201 && i != 202) {
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                    ws1.b.m(i);
                    return;
                default:
                    switch (i) {
                        case MsgSubType.addBlackList /* 301 */:
                        case MsgSubType.removeBlackList /* 302 */:
                        case MsgSubType.flowLimit /* 303 */:
                            g.g(i, this.b);
                            return;
                        default:
                            switch (i) {
                                case 401:
                                case 402:
                                case 403:
                                    break;
                                default:
                                    switch (i) {
                                        case MsgSubType.reqMsg /* 405 */:
                                        case 406:
                                        case 407:
                                        case 408:
                                        case 409:
                                        case 410:
                                        case 411:
                                        case 412:
                                        case 413:
                                        case 414:
                                        case 415:
                                        case 416:
                                            break;
                                        default:
                                            l7.a.h("crashsdk", "Unknown async runnable: " + toString());
                                            return;
                                    }
                                    break;
                            }
                            ws1.e.p(i, this.b);
                            return;
                    }
            }
        }
        String str = ws1.a.a;
        if (i == 201) {
            l7.a.d("Begin update info ...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (ws1.b.s && ws1.a.D) {
                CustomInfo customInfo = ws1.g.a;
                JNIBridge.nativeCmd(11, customInfo.mInfoUpdateInterval, String.valueOf(customInfo.mInfoSaveFrequency), null);
            }
            l7.a.d("Update info took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            ws1.a.m(false);
            return;
        }
        if (i != 202) {
            return;
        }
        ws1.a.C();
        Locale locale = Locale.US;
        String str2 = ws1.g.b() + "/" + ws1.g.c() + "/" + ws1.g.d();
        if (!ws1.a.F) {
            if (ws1.b.m == null) {
                ws1.b.m = ws1.g.e() + "ver";
            }
            String strA = a.a(ws1.b.m);
            ws1.a.e = strA;
            ws1.a.F = true;
            if (strA == null) {
                ws1.a.e = "";
            }
        }
        ws1.a.e = ws1.a.e;
        if (ws1.b.s) {
            JNIBridge.set(128, ws1.a.e);
        }
        boolean zEquals = str2.equals(ws1.a.e);
        if (!zEquals) {
            if (ws1.b.m == null) {
                ws1.b.m = ws1.g.e() + "ver";
            }
            a.b(ws1.b.m, str2);
        }
        if (zEquals || !ws1.g.a.mAutoDeleteOldVersionStats) {
            return;
        }
        l7.a.d("Is new version ('" + ws1.a.e + "' -> '" + str2 + "'), deleting old stats data!");
        ws1.b.A();
    }

    public final String toString() {
        return super.toString() + "@action_" + this.a;
    }

    public d(int i, Object[] objArr) {
        this.a = i;
        this.b = objArr;
    }
}
