package xs1;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.export.CustomInfo;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f73355b;

    public d(int i12) {
        this.f73354a = i12;
        this.f73355b = null;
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
        int i12 = this.f73354a;
        if (i12 == 10) {
            e.d(i12, this.f73355b);
            return;
        }
        if (i12 == 500) {
            if (i12 != 500) {
                return;
            }
            synchronized (c.f73349b) {
                try {
                    c.f73351d = null;
                    c.b(!ws1.b.b());
                    if (f.m(c.f73351d)) {
                        g.h(c.f73351d);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (i12 == 700) {
            if (i12 != 700) {
                Object obj = ws1.f.f72439a;
                return;
            } else {
                ws1.f.l(false);
                return;
            }
        }
        if (i12 == 800) {
            if (i12 != 800) {
                return;
            }
            f.s();
            return;
        }
        if (i12 != 201 && i12 != 202) {
            switch (i12) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                    ws1.b.m(i12);
                    return;
                default:
                    switch (i12) {
                        case 301:
                        case 302:
                        case 303:
                            g.g(i12, this.f73355b);
                            return;
                        default:
                            switch (i12) {
                                case 401:
                                case 402:
                                case 403:
                                    break;
                                default:
                                    switch (i12) {
                                        case 405:
                                        case SecExceptionCode.SEC_ERROR_DYN_ENC_INVALID_ENCRYPTED_DATA /* 406 */:
                                        case SecExceptionCode.SEC_ERROR_DYN_ENC_DECRYPT_MISMATCH_KEY_DATA /* 407 */:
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
                            ws1.e.p(i12, this.f73355b);
                            return;
                    }
            }
        }
        String str = ws1.a.f72323a;
        if (i12 == 201) {
            l7.a.d("Begin update info ...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (ws1.b.f72378s && ws1.a.D) {
                CustomInfo customInfo = ws1.g.f72443a;
                JNIBridge.nativeCmd(11, customInfo.mInfoUpdateInterval, String.valueOf(customInfo.mInfoSaveFrequency), null);
            }
            l7.a.d("Update info took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            ws1.a.m(false);
            return;
        }
        if (i12 != 202) {
            return;
        }
        ws1.a.C();
        Locale locale = Locale.US;
        String str2 = ws1.g.b() + MMYYInputEditText.Separator + ws1.g.c() + MMYYInputEditText.Separator + ws1.g.d();
        if (!ws1.a.F) {
            if (ws1.b.f72372m == null) {
                ws1.b.f72372m = ws1.g.e() + "ver";
            }
            String strA = a.a(ws1.b.f72372m);
            ws1.a.f72327e = strA;
            ws1.a.F = true;
            if (strA == null) {
                ws1.a.f72327e = "";
            }
        }
        ws1.a.f72327e = ws1.a.f72327e;
        if (ws1.b.f72378s) {
            JNIBridge.set(128, ws1.a.f72327e);
        }
        boolean zEquals = str2.equals(ws1.a.f72327e);
        if (!zEquals) {
            if (ws1.b.f72372m == null) {
                ws1.b.f72372m = ws1.g.e() + "ver";
            }
            a.b(ws1.b.f72372m, str2);
        }
        if (zEquals || !ws1.g.f72443a.mAutoDeleteOldVersionStats) {
            return;
        }
        l7.a.d("Is new version ('" + ws1.a.f72327e + "' -> '" + str2 + "'), deleting old stats data!");
        ws1.b.A();
    }

    public final String toString() {
        return super.toString() + "@action_" + this.f73354a;
    }

    public d(int i12, Object[] objArr) {
        this.f73354a = i12;
        this.f73355b = objArr;
    }
}
