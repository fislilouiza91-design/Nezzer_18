package oh;

import android.content.Context;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.analysis.FlowCenter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionExtraCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.SuperviseConnectInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f15140a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f15141b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f15142c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f15143d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SpdySession f15144e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ByteArrayOutputStream f15145f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f15146g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f15147h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static byte[] f15148i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f15149j = true;

    public static class a implements AccsSSLCallback {
        public final byte[] getSSLPublicKey(int i10, byte[] bArr) {
            Object obj;
            k kVarB = k.b();
            Method method = kVarB.f15134c;
            if (method != null && (obj = kVarB.f15133b) != null) {
                try {
                    Object objInvoke = method.invoke(obj, 16, "tnet_pksg_key", bArr, kVarB.f15139h);
                    ph.e.j(CodeInputView.EMPTY_TEXT, "mStaticDataEncryptCompObj", kVarB.f15133b, "i", 16, "str", "tnet_pksg_key", "bArr", bArr, "authcode", kVarB.f15139h, "obj", objInvoke);
                    if (objInvoke != null) {
                        return (byte[]) objInvoke;
                    }
                } catch (Throwable th2) {
                    ph.e.h(null, th2, new Object[0]);
                }
            }
            return null;
        }
    }

    public static void a() {
        ph.e.d();
        synchronized (f15141b) {
            try {
                SpdySession spdySession = f15144e;
                if (spdySession != null) {
                    spdySession.closeSession();
                }
                f15144e = null;
                oh.a.a();
                ph.s.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c();
    }

    public static void b() {
        ph.e.d();
        synchronized (f15141b) {
            try {
                SpdySession spdySession = f15144e;
                if (spdySession != null) {
                    spdySession.closeSession();
                }
                f15149j = true;
                f15144e = null;
                oh.a.a();
                ph.s.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c();
    }

    public static void c() {
        Object obj = f15140a;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public static void d(SpdySession spdySession) {
        byte[] bArr;
        synchronized (f15141b) {
            while (true) {
                try {
                    SpdySession spdySession2 = f15144e;
                    if (spdySession == spdySession2 && spdySession2 != null && (bArr = f15148i) != null) {
                        int length = bArr.length;
                        int i10 = f15143d;
                        if (length <= i10) {
                            break;
                        }
                        try {
                            if (bArr.length - i10 > 131072) {
                                spdySession.sendCustomControlFrame(-1, -1, -1, 131072, io.reactivex.internal.util.b.i(i10, 131072, bArr));
                                f15143d += 131072;
                            } else {
                                int length2 = bArr.length - i10;
                                if (length2 > 0) {
                                    spdySession.sendCustomControlFrame(-1, -1, -1, length2, io.reactivex.internal.util.b.i(i10, length2, bArr));
                                    f15143d += length2;
                                }
                            }
                        } catch (SpdyErrorException e10) {
                            ph.e.i("TnetUtil", "SpdyErrorException", e10);
                            if (e10.SpdyErrorGetCode() != -3848) {
                                f15142c = e10.SpdyErrorGetCode();
                                a();
                            }
                            return;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0165 A[Catch: all -> 0x006a, TryCatch #6 {all -> 0x006a, blocks: (B:17:0x0041, B:19:0x0047, B:21:0x004d, B:23:0x0051, B:25:0x0061, B:31:0x0074, B:33:0x007c, B:34:0x0082, B:36:0x008a, B:38:0x0092, B:40:0x00da, B:44:0x00e7, B:45:0x00ee, B:48:0x0101, B:70:0x015b, B:72:0x0165, B:73:0x0173, B:52:0x0114, B:43:0x00e2, B:69:0x014b, B:58:0x0120, B:60:0x012c, B:62:0x0130, B:64:0x0136, B:65:0x0141, B:116:0x0267), top: B:131:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x017f A[Catch: all -> 0x021f, TryCatch #17 {all -> 0x021f, blocks: (B:75:0x0179, B:77:0x017f, B:79:0x0183, B:81:0x0187, B:82:0x018f, B:84:0x0193, B:86:0x0199, B:101:0x0208, B:102:0x020c, B:103:0x0210, B:104:0x0214, B:105:0x0218, B:106:0x021c, B:87:0x01ed), top: B:143:0x0179, inners: #18, #17, #16 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0183 A[Catch: all -> 0x021f, TryCatch #17 {all -> 0x021f, blocks: (B:75:0x0179, B:77:0x017f, B:79:0x0183, B:81:0x0187, B:82:0x018f, B:84:0x0193, B:86:0x0199, B:101:0x0208, B:102:0x020c, B:103:0x0210, B:104:0x0214, B:105:0x0218, B:106:0x021c, B:87:0x01ed), top: B:143:0x0179, inners: #18, #17, #16 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0193 A[Catch: all -> 0x021f, TryCatch #17 {all -> 0x021f, blocks: (B:75:0x0179, B:77:0x017f, B:79:0x0183, B:81:0x0187, B:82:0x018f, B:84:0x0193, B:86:0x0199, B:101:0x0208, B:102:0x020c, B:103:0x0210, B:104:0x0214, B:105:0x0218, B:106:0x021c, B:87:0x01ed), top: B:143:0x0179, inners: #18, #17, #16 }] */
    public static oh.b e(byte[] bArr) {
        Object obj;
        long j10;
        char c10;
        char c11;
        int i10;
        long jCurrentTimeMillis;
        long j11;
        Context context;
        Class cls;
        Object objB;
        ph.e.d();
        oh.b bVar = new oh.b();
        synchronized (f15141b) {
            f15148i = bArr;
            f15143d = 0;
            bVar.f15106d = bArr.length;
        }
        Object obj2 = f15140a;
        synchronized (obj2) {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = f15145f;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    f15145f = null;
                    j10 = 0;
                    f15146g = 0L;
                    f15147h = 0L;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    f15142c = -1;
                    try {
                        try {
                            if (f()) {
                                c10 = 5;
                                try {
                                    c11 = 3;
                                    try {
                                        SpdyAgent spdyAgent = SpdyAgent.getInstance(fh.c.E.f13359b, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
                                        if (k.b().a()) {
                                            spdyAgent.setAccsSslCallback(new a());
                                        }
                                        j jVarA = j.a();
                                        if (jVarA.f15126b == null) {
                                            jVarA.f15126b = jVarA.c();
                                        }
                                        h hVar = jVarA.f15126b;
                                        String str = hVar.f15114a;
                                        int i11 = hVar.f15115b;
                                        i10 = 0;
                                        try {
                                            j10 = 0;
                                            ph.e.f("TnetUtil", "host", str, "port", Integer.valueOf(i11));
                                            b bVar2 = new b();
                                            bVar2.f15151b = "accs_ssl_key2_" + str;
                                            SessionInfo sessionInfo = new SessionInfo(str, i11, (String) null, (String) null, 0, (Object) null, bVar2, 4240);
                                            if (k.b().a()) {
                                                sessionInfo.setPubKeySeqNum(8);
                                            } else {
                                                sessionInfo.setPubKeySeqNum(9);
                                            }
                                            sessionInfo.setConnectionTimeoutMs(10000);
                                            synchronized (f15141b) {
                                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                                f15144e = spdyAgent.createSession(sessionInfo);
                                                bVar.f15104b = System.currentTimeMillis() - jCurrentTimeMillis3;
                                            }
                                            ph.e.f("TnetUtil", "createSession");
                                            f15140a.wait(FelinCountDownView.MIN_MILL);
                                        } catch (Exception e10) {
                                            e = e10;
                                            j10 = 0;
                                            a();
                                            Object[] objArr = new Object[2];
                                            objArr[i10] = "CreateSession Exception";
                                            objArr[1] = e;
                                            ph.e.i("TnetUtil", objArr);
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        j10 = 0;
                                        i10 = 0;
                                        a();
                                        Object[] objArr2 = new Object[2];
                                        objArr2[i10] = "CreateSession Exception";
                                        objArr2[1] = e;
                                        ph.e.i("TnetUtil", objArr2);
                                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                                        if (jCurrentTimeMillis >= FelinCountDownView.MIN_MILL) {
                                            a();
                                            Object[] objArr3 = new Object[1];
                                            objArr3[i10] = "WAIT_TIMEOUT";
                                            ph.e.m("TnetUtil", objArr3);
                                        }
                                        j11 = f15143d;
                                        String str2 = oh.a.f15094a;
                                        context = fh.c.E.f13359b;
                                        if (context != null) {
                                            if (!oh.a.f15096c) {
                                                boolean z10 = FlowCenter.isMainProcess;
                                                oh.a.f15097d = FlowCenter.class;
                                                oh.a.f15096c = true;
                                            }
                                            cls = oh.a.f15097d;
                                            if (cls != null) {
                                                Long lValueOf = Long.valueOf(j11);
                                                Long lValueOf2 = Long.valueOf(oh.a.f15095b);
                                                Object[] objArr4 = new Object[4];
                                                objArr4[i10] = "sendBytes";
                                                objArr4[1] = lValueOf;
                                                objArr4[2] = "mReceivedDataLen";
                                                objArr4[c11] = lValueOf2;
                                                ph.e.f(CodeInputView.EMPTY_TEXT, objArr4);
                                                Long lValueOf3 = Long.valueOf(j11);
                                                Long lValueOf4 = Long.valueOf(oh.a.f15095b);
                                                Object[] objArr5 = new Object[6];
                                                objArr5[i10] = context;
                                                objArr5[1] = "ut";
                                                objArr5[2] = Boolean.TRUE;
                                                objArr5[c11] = "ut";
                                                objArr5[4] = lValueOf3;
                                                objArr5[c10] = lValueOf4;
                                                Class<?>[] clsArr = new Class[6];
                                                clsArr[i10] = Context.class;
                                                clsArr[1] = String.class;
                                                clsArr[2] = Boolean.TYPE;
                                                clsArr[c11] = String.class;
                                                Class<?> cls2 = Long.TYPE;
                                                clsArr[4] = cls2;
                                                clsArr[c10] = cls2;
                                                try {
                                                    try {
                                                        try {
                                                            Method declaredMethod = objB.getClass().getDeclaredMethod("commitFlow", clsArr);
                                                            declaredMethod.setAccessible(true);
                                                            declaredMethod.invoke(objB, objArr5);
                                                        } catch (IllegalAccessException e12) {
                                                            e12.printStackTrace();
                                                        } catch (SecurityException e13) {
                                                            e13.printStackTrace();
                                                        }
                                                    } catch (IllegalArgumentException e14) {
                                                        e14.printStackTrace();
                                                    } catch (InvocationTargetException e15) {
                                                        e15.printStackTrace();
                                                    }
                                                } catch (NoSuchMethodException e16) {
                                                    e16.printStackTrace();
                                                } catch (Throwable th2) {
                                                    th2.printStackTrace();
                                                }
                                            }
                                        }
                                        oh.a.f15095b = j10;
                                        synchronized (f15141b) {
                                            f15148i = null;
                                            f15143d = i10;
                                            bVar.f15103a = f15142c;
                                            bVar.f15105c = jCurrentTimeMillis;
                                            bVar.f15107e = oh.a.f15094a;
                                            oh.a.f15094a = null;
                                            Boolean boolValueOf = Boolean.valueOf(bVar.a());
                                            Integer numValueOf = Integer.valueOf(bVar.f15103a);
                                            Long lValueOf5 = Long.valueOf(bVar.f15105c);
                                            Object[] objArr6 = new Object[6];
                                            objArr6[i10] = "PostData isSuccess";
                                            objArr6[1] = boolValueOf;
                                            objArr6[2] = "errCode";
                                            objArr6[c11] = numValueOf;
                                            objArr6[4] = "rt";
                                            objArr6[c10] = lValueOf5;
                                            ph.e.f("TnetUtil", objArr6);
                                            return bVar;
                                        }
                                    }
                                } catch (Exception e17) {
                                    e = e17;
                                    c11 = 3;
                                    i10 = 0;
                                    a();
                                    Object[] objArr7 = new Object[2];
                                    objArr7[i10] = "CreateSession Exception";
                                    objArr7[1] = e;
                                    ph.e.i("TnetUtil", objArr7);
                                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                                    if (jCurrentTimeMillis >= FelinCountDownView.MIN_MILL) {
                                        a();
                                        Object[] objArr8 = new Object[1];
                                        objArr8[i10] = "WAIT_TIMEOUT";
                                        ph.e.m("TnetUtil", objArr8);
                                    }
                                    j11 = f15143d;
                                    String str3 = oh.a.f15094a;
                                    context = fh.c.E.f13359b;
                                    if (context != null) {
                                        if (!oh.a.f15096c) {
                                            boolean z11 = FlowCenter.isMainProcess;
                                            oh.a.f15097d = FlowCenter.class;
                                            oh.a.f15096c = true;
                                        }
                                        cls = oh.a.f15097d;
                                        if (cls != null) {
                                            Long lValueOf6 = Long.valueOf(j11);
                                            Long lValueOf7 = Long.valueOf(oh.a.f15095b);
                                            Object[] objArr9 = new Object[4];
                                            objArr9[i10] = "sendBytes";
                                            objArr9[1] = lValueOf6;
                                            objArr9[2] = "mReceivedDataLen";
                                            objArr9[c11] = lValueOf7;
                                            ph.e.f(CodeInputView.EMPTY_TEXT, objArr9);
                                            Long lValueOf8 = Long.valueOf(j11);
                                            Long lValueOf9 = Long.valueOf(oh.a.f15095b);
                                            Object[] objArr10 = new Object[6];
                                            objArr10[i10] = context;
                                            objArr10[1] = "ut";
                                            objArr10[2] = Boolean.TRUE;
                                            objArr10[c11] = "ut";
                                            objArr10[4] = lValueOf8;
                                            objArr10[c10] = lValueOf9;
                                            Class<?>[] clsArr2 = new Class[6];
                                            clsArr2[i10] = Context.class;
                                            clsArr2[1] = String.class;
                                            clsArr2[2] = Boolean.TYPE;
                                            clsArr2[c11] = String.class;
                                            Class<?> cls3 = Long.TYPE;
                                            clsArr2[4] = cls3;
                                            clsArr2[c10] = cls3;
                                            Method declaredMethod2 = objB.getClass().getDeclaredMethod("commitFlow", clsArr2);
                                            declaredMethod2.setAccessible(true);
                                            declaredMethod2.invoke(objB, objArr10);
                                        }
                                    }
                                    oh.a.f15095b = j10;
                                    synchronized (f15141b) {
                                        f15148i = null;
                                        f15143d = i10;
                                        bVar.f15103a = f15142c;
                                        bVar.f15105c = jCurrentTimeMillis;
                                        bVar.f15107e = oh.a.f15094a;
                                        oh.a.f15094a = null;
                                        Boolean boolValueOf2 = Boolean.valueOf(bVar.a());
                                        Integer numValueOf2 = Integer.valueOf(bVar.f15103a);
                                        Long lValueOf10 = Long.valueOf(bVar.f15105c);
                                        Object[] objArr11 = new Object[6];
                                        objArr11[i10] = "PostData isSuccess";
                                        objArr11[1] = boolValueOf2;
                                        objArr11[2] = "errCode";
                                        objArr11[c11] = numValueOf2;
                                        objArr11[4] = "rt";
                                        objArr11[c10] = lValueOf10;
                                        ph.e.f("TnetUtil", objArr11);
                                        return bVar;
                                    }
                                }
                            } else {
                                j10 = 0;
                                c10 = 5;
                                c11 = 3;
                                i10 = 0;
                                if (f15144e == null || (f15149j && !fh.c.E.f13383z)) {
                                    a();
                                } else {
                                    d(f15144e);
                                    f15140a.wait(FelinCountDownView.MIN_MILL);
                                }
                            }
                        } catch (Exception e18) {
                            e = e18;
                        }
                    } catch (Exception e19) {
                        e = e19;
                        c10 = 5;
                    }
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    if (jCurrentTimeMillis >= FelinCountDownView.MIN_MILL) {
                        a();
                        Object[] objArr12 = new Object[1];
                        objArr12[i10] = "WAIT_TIMEOUT";
                        ph.e.m("TnetUtil", objArr12);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = bArr;
            }
        }
        j11 = f15143d;
        String str4 = oh.a.f15094a;
        try {
            context = fh.c.E.f13359b;
            if (context != null) {
                if (!oh.a.f15096c && oh.a.f15097d != null) {
                    boolean z12 = FlowCenter.isMainProcess;
                    oh.a.f15097d = FlowCenter.class;
                    oh.a.f15096c = true;
                }
                cls = oh.a.f15097d;
                if (cls != null && (objB = ph.k.b(cls)) != null) {
                    Long lValueOf11 = Long.valueOf(j11);
                    Long lValueOf12 = Long.valueOf(oh.a.f15095b);
                    Object[] objArr13 = new Object[4];
                    objArr13[i10] = "sendBytes";
                    objArr13[1] = lValueOf11;
                    objArr13[2] = "mReceivedDataLen";
                    objArr13[c11] = lValueOf12;
                    ph.e.f(CodeInputView.EMPTY_TEXT, objArr13);
                    Long lValueOf13 = Long.valueOf(j11);
                    Long lValueOf14 = Long.valueOf(oh.a.f15095b);
                    Object[] objArr14 = new Object[6];
                    objArr14[i10] = context;
                    objArr14[1] = "ut";
                    objArr14[2] = Boolean.TRUE;
                    objArr14[c11] = "ut";
                    objArr14[4] = lValueOf13;
                    objArr14[c10] = lValueOf14;
                    Class<?>[] clsArr3 = new Class[6];
                    clsArr3[i10] = Context.class;
                    clsArr3[1] = String.class;
                    clsArr3[2] = Boolean.TYPE;
                    clsArr3[c11] = String.class;
                    Class<?> cls4 = Long.TYPE;
                    clsArr3[4] = cls4;
                    clsArr3[c10] = cls4;
                    Method declaredMethod3 = objB.getClass().getDeclaredMethod("commitFlow", clsArr3);
                    declaredMethod3.setAccessible(true);
                    declaredMethod3.invoke(objB, objArr14);
                }
            }
        } catch (Throwable unused2) {
        }
        oh.a.f15095b = j10;
        synchronized (f15141b) {
            f15148i = null;
            f15143d = i10;
        }
        bVar.f15103a = f15142c;
        bVar.f15105c = jCurrentTimeMillis;
        bVar.f15107e = oh.a.f15094a;
        oh.a.f15094a = null;
        Boolean boolValueOf3 = Boolean.valueOf(bVar.a());
        Integer numValueOf3 = Integer.valueOf(bVar.f15103a);
        Long lValueOf15 = Long.valueOf(bVar.f15105c);
        Object[] objArr15 = new Object[6];
        objArr15[i10] = "PostData isSuccess";
        objArr15[1] = boolValueOf3;
        objArr15[2] = "errCode";
        objArr15[c11] = numValueOf3;
        objArr15[4] = "rt";
        objArr15[c10] = lValueOf15;
        ph.e.f("TnetUtil", objArr15);
        return bVar;
    }

    public static boolean f() {
        if (f15144e == null) {
            return f15149j || fh.c.E.f13383z;
        }
        return false;
    }

    public static class b implements SessionCb, SessionExtraCb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f15150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f15151b;

        public final byte[] getSSLMeta(SpdySession spdySession) {
            Object obj;
            if (!k.b().a()) {
                return this.f15150a;
            }
            k kVarB = k.b();
            String str = this.f15151b;
            Method method = kVarB.f15137f;
            byte[] bArr = null;
            if (method != null && (obj = kVarB.f15135d) != null) {
                try {
                    Object objInvoke = method.invoke(obj, str);
                    if (objInvoke != null) {
                        bArr = (byte[]) objInvoke;
                    }
                } catch (Throwable th2) {
                    ph.e.h(null, th2, new Object[0]);
                }
            }
            return bArr != null ? bArr : new byte[0];
        }

        /* JADX WARN: Code duplicated, block: B:14:0x002c  */
        public final int putSSLMeta(SpdySession spdySession, byte[] bArr) {
            int iIntValue;
            Object obj;
            if (!k.b().a()) {
                this.f15150a = bArr;
                return 0;
            }
            if (bArr == null) {
                return -1;
            }
            k kVarB = k.b();
            String str = this.f15151b;
            Method method = kVarB.f15136e;
            if (method == null || (obj = kVarB.f15135d) == null) {
                iIntValue = 0;
            } else {
                try {
                    Object objInvoke = method.invoke(obj, str, bArr);
                    if (objInvoke == null) {
                        iIntValue = 0;
                    } else {
                        Integer num = (Integer) objInvoke;
                        iIntValue = num.intValue();
                        ph.e.f(CodeInputView.EMPTY_TEXT, "ret", num);
                    }
                } catch (Throwable th2) {
                    ph.e.h(null, th2, new Object[0]);
                    iIntValue = -1;
                }
            }
            return iIntValue == 0 ? -1 : 0;
        }

        public final void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i10, int i11, int i12, int i13, byte[] bArr) {
            if (spdySession != l.f15144e) {
                ph.e.m("TnetUtil", "[spdyCustomControlFrameRecvCallback] session != spdySessionUT");
                return;
            }
            if (l.f15145f == null) {
                l.f15145f = new ByteArrayOutputStream(1024);
                l.f15147h = (bArr == null || bArr.length < 12) ? -1L : io.reactivex.internal.util.b.d(1, 3, bArr);
            }
            if (l.f15147h == -1) {
                l.f15142c = -1;
                l.a();
                l.c();
                return;
            }
            try {
                l.f15145f.write(bArr);
            } catch (IOException unused) {
            }
            long length = l.f15146g + ((long) bArr.length);
            l.f15146g = length;
            if (l.f15147h == length - 8) {
                try {
                    l.f15145f.flush();
                } catch (IOException unused2) {
                }
                byte[] byteArray = l.f15145f.toByteArray();
                try {
                    l.f15145f.close();
                } catch (IOException unused3) {
                }
                int iF = oh.a.f(byteArray);
                l.f15142c = iF;
                if (iF != 0) {
                    l.a();
                }
                l.c();
            }
        }

        public final void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i10) {
            if (spdySession == l.f15144e) {
                l.f15142c = i10;
                if (!com.alibaba.analytics.core.config.e.f8895a) {
                    l.a();
                    return;
                }
                synchronized (l.f15141b) {
                    l.f15144e = null;
                }
            }
        }

        public final void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
            if (spdySession == l.f15144e) {
                l.d(spdySession);
            }
        }

        public final void spdySessionFailedError(SpdySession spdySession, int i10, Object obj) {
            if (spdySession == l.f15144e) {
                l.f15142c = i10;
                l.a();
            }
        }

        public final void spdySessionOnWritable(SpdySession spdySession, Object obj, int i10) {
            if (spdySession == l.f15144e) {
                l.d(spdySession);
            }
        }

        public final void bioPingRecvCallback(SpdySession spdySession, int i10) {
        }

        public final void spdyPingRecvCallback(SpdySession spdySession, long j10, Object obj) {
        }

        public final void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i10, int i11) {
        }
    }
}
