package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.Service;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.facebook.AccessToken;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.internal.measurement.zzbt;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzga;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzhf;
import com.google.android.gms.internal.measurement.zzhq;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzpk;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpq;
import com.google.android.gms.internal.measurement.zzpz;
import com.google.android.gms.internal.measurement.zzqu;
import com.google.android.gms.internal.measurement.zzrd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.downloader.util.DownloadErrorCode;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m9 implements r5 {
    public static volatile m9 F;
    public final HashMap A;
    public final HashMap B;
    public f7 C;
    public String D;
    public final com.alibaba.android.umbrella.performance.c E;
    public final q4 a;
    public final u3 b;
    public j c;
    public x3 d;
    public a9 e;
    public b f;
    public final o9 g;
    public e7 h;
    public j8 i;
    public final e9 j;
    public g4 k;
    public final x4 l;
    public boolean m = false;
    public boolean n;

    @VisibleForTesting
    public long o;
    public ArrayList p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public FileLock v;
    public FileChannel w;
    public ArrayList x;
    public ArrayList y;
    public long z;

    public m9(n9 n9Var) {
        com.alibaba.android.umbrella.performance.c cVar = new com.alibaba.android.umbrella.performance.c();
        cVar.a = this;
        this.E = cVar;
        this.l = x4.r(n9Var.a, null, null);
        this.z = -1L;
        this.j = new e9(this);
        o9 o9Var = new o9(this);
        o9Var.i();
        this.g = o9Var;
        u3 u3Var = new u3(this);
        u3Var.i();
        this.b = u3Var;
        q4 q4Var = new q4(this);
        q4Var.i();
        this.a = q4Var;
        this.A = new HashMap();
        this.B = new HashMap();
        f().o(new f9(this, n9Var));
    }

    public static final boolean H(zzq zzqVar) {
        return (TextUtils.isEmpty(zzqVar.zzb) && TextUtils.isEmpty(zzqVar.zzq)) ? false : true;
    }

    public static final void I(c9 c9Var) {
        if (c9Var == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (!c9Var.c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(c9Var.getClass())));
        }
    }

    public static m9 O(Service service) {
        com.google.android.gms.common.internal.g.i(service);
        com.google.android.gms.common.internal.g.i(service.getApplicationContext());
        if (F == null) {
            synchronized (m9.class) {
                try {
                    if (F == null) {
                        F = new m9(new n9(service));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return F;
    }

    @VisibleForTesting
    public static final void x(zzfs zzfsVar, int i, String str) {
        List listZzp = zzfsVar.zzp();
        for (int i2 = 0; i2 < listZzp.size(); i2++) {
            if ("_err".equals(((zzfx) listZzp.get(i2)).zzg())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzfw zzfwVarZze = zzfx.zze();
        zzfwVarZze.zzj("_err");
        zzfwVarZze.zzi(i);
        zzfx zzfxVar = (zzfx) zzfwVarZze.zzaD();
        com.google.android.gms.internal.measurement.zzfw zzfwVarZze2 = zzfx.zze();
        zzfwVarZze2.zzj("_ev");
        zzfwVarZze2.zzk(str);
        zzfx zzfxVar2 = (zzfx) zzfwVarZze2.zzaD();
        zzfsVar.zzf(zzfxVar);
        zzfsVar.zzf(zzfxVar2);
    }

    @VisibleForTesting
    public static final void y(zzfs zzfsVar, @NonNull String str) {
        List listZzp = zzfsVar.zzp();
        for (int i = 0; i < listZzp.size(); i++) {
            if (str.equals(((zzfx) listZzp.get(i)).zzg())) {
                zzfsVar.zzh(i);
                return;
            }
        }
    }

    @WorkerThread
    public final Boolean A(t5 t5Var) {
        try {
            long jF = t5Var.F();
            x4 x4Var = this.l;
            if (jF != -2147483648L) {
                if (t5Var.F() == gi1.c.a(x4Var.a).b(0, t5Var.J()).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = gi1.c.a(x4Var.a).b(0, t5Var.J()).versionName;
                String strL = t5Var.L();
                if (strL != null && strL.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @WorkerThread
    public final void B() {
        f().g();
        if (this.s || this.t || this.u) {
            p3 p3VarD = d();
            p3VarD.n.d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.s), Boolean.valueOf(this.t), Boolean.valueOf(this.u));
            return;
        }
        d().n.a("Stopping uploading service(s)");
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ArrayList arrayList2 = this.p;
        com.google.android.gms.common.internal.g.i(arrayList2);
        arrayList2.clear();
    }

    @VisibleForTesting
    public final void C(zzgc zzgcVar, long j, boolean z) {
        q9 q9Var;
        Object obj;
        j jVar = this.c;
        I(jVar);
        String str = true != z ? "_lte" : "_se";
        q9 q9VarD = jVar.D(zzgcVar.zzaq(), str);
        if (q9VarD == null || (obj = q9VarD.e) == null) {
            String strZzaq = zzgcVar.zzaq();
            ((ei1.c) a()).getClass();
            q9Var = new q9(strZzaq, "auto", str, System.currentTimeMillis(), Long.valueOf(j));
        } else {
            String strZzaq2 = zzgcVar.zzaq();
            ((ei1.c) a()).getClass();
            q9Var = new q9(strZzaq2, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        }
        zzgl zzglVarZzd = zzgm.zzd();
        zzglVarZzd.zzf(str);
        ((ei1.c) a()).getClass();
        zzglVarZzd.zzg(System.currentTimeMillis());
        Object obj2 = q9Var.e;
        zzglVarZzd.zze(((Long) obj2).longValue());
        zzgm zzgmVar = (zzgm) zzglVarZzd.zzaD();
        int iU = o9.u(zzgcVar, str);
        if (iU >= 0) {
            zzgcVar.zzan(iU, zzgmVar);
        } else {
            zzgcVar.zzm(zzgmVar);
        }
        if (j > 0) {
            j jVar2 = this.c;
            I(jVar2);
            jVar2.q(q9Var);
            d().n.c(true != z ? "lifetime" : "session-scoped", obj2, "Updated engagement user property. scope, value");
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0092  */
    @WorkerThread
    public final void D() {
        boolean z;
        long jMax;
        long jMax2;
        f().g();
        g();
        if (this.o > 0) {
            ((ei1.c) a()).getClass();
            long jAbs = 3600000 - Math.abs(SystemClock.elapsedRealtime() - this.o);
            if (jAbs > 0) {
                d().n.b(Long.valueOf(jAbs), "Upload has been suspended. Will update scheduling later in approximately ms");
                M().a();
                a9 a9Var = this.e;
                I(a9Var);
                a9Var.k();
                return;
            }
            this.o = 0L;
        }
        if (!this.l.h() || !F()) {
            d().n.a("Nothing to upload or uploading impossible");
            M().a();
            a9 a9Var2 = this.e;
            I(a9Var2);
            a9Var2.k();
            return;
        }
        ((ei1.c) a()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        K();
        long jMax3 = Math.max(0L, ((Long) g3.B.a(null)).longValue());
        j jVar = this.c;
        I(jVar);
        if (jVar.t("select count(1) > 0 from raw_events where realtime = 1", null) != 0) {
            z = true;
        } else {
            j jVar2 = this.c;
            I(jVar2);
            if (jVar2.t("select count(1) > 0 from queue where has_realtime = 1", null) != 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            String strH = K().h("debug.firebase.analytics.app");
            if (TextUtils.isEmpty(strH) || ".none.".equals(strH)) {
                K();
                jMax = Math.max(0L, ((Long) g3.v.a(null)).longValue());
            } else {
                K();
                jMax = Math.max(0L, ((Long) g3.w.a(null)).longValue());
            }
        } else {
            K();
            jMax = Math.max(0L, ((Long) g3.u.a(null)).longValue());
        }
        long jA = this.i.g.a();
        long jA2 = this.i.h.a();
        j jVar3 = this.c;
        I(jVar3);
        long j = jMax;
        long jV = jVar3.v("select max(bundle_end_timestamp) from queue", null, 0L);
        j jVar4 = this.c;
        I(jVar4);
        long jMax4 = Math.max(jV, jVar4.v("select max(timestamp) from raw_events", null, 0L));
        o9 o9Var = this.g;
        if (jMax4 != 0) {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jA - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jA2 - jCurrentTimeMillis);
            jMax2 = jMax3 + jAbs2;
            long jMax5 = Math.max(jAbs3, jAbs4);
            if (z && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + j;
            }
            I(o9Var);
            if (!o9Var.J(jMax5, j)) {
                jMax2 = jMax5 + j;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    K();
                    if (i >= Math.min(20, Math.max(0, ((Integer) g3.D.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    K();
                    jMax2 += Math.max(0L, ((Long) g3.C.a(null)).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            jMax2 = 0;
            break;
        }
        if (jMax2 == 0) {
            d().n.a("Next upload time is 0");
            M().a();
            a9 a9Var3 = this.e;
            I(a9Var3);
            a9Var3.k();
            return;
        }
        u3 u3Var = this.b;
        I(u3Var);
        if (!u3Var.k()) {
            d().n.a("No network");
            x3 x3VarM = M();
            m9 m9Var = x3VarM.a;
            m9Var.g();
            m9Var.f().g();
            if (!x3VarM.b) {
                m9Var.l.a.registerReceiver(x3VarM, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                u3 u3Var2 = m9Var.b;
                I(u3Var2);
                x3VarM.c = u3Var2.k();
                m9Var.d().n.b(Boolean.valueOf(x3VarM.c), "Registering connectivity change receiver. Network connected");
                x3VarM.b = true;
            }
            a9 a9Var4 = this.e;
            I(a9Var4);
            a9Var4.k();
            return;
        }
        long jA3 = this.i.f.a();
        K();
        long jMax6 = Math.max(0L, ((Long) g3.s.a(null)).longValue());
        I(o9Var);
        if (!o9Var.J(jA3, jMax6)) {
            jMax2 = Math.max(jMax2, jA3 + jMax6);
        }
        M().a();
        ((ei1.c) a()).getClass();
        long jCurrentTimeMillis2 = jMax2 - System.currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            K();
            jCurrentTimeMillis2 = Math.max(0L, ((Long) g3.x.a(null)).longValue());
            a4 a4Var = this.i.g;
            ((ei1.c) a()).getClass();
            a4Var.b(System.currentTimeMillis());
        }
        d().n.b(Long.valueOf(jCurrentTimeMillis2), "Upload scheduled in approximately ms");
        a9 a9Var5 = this.e;
        I(a9Var5);
        a9Var5.h();
        x4 x4Var = a9Var5.a;
        x4Var.getClass();
        Context context = x4Var.a;
        boolean zT = s9.T(context);
        p3 p3Var = x4Var.i;
        if (!zT) {
            x4.k(p3Var);
            p3Var.m.a("Receiver not registered/enabled");
        }
        if (!s9.U(context)) {
            x4.k(p3Var);
            p3Var.m.a("Service not registered/enabled");
        }
        a9Var5.k();
        x4.k(p3Var);
        p3Var.n.b(Long.valueOf(jCurrentTimeMillis2), "Scheduling upload, millis");
        x4Var.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + jCurrentTimeMillis2;
        if (jCurrentTimeMillis2 < Math.max(0L, ((Long) g3.y.a(null)).longValue()) && a9Var5.n().c == 0) {
            a9Var5.n().c(jCurrentTimeMillis2);
        }
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = a9Var5.d;
            if (alarmManager != null) {
                alarmManager.setInexactRepeating(2, jElapsedRealtime, Math.max(((Long) g3.t.a(null)).longValue(), jCurrentTimeMillis2), a9Var5.m());
                return;
            }
            return;
        }
        ComponentName componentName = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iL = a9Var5.l();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        zzbt.zza(context, new JobInfo.Builder(iL, componentName).setMinimumLatency(jCurrentTimeMillis2).setOverrideDeadline(jCurrentTimeMillis2 + jCurrentTimeMillis2).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a0 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x03b9 A[Catch: all -> 0x00f7, TRY_ENTER, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x03cb A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x03db  */
    /* JADX WARN: Code duplicated, block: B:114:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:115:0x03e6 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0419  */
    /* JADX WARN: Code duplicated, block: B:124:0x041a A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x042b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0432 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x043c A[Catch: all -> 0x00f7, LOOP:5: B:127:0x042c->B:131:0x043c, LOOP_END, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0459  */
    /* JADX WARN: Code duplicated, block: B:136:0x0468 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0477  */
    /* JADX WARN: Code duplicated, block: B:139:0x0479 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0496 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:149:0x04ae A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x04bc A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:154:0x04cd A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x04ea A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0543 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x054c A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0552 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x055b  */
    /* JADX WARN: Code duplicated, block: B:279:0x08ab A[PHI: r2
      0x08ab: PHI (r2v24 com.google.android.gms.measurement.internal.p) = (r2v23 com.google.android.gms.measurement.internal.p), (r2v37 com.google.android.gms.measurement.internal.p) binds: [B:275:0x0855, B:277:0x086a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:429:0x03e1 A[EDGE_INSN: B:429:0x03e1->B:112:0x03e1 BREAK  A[LOOP:4: B:102:0x03ac->B:111:0x03dc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x03dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x056b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x036f A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0387 A[Catch: all -> 0x00f7, TryCatch #3 {all -> 0x00f7, blocks: (B:3:0x0010, B:5:0x0025, B:8:0x002d, B:9:0x003f, B:12:0x005f, B:15:0x0084, B:17:0x00bc, B:20:0x00d2, B:22:0x00dc, B:162:0x0512, B:27:0x010c, B:29:0x0122, B:32:0x0142, B:34:0x0148, B:36:0x0158, B:38:0x0166, B:40:0x0176, B:41:0x0181, B:42:0x0184, B:45:0x0199, B:54:0x01c9, B:57:0x01d3, B:59:0x01e1, B:64:0x022f, B:60:0x01ff, B:62:0x020f, B:68:0x0238, B:71:0x0269, B:72:0x0291, B:74:0x02cb, B:76:0x02d1, B:79:0x02dd, B:81:0x0315, B:82:0x0330, B:84:0x0336, B:86:0x0346, B:91:0x035e, B:87:0x034e, B:95:0x0367, B:98:0x036f, B:99:0x0387, B:101:0x03a0, B:102:0x03ac, B:105:0x03b9, B:111:0x03dc, B:108:0x03cb, B:134:0x045c, B:136:0x0468, B:139:0x0479, B:141:0x048a, B:143:0x0496, B:161:0x04fe, B:149:0x04ae, B:151:0x04bc, B:154:0x04cd, B:156:0x04de, B:158:0x04ea, B:115:0x03e6, B:117:0x03f2, B:119:0x03fe, B:132:0x0442, B:124:0x041a, B:127:0x042c, B:129:0x0432, B:131:0x043c, B:165:0x0524, B:167:0x0532, B:169:0x053b, B:180:0x056b, B:170:0x0543, B:172:0x054c, B:174:0x0552, B:177:0x055e, B:179:0x0566, B:181:0x056e, B:182:0x057a, B:185:0x0582, B:187:0x0594, B:188:0x05a0, B:190:0x05a8, B:194:0x05cd, B:196:0x05d6, B:198:0x05f2, B:200:0x0601, B:202:0x0607, B:204:0x0611, B:205:0x063a, B:207:0x0640, B:209:0x064e, B:210:0x0652, B:211:0x0655, B:212:0x0658, B:213:0x0666, B:215:0x066c, B:217:0x067c, B:218:0x0683, B:220:0x068f, B:221:0x0696, B:222:0x0699, B:224:0x06d9, B:225:0x06ec, B:227:0x06f2, B:230:0x070d, B:232:0x0726, B:234:0x073c, B:237:0x0744, B:239:0x0748, B:241:0x074c, B:243:0x0756, B:244:0x075e, B:246:0x0762, B:248:0x0768, B:249:0x0774, B:250:0x077d, B:316:0x09e3, B:253:0x0789, B:255:0x07a0, B:260:0x07bb, B:262:0x07e4, B:263:0x07ec, B:265:0x07f2, B:267:0x0804, B:273:0x0828, B:274:0x084b, B:276:0x0857, B:278:0x086c, B:280:0x08ad, B:286:0x08c7, B:288:0x08d2, B:290:0x08d6, B:292:0x08da, B:294:0x08de, B:295:0x08ea, B:296:0x08ef, B:298:0x08f5, B:300:0x090e, B:301:0x0913, B:315:0x09e0, B:302:0x0951, B:304:0x0958, B:308:0x096c, B:310:0x098e, B:311:0x0995, B:314:0x09d4, B:305:0x095d, B:271:0x0815, B:258:0x07a6, B:317:0x09ee, B:319:0x09fd, B:320:0x0a03, B:321:0x0a0b, B:323:0x0a11, B:326:0x0a2c, B:328:0x0a3d, B:348:0x0ac6, B:350:0x0acc, B:352:0x0ae0, B:355:0x0ae7, B:360:0x0b16, B:362:0x0b1d, B:364:0x0b39, B:366:0x0b60, B:369:0x0b94, B:370:0x0b98, B:371:0x0ba3, B:373:0x0be4, B:374:0x0bf2, B:376:0x0c01, B:379:0x0c18, B:381:0x0c2f, B:368:0x0b73, B:382:0x0c45, B:383:0x0c4a, B:356:0x0aef, B:358:0x0afb, B:359:0x0aff, B:384:0x0c4b, B:385:0x0c64, B:388:0x0c6c, B:389:0x0c71, B:390:0x0c81, B:392:0x0c9b, B:393:0x0cb6, B:394:0x0cbf, B:398:0x0cdd, B:397:0x0cca, B:329:0x0a56, B:331:0x0a5c, B:333:0x0a6c, B:335:0x0a73, B:341:0x0a89, B:343:0x0a90, B:345:0x0ab7, B:347:0x0abe, B:346:0x0abb, B:342:0x0a8d, B:334:0x0a70, B:191:0x05ad, B:193:0x05b3, B:401:0x0cf0), top: B:412:0x0010, inners: #0, #1, #2, #4 }] */
    @WorkerThread
    public final boolean E(long j) {
        int i;
        int i2;
        x4 x4Var;
        q4 q4Var;
        o9 o9Var;
        long j2;
        q4 q4Var2;
        long j3;
        long j4;
        int iP;
        k9 k9Var;
        q4 q4Var3;
        long jZzb;
        zzfx zzfxVarL;
        Long lValueOf;
        String str;
        zzgc zzgcVar;
        zzfs zzfsVar;
        int i3;
        zzfs zzfsVar2;
        ArrayList arrayList;
        int i4;
        int i5;
        int i6;
        String strZzh;
        int iCharCount;
        int iCodePointAt;
        boolean z;
        String str2 = "1";
        String str3 = "_ai";
        j jVar = this.c;
        I(jVar);
        jVar.K();
        try {
            k9 k9Var2 = new k9(this);
            j jVar2 = this.c;
            I(jVar2);
            jVar2.r(j, this.z, k9Var2);
            ArrayList arrayList2 = k9Var2.c;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                zzgc zzgcVar2 = (zzgc) k9Var2.a.zzbB();
                zzgcVar2.zzr();
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                zzfs zzfsVar3 = null;
                int i10 = -1;
                zzfs zzfsVar4 = null;
                int i11 = -1;
                while (true) {
                    int size = k9Var2.c.size();
                    i = i8;
                    i2 = i9;
                    x4Var = this.l;
                    q4Var = this.a;
                    zzfs zzfsVar5 = zzfsVar3;
                    int i12 = i10;
                    o9Var = this.g;
                    if (i7 >= size) {
                        break;
                    }
                    zzfs zzfsVar6 = (zzfs) ((zzft) k9Var2.c.get(i7)).zzbB();
                    I(q4Var);
                    zzfs zzfsVar7 = zzfsVar4;
                    if (q4Var.t(k9Var2.a.zzy(), zzfsVar6.zzo())) {
                        d().m().c(p3.n(k9Var2.a.zzy()), x4Var.q().d(zzfsVar6.zzo()), "Dropping blocked raw event. appId");
                        I(q4Var);
                        if (!str2.equals(q4Var.e(k9Var2.a.zzy(), "measurement.upload.blacklist_internal"))) {
                            I(q4Var);
                            if (!str2.equals(q4Var.e(k9Var2.a.zzy(), "measurement.upload.blacklist_public")) && !"_err".equals(zzfsVar6.zzo())) {
                                Q();
                                s9.w(this.E, k9Var2.a.zzy(), 11, "_ev", zzfsVar6.zzo(), 0);
                            }
                        }
                        str = str3;
                        i3 = i7;
                        i8 = i;
                        zzfsVar3 = zzfsVar5;
                        i10 = i12;
                        zzfsVar4 = zzfsVar7;
                    } else {
                        if (zzfsVar6.zzo().equals(t0.a(str3, v5.c, v5.a))) {
                            zzfsVar6.zzi(str3);
                            d().l().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(d().r(), 5)) {
                                for (int i13 = 0; i13 < zzfsVar6.zza(); i13++) {
                                    if (FirebaseAnalytics.Param.AD_PLATFORM.equals(zzfsVar6.zzn(i13).zzg()) && !zzfsVar6.zzn(i13).zzh().isEmpty() && "admob".equalsIgnoreCase(zzfsVar6.zzn(i13).zzh())) {
                                        d().k.a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                }
                            }
                        }
                        I(q4Var);
                        boolean zS = q4Var.s(k9Var2.a.zzy(), zzfsVar6.zzo());
                        if (!zS) {
                            I(o9Var);
                            String strZzo = zzfsVar6.zzo();
                            com.google.android.gms.common.internal.g.e(strZzo);
                            if (strZzo.hashCode() != 95027 || !strZzo.equals("_ui")) {
                                str = str3;
                                i7 = i7;
                                zS = false;
                                zzgcVar2 = zzgcVar2;
                            }
                            if (zS) {
                                arrayList = new ArrayList(zzfsVar6.zzp());
                                i4 = 0;
                                i5 = -1;
                                i6 = -1;
                                while (true) {
                                    zzgcVar = zzgcVar2;
                                    if (i4 < arrayList.size()) {
                                        break;
                                    }
                                    if ("value".equals(((zzfx) arrayList.get(i4)).zzg())) {
                                        i5 = i4;
                                    } else if (FirebaseAnalytics.Param.CURRENCY.equals(((zzfx) arrayList.get(i4)).zzg())) {
                                        i6 = i4;
                                    }
                                    i4++;
                                    zzgcVar2 = zzgcVar;
                                }
                                if (i5 != -1) {
                                    if (!((zzfx) arrayList.get(i5)).zzw() || ((zzfx) arrayList.get(i5)).zzu()) {
                                        if (i6 == -1) {
                                            strZzh = ((zzfx) arrayList.get(i6)).zzh();
                                            if (strZzh.length() == 3) {
                                                iCharCount = 0;
                                                while (iCharCount < strZzh.length()) {
                                                    iCodePointAt = strZzh.codePointAt(iCharCount);
                                                    if (Character.isLetter(iCodePointAt)) {
                                                        iCharCount += Character.charCount(iCodePointAt);
                                                    }
                                                }
                                            }
                                        }
                                        d().k.a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        zzfsVar6.zzh(i5);
                                        y(zzfsVar6, "_c");
                                        x(zzfsVar6, 19, FirebaseAnalytics.Param.CURRENCY);
                                        break;
                                    }
                                    d().k.a("Value must be specified with a numeric type.");
                                    zzfsVar6.zzh(i5);
                                    y(zzfsVar6, "_c");
                                    x(zzfsVar6, 18, "value");
                                }
                                if ("_e".equals(zzfsVar6.zzo())) {
                                    I(o9Var);
                                    if (o9.l((zzft) zzfsVar6.zzaD(), "_fr") == null) {
                                        if (zzfsVar7 != null && Math.abs(zzfsVar7.zzc() - zzfsVar6.zzc()) <= 1000) {
                                            zzfsVar2 = (zzfs) zzfsVar7.clone();
                                            if (G(zzfsVar6, zzfsVar2)) {
                                                zzgcVar2 = zzgcVar;
                                                zzgcVar2.zzS(i11, zzfsVar2);
                                                i10 = i12;
                                                zzfsVar3 = null;
                                                zzfsVar4 = null;
                                            }
                                        }
                                        zzgcVar2 = zzgcVar;
                                        zzfsVar3 = zzfsVar6;
                                        i10 = i;
                                    } else {
                                        zzgcVar2 = zzgcVar;
                                        i10 = i12;
                                        zzfsVar3 = zzfsVar5;
                                    }
                                    zzfsVar4 = zzfsVar7;
                                } else {
                                    zzgcVar2 = zzgcVar;
                                    if ("_vs".equals(zzfsVar6.zzo())) {
                                        I(o9Var);
                                        if (o9.l((zzft) zzfsVar6.zzaD(), "_et") == null) {
                                            if (zzfsVar5 != null && Math.abs(zzfsVar5.zzc() - zzfsVar6.zzc()) <= 1000) {
                                                zzfsVar = (zzfs) zzfsVar5.clone();
                                                if (G(zzfsVar, zzfsVar6)) {
                                                    zzgcVar2.zzS(i12, zzfsVar);
                                                    i10 = i12;
                                                    zzfsVar3 = null;
                                                    zzfsVar4 = null;
                                                }
                                            }
                                            i10 = i12;
                                            zzfsVar4 = zzfsVar6;
                                            i11 = i;
                                            zzfsVar3 = zzfsVar5;
                                        }
                                    }
                                    i10 = i12;
                                    zzfsVar3 = zzfsVar5;
                                    zzfsVar4 = zzfsVar7;
                                }
                                i3 = i7;
                                k9Var2.c.set(i3, (zzft) zzfsVar6.zzaD());
                                i8 = i + 1;
                                zzgcVar2.zzk(zzfsVar6);
                            } else {
                                zzgcVar = zzgcVar2;
                            }
                            if ("_e".equals(zzfsVar6.zzo())) {
                                I(o9Var);
                                if (o9.l((zzft) zzfsVar6.zzaD(), "_fr") == null) {
                                    if (zzfsVar7 != null) {
                                        zzfsVar2 = (zzfs) zzfsVar7.clone();
                                        if (G(zzfsVar6, zzfsVar2)) {
                                            zzgcVar2 = zzgcVar;
                                            zzgcVar2.zzS(i11, zzfsVar2);
                                            i10 = i12;
                                            zzfsVar3 = null;
                                            zzfsVar4 = null;
                                        }
                                    }
                                    zzgcVar2 = zzgcVar;
                                    zzfsVar3 = zzfsVar6;
                                    i10 = i;
                                } else {
                                    zzgcVar2 = zzgcVar;
                                    i10 = i12;
                                    zzfsVar3 = zzfsVar5;
                                }
                                zzfsVar4 = zzfsVar7;
                            } else {
                                zzgcVar2 = zzgcVar;
                                if ("_vs".equals(zzfsVar6.zzo())) {
                                    I(o9Var);
                                    if (o9.l((zzft) zzfsVar6.zzaD(), "_et") == null) {
                                        if (zzfsVar5 != null) {
                                            zzfsVar = (zzfs) zzfsVar5.clone();
                                            if (G(zzfsVar, zzfsVar6)) {
                                                zzgcVar2.zzS(i12, zzfsVar);
                                                i10 = i12;
                                                zzfsVar3 = null;
                                                zzfsVar4 = null;
                                            }
                                        }
                                        i10 = i12;
                                        zzfsVar4 = zzfsVar6;
                                        i11 = i;
                                        zzfsVar3 = zzfsVar5;
                                    }
                                }
                                i10 = i12;
                                zzfsVar3 = zzfsVar5;
                                zzfsVar4 = zzfsVar7;
                            }
                            i3 = i7;
                            k9Var2.c.set(i3, (zzft) zzfsVar6.zzaD());
                            i8 = i + 1;
                            zzgcVar2.zzk(zzfsVar6);
                        }
                        str = str3;
                        int i14 = 0;
                        boolean z2 = false;
                        boolean z3 = false;
                        while (true) {
                            z = z2;
                            if (i14 >= zzfsVar6.zza()) {
                                break;
                            }
                            if ("_c".equals(zzfsVar6.zzn(i14).zzg())) {
                                com.google.android.gms.internal.measurement.zzfw zzfwVar = (com.google.android.gms.internal.measurement.zzfw) zzfsVar6.zzn(i14).zzbB();
                                zzfwVar.zzi(1L);
                                zzfsVar6.zzk(i14, (zzfx) zzfwVar.zzaD());
                                z3 = z3;
                                z2 = true;
                            } else {
                                boolean z4 = z3;
                                if ("_r".equals(zzfsVar6.zzn(i14).zzg())) {
                                    com.google.android.gms.internal.measurement.zzfw zzfwVar2 = (com.google.android.gms.internal.measurement.zzfw) zzfsVar6.zzn(i14).zzbB();
                                    zzfwVar2.zzi(1L);
                                    zzfsVar6.zzk(i14, (zzfx) zzfwVar2.zzaD());
                                    z2 = z;
                                    z3 = true;
                                } else {
                                    z2 = z;
                                    z3 = z4;
                                }
                            }
                            i14++;
                        }
                        boolean z5 = z3;
                        if (!z && zS) {
                            d().l().b(x4Var.q().d(zzfsVar6.zzo()), "Marking event as conversion");
                            com.google.android.gms.internal.measurement.zzfw zzfwVarZze = zzfx.zze();
                            zzfwVarZze.zzj("_c");
                            zzfwVarZze.zzi(1L);
                            zzfsVar6.zze(zzfwVarZze);
                        }
                        if (!z5) {
                            d().l().b(x4Var.q().d(zzfsVar6.zzo()), "Marking event as real-time");
                            com.google.android.gms.internal.measurement.zzfw zzfwVarZze2 = zzfx.zze();
                            zzfwVarZze2.zzj("_r");
                            zzfwVarZze2.zzi(1L);
                            zzfsVar6.zze(zzfwVarZze2);
                        }
                        j jVar3 = this.c;
                        I(jVar3);
                        if (jVar3.B(w(), k9Var2.a.zzy(), 1L, false, false, false, false, true).e > K().j(k9Var2.a.zzy(), g3.p)) {
                            y(zzfsVar6, "_r");
                        } else {
                            i2 = 1;
                        }
                        if (s9.S(zzfsVar6.zzo()) && zS != 0) {
                            j jVar4 = this.c;
                            I(jVar4);
                            if (jVar4.B(w(), k9Var2.a.zzy(), 1L, false, false, true, false, false).c > K().j(k9Var2.a.zzy(), g3.o)) {
                                d().m().b(p3.n(k9Var2.a.zzy()), "Too many conversions. Not logging as conversion. appId");
                                com.google.android.gms.internal.measurement.zzfw zzfwVar3 = null;
                                boolean z6 = false;
                                int i15 = -1;
                                for (int i16 = 0; i16 < zzfsVar6.zza(); i16++) {
                                    zzfx zzfxVarZzn = zzfsVar6.zzn(i16);
                                    com.google.android.gms.internal.measurement.zzfw zzfwVar4 = zzfwVar3;
                                    if ("_c".equals(zzfxVarZzn.zzg())) {
                                        zzfwVar3 = (com.google.android.gms.internal.measurement.zzfw) zzfxVarZzn.zzbB();
                                        i15 = i16;
                                    } else if ("_err".equals(zzfxVarZzn.zzg())) {
                                        zzfwVar3 = zzfwVar4;
                                        z6 = true;
                                    } else {
                                        zzfwVar3 = zzfwVar4;
                                    }
                                }
                                com.google.android.gms.internal.measurement.zzfw zzfwVar5 = zzfwVar3;
                                if (z6) {
                                    if (zzfwVar5 != null) {
                                        zzfsVar6.zzh(i15);
                                    } else {
                                        zzfwVar5 = null;
                                        if (zzfwVar5 != null) {
                                            com.google.android.gms.internal.measurement.zzfw zzfwVar6 = (com.google.android.gms.internal.measurement.zzfw) zzfwVar5.clone();
                                            zzfwVar6.zzj("_err");
                                            zzfwVar6.zzi(10L);
                                            zzfsVar6.zzk(i15, (zzfx) zzfwVar6.zzaD());
                                        } else {
                                            d().k().b(p3.n(k9Var2.a.zzy()), "Did not find conversion parameter. appId");
                                        }
                                    }
                                } else if (zzfwVar5 != null) {
                                    com.google.android.gms.internal.measurement.zzfw zzfwVar7 = (com.google.android.gms.internal.measurement.zzfw) zzfwVar5.clone();
                                    zzfwVar7.zzj("_err");
                                    zzfwVar7.zzi(10L);
                                    zzfsVar6.zzk(i15, (zzfx) zzfwVar7.zzaD());
                                } else {
                                    d().k().b(p3.n(k9Var2.a.zzy()), "Did not find conversion parameter. appId");
                                }
                            }
                        }
                        if (zS) {
                            arrayList = new ArrayList(zzfsVar6.zzp());
                            i4 = 0;
                            i5 = -1;
                            i6 = -1;
                            while (true) {
                                zzgcVar = zzgcVar2;
                                if (i4 < arrayList.size()) {
                                    break;
                                    break;
                                }
                                if ("value".equals(((zzfx) arrayList.get(i4)).zzg())) {
                                    i5 = i4;
                                } else if (FirebaseAnalytics.Param.CURRENCY.equals(((zzfx) arrayList.get(i4)).zzg())) {
                                    i6 = i4;
                                }
                                i4++;
                                zzgcVar2 = zzgcVar;
                            }
                            if (i5 != -1) {
                                if (((zzfx) arrayList.get(i5)).zzw()) {
                                }
                                if (i6 == -1) {
                                    strZzh = ((zzfx) arrayList.get(i6)).zzh();
                                    if (strZzh.length() == 3) {
                                        iCharCount = 0;
                                        while (iCharCount < strZzh.length()) {
                                            iCodePointAt = strZzh.codePointAt(iCharCount);
                                            if (Character.isLetter(iCodePointAt)) {
                                                iCharCount += Character.charCount(iCodePointAt);
                                            }
                                        }
                                    }
                                }
                                d().k.a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                zzfsVar6.zzh(i5);
                                y(zzfsVar6, "_c");
                                x(zzfsVar6, 19, FirebaseAnalytics.Param.CURRENCY);
                                break;
                            }
                            if ("_e".equals(zzfsVar6.zzo())) {
                                I(o9Var);
                                if (o9.l((zzft) zzfsVar6.zzaD(), "_fr") == null) {
                                    if (zzfsVar7 != null) {
                                        zzfsVar2 = (zzfs) zzfsVar7.clone();
                                        if (G(zzfsVar6, zzfsVar2)) {
                                            zzgcVar2 = zzgcVar;
                                            zzgcVar2.zzS(i11, zzfsVar2);
                                            i10 = i12;
                                            zzfsVar3 = null;
                                            zzfsVar4 = null;
                                        }
                                    }
                                    zzgcVar2 = zzgcVar;
                                    zzfsVar3 = zzfsVar6;
                                    i10 = i;
                                } else {
                                    zzgcVar2 = zzgcVar;
                                    i10 = i12;
                                    zzfsVar3 = zzfsVar5;
                                }
                                zzfsVar4 = zzfsVar7;
                            } else {
                                zzgcVar2 = zzgcVar;
                                if ("_vs".equals(zzfsVar6.zzo())) {
                                    I(o9Var);
                                    if (o9.l((zzft) zzfsVar6.zzaD(), "_et") == null) {
                                        if (zzfsVar5 != null) {
                                            zzfsVar = (zzfs) zzfsVar5.clone();
                                            if (G(zzfsVar, zzfsVar6)) {
                                                zzgcVar2.zzS(i12, zzfsVar);
                                                i10 = i12;
                                                zzfsVar3 = null;
                                                zzfsVar4 = null;
                                            }
                                        }
                                        i10 = i12;
                                        zzfsVar4 = zzfsVar6;
                                        i11 = i;
                                        zzfsVar3 = zzfsVar5;
                                    }
                                }
                                i10 = i12;
                                zzfsVar3 = zzfsVar5;
                                zzfsVar4 = zzfsVar7;
                            }
                            i3 = i7;
                            k9Var2.c.set(i3, (zzft) zzfsVar6.zzaD());
                            i8 = i + 1;
                            zzgcVar2.zzk(zzfsVar6);
                        } else {
                            zzgcVar = zzgcVar2;
                        }
                        if ("_e".equals(zzfsVar6.zzo())) {
                            I(o9Var);
                            if (o9.l((zzft) zzfsVar6.zzaD(), "_fr") == null) {
                                if (zzfsVar7 != null) {
                                    zzfsVar2 = (zzfs) zzfsVar7.clone();
                                    if (G(zzfsVar6, zzfsVar2)) {
                                        zzgcVar2 = zzgcVar;
                                        zzgcVar2.zzS(i11, zzfsVar2);
                                        i10 = i12;
                                        zzfsVar3 = null;
                                        zzfsVar4 = null;
                                    }
                                }
                                zzgcVar2 = zzgcVar;
                                zzfsVar3 = zzfsVar6;
                                i10 = i;
                            } else {
                                zzgcVar2 = zzgcVar;
                                i10 = i12;
                                zzfsVar3 = zzfsVar5;
                            }
                            zzfsVar4 = zzfsVar7;
                        } else {
                            zzgcVar2 = zzgcVar;
                            if ("_vs".equals(zzfsVar6.zzo())) {
                                I(o9Var);
                                if (o9.l((zzft) zzfsVar6.zzaD(), "_et") == null) {
                                    if (zzfsVar5 != null) {
                                        zzfsVar = (zzfs) zzfsVar5.clone();
                                        if (G(zzfsVar, zzfsVar6)) {
                                            zzgcVar2.zzS(i12, zzfsVar);
                                            i10 = i12;
                                            zzfsVar3 = null;
                                            zzfsVar4 = null;
                                        }
                                    }
                                    i10 = i12;
                                    zzfsVar4 = zzfsVar6;
                                    i11 = i;
                                    zzfsVar3 = zzfsVar5;
                                }
                            }
                            i10 = i12;
                            zzfsVar3 = zzfsVar5;
                            zzfsVar4 = zzfsVar7;
                        }
                        i3 = i7;
                        k9Var2.c.set(i3, (zzft) zzfsVar6.zzaD());
                        i8 = i + 1;
                        zzgcVar2.zzk(zzfsVar6);
                    }
                    i9 = i2;
                    i7 = i3 + 1;
                    str2 = str2;
                    str3 = str;
                }
                long j5 = 0;
                long jLongValue = 0;
                int i17 = i;
                int i18 = 0;
                while (i18 < i17) {
                    zzft zzftVarZze = zzgcVar2.zze(i18);
                    if ("_e".equals(zzftVarZze.zzh())) {
                        I(o9Var);
                        if (o9.l(zzftVarZze, "_fr") != null) {
                            zzgcVar2.zzA(i18);
                            i17--;
                            i18--;
                        } else {
                            I(o9Var);
                            zzfxVarL = o9.l(zzftVarZze, "_et");
                            if (zzfxVarL == null) {
                                if (zzfxVarL.zzw()) {
                                    lValueOf = Long.valueOf(zzfxVarL.zzd());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf == null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        I(o9Var);
                        zzfxVarL = o9.l(zzftVarZze, "_et");
                        if (zzfxVarL == null) {
                            if (zzfxVarL.zzw()) {
                                lValueOf = Long.valueOf(zzfxVarL.zzd());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf == null) {
                            }
                        }
                    }
                    i18++;
                }
                C(zzgcVar2, jLongValue, false);
                Iterator it = zzgcVar2.zzat().iterator();
                while (it.hasNext()) {
                    if ("_s".equals(((zzft) it.next()).zzh())) {
                        j jVar5 = this.c;
                        I(jVar5);
                        jVar5.k(zzgcVar2.zzaq(), "_se");
                        break;
                    }
                }
                if (o9.u(zzgcVar2, "_sid") >= 0) {
                    C(zzgcVar2, jLongValue, true);
                } else {
                    int iU = o9.u(zzgcVar2, "_se");
                    if (iU >= 0) {
                        zzgcVar2.zzB(iU);
                        d().k().b(p3.n(k9Var2.a.zzy()), "Session engagement user property is in the bundle without session ID. appId");
                    }
                }
                I(o9Var);
                o9 o9Var2 = o9Var;
                m9 m9Var = o9Var2.b;
                x4 x4Var2 = o9Var2.a;
                x4Var2.d().l().a("Checking account type status for ad personalization signals");
                q4 q4Var4 = m9Var.a;
                I(q4Var4);
                if (q4Var4.r(zzgcVar2.zzaq())) {
                    j jVar6 = m9Var.c;
                    I(jVar6);
                    t5 t5VarZ = jVar6.z(zzgcVar2.zzaq());
                    if (t5VarZ != null && t5VarZ.D() && x4Var2.n().n()) {
                        x4Var2.d().m.a("Turning off ad personalization due to account type");
                        zzgl zzglVarZzd = zzgm.zzd();
                        zzglVarZzd.zzf("_npa");
                        zzglVarZzd.zzg(x4Var2.n().k());
                        zzglVarZzd.zze(1L);
                        zzgm zzgmVar = (zzgm) zzglVarZzd.zzaD();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= zzgcVar2.zzb()) {
                                zzgcVar2.zzm(zzgmVar);
                                break;
                            }
                            if ("_npa".equals(zzgcVar2.zzap(i19).zzf())) {
                                zzgcVar2.zzan(i19, zzgmVar);
                                break;
                            }
                            i19++;
                        }
                    }
                }
                zzgcVar2.zzai(Long.MAX_VALUE);
                zzgcVar2.zzQ(Long.MIN_VALUE);
                for (int i20 = 0; i20 < zzgcVar2.zza(); i20++) {
                    zzft zzftVarZze2 = zzgcVar2.zze(i20);
                    if (zzftVarZze2.zzd() < zzgcVar2.zzd()) {
                        zzgcVar2.zzai(zzftVarZze2.zzd());
                    }
                    if (zzftVarZze2.zzd() > zzgcVar2.zzc()) {
                        zzgcVar2.zzQ(zzftVarZze2.zzd());
                    }
                }
                zzgcVar2.zzz();
                zzgcVar2.zzo();
                b bVar = this.f;
                I(bVar);
                zzgcVar2.zzf(bVar.k(zzgcVar2.zzaq(), zzgcVar2.zzat(), zzgcVar2.zzau(), Long.valueOf(zzgcVar2.zzd()), Long.valueOf(zzgcVar2.zzc())));
                if (K().r(k9Var2.a.zzy())) {
                    HashMap map = new HashMap();
                    ArrayList arrayList3 = new ArrayList();
                    SecureRandom secureRandomO = Q().o();
                    int i21 = 0;
                    while (i21 < zzgcVar2.zza()) {
                        zzfs zzfsVar8 = (zzfs) zzgcVar2.zze(i21).zzbB();
                        if (zzfsVar8.zzo().equals("_ep")) {
                            I(o9Var2);
                            String str4 = (String) o9.m((zzft) zzfsVar8.zzaD(), "_en");
                            p pVarC = (p) map.get(str4);
                            if (pVarC == null) {
                                j jVar7 = this.c;
                                I(jVar7);
                                j3 = j5;
                                String strZzy = k9Var2.a.zzy();
                                com.google.android.gms.common.internal.g.i(str4);
                                pVarC = jVar7.C(strZzy, str4);
                                if (pVarC != null) {
                                    map.put(str4, pVarC);
                                }
                            } else {
                                j3 = j5;
                            }
                            if (pVarC != null && pVarC.i == null) {
                                Long l = pVarC.j;
                                if (l != null && l.longValue() > 1) {
                                    I(o9Var2);
                                    o9.k(zzfsVar8, "_sr", pVarC.j);
                                }
                                Boolean bool = pVarC.k;
                                if (bool != null && bool.booleanValue()) {
                                    I(o9Var2);
                                    o9.k(zzfsVar8, "_efs", 1L);
                                }
                                arrayList3.add((zzft) zzfsVar8.zzaD());
                            }
                            zzgcVar2.zzS(i21, zzfsVar8);
                        } else {
                            j3 = j5;
                            I(q4Var);
                            String strZzy2 = k9Var2.a.zzy();
                            String strE = q4Var.e(strZzy2, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strE)) {
                                j4 = j3;
                            } else {
                                try {
                                    j4 = Long.parseLong(strE);
                                } catch (NumberFormatException e) {
                                    q4Var.a.d().m().c(p3.n(strZzy2), e, "Unable to parse timezone offset. appId");
                                    j4 = j3;
                                }
                            }
                            Q();
                            long j6 = j4 * 60000;
                            long jZzc = (j6 + zzfsVar8.zzc()) / 86400000;
                            zzft zzftVar = (zzft) zzfsVar8.zzaD();
                            Long l2 = 1L;
                            if (!TextUtils.isEmpty("_dbg")) {
                                Iterator it2 = zzftVar.zzi().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        zzfx zzfxVar = (zzfx) it2.next();
                                        if ("_dbg".equals(zzfxVar.zzg())) {
                                            if (l2.equals(Long.valueOf(zzfxVar.zzd()))) {
                                                iP = 1;
                                                break;
                                            }
                                        }
                                    }
                                    I(q4Var);
                                    iP = q4Var.p(k9Var2.a.zzy(), zzfsVar8.zzo());
                                    break;
                                }
                            }
                            I(q4Var);
                            iP = q4Var.p(k9Var2.a.zzy(), zzfsVar8.zzo());
                            break;
                            if (iP <= 0) {
                                d().m().c(zzfsVar8.zzo(), Integer.valueOf(iP), "Sample rate must be positive. event, rate");
                                arrayList3.add((zzft) zzfsVar8.zzaD());
                                zzgcVar2.zzS(i21, zzfsVar8);
                            } else {
                                p pVarA = (p) map.get(zzfsVar8.zzo());
                                if (pVarA == null) {
                                    j jVar8 = this.c;
                                    I(jVar8);
                                    pVarA = jVar8.C(k9Var2.a.zzy(), zzfsVar8.zzo());
                                    if (pVarA == null) {
                                        d().m().c(k9Var2.a.zzy(), zzfsVar8.zzo(), "Event being bundled has no eventAggregate. appId, eventName");
                                        pVarA = new p(k9Var2.a.zzy(), zzfsVar8.zzo(), 1L, 1L, 1L, zzfsVar8.zzc(), 0L, null, null, null, null);
                                    }
                                }
                                I(o9Var2);
                                Long l3 = (Long) o9.m((zzft) zzfsVar8.zzaD(), "_eid");
                                boolean z7 = l3 != null;
                                if (iP == 1) {
                                    arrayList3.add((zzft) zzfsVar8.zzaD());
                                    if (z7 && (pVarA.i != null || pVarA.j != null || pVarA.k != null)) {
                                        map.put(zzfsVar8.zzo(), pVarA.a(null, null, null));
                                    }
                                    zzgcVar2.zzS(i21, zzfsVar8);
                                    k9Var = k9Var2;
                                    q4Var3 = q4Var;
                                } else {
                                    if (secureRandomO.nextInt(iP) == 0) {
                                        I(o9Var2);
                                        k9Var = k9Var2;
                                        q4Var3 = q4Var;
                                        Long lValueOf2 = Long.valueOf(iP);
                                        o9.k(zzfsVar8, "_sr", lValueOf2);
                                        arrayList3.add((zzft) zzfsVar8.zzaD());
                                        if (z7) {
                                            pVarA = pVarA.a(null, lValueOf2, null);
                                        }
                                        map.put(zzfsVar8.zzo(), new p(pVarA.a, pVarA.b, pVarA.c, pVarA.d, pVarA.e, pVarA.f, zzfsVar8.zzc(), Long.valueOf(jZzc), pVarA.i, pVarA.j, pVarA.k));
                                    } else {
                                        k9Var = k9Var2;
                                        q4Var3 = q4Var;
                                        Long l4 = pVarA.h;
                                        if (l4 != null) {
                                            jZzb = l4.longValue();
                                        } else {
                                            Q();
                                            jZzb = (j6 + zzfsVar8.zzb()) / 86400000;
                                        }
                                        if (jZzb != jZzc) {
                                            I(o9Var2);
                                            o9.k(zzfsVar8, "_efs", 1L);
                                            I(o9Var2);
                                            Long lValueOf3 = Long.valueOf(iP);
                                            o9.k(zzfsVar8, "_sr", lValueOf3);
                                            arrayList3.add((zzft) zzfsVar8.zzaD());
                                            if (z7) {
                                                pVarA = pVarA.a(null, lValueOf3, Boolean.TRUE);
                                            }
                                            map.put(zzfsVar8.zzo(), new p(pVarA.a, pVarA.b, pVarA.c, pVarA.d, pVarA.e, pVarA.f, zzfsVar8.zzc(), Long.valueOf(jZzc), pVarA.i, pVarA.j, pVarA.k));
                                        } else if (z7) {
                                            map.put(zzfsVar8.zzo(), pVarA.a(l3, null, null));
                                        }
                                    }
                                    zzgcVar2.zzS(i21, zzfsVar8);
                                }
                            }
                            i21++;
                            q4Var = q4Var3;
                            j5 = j3;
                            o9Var2 = o9Var2;
                            k9Var2 = k9Var;
                        }
                        o9Var2 = o9Var2;
                        k9Var = k9Var2;
                        q4Var3 = q4Var;
                        i21++;
                        q4Var = q4Var3;
                        j5 = j3;
                        o9Var2 = o9Var2;
                        k9Var2 = k9Var;
                    }
                    j2 = j5;
                    k9 k9Var3 = k9Var2;
                    q4Var2 = q4Var;
                    if (arrayList3.size() < zzgcVar2.zza()) {
                        zzgcVar2.zzr();
                        zzgcVar2.zzg(arrayList3);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        j jVar9 = this.c;
                        I(jVar9);
                        jVar9.n((p) entry.getValue());
                    }
                    k9Var2 = k9Var3;
                } else {
                    j2 = 0;
                    q4Var2 = q4Var;
                }
                String strZzy3 = k9Var2.a.zzy();
                j jVar10 = this.c;
                I(jVar10);
                t5 t5VarZ2 = jVar10.z(strZzy3);
                if (t5VarZ2 == null) {
                    d().k().b(p3.n(k9Var2.a.zzy()), "Bundling raw events w/o app info. appId");
                } else if (zzgcVar2.zza() > 0) {
                    v4 v4Var = t5VarZ2.a.j;
                    x4.k(v4Var);
                    v4Var.g();
                    long j7 = t5VarZ2.i;
                    if (j7 != j2) {
                        zzgcVar2.zzab(j7);
                    } else {
                        zzgcVar2.zzv();
                    }
                    v4 v4Var2 = t5VarZ2.a.j;
                    x4.k(v4Var2);
                    v4Var2.g();
                    long j8 = t5VarZ2.h;
                    if (j8 != j2) {
                        j7 = j8;
                    }
                    if (j7 != j2) {
                        zzgcVar2.zzac(j7);
                    } else {
                        zzgcVar2.zzw();
                    }
                    t5VarZ2.b();
                    v4 v4Var3 = t5VarZ2.a.j;
                    x4.k(v4Var3);
                    v4Var3.g();
                    zzgcVar2.zzI((int) t5VarZ2.g);
                    t5VarZ2.x(zzgcVar2.zzd());
                    t5VarZ2.v(zzgcVar2.zzc());
                    String strI = t5VarZ2.I();
                    if (strI != null) {
                        zzgcVar2.zzW(strI);
                    } else {
                        zzgcVar2.zzs();
                    }
                    j jVar11 = this.c;
                    I(jVar11);
                    jVar11.m(t5VarZ2);
                }
                if (zzgcVar2.zza() > 0) {
                    x4Var.getClass();
                    I(q4Var2);
                    zzff zzffVarQ = q4Var2.q(k9Var2.a.zzy());
                    if (zzffVarQ != null && zzffVarQ.zzu()) {
                        zzgcVar2.zzK(zzffVarQ.zzc());
                    } else if (k9Var2.a.zzG().isEmpty()) {
                        zzgcVar2.zzK(-1L);
                    } else {
                        d().m().b(p3.n(k9Var2.a.zzy()), "Did not find measurement config or missing version info. appId");
                    }
                    j jVar12 = this.c;
                    I(jVar12);
                    x4 x4Var3 = jVar12.a;
                    zzgd zzgdVar = (zzgd) zzgcVar2.zzaD();
                    jVar12.g();
                    jVar12.h();
                    com.google.android.gms.common.internal.g.i(zzgdVar);
                    com.google.android.gms.common.internal.g.e(zzgdVar.zzy());
                    if (!zzgdVar.zzbg()) {
                        throw new IllegalStateException();
                    }
                    jVar12.N();
                    ((ei1.c) x4Var3.a()).getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jZzk = zzgdVar.zzk();
                    f3 f3Var = g3.E;
                    if (jZzk < jCurrentTimeMillis - ((Long) f3Var.a(null)).longValue() || zzgdVar.zzk() > ((Long) f3Var.a(null)).longValue() + jCurrentTimeMillis) {
                        x4Var3.d().m().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", p3.n(zzgdVar.zzy()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzgdVar.zzk()));
                    }
                    byte[] bArrZzbx = zzgdVar.zzbx();
                    try {
                        o9 o9Var3 = jVar12.b.g;
                        I(o9Var3);
                        byte[] bArrL = o9Var3.L(bArrZzbx);
                        x4Var3.d().l().b(Integer.valueOf(bArrL.length), "Saving bundle, size");
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, zzgdVar.zzy());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(zzgdVar.zzk()));
                        contentValues.put("data", bArrL);
                        contentValues.put("has_realtime", Integer.valueOf(i2));
                        if (zzgdVar.zzbm()) {
                            contentValues.put("retry_count", Integer.valueOf(zzgdVar.zze()));
                        }
                        try {
                            if (jVar12.y().insert("queue", null, contentValues) == -1) {
                                x4Var3.d().k().b(p3.n(zzgdVar.zzy()), "Failed to insert bundle (got -1). appId");
                            }
                        } catch (SQLiteException e2) {
                            x4Var3.d().k().c(p3.n(zzgdVar.zzy()), e2, "Error storing bundle. appId");
                        }
                    } catch (IOException e3) {
                        x4Var3.d().k().c(p3.n(zzgdVar.zzy()), e3, "Data loss. Failed to serialize bundle. appId");
                    }
                }
                j jVar13 = this.c;
                I(jVar13);
                ArrayList arrayList4 = k9Var2.b;
                com.google.android.gms.common.internal.g.i(arrayList4);
                jVar13.g();
                jVar13.h();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i22 = 0; i22 < arrayList4.size(); i22++) {
                    if (i22 != 0) {
                        sb.append(Constants.Symbol.COMMA);
                    }
                    sb.append(((Long) arrayList4.get(i22)).longValue());
                }
                sb.append(")");
                int iDelete = jVar13.y().delete("raw_events", sb.toString(), null);
                if (iDelete != arrayList4.size()) {
                    jVar13.a.d().k().c(Integer.valueOf(iDelete), Integer.valueOf(arrayList4.size()), "Deleted fewer rows from raw events table than expected");
                }
                j jVar14 = this.c;
                I(jVar14);
                try {
                    jVar14.y().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strZzy3, strZzy3});
                } catch (SQLiteException e4) {
                    jVar14.a.d().k().c(p3.n(strZzy3), e4, "Failed to remove unused event metadata. appId");
                }
                j jVar15 = this.c;
                I(jVar15);
                jVar15.l();
                j jVar16 = this.c;
                I(jVar16);
                jVar16.L();
                return true;
            }
            j jVar17 = this.c;
            I(jVar17);
            jVar17.l();
            j jVar18 = this.c;
            I(jVar18);
            jVar18.L();
            return false;
        } catch (Throwable th) {
            j jVar19 = this.c;
            I(jVar19);
            jVar19.L();
            throw th;
        }
    }

    public final boolean F() {
        f().g();
        g();
        j jVar = this.c;
        I(jVar);
        if (jVar.t("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        j jVar2 = this.c;
        I(jVar2);
        return !TextUtils.isEmpty(jVar2.F());
    }

    public final boolean G(zzfs zzfsVar, zzfs zzfsVar2) {
        com.google.android.gms.common.internal.g.b("_e".equals(zzfsVar.zzo()));
        o9 o9Var = this.g;
        I(o9Var);
        zzfx zzfxVarL = o9.l((zzft) zzfsVar.zzaD(), "_sc");
        String strZzh = zzfxVarL == null ? null : zzfxVarL.zzh();
        I(o9Var);
        zzfx zzfxVarL2 = o9.l((zzft) zzfsVar2.zzaD(), "_pc");
        String strZzh2 = zzfxVarL2 != null ? zzfxVarL2.zzh() : null;
        if (strZzh2 == null || !strZzh2.equals(strZzh)) {
            return false;
        }
        com.google.android.gms.common.internal.g.b("_e".equals(zzfsVar.zzo()));
        I(o9Var);
        zzfx zzfxVarL3 = o9.l((zzft) zzfsVar.zzaD(), "_et");
        if (zzfxVarL3 == null || !zzfxVarL3.zzw() || zzfxVarL3.zzd() <= 0) {
            return true;
        }
        long jZzd = zzfxVarL3.zzd();
        I(o9Var);
        zzfx zzfxVarL4 = o9.l((zzft) zzfsVar2.zzaD(), "_et");
        if (zzfxVarL4 != null && zzfxVarL4.zzd() > 0) {
            jZzd += zzfxVarL4.zzd();
        }
        I(o9Var);
        o9.k(zzfsVar2, "_et", Long.valueOf(jZzd));
        I(o9Var);
        o9.k(zzfsVar, "_fr", 1L);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010d  */
    @WorkerThread
    public final t5 J(zzq zzqVar) {
        f().g();
        g();
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        if (!zzqVar.zzw.isEmpty()) {
            this.B.put(zzqVar.zza, new l9(this, zzqVar.zzw));
        }
        j jVar = this.c;
        I(jVar);
        t5 t5VarZ = jVar.z(zzqVar.zza);
        u5 u5VarC = N(zzqVar.zza).c(u5.b(100, zzqVar.zzv));
        zzha zzhaVar = zzha.AD_STORAGE;
        String strL = u5VarC.f(zzhaVar) ? this.i.l(zzqVar.zza, zzqVar.zzo) : "";
        if (t5VarZ == null) {
            t5VarZ = new t5(this.l, zzqVar.zza);
            if (u5VarC.f(zzha.ANALYTICS_STORAGE)) {
                t5VarZ.d(R(u5VarC));
            }
            if (u5VarC.f(zzhaVar)) {
                t5VarZ.z(strL);
            }
        } else if (u5VarC.f(zzhaVar) && strL != null) {
            v4 v4Var = t5VarZ.a.j;
            x4.k(v4Var);
            v4Var.g();
            if (!strL.equals(t5VarZ.e)) {
                t5VarZ.z(strL);
                if (zzqVar.zzo) {
                    j8 j8Var = this.i;
                    String str = zzqVar.zza;
                    j8Var.getClass();
                    if (!"00000000-0000-0000-0000-000000000000".equals((u5VarC.f(zzhaVar) ? j8Var.k(str) : new Pair("", Boolean.FALSE)).first)) {
                        t5VarZ.d(R(u5VarC));
                        j jVar2 = this.c;
                        I(jVar2);
                        if (jVar2.D(zzqVar.zza, "_id") != null) {
                            j jVar3 = this.c;
                            I(jVar3);
                            if (jVar3.D(zzqVar.zza, "_lair") == null) {
                                ((ei1.c) a()).getClass();
                                q9 q9Var = new q9(zzqVar.zza, "auto", "_lair", System.currentTimeMillis(), 1L);
                                j jVar4 = this.c;
                                I(jVar4);
                                jVar4.q(q9Var);
                            }
                        }
                    }
                }
            } else if (TextUtils.isEmpty(t5VarZ.K())) {
                t5VarZ.d(R(u5VarC));
            }
        } else if (TextUtils.isEmpty(t5VarZ.K()) && u5VarC.f(zzha.ANALYTICS_STORAGE)) {
            t5VarZ.d(R(u5VarC));
        }
        t5VarZ.s(zzqVar.zzb);
        t5VarZ.c(zzqVar.zzq);
        if (!TextUtils.isEmpty(zzqVar.zzk)) {
            t5VarZ.r(zzqVar.zzk);
        }
        long j = zzqVar.zze;
        if (j != 0) {
            t5VarZ.t(j);
        }
        if (!TextUtils.isEmpty(zzqVar.zzc)) {
            t5VarZ.f(zzqVar.zzc);
        }
        t5VarZ.g(zzqVar.zzj);
        String str2 = zzqVar.zzd;
        if (str2 != null) {
            t5VarZ.e(str2);
        }
        t5VarZ.o(zzqVar.zzf);
        t5VarZ.y(zzqVar.zzh);
        if (!TextUtils.isEmpty(zzqVar.zzg)) {
            t5VarZ.u(zzqVar.zzg);
        }
        boolean z = zzqVar.zzo;
        x4 x4Var = t5VarZ.a;
        v4 v4Var2 = x4Var.j;
        x4.k(v4Var2);
        v4Var2.g();
        t5VarZ.F |= t5VarZ.p != z;
        t5VarZ.p = z;
        Boolean bool = zzqVar.zzr;
        v4 v4Var3 = x4Var.j;
        x4.k(v4Var3);
        v4Var3.g();
        t5VarZ.F |= !com.google.android.gms.internal.fido.h.c(t5VarZ.r, bool);
        t5VarZ.r = bool;
        t5VarZ.p(zzqVar.zzs);
        zzqu.zzc();
        if (K().o(null, g3.j0) || K().o(zzqVar.zza, g3.l0)) {
            String str3 = zzqVar.zzx;
            v4 v4Var4 = x4Var.j;
            x4.k(v4Var4);
            v4Var4.g();
            t5VarZ.F |= !com.google.android.gms.internal.fido.h.c(t5VarZ.u, str3);
            t5VarZ.u = str3;
        }
        zzop.zzc();
        if (K().o(null, g3.i0)) {
            t5VarZ.A(zzqVar.zzt);
        } else {
            zzop.zzc();
            if (K().o(null, g3.h0)) {
                t5VarZ.A(null);
            }
        }
        zzrd.zzc();
        if (K().o(null, g3.m0)) {
            boolean z2 = zzqVar.zzy;
            v4 v4Var5 = x4Var.j;
            x4.k(v4Var5);
            v4Var5.g();
            t5VarZ.F |= t5VarZ.v != z2;
            t5VarZ.v = z2;
        }
        zzpz.zzc();
        if (K().o(null, g3.x0)) {
            t5VarZ.C(zzqVar.zzz);
        }
        v4 v4Var6 = x4Var.j;
        x4.k(v4Var6);
        v4Var6.g();
        if (t5VarZ.F) {
            j jVar5 = this.c;
            I(jVar5);
            jVar5.m(t5VarZ);
        }
        return t5VarZ;
    }

    public final f K() {
        x4 x4Var = this.l;
        com.google.android.gms.common.internal.g.i(x4Var);
        return x4Var.g;
    }

    public final j L() {
        j jVar = this.c;
        I(jVar);
        return jVar;
    }

    public final x3 M() {
        x3 x3Var = this.d;
        if (x3Var != null) {
            return x3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @WorkerThread
    public final u5 N(String str) {
        String string;
        u5 u5Var = u5.c;
        f().g();
        g();
        u5 u5Var2 = (u5) this.A.get(str);
        if (u5Var2 != null) {
            return u5Var2;
        }
        j jVar = this.c;
        I(jVar);
        com.google.android.gms.common.internal.g.i(str);
        jVar.g();
        jVar.h();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = jVar.y().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                } else {
                    cursorRawQuery.close();
                    string = "G1";
                }
                u5 u5VarB = u5.b(100, string);
                s(str, u5VarB);
                return u5VarB;
            } catch (SQLiteException e) {
                p3 p3Var = jVar.a.i;
                x4.k(p3Var);
                p3Var.f.c("select consent_state from consent_settings where app_id=? limit 1;", e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final o9 P() {
        o9 o9Var = this.g;
        I(o9Var);
        return o9Var;
    }

    public final s9 Q() {
        x4 x4Var = this.l;
        com.google.android.gms.common.internal.g.i(x4Var);
        s9 s9Var = x4Var.l;
        x4.i(s9Var);
        return s9Var;
    }

    @WorkerThread
    public final String R(u5 u5Var) {
        if (!u5Var.f(zzha.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        Q().o().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final ei1.b a() {
        x4 x4Var = this.l;
        com.google.android.gms.common.internal.g.i(x4Var);
        return x4Var.n;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final w5 b() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final Context c() {
        return this.l.a;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final p3 d() {
        x4 x4Var = this.l;
        com.google.android.gms.common.internal.g.i(x4Var);
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        return p3Var;
    }

    @VisibleForTesting
    @WorkerThread
    public final void e() {
        f().g();
        g();
        if (this.n) {
            return;
        }
        this.n = true;
        f().g();
        FileLock fileLock = this.v;
        x4 x4Var = this.l;
        if (fileLock == null || !fileLock.isValid()) {
            this.c.a.getClass();
            try {
                FileChannel channel = new RandomAccessFile(new File(x4Var.a.getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.w = channel;
                FileLock fileLockTryLock = channel.tryLock();
                this.v = fileLockTryLock;
                if (fileLockTryLock == null) {
                    d().f.a("Storage concurrent data access panic");
                    return;
                }
                d().n.a("Storage concurrent access okay");
            } catch (FileNotFoundException e) {
                d().f.b(e, "Failed to acquire storage lock");
                return;
            } catch (IOException e2) {
                d().f.b(e2, "Failed to access storage lock file");
                return;
            } catch (OverlappingFileLockException e3) {
                d().i.b(e3, "Storage lock already acquired");
                return;
            }
        } else {
            d().n.a("Storage concurrent access okay");
        }
        FileChannel fileChannel = this.w;
        f().g();
        int i = 0;
        if (fileChannel == null || !fileChannel.isOpen()) {
            d().f.a("Bad channel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i2 = fileChannel.read(byteBufferAllocate);
                if (i2 == 4) {
                    byteBufferAllocate.flip();
                    i = byteBufferAllocate.getInt();
                } else if (i2 != -1) {
                    d().i.b(Integer.valueOf(i2), "Unexpected data length. Bytes read");
                }
            } catch (IOException e4) {
                d().f.b(e4, "Failed to read from channel");
            }
        }
        h3 h3VarO = x4Var.o();
        h3VarO.h();
        int i3 = h3VarO.e;
        f().g();
        if (i > i3) {
            p3 p3VarD = d();
            p3VarD.f.c(Integer.valueOf(i), Integer.valueOf(i3), "Panic: can't downgrade version. Previous, current version");
            return;
        }
        if (i < i3) {
            FileChannel fileChannel2 = this.w;
            f().g();
            if (fileChannel2 == null || !fileChannel2.isOpen()) {
                d().f.a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.putInt(i3);
                byteBufferAllocate2.flip();
                try {
                    fileChannel2.truncate(0L);
                    fileChannel2.write(byteBufferAllocate2);
                    fileChannel2.force(true);
                    if (fileChannel2.size() != 4) {
                        d().f.b(Long.valueOf(fileChannel2.size()), "Error writing to channel. Bytes written");
                    }
                    p3 p3VarD2 = d();
                    p3VarD2.n.c(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgraded. Previous, current version");
                    return;
                } catch (IOException e5) {
                    d().f.b(e5, "Failed to write to channel");
                }
            }
            p3 p3VarD3 = d();
            p3VarD3.f.c(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgrade failed. Previous, current version");
        }
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final v4 f() {
        x4 x4Var = this.l;
        com.google.android.gms.common.internal.g.i(x4Var);
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        return v4Var;
    }

    public final void g() {
        if (!this.m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x012e  */
    public final void h(zzgc zzgcVar, String str) {
        int iU;
        int iIndexOf;
        q4 q4Var = this.a;
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        androidx.collection.a aVar = q4Var.e;
        Set set = (Set) aVar.get(str);
        if (set != null) {
            zzgcVar.zzi(set);
        }
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        if (aVar.get(str) != null && (((Set) aVar.get(str)).contains("device_model") || ((Set) aVar.get(str)).contains("device_info"))) {
            zzgcVar.zzp();
        }
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        if (aVar.get(str) != null && (((Set) aVar.get(str)).contains("os_version") || ((Set) aVar.get(str)).contains("device_info"))) {
            if (K().o(str, g3.n0)) {
                String strZzas = zzgcVar.zzas();
                if (!TextUtils.isEmpty(strZzas) && (iIndexOf = strZzas.indexOf(".")) != -1) {
                    zzgcVar.zzY(strZzas.substring(0, iIndexOf));
                }
            } else {
                zzgcVar.zzu();
            }
        }
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        if (aVar.get(str) != null && ((Set) aVar.get(str)).contains(AccessToken.USER_ID_KEY) && (iU = o9.u(zzgcVar, "_id")) != -1) {
            zzgcVar.zzB(iU);
        }
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        if (aVar.get(str) != null && ((Set) aVar.get(str)).contains("google_signals")) {
            zzgcVar.zzq();
        }
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        if (aVar.get(str) != null && ((Set) aVar.get(str)).contains("app_instance_id")) {
            zzgcVar.zzn();
            HashMap map = this.B;
            l9 l9Var = (l9) map.get(str);
            if (l9Var != null) {
                long jL = K().l(str, g3.U) + l9Var.b;
                ((ei1.c) a()).getClass();
                if (jL < SystemClock.elapsedRealtime()) {
                    byte[] bArr = new byte[16];
                    Q().o().nextBytes(bArr);
                    l9Var = new l9(this, String.format(Locale.US, "%032x", new BigInteger(1, bArr)));
                    map.put(str, l9Var);
                }
            } else {
                byte[] bArr2 = new byte[16];
                Q().o().nextBytes(bArr2);
                l9Var = new l9(this, String.format(Locale.US, "%032x", new BigInteger(1, bArr2)));
                map.put(str, l9Var);
            }
            zzgcVar.zzR(l9Var.a);
        }
        I(q4Var);
        q4Var.g();
        q4Var.m(str);
        if (aVar.get(str) == null || !((Set) aVar.get(str)).contains("enhanced_user_id")) {
            return;
        }
        zzgcVar.zzy();
    }

    @WorkerThread
    public final void i(t5 t5Var) {
        q4 q4Var = this.a;
        f().g();
        if (TextUtils.isEmpty(t5Var.a()) && TextUtils.isEmpty(t5Var.H())) {
            String strJ = t5Var.J();
            com.google.android.gms.common.internal.g.i(strJ);
            m(strJ, DownloadErrorCode.GET_STATUS, null, null, null);
            return;
        }
        Uri.Builder builder = new Uri.Builder();
        String strA = t5Var.a();
        if (TextUtils.isEmpty(strA)) {
            strA = t5Var.H();
        }
        androidx.collection.a aVar = null;
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) g3.f.a(null)).encodedAuthority((String) g3.g.a(null)).path("config/app/".concat(String.valueOf(strA))).appendQueryParameter("platform", "android");
        this.j.a.g.k();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(79000L)).appendQueryParameter("runtime_version", ConnectionServiceManager.TYPE_NONE);
        String string = builder.build().toString();
        try {
            String strJ2 = t5Var.J();
            com.google.android.gms.common.internal.g.i(strJ2);
            URL url = new URL(string);
            d().n.b(strJ2, "Fetching remote configuration");
            I(q4Var);
            zzff zzffVarQ = q4Var.q(strJ2);
            I(q4Var);
            q4Var.g();
            String str = (String) q4Var.m.get(strJ2);
            if (zzffVarQ != null) {
                if (!TextUtils.isEmpty(str)) {
                    aVar = new androidx.collection.a();
                    aVar.put("If-Modified-Since", str);
                }
                I(q4Var);
                q4Var.g();
                String str2 = (String) q4Var.n.get(strJ2);
                if (!TextUtils.isEmpty(str2)) {
                    if (aVar == null) {
                        aVar = new androidx.collection.a();
                    }
                    aVar.put("If-None-Match", str2);
                }
            }
            this.s = true;
            u3 u3Var = this.b;
            I(u3Var);
            tu1.f fVar = new tu1.f(this);
            u3Var.g();
            u3Var.h();
            v4 v4Var = u3Var.a.j;
            x4.k(v4Var);
            v4Var.n(new t3(u3Var, strJ2, url, null, aVar, fVar));
        } catch (MalformedURLException unused) {
            p3 p3VarD = d();
            p3VarD.f.c(p3.n(t5Var.J()), string, "Failed to parse config URL. Not fetching. appId");
        }
    }

    @WorkerThread
    public final void j(zzau zzauVar, zzq zzqVar) {
        List listH;
        x4 x4Var;
        List<zzac> listH2;
        List<zzac> listH3;
        String str;
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        f().g();
        g();
        String str2 = zzqVar.zza;
        long j = zzauVar.zzd;
        q3 q3VarB = q3.b(zzauVar);
        f().g();
        f7 f7Var = null;
        if (this.C != null && (str = this.D) != null && str.equals(str2)) {
            f7Var = this.C;
        }
        s9.s(f7Var, q3VarB.d, false);
        zzau zzauVarA = q3VarB.a();
        I(this.g);
        if (TextUtils.isEmpty(zzqVar.zzb) && TextUtils.isEmpty(zzqVar.zzq)) {
            return;
        }
        if (!zzqVar.zzh) {
            J(zzqVar);
            return;
        }
        List list = zzqVar.zzt;
        if (list != null) {
            if (!list.contains(zzauVarA.zza)) {
                d().m.d("Dropping non-safelisted event. appId, event name, origin", str2, zzauVarA.zza, zzauVarA.zzc);
                return;
            } else {
                Bundle bundleZzc = zzauVarA.zzb.zzc();
                bundleZzc.putLong("ga_safelisted", 1L);
                zzauVarA = new zzau(zzauVarA.zza, new zzas(bundleZzc), zzauVarA.zzc, zzauVarA.zzd);
            }
        }
        j jVar = this.c;
        I(jVar);
        jVar.K();
        try {
            j jVar2 = this.c;
            I(jVar2);
            com.google.android.gms.common.internal.g.e(str2);
            jVar2.g();
            jVar2.h();
            if (j < 0) {
                p3 p3Var = jVar2.a.i;
                x4.k(p3Var);
                p3Var.i.c(p3.n(str2), Long.valueOf(j), "Invalid time querying timed out conditional properties");
                listH = Collections.EMPTY_LIST;
            } else {
                listH = jVar2.H("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
            }
            Iterator it = listH.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                x4Var = this.l;
                if (!zHasNext) {
                    break;
                }
                zzac zzacVar = (zzac) it.next();
                if (zzacVar != null) {
                    d().n.d("User property timed out", zzacVar.zza, x4Var.m.f(zzacVar.zzc.zzb), zzacVar.zzc.zza());
                    zzau zzauVar2 = zzacVar.zzg;
                    if (zzauVar2 != null) {
                        v(new zzau(zzauVar2, j), zzqVar);
                    }
                    j jVar3 = this.c;
                    I(jVar3);
                    jVar3.u(str2, zzacVar.zzc.zzb);
                }
            }
            j jVar4 = this.c;
            I(jVar4);
            com.google.android.gms.common.internal.g.e(str2);
            jVar4.g();
            jVar4.h();
            if (j < 0) {
                p3 p3Var2 = jVar4.a.i;
                x4.k(p3Var2);
                p3Var2.i.c(p3.n(str2), Long.valueOf(j), "Invalid time querying expired conditional properties");
                listH2 = Collections.EMPTY_LIST;
            } else {
                listH2 = jVar4.H("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
            }
            ArrayList arrayList = new ArrayList(listH2.size());
            for (zzac zzacVar2 : listH2) {
                if (zzacVar2 != null) {
                    d().n.d("User property expired", zzacVar2.zza, x4Var.m.f(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                    j jVar5 = this.c;
                    I(jVar5);
                    jVar5.k(str2, zzacVar2.zzc.zzb);
                    zzau zzauVar3 = zzacVar2.zzk;
                    if (zzauVar3 != null) {
                        arrayList.add(zzauVar3);
                    }
                    j jVar6 = this.c;
                    I(jVar6);
                    jVar6.u(str2, zzacVar2.zzc.zzb);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                v(new zzau((zzau) it2.next(), j), zzqVar);
            }
            j jVar7 = this.c;
            I(jVar7);
            x4 x4Var2 = jVar7.a;
            String str3 = zzauVarA.zza;
            com.google.android.gms.common.internal.g.e(str2);
            com.google.android.gms.common.internal.g.e(str3);
            jVar7.g();
            jVar7.h();
            if (j < 0) {
                p3 p3Var3 = x4Var2.i;
                x4.k(p3Var3);
                p3Var3.i.d("Invalid time querying triggered conditional properties", p3.n(str2), x4Var2.m.d(str3), Long.valueOf(j));
                listH3 = Collections.EMPTY_LIST;
            } else {
                listH3 = jVar7.H("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
            }
            ArrayList arrayList2 = new ArrayList(listH3.size());
            for (zzac zzacVar3 : listH3) {
                if (zzacVar3 != null) {
                    zzlk zzlkVar = zzacVar3.zzc;
                    String str4 = zzacVar3.zza;
                    com.google.android.gms.common.internal.g.i(str4);
                    String str5 = zzacVar3.zzb;
                    String str6 = zzlkVar.zzb;
                    Object objZza = zzlkVar.zza();
                    com.google.android.gms.common.internal.g.i(objZza);
                    q9 q9Var = new q9(str4, str5, str6, j, objZza);
                    Object obj = q9Var.e;
                    String str7 = q9Var.c;
                    j jVar8 = this.c;
                    I(jVar8);
                    if (jVar8.q(q9Var)) {
                        d().n.d("User property triggered", zzacVar3.zza, x4Var.m.f(str7), obj);
                    } else {
                        d().f.d("Too many active user properties, ignoring", p3.n(zzacVar3.zza), x4Var.m.f(str7), obj);
                    }
                    zzau zzauVar4 = zzacVar3.zzi;
                    if (zzauVar4 != null) {
                        arrayList2.add(zzauVar4);
                    }
                    zzacVar3.zzc = new zzlk(q9Var);
                    zzacVar3.zze = true;
                    j jVar9 = this.c;
                    I(jVar9);
                    jVar9.p(zzacVar3);
                }
            }
            v(zzauVarA, zzqVar);
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                v(new zzau((zzau) it3.next(), j), zzqVar);
            }
            j jVar10 = this.c;
            I(jVar10);
            jVar10.l();
        } finally {
            j jVar11 = this.c;
            I(jVar11);
            jVar11.L();
        }
    }

    @WorkerThread
    public final void k(zzau zzauVar, String str) throws Throwable {
        j jVar = this.c;
        I(jVar);
        t5 t5VarZ = jVar.z(str);
        if (t5VarZ == null || TextUtils.isEmpty(t5VarZ.L())) {
            d().m.b(str, "No app data available; dropping event");
            return;
        }
        Boolean boolA = A(t5VarZ);
        if (boolA == null) {
            if (!"_ui".equals(zzauVar.zza)) {
                p3 p3VarD = d();
                p3VarD.i.b(p3.n(str), "Could not find package. appId");
            }
        } else if (!boolA.booleanValue()) {
            p3 p3VarD2 = d();
            p3VarD2.f.b(p3.n(str), "App version does not match; dropping event. appId");
            return;
        }
        String strA = t5VarZ.a();
        String strL = t5VarZ.L();
        long jF = t5VarZ.F();
        x4 x4Var = t5VarZ.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        String str2 = t5VarZ.l;
        v4 v4Var2 = x4Var.j;
        x4.k(v4Var2);
        v4Var2.g();
        long j = t5VarZ.m;
        v4 v4Var3 = x4Var.j;
        x4.k(v4Var3);
        v4Var3.g();
        long j2 = t5VarZ.n;
        v4 v4Var4 = x4Var.j;
        x4.k(v4Var4);
        v4Var4.g();
        boolean z = t5VarZ.o;
        String strM = t5VarZ.M();
        v4 v4Var5 = x4Var.j;
        x4.k(v4Var5);
        v4Var5.g();
        boolean zD = t5VarZ.D();
        String strH = t5VarZ.H();
        v4 v4Var6 = x4Var.j;
        x4.k(v4Var6);
        v4Var6.g();
        Boolean bool = t5VarZ.r;
        long jG = t5VarZ.G();
        v4 v4Var7 = x4Var.j;
        x4.k(v4Var7);
        v4Var7.g();
        ArrayList arrayList = t5VarZ.t;
        String strE = N(str).e();
        boolean zE = t5VarZ.E();
        v4 v4Var8 = x4Var.j;
        x4.k(v4Var8);
        v4Var8.g();
        l(zzauVar, new zzq(str, strA, strL, jF, str2, j, j2, (String) null, z, false, strM, 0L, 0L, 0, zD, false, strH, bool, jG, (List) arrayList, (String) null, strE, "", (String) null, zE, t5VarZ.w));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:50:0x013e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:75:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00d1: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:210), block:B:35:0x00d1 */
    @WorkerThread
    public final void l(zzau zzauVar, zzq zzqVar) throws Throwable {
        Throwable th;
        Cursor cursorRawQuery;
        Cursor cursor;
        zzau zzauVarA;
        String strZzg;
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        q3 q3VarB = q3.b(zzauVar);
        s9 s9VarQ = Q();
        j jVar = this.c;
        I(jVar);
        String str = zzqVar.zza;
        x4 x4Var = jVar.a;
        jVar.g();
        jVar.h();
        Cursor cursor2 = null;
        bundle = null;
        Bundle bundle = null;
        try {
            try {
                cursorRawQuery = jVar.y().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            zzft zzftVar = (zzft) ((zzfs) o9.A(zzft.zze(), cursorRawQuery.getBlob(0))).zzaD();
                            jVar.b.P();
                            List<zzfx> listZzi = zzftVar.zzi();
                            Bundle bundle2 = new Bundle();
                            for (zzfx zzfxVar : listZzi) {
                                String strZzg2 = zzfxVar.zzg();
                                if (zzfxVar.zzu()) {
                                    bundle2.putDouble(strZzg2, zzfxVar.zza());
                                } else if (zzfxVar.zzv()) {
                                    bundle2.putFloat(strZzg2, zzfxVar.zzb());
                                } else if (zzfxVar.zzy()) {
                                    bundle2.putString(strZzg2, zzfxVar.zzh());
                                } else if (zzfxVar.zzw()) {
                                    bundle2.putLong(strZzg2, zzfxVar.zzd());
                                }
                            }
                            cursorRawQuery.close();
                            bundle = bundle2;
                        } catch (IOException e) {
                            p3 p3Var = x4Var.i;
                            x4.k(p3Var);
                            p3Var.f.c(p3.n(str), e, "Failed to retrieve default event parameters. appId");
                            cursorRawQuery.close();
                        }
                        s9VarQ.t(q3VarB.d, bundle);
                        s9 s9VarQ2 = Q();
                        f fVarK = K();
                        String str2 = zzqVar.zza;
                        fVarK.getClass();
                        s9VarQ2.v(q3VarB, Math.max(Math.min(fVarK.j(str2, g3.J), 100), 25));
                        zzauVarA = q3VarB.a();
                        if (com.google.firebase.messaging.Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzauVarA.zza) && "referrer API v2".equals(zzauVarA.zzb.zzg("_cis"))) {
                            strZzg = zzauVarA.zzb.zzg("gclid");
                            if (!TextUtils.isEmpty(strZzg)) {
                                t(new zzlk("_lgclid", zzauVarA.zzd, strZzg, "auto"), zzqVar);
                            }
                        }
                        j(zzauVarA, zzqVar);
                    }
                    p3 p3Var2 = x4Var.i;
                    x4.k(p3Var2);
                    p3Var2.n.a("Default event parameters not found");
                } catch (SQLiteException e2) {
                    e = e2;
                    p3 p3Var3 = x4Var.i;
                    x4.k(p3Var3);
                    p3Var3.f.b(e, "Error selecting default event parameters");
                    if (cursorRawQuery != null) {
                    }
                    s9VarQ.t(q3VarB.d, bundle);
                    s9 s9VarQ3 = Q();
                    f fVarK2 = K();
                    String str3 = zzqVar.zza;
                    fVarK2.getClass();
                    s9VarQ3.v(q3VarB, Math.max(Math.min(fVarK2.j(str3, g3.J), 100), 25));
                    zzauVarA = q3VarB.a();
                    if (com.google.firebase.messaging.Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzauVarA.zza)) {
                        strZzg = zzauVarA.zzb.zzg("gclid");
                        if (!TextUtils.isEmpty(strZzg)) {
                            t(new zzlk("_lgclid", zzauVarA.zzd, strZzg, "auto"), zzqVar);
                        }
                    }
                    j(zzauVarA, zzqVar);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
        cursorRawQuery.close();
        s9VarQ.t(q3VarB.d, bundle);
        s9 s9VarQ4 = Q();
        f fVarK3 = K();
        String str4 = zzqVar.zza;
        fVarK3.getClass();
        s9VarQ4.v(q3VarB, Math.max(Math.min(fVarK3.j(str4, g3.J), 100), 25));
        zzauVarA = q3VarB.a();
        if (com.google.firebase.messaging.Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzauVarA.zza)) {
            strZzg = zzauVarA.zzb.zzg("gclid");
            if (!TextUtils.isEmpty(strZzg)) {
                t(new zzlk("_lgclid", zzauVarA.zzd, strZzg, "auto"), zzqVar);
            }
        }
        j(zzauVarA, zzqVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[PHI: r10
      0x0046: PHI (r10v12 int) = (r10v2 int), (r10v0 int) binds: [B:15:0x0048, B:12:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    @VisibleForTesting
    @WorkerThread
    public final void m(String str, int i, IOException iOException, byte[] bArr, Map map) {
        boolean z;
        f().g();
        g();
        com.google.android.gms.common.internal.g.e(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th) {
                this.s = false;
                B();
                throw th;
            }
        }
        n3 n3Var = d().n;
        Integer numValueOf = Integer.valueOf(bArr.length);
        n3Var.b(numValueOf, "onConfigFetched. Response size");
        j jVar = this.c;
        I(jVar);
        jVar.K();
        try {
            j jVar2 = this.c;
            I(jVar2);
            t5 t5VarZ = jVar2.z(str);
            if (i == 200 || i == 204) {
                if (iOException == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (i == 304) {
                i = ErrorCode.DM_PACKAGENAME_INVALID;
                if (iOException == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (t5VarZ == null) {
                d().i.b(p3.n(str), "App does not exist in onConfigFetched. appId");
            } else {
                q4 q4Var = this.a;
                if (z || i == 404) {
                    List list = map != null ? (List) map.get("Last-Modified") : null;
                    String str2 = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                    List list2 = map != null ? (List) map.get("ETag") : null;
                    String str3 = (list2 == null || list2.isEmpty()) ? null : (String) list2.get(0);
                    if (i == 404 || i == 304) {
                        I(q4Var);
                        if (q4Var.q(str) == null) {
                            I(q4Var);
                            q4Var.u(str, null, null, null);
                        }
                    } else {
                        I(q4Var);
                        q4Var.u(str, str2, str3, bArr);
                    }
                    ((ei1.c) a()).getClass();
                    t5VarZ.h(System.currentTimeMillis());
                    j jVar3 = this.c;
                    I(jVar3);
                    jVar3.m(t5VarZ);
                    if (i == 404) {
                        d().k.b(str, "Config not found. Using empty config. appId");
                    } else {
                        d().n.c(Integer.valueOf(i), numValueOf, "Successfully fetched config. Got network response. code, size");
                    }
                    u3 u3Var = this.b;
                    I(u3Var);
                    if (u3Var.k() && F()) {
                        u();
                    } else {
                        D();
                    }
                } else {
                    ((ei1.c) a()).getClass();
                    t5VarZ.q(System.currentTimeMillis());
                    j jVar4 = this.c;
                    I(jVar4);
                    jVar4.m(t5VarZ);
                    d().n.c(Integer.valueOf(i), iOException, "Fetching config failed. code, error");
                    I(q4Var);
                    q4Var.g();
                    q4Var.m.put(str, null);
                    a4 a4Var = this.i.h;
                    ((ei1.c) a()).getClass();
                    a4Var.b(System.currentTimeMillis());
                    if (i == 503 || i == 429) {
                        a4 a4Var2 = this.i.f;
                        ((ei1.c) a()).getClass();
                        a4Var2.b(System.currentTimeMillis());
                    }
                    D();
                }
            }
            j jVar5 = this.c;
            I(jVar5);
            jVar5.l();
            j jVar6 = this.c;
            I(jVar6);
            jVar6.L();
            this.s = false;
            B();
        } catch (Throwable th2) {
            j jVar7 = this.c;
            I(jVar7);
            jVar7.L();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03aa A[Catch: all -> 0x02fd, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02fd, blocks: (B:94:0x02a3, B:97:0x02ab, B:99:0x02af, B:137:0x03aa, B:104:0x02cb, B:106:0x02f1, B:109:0x0302, B:111:0x0309, B:113:0x030f, B:115:0x0319, B:117:0x031f, B:119:0x0325, B:121:0x032b, B:122:0x0330, B:128:0x0349, B:130:0x034d, B:131:0x035c, B:132:0x0367), top: B:218:0x02a3, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03cc A[Catch: all -> 0x03df, TRY_LEAVE, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0400 A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0408 A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x040e A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x041b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0421 A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x042a A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0430  */
    /* JADX WARN: Code duplicated, block: B:165:0x0439  */
    /* JADX WARN: Code duplicated, block: B:166:0x043c  */
    /* JADX WARN: Code duplicated, block: B:169:0x044c  */
    /* JADX WARN: Code duplicated, block: B:175:0x046a A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0472 A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0478  */
    /* JADX WARN: Code duplicated, block: B:181:0x0480 A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0489 A[Catch: all -> 0x03df, TryCatch #8 {all -> 0x03df, blocks: (B:140:0x03b4, B:142:0x03cc, B:184:0x0489, B:185:0x048c, B:146:0x03e3, B:151:0x0400, B:153:0x0408, B:155:0x040e, B:159:0x0421, B:163:0x0432, B:167:0x043e, B:170:0x044d, B:175:0x046a, B:177:0x0472, B:179:0x047a, B:181:0x0480, B:173:0x0458, B:161:0x042a, B:149:0x03ee), top: B:220:0x03b4, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x03e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1  */
    @WorkerThread
    public final void n(zzq zzqVar) throws Throwable {
        int i;
        long j;
        Context context;
        p pVarC;
        boolean z;
        m9 m9Var;
        Bundle bundle;
        long j2;
        String str;
        long jW;
        PackageInfo packageInfoB;
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfoA;
        long j3;
        long j4;
        boolean z2;
        long j5;
        m9 m9Var2 = this;
        m9Var2.f().g();
        m9Var2.g();
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        if (!H(zzqVar)) {
            return;
        }
        j jVar = m9Var2.c;
        I(jVar);
        t5 t5VarZ = jVar.z(zzqVar.zza);
        if (t5VarZ != null && TextUtils.isEmpty(t5VarZ.a()) && !TextUtils.isEmpty(zzqVar.zzb)) {
            t5VarZ.h(0L);
            j jVar2 = m9Var2.c;
            I(jVar2);
            jVar2.m(t5VarZ);
            q4 q4Var = m9Var2.a;
            I(q4Var);
            String str2 = zzqVar.zza;
            q4Var.g();
            q4Var.h.remove(str2);
        }
        if (!zzqVar.zzh) {
            J(zzqVar);
            return;
        }
        long jCurrentTimeMillis = zzqVar.zzm;
        if (jCurrentTimeMillis == 0) {
            ((ei1.c) m9Var2.a()).getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j6 = jCurrentTimeMillis;
        x4 x4Var = m9Var2.l;
        n nVarN = x4Var.n();
        Context context2 = x4Var.a;
        nVarN.g();
        nVarN.f = null;
        nVarN.g = 0L;
        int i2 = zzqVar.zzn;
        if (i2 != 0 && i2 != 1) {
            m9Var2.d().i.c(p3.n(zzqVar.zza), Integer.valueOf(i2), "Incorrect app type, assuming installed app. appId, appType");
            i2 = 0;
        }
        j jVar3 = m9Var2.c;
        I(jVar3);
        jVar3.K();
        try {
            j jVar4 = m9Var2.c;
            I(jVar4);
            q9 q9VarD = jVar4.D(zzqVar.zza, "_npa");
            if (q9VarD == null || "auto".equals(q9VarD.b)) {
                Boolean bool = zzqVar.zzr;
                if (bool != null) {
                    i = i2;
                    j = 1;
                    zzlk zzlkVar = new zzlk("_npa", j6, Long.valueOf(true != bool.booleanValue() ? 0L : 1L), "auto");
                    if (q9VarD == null || !q9VarD.e.equals(zzlkVar.zzd)) {
                        m9Var2.t(zzlkVar, zzqVar);
                    }
                } else {
                    i = i2;
                    j = 1;
                    if (q9VarD != null) {
                        m9Var2.p("_npa", zzqVar);
                    }
                }
            } else {
                i = i2;
                j = 1;
            }
            j jVar5 = m9Var2.c;
            I(jVar5);
            String str3 = zzqVar.zza;
            com.google.android.gms.common.internal.g.i(str3);
            t5 t5VarZ2 = jVar5.z(str3);
            if (t5VarZ2 != null) {
                m9Var2.Q();
                if (s9.V(zzqVar.zzb, t5VarZ2.a(), zzqVar.zzq, t5VarZ2.H())) {
                    m9Var2.d().i.b(p3.n(t5VarZ2.J()), "New GMP App Id passed in. Removing cached database data. appId");
                    j jVar6 = m9Var2.c;
                    I(jVar6);
                    x4 x4Var2 = jVar6.a;
                    String strJ = t5VarZ2.J();
                    jVar6.h();
                    jVar6.g();
                    com.google.android.gms.common.internal.g.e(strJ);
                    try {
                        SQLiteDatabase sQLiteDatabaseY = jVar6.y();
                        String[] strArr = {strJ};
                        int iDelete = sQLiteDatabaseY.delete(ProtocolConst.KEY_EVENTS, "app_id=?", strArr) + sQLiteDatabaseY.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseY.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseY.delete("apps", "app_id=?", strArr) + sQLiteDatabaseY.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseY.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseY.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseY.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseY.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseY.delete("consent_settings", "app_id=?", strArr);
                        zzpk.zzc();
                        context = context2;
                        try {
                            if (x4Var2.g.o(null, g3.o0)) {
                                iDelete += sQLiteDatabaseY.delete("default_event_params", "app_id=?", strArr);
                            }
                            if (iDelete > 0) {
                                p3 p3Var = x4Var2.i;
                                x4.k(p3Var);
                                p3Var.n.c(strJ, Integer.valueOf(iDelete), "Deleted application data. app, records");
                            }
                        } catch (SQLiteException e) {
                            e = e;
                            p3 p3Var2 = x4Var2.i;
                            x4.k(p3Var2);
                            p3Var2.f.c(p3.n(strJ), e, "Error deleting application data. appId, error");
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        context = context2;
                    }
                    t5VarZ2 = null;
                } else {
                    context = context2;
                }
            } else {
                context = context2;
            }
            if (t5VarZ2 != null) {
                boolean z3 = (t5VarZ2.F() == -2147483648L || t5VarZ2.F() == zzqVar.zzj) ? false : true;
                String strL = t5VarZ2.L();
                if (((t5VarZ2.F() != -2147483648L || strL == null || strL.equals(zzqVar.zzc)) ? false : true) | z3) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_pv", strL);
                    zzau zzauVar = new zzau("_au", new zzas(bundle2), "auto", j6);
                    j6 = j6;
                    m9Var2.j(zzauVar, zzqVar);
                }
            }
            J(zzqVar);
            if (i == 0) {
                j jVar7 = m9Var2.c;
                I(jVar7);
                pVarC = jVar7.C(zzqVar.zza, "_f");
                z = false;
            } else {
                j jVar8 = m9Var2.c;
                I(jVar8);
                pVarC = jVar8.C(zzqVar.zza, "_v");
                z = true;
            }
            if (pVarC == null) {
                long j7 = ((j6 / 3600000) + j) * 3600000;
                if (!z) {
                    try {
                        m9Var2.t(new zzlk("_fot", j6, Long.valueOf(j7), "auto"), zzqVar);
                        m9Var2.f().g();
                        g4 g4Var = m9Var2.k;
                        com.google.android.gms.common.internal.g.i(g4Var);
                        String str4 = zzqVar.zza;
                        x4 x4Var3 = g4Var.a;
                        if (str4 != null) {
                            try {
                                if (str4.isEmpty()) {
                                    try {
                                        p3 p3Var3 = x4Var3.i;
                                        x4.k(p3Var3);
                                        p3Var3.j.a("Install Referrer Reporter was called with invalid app package name");
                                        f().g();
                                        g();
                                        bundle = new Bundle();
                                        j2 = j;
                                        bundle.putLong("_c", j2);
                                        bundle.putLong("_r", j2);
                                        bundle.putLong("_uwa", 0L);
                                        bundle.putLong("_pfo", 0L);
                                        bundle.putLong("_sys", 0L);
                                        bundle.putLong("_sysu", 0L);
                                        bundle.putLong("_et", j2);
                                        if (zzqVar.zzp) {
                                            bundle.putLong("_dac", j2);
                                        }
                                        str = zzqVar.zza;
                                        com.google.android.gms.common.internal.g.i(str);
                                        m9Var = this;
                                        try {
                                            j jVar9 = m9Var.c;
                                            I(jVar9);
                                            com.google.android.gms.common.internal.g.e(str);
                                            jVar9.g();
                                            jVar9.h();
                                            jW = jVar9.w(str);
                                            if (context.getPackageManager() == null) {
                                                m9Var.d().f.b(p3.n(str), "PackageManager is null, first open report might be inaccurate. appId");
                                            } else {
                                                try {
                                                    packageInfoB = gi1.c.a(context).b(0, str);
                                                } catch (PackageManager.NameNotFoundException e3) {
                                                    m9Var.d().f.c(p3.n(str), e3, "Package info is null, first open report might be inaccurate. appId");
                                                    packageInfoB = null;
                                                }
                                                if (packageInfoB != null) {
                                                    j4 = packageInfoB.firstInstallTime;
                                                    if (j4 != 0) {
                                                        if (j4 != packageInfoB.lastUpdateTime) {
                                                            applicationInfo = null;
                                                            if (!m9Var.K().o(null, g3.d0)) {
                                                                bundle.putLong("_uwa", 1L);
                                                            } else if (jW == 0) {
                                                                bundle.putLong("_uwa", 1L);
                                                                jW = 0;
                                                            }
                                                            z2 = false;
                                                        } else {
                                                            applicationInfo = null;
                                                            z2 = true;
                                                        }
                                                        if (true != z2) {
                                                            j5 = 0;
                                                        } else {
                                                            j5 = 1;
                                                        }
                                                        m9Var.t(new zzlk("_fi", j6, Long.valueOf(j5), "auto"), zzqVar);
                                                    } else {
                                                        applicationInfo = null;
                                                    }
                                                } else {
                                                    applicationInfo = null;
                                                }
                                                try {
                                                    applicationInfoA = gi1.c.a(context).a(0, str);
                                                } catch (PackageManager.NameNotFoundException e4) {
                                                    m9Var.d().f.c(p3.n(str), e4, "Application info is null, first open report might be inaccurate. appId");
                                                    applicationInfoA = applicationInfo;
                                                }
                                                if (applicationInfoA != null) {
                                                    if ((applicationInfoA.flags & 1) != 0) {
                                                        j3 = 1;
                                                        bundle.putLong("_sys", 1L);
                                                    } else {
                                                        j3 = 1;
                                                    }
                                                    if ((applicationInfoA.flags & 128) != 0) {
                                                        bundle.putLong("_sysu", j3);
                                                    }
                                                }
                                            }
                                            if (jW >= 0) {
                                                bundle.putLong("_pfo", jW);
                                            }
                                            m9Var.l(new zzau("_f", new zzas(bundle), "auto", j6), zzqVar);
                                            m9Var2 = m9Var;
                                        } catch (Throwable th) {
                                            th = th;
                                            m9Var2 = m9Var;
                                            j jVar10 = m9Var2.c;
                                            I(jVar10);
                                            jVar10.L();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        m9Var = this;
                                        m9Var2 = m9Var;
                                        j jVar11 = m9Var2.c;
                                        I(jVar11);
                                        jVar11.L();
                                        throw th;
                                    }
                                } else {
                                    v4 v4Var = x4Var3.j;
                                    Context context3 = x4Var3.a;
                                    x4.k(v4Var);
                                    v4Var.g();
                                    boolean zA = g4Var.a();
                                    p3 p3Var4 = x4Var3.i;
                                    if (zA) {
                                        f4 f4Var = new f4(g4Var, str4);
                                        v4 v4Var2 = x4Var3.j;
                                        x4.k(v4Var2);
                                        v4Var2.g();
                                        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                        PackageManager packageManager = context3.getPackageManager();
                                        if (packageManager == null) {
                                            x4.k(p3Var4);
                                            p3Var4.j.a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                        } else {
                                            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                                x4.k(p3Var4);
                                                p3Var4.l.a("Play Service for fetching Install Referrer is unavailable on device");
                                            } else {
                                                ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                                if (serviceInfo != null) {
                                                    String str5 = serviceInfo.packageName;
                                                    if (serviceInfo.name != null && "com.android.vending".equals(str5) && g4Var.a()) {
                                                        try {
                                                            boolean zA2 = com.google.android.gms.common.stats.b.b().a(context3, new Intent(intent), f4Var, 1);
                                                            x4.k(p3Var4);
                                                            p3Var4.n.b(zA2 ? "available" : "not available", "Install Referrer Service is");
                                                        } catch (RuntimeException e5) {
                                                            x4.k(p3Var4);
                                                            p3Var4.f.b(e5.getMessage(), "Exception occurred while binding to Install Referrer Service");
                                                        }
                                                    } else {
                                                        x4.k(p3Var4);
                                                        p3Var4.i.a("Play Store version 8.3.73 or higher required for Install Referrer");
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        x4.k(p3Var4);
                                        p3Var4.l.a("Install Referrer Reporter is not available");
                                    }
                                    f().g();
                                    g();
                                    bundle = new Bundle();
                                    j2 = j;
                                    bundle.putLong("_c", j2);
                                    bundle.putLong("_r", j2);
                                    bundle.putLong("_uwa", 0L);
                                    bundle.putLong("_pfo", 0L);
                                    bundle.putLong("_sys", 0L);
                                    bundle.putLong("_sysu", 0L);
                                    bundle.putLong("_et", j2);
                                    if (zzqVar.zzp) {
                                        bundle.putLong("_dac", j2);
                                    }
                                    str = zzqVar.zza;
                                    com.google.android.gms.common.internal.g.i(str);
                                    m9Var = this;
                                    j jVar12 = m9Var.c;
                                    I(jVar12);
                                    com.google.android.gms.common.internal.g.e(str);
                                    jVar12.g();
                                    jVar12.h();
                                    jW = jVar12.w(str);
                                    if (context.getPackageManager() == null) {
                                        m9Var.d().f.b(p3.n(str), "PackageManager is null, first open report might be inaccurate. appId");
                                    } else {
                                        packageInfoB = gi1.c.a(context).b(0, str);
                                        if (packageInfoB != null) {
                                            j4 = packageInfoB.firstInstallTime;
                                            if (j4 != 0) {
                                                if (j4 != packageInfoB.lastUpdateTime) {
                                                    applicationInfo = null;
                                                    if (!m9Var.K().o(null, g3.d0)) {
                                                        bundle.putLong("_uwa", 1L);
                                                    } else if (jW == 0) {
                                                        bundle.putLong("_uwa", 1L);
                                                        jW = 0;
                                                    }
                                                    z2 = false;
                                                } else {
                                                    applicationInfo = null;
                                                    z2 = true;
                                                }
                                                if (true != z2) {
                                                    j5 = 0;
                                                } else {
                                                    j5 = 1;
                                                }
                                                m9Var.t(new zzlk("_fi", j6, Long.valueOf(j5), "auto"), zzqVar);
                                            } else {
                                                applicationInfo = null;
                                            }
                                        } else {
                                            applicationInfo = null;
                                        }
                                        applicationInfoA = gi1.c.a(context).a(0, str);
                                        if (applicationInfoA != null) {
                                            if ((applicationInfoA.flags & 1) != 0) {
                                                j3 = 1;
                                                bundle.putLong("_sys", 1L);
                                            } else {
                                                j3 = 1;
                                            }
                                            if ((applicationInfoA.flags & 128) != 0) {
                                                bundle.putLong("_sysu", j3);
                                            }
                                        }
                                    }
                                    if (jW >= 0) {
                                        bundle.putLong("_pfo", jW);
                                    }
                                    m9Var.l(new zzau("_f", new zzas(bundle), "auto", j6), zzqVar);
                                    m9Var2 = m9Var;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                m9Var2 = this;
                            }
                        } else {
                            p3 p3Var5 = x4Var3.i;
                            x4.k(p3Var5);
                            p3Var5.j.a("Install Referrer Reporter was called with invalid app package name");
                            f().g();
                            g();
                            bundle = new Bundle();
                            j2 = j;
                            bundle.putLong("_c", j2);
                            bundle.putLong("_r", j2);
                            bundle.putLong("_uwa", 0L);
                            bundle.putLong("_pfo", 0L);
                            bundle.putLong("_sys", 0L);
                            bundle.putLong("_sysu", 0L);
                            bundle.putLong("_et", j2);
                            if (zzqVar.zzp) {
                                bundle.putLong("_dac", j2);
                            }
                            str = zzqVar.zza;
                            com.google.android.gms.common.internal.g.i(str);
                            m9Var = this;
                            j jVar13 = m9Var.c;
                            I(jVar13);
                            com.google.android.gms.common.internal.g.e(str);
                            jVar13.g();
                            jVar13.h();
                            jW = jVar13.w(str);
                            if (context.getPackageManager() == null) {
                                m9Var.d().f.b(p3.n(str), "PackageManager is null, first open report might be inaccurate. appId");
                            } else {
                                packageInfoB = gi1.c.a(context).b(0, str);
                                if (packageInfoB != null) {
                                    j4 = packageInfoB.firstInstallTime;
                                    if (j4 != 0) {
                                        if (j4 != packageInfoB.lastUpdateTime) {
                                            applicationInfo = null;
                                            if (!m9Var.K().o(null, g3.d0)) {
                                                bundle.putLong("_uwa", 1L);
                                            } else if (jW == 0) {
                                                bundle.putLong("_uwa", 1L);
                                                jW = 0;
                                            }
                                            z2 = false;
                                        } else {
                                            applicationInfo = null;
                                            z2 = true;
                                        }
                                        if (true != z2) {
                                            j5 = 0;
                                        } else {
                                            j5 = 1;
                                        }
                                        m9Var.t(new zzlk("_fi", j6, Long.valueOf(j5), "auto"), zzqVar);
                                    } else {
                                        applicationInfo = null;
                                    }
                                } else {
                                    applicationInfo = null;
                                }
                                applicationInfoA = gi1.c.a(context).a(0, str);
                                if (applicationInfoA != null) {
                                    if ((applicationInfoA.flags & 1) != 0) {
                                        j3 = 1;
                                        bundle.putLong("_sys", 1L);
                                    } else {
                                        j3 = 1;
                                    }
                                    if ((applicationInfoA.flags & 128) != 0) {
                                        bundle.putLong("_sysu", j3);
                                    }
                                }
                            }
                            if (jW >= 0) {
                                bundle.putLong("_pfo", jW);
                            }
                            m9Var.l(new zzau("_f", new zzas(bundle), "auto", j6), zzqVar);
                            m9Var2 = m9Var;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    j jVar14 = m9Var2.c;
                    I(jVar14);
                    jVar14.L();
                    throw th;
                }
                m9Var2.t(new zzlk("_fvt", j6, Long.valueOf(j7), "auto"), zzqVar);
                m9Var2.f().g();
                m9Var2.g();
                Bundle bundle3 = new Bundle();
                bundle3.putLong("_c", 1L);
                bundle3.putLong("_r", 1L);
                bundle3.putLong("_et", 1L);
                if (zzqVar.zzp) {
                    bundle3.putLong("_dac", 1L);
                }
                m9Var2.l(new zzau("_v", new zzas(bundle3), "auto", j6), zzqVar);
            } else if (zzqVar.zzi) {
                m9Var2.l(new zzau("_cd", new zzas(new Bundle()), "auto", j6), zzqVar);
            }
            j jVar15 = m9Var2.c;
            I(jVar15);
            jVar15.l();
            j jVar16 = m9Var2.c;
            I(jVar16);
            jVar16.L();
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @WorkerThread
    public final void o(zzac zzacVar, zzq zzqVar) {
        com.google.android.gms.common.internal.g.e(zzacVar.zza);
        com.google.android.gms.common.internal.g.i(zzacVar.zzc);
        com.google.android.gms.common.internal.g.e(zzacVar.zzc.zzb);
        f().g();
        g();
        if (H(zzqVar)) {
            if (!zzqVar.zzh) {
                J(zzqVar);
                return;
            }
            j jVar = this.c;
            I(jVar);
            jVar.K();
            try {
                J(zzqVar);
                String str = zzacVar.zza;
                com.google.android.gms.common.internal.g.i(str);
                j jVar2 = this.c;
                I(jVar2);
                zzac zzacVarA = jVar2.A(str, zzacVar.zzc.zzb);
                x4 x4Var = this.l;
                if (zzacVarA != null) {
                    d().m.c(zzacVar.zza, x4Var.m.f(zzacVar.zzc.zzb), "Removing conditional user property");
                    j jVar3 = this.c;
                    I(jVar3);
                    jVar3.u(str, zzacVar.zzc.zzb);
                    if (zzacVarA.zze) {
                        j jVar4 = this.c;
                        I(jVar4);
                        jVar4.k(str, zzacVar.zzc.zzb);
                    }
                    zzau zzauVar = zzacVar.zzk;
                    if (zzauVar != null) {
                        zzas zzasVar = zzauVar.zzb;
                        Bundle bundleZzc = zzasVar != null ? zzasVar.zzc() : null;
                        s9 s9VarQ = Q();
                        zzau zzauVar2 = zzacVar.zzk;
                        com.google.android.gms.common.internal.g.i(zzauVar2);
                        zzau zzauVarN0 = s9VarQ.n0(zzauVar2.zza, bundleZzc, zzacVarA.zzb, zzacVar.zzk.zzd, true);
                        com.google.android.gms.common.internal.g.i(zzauVarN0);
                        v(zzauVarN0, zzqVar);
                    }
                } else {
                    d().i.c(p3.n(zzacVar.zza), x4Var.m.f(zzacVar.zzc.zzb), "Conditional user property doesn't exist");
                }
                j jVar5 = this.c;
                I(jVar5);
                jVar5.l();
            } finally {
                j jVar6 = this.c;
                I(jVar6);
                jVar6.L();
            }
        }
    }

    @WorkerThread
    public final void p(String str, zzq zzqVar) {
        f().g();
        g();
        if (H(zzqVar)) {
            if (!zzqVar.zzh) {
                J(zzqVar);
                return;
            }
            if ("_npa".equals(str) && zzqVar.zzr != null) {
                d().m.a("Falling back to manifest metadata value for ad personalization");
                ((ei1.c) a()).getClass();
                t(new zzlk("_npa", System.currentTimeMillis(), Long.valueOf(true != zzqVar.zzr.booleanValue() ? 0L : 1L), "auto"), zzqVar);
                return;
            }
            p3 p3VarD = d();
            x4 x4Var = this.l;
            p3VarD.m.b(x4Var.m.f(str), "Removing user property");
            j jVar = this.c;
            I(jVar);
            jVar.K();
            try {
                J(zzqVar);
                if ("_id".equals(str)) {
                    j jVar2 = this.c;
                    I(jVar2);
                    String str2 = zzqVar.zza;
                    com.google.android.gms.common.internal.g.i(str2);
                    jVar2.k(str2, "_lair");
                }
                j jVar3 = this.c;
                I(jVar3);
                String str3 = zzqVar.zza;
                com.google.android.gms.common.internal.g.i(str3);
                jVar3.k(str3, str);
                j jVar4 = this.c;
                I(jVar4);
                jVar4.l();
                d().m.b(x4Var.m.f(str), "User property removed");
            } finally {
                j jVar5 = this.c;
                I(jVar5);
                jVar5.L();
            }
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void q(zzq zzqVar) throws Throwable {
        if (this.x != null) {
            ArrayList arrayList = new ArrayList();
            this.y = arrayList;
            arrayList.addAll(this.x);
        }
        j jVar = this.c;
        I(jVar);
        x4 x4Var = jVar.a;
        String str = zzqVar.zza;
        com.google.android.gms.common.internal.g.i(str);
        com.google.android.gms.common.internal.g.e(str);
        jVar.g();
        jVar.h();
        try {
            SQLiteDatabase sQLiteDatabaseY = jVar.y();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseY.delete("apps", "app_id=?", strArr) + sQLiteDatabaseY.delete(ProtocolConst.KEY_EVENTS, "app_id=?", strArr) + sQLiteDatabaseY.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseY.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseY.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseY.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseY.delete("queue", "app_id=?", strArr) + sQLiteDatabaseY.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseY.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseY.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.n.c(str, Integer.valueOf(iDelete), "Reset analytics data. app, records");
            }
        } catch (SQLiteException e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.c(p3.n(str), e, "Error resetting analytics data. appId, error");
        }
        if (zzqVar.zzh) {
            n(zzqVar);
        }
    }

    @WorkerThread
    public final void r(zzac zzacVar, zzq zzqVar) {
        zzau zzauVar;
        com.google.android.gms.common.internal.g.e(zzacVar.zza);
        com.google.android.gms.common.internal.g.i(zzacVar.zzb);
        com.google.android.gms.common.internal.g.i(zzacVar.zzc);
        com.google.android.gms.common.internal.g.e(zzacVar.zzc.zzb);
        f().g();
        g();
        if (H(zzqVar)) {
            if (!zzqVar.zzh) {
                J(zzqVar);
                return;
            }
            zzac zzacVar2 = new zzac(zzacVar);
            boolean z = false;
            zzacVar2.zze = false;
            j jVar = this.c;
            I(jVar);
            jVar.K();
            try {
                j jVar2 = this.c;
                I(jVar2);
                String str = zzacVar2.zza;
                com.google.android.gms.common.internal.g.i(str);
                zzac zzacVarA = jVar2.A(str, zzacVar2.zzc.zzb);
                x4 x4Var = this.l;
                if (zzacVarA != null && !zzacVarA.zzb.equals(zzacVar2.zzb)) {
                    d().i.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", x4Var.m.f(zzacVar2.zzc.zzb), zzacVar2.zzb, zzacVarA.zzb);
                }
                if (zzacVarA != null && zzacVarA.zze) {
                    zzacVar2.zzb = zzacVarA.zzb;
                    zzacVar2.zzd = zzacVarA.zzd;
                    zzacVar2.zzh = zzacVarA.zzh;
                    zzacVar2.zzf = zzacVarA.zzf;
                    zzacVar2.zzi = zzacVarA.zzi;
                    zzacVar2.zze = true;
                    zzlk zzlkVar = zzacVar2.zzc;
                    zzacVar2.zzc = new zzlk(zzlkVar.zzb, zzacVarA.zzc.zzc, zzlkVar.zza(), zzacVarA.zzc.zzf);
                } else if (TextUtils.isEmpty(zzacVar2.zzf)) {
                    zzlk zzlkVar2 = zzacVar2.zzc;
                    zzacVar2.zzc = new zzlk(zzlkVar2.zzb, zzacVar2.zzd, zzlkVar2.zza(), zzacVar2.zzc.zzf);
                    zzacVar2.zze = true;
                    z = true;
                }
                if (zzacVar2.zze) {
                    zzlk zzlkVar3 = zzacVar2.zzc;
                    String str2 = zzacVar2.zza;
                    com.google.android.gms.common.internal.g.i(str2);
                    String str3 = zzacVar2.zzb;
                    String str4 = zzlkVar3.zzb;
                    long j = zzlkVar3.zzc;
                    Object objZza = zzlkVar3.zza();
                    com.google.android.gms.common.internal.g.i(objZza);
                    q9 q9Var = new q9(str2, str3, str4, j, objZza);
                    Object obj = q9Var.e;
                    String str5 = q9Var.c;
                    j jVar3 = this.c;
                    I(jVar3);
                    if (jVar3.q(q9Var)) {
                        d().m.d("User property updated immediately", zzacVar2.zza, x4Var.m.f(str5), obj);
                    } else {
                        d().f.d("(2)Too many active user properties, ignoring", p3.n(zzacVar2.zza), x4Var.m.f(str5), obj);
                    }
                    if (z && (zzauVar = zzacVar2.zzi) != null) {
                        v(new zzau(zzauVar, zzacVar2.zzd), zzqVar);
                    }
                }
                j jVar4 = this.c;
                I(jVar4);
                if (jVar4.p(zzacVar2)) {
                    d().m.d("Conditional property added", zzacVar2.zza, x4Var.m.f(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                } else {
                    d().f.d("Too many conditional properties, ignoring", p3.n(zzacVar2.zza), x4Var.m.f(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                }
                j jVar5 = this.c;
                I(jVar5);
                jVar5.l();
            } finally {
                j jVar6 = this.c;
                I(jVar6);
                jVar6.L();
            }
        }
    }

    @WorkerThread
    public final void s(String str, u5 u5Var) {
        f().g();
        g();
        this.A.put(str, u5Var);
        j jVar = this.c;
        I(jVar);
        x4 x4Var = jVar.a;
        com.google.android.gms.common.internal.g.i(str);
        jVar.g();
        jVar.h();
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("consent_state", u5Var.e());
        try {
            if (jVar.y().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.f.b(p3.n(str), "Failed to insert/update consent setting (got -1). appId");
            }
        } catch (SQLiteException e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.c(p3.n(str), e, "Error storing consent setting. appId, error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    @WorkerThread
    public final void t(zzlk zzlkVar, zzq zzqVar) {
        p pVarC;
        long jLongValue;
        f().g();
        g();
        if (H(zzqVar)) {
            if (!zzqVar.zzh) {
                J(zzqVar);
                return;
            }
            int iG0 = Q().g0(zzlkVar.zzb);
            com.alibaba.android.umbrella.performance.c cVar = this.E;
            if (iG0 != 0) {
                Q();
                String str = zzlkVar.zzb;
                K();
                String strM = s9.m(24, str, true);
                String str2 = zzlkVar.zzb;
                int length = str2 != null ? str2.length() : 0;
                Q();
                s9.w(cVar, zzqVar.zza, iG0, "_ev", strM, length);
                return;
            }
            int iC0 = Q().c0(zzlkVar.zza(), zzlkVar.zzb);
            if (iC0 != 0) {
                Q();
                String str3 = zzlkVar.zzb;
                K();
                String strM2 = s9.m(24, str3, true);
                Object objZza = zzlkVar.zza();
                int length2 = (objZza == null || !((objZza instanceof String) || (objZza instanceof CharSequence))) ? 0 : objZza.toString().length();
                Q();
                s9.w(cVar, zzqVar.zza, iC0, "_ev", strM2, length2);
                return;
            }
            Object objL = Q().l(zzlkVar.zza(), zzlkVar.zzb);
            if (objL == null) {
                return;
            }
            long jV = 0;
            if ("_sid".equals(zzlkVar.zzb)) {
                long j = zzlkVar.zzc;
                String str4 = zzlkVar.zzf;
                String str5 = zzqVar.zza;
                com.google.android.gms.common.internal.g.i(str5);
                j jVar = this.c;
                I(jVar);
                q9 q9VarD = jVar.D(str5, "_sno");
                if (q9VarD != null) {
                    Object obj = q9VarD.e;
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (q9VarD != null) {
                            d().i.b(q9VarD.e, "Retrieved last session number from database does not contain a valid (long) value");
                        }
                        j jVar2 = this.c;
                        I(jVar2);
                        pVarC = jVar2.C(str5, "_s");
                        if (pVarC != null) {
                            p3 p3VarD = d();
                            jLongValue = pVarC.c;
                            p3VarD.n.b(Long.valueOf(jLongValue), "Backfill the session number. Last used session number");
                        } else {
                            jLongValue = 0;
                        }
                    }
                } else {
                    if (q9VarD != null) {
                        d().i.b(q9VarD.e, "Retrieved last session number from database does not contain a valid (long) value");
                    }
                    j jVar3 = this.c;
                    I(jVar3);
                    pVarC = jVar3.C(str5, "_s");
                    if (pVarC != null) {
                        p3 p3VarD2 = d();
                        jLongValue = pVarC.c;
                        p3VarD2.n.b(Long.valueOf(jLongValue), "Backfill the session number. Last used session number");
                    } else {
                        jLongValue = 0;
                    }
                }
                t(new zzlk("_sno", j, Long.valueOf(jLongValue + 1), str4), zzqVar);
            }
            String str6 = zzqVar.zza;
            com.google.android.gms.common.internal.g.i(str6);
            String str7 = zzlkVar.zzf;
            com.google.android.gms.common.internal.g.i(str7);
            q9 q9Var = new q9(str6, str7, zzlkVar.zzb, zzlkVar.zzc, objL);
            p3 p3VarD3 = d();
            x4 x4Var = this.l;
            k3 k3Var = x4Var.m;
            String str8 = q9Var.c;
            p3VarD3.n.c(k3Var.f(str8), objL, "Setting user property");
            j jVar4 = this.c;
            I(jVar4);
            jVar4.K();
            try {
                boolean zEquals = "_id".equals(str8);
                Object obj2 = q9Var.e;
                if (zEquals) {
                    j jVar5 = this.c;
                    I(jVar5);
                    q9 q9VarD2 = jVar5.D(zzqVar.zza, "_id");
                    if (q9VarD2 != null && !obj2.equals(q9VarD2.e)) {
                        j jVar6 = this.c;
                        I(jVar6);
                        jVar6.k(zzqVar.zza, "_lair");
                    }
                }
                J(zzqVar);
                j jVar7 = this.c;
                I(jVar7);
                boolean zQ = jVar7.q(q9Var);
                if (K().o(null, g3.A0) && "_sid".equals(zzlkVar.zzb)) {
                    o9 o9Var = this.g;
                    I(o9Var);
                    String str9 = zzqVar.zzx;
                    if (!TextUtils.isEmpty(str9)) {
                        jV = o9Var.v(str9.getBytes(Charset.forName("UTF-8")));
                    }
                    j jVar8 = this.c;
                    I(jVar8);
                    t5 t5VarZ = jVar8.z(zzqVar.zza);
                    if (t5VarZ != null) {
                        t5VarZ.B(jV);
                        v4 v4Var = t5VarZ.a.j;
                        x4.k(v4Var);
                        v4Var.g();
                        if (t5VarZ.F) {
                            j jVar9 = this.c;
                            I(jVar9);
                            jVar9.m(t5VarZ);
                        }
                    }
                }
                j jVar10 = this.c;
                I(jVar10);
                jVar10.l();
                if (!zQ) {
                    d().f.c(x4Var.m.f(str8), obj2, "Too many unique user properties are set. Ignoring user property");
                    Q();
                    s9.w(cVar, zzqVar.zza, 9, null, null, 0);
                }
            } finally {
                j jVar11 = this.c;
                I(jVar11);
                jVar11.L();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0218 A[Catch: all -> 0x01a7, SQLiteException -> 0x0202, TryCatch #6 {all -> 0x01a7, blocks: (B:75:0x0198, B:77:0x019e, B:84:0x01b3, B:85:0x01b9, B:86:0x01bd, B:88:0x01c3, B:89:0x01ca, B:91:0x01d6, B:93:0x01e3, B:95:0x01e9, B:96:0x01f3, B:98:0x01f9, B:104:0x0207, B:106:0x0212, B:108:0x0218, B:109:0x021f, B:111:0x0238), top: B:273:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x024f  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x02d7 A[Catch: all -> 0x0030, TRY_ENTER, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02e0 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02ec A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x02f6 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0312  */
    /* JADX WARN: Code duplicated, block: B:171:0x0319 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x032d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x032e A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0366 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0374  */
    /* JADX WARN: Code duplicated, block: B:188:0x039b A[Catch: all -> 0x0030, TRY_ENTER, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x03d5 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x03da A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03e2 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03ea A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x03f9 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0428 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0436  */
    /* JADX WARN: Code duplicated, block: B:209:0x0457 A[Catch: all -> 0x0030, MalformedURLException -> 0x0463, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0465 A[Catch: all -> 0x0030, MalformedURLException -> 0x0463, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0477 A[Catch: all -> 0x0030, MalformedURLException -> 0x0463, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x04d5 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0551 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x055c A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x030f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x030a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:? A[LOOP:1: B:161:0x02f0->B:305:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0419 A[EDGE_INSN: B:310:0x0419->B:202:0x0419 BREAK  A[LOOP:3: B:186:0x0397->B:201:0x040d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x040d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x02ad A[ADDED_TO_REGION, EDGE_INSN: B:314:0x02ad->B:143:0x02ad BREAK  A[LOOP:4: B:85:0x01b9->B:142:0x02a5], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x01e9 A[EDGE_INSN: B:317:0x01e9->B:95:0x01e9 BREAK  A[LOOP:5: B:282:0x01e3->B:117:0x0255], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0135 A[Catch: all -> 0x0030, TryCatch #9 {all -> 0x0030, blocks: (B:3:0x0014, B:5:0x001f, B:11:0x0034, B:13:0x003a, B:15:0x0048, B:17:0x0050, B:19:0x0056, B:21:0x0061, B:23:0x006f, B:25:0x0078, B:27:0x0089, B:29:0x00b5, B:31:0x00bb, B:32:0x00be, B:34:0x00ca, B:35:0x00df, B:37:0x00f0, B:39:0x00f6, B:43:0x010c, B:59:0x0130, B:61:0x0135, B:62:0x0138, B:63:0x0139, B:65:0x0158, B:69:0x0163, B:73:0x016b, B:78:0x01a0, B:156:0x02da, B:158:0x02e0, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x030a, B:169:0x0313, B:171:0x0319, B:177:0x033e, B:174:0x032e, B:176:0x0338, B:178:0x0341, B:180:0x0366, B:184:0x0375, B:188:0x039b, B:190:0x03d5, B:192:0x03da, B:194:0x03e2, B:195:0x03e5, B:197:0x03ea, B:198:0x03ed, B:200:0x03f9, B:201:0x040d, B:202:0x0419, B:204:0x0428, B:206:0x0437, B:207:0x044a, B:209:0x0457, B:212:0x046c, B:214:0x0477, B:215:0x0480, B:217:0x04b5, B:219:0x04be, B:211:0x0465, B:143:0x02ad, B:222:0x04d5, B:223:0x04d8, B:155:0x02d7, B:224:0x04d9, B:226:0x04e2, B:231:0x051f, B:251:0x054b, B:253:0x0551, B:255:0x055c, B:239:0x052d, B:259:0x0567, B:260:0x056a), top: B:276:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168  */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e A[Catch: all -> 0x01a7, SQLiteException -> 0x01ac, TRY_LEAVE, TryCatch #6 {all -> 0x01a7, blocks: (B:75:0x0198, B:77:0x019e, B:84:0x01b3, B:85:0x01b9, B:86:0x01bd, B:88:0x01c3, B:89:0x01ca, B:91:0x01d6, B:93:0x01e3, B:95:0x01e9, B:96:0x01f3, B:98:0x01f9, B:104:0x0207, B:106:0x0212, B:108:0x0218, B:109:0x021f, B:111:0x0238), top: B:273:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3 A[Catch: all -> 0x01a7, SQLiteException -> 0x01ac, TRY_ENTER, TryCatch #6 {all -> 0x01a7, blocks: (B:75:0x0198, B:77:0x019e, B:84:0x01b3, B:85:0x01b9, B:86:0x01bd, B:88:0x01c3, B:89:0x01ca, B:91:0x01d6, B:93:0x01e3, B:95:0x01e9, B:96:0x01f3, B:98:0x01f9, B:104:0x0207, B:106:0x0212, B:108:0x0218, B:109:0x021f, B:111:0x0238), top: B:273:0x0198 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @WorkerThread
    public final void u() {
        ?? r10;
        Cursor cursorRawQuery;
        String str;
        t5 t5VarZ;
        int iJ;
        int iMax;
        j jVar;
        x4 x4Var;
        boolean z;
        boolean z2;
        Cursor cursor;
        List listSubList;
        zzga zzgaVarZza;
        int size;
        ArrayList arrayList;
        boolean z3;
        boolean zF;
        boolean zF2;
        boolean zO;
        int i;
        o9 o9Var;
        String strB;
        d9 d9VarH;
        String str2;
        zzgc zzgcVar;
        boolean z4;
        boolean z5;
        Iterator it;
        String strZzK;
        int i2;
        zzgd zzgdVar;
        zzgd zzgdVar2;
        Cursor cursorQuery;
        Cursor cursor2;
        ArrayList arrayList2;
        int length;
        long j;
        j jVar2;
        int i3;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i4;
        byte[] byteArray;
        zzgc zzgcVar2;
        Cursor cursorRawQuery2;
        u3 u3Var = this.b;
        x4 x4Var2 = this.l;
        f().g();
        g();
        int i5 = 1;
        this.u = true;
        int i6 = 0;
        try {
            x4Var2.getClass();
            Boolean bool = x4Var2.s().e;
            if (bool == null) {
                d().i.a("Upload data called on the client side before use of service was decided");
                this.u = false;
            } else if (bool.booleanValue()) {
                d().f.a("Upload called in the client side when service should be used");
                this.u = false;
            } else if (this.o > 0) {
                D();
                this.u = false;
            } else {
                f().g();
                if (this.x != null) {
                    d().n.a("Uploading requested multiple times");
                    this.u = false;
                } else {
                    I(u3Var);
                    if (u3Var.k()) {
                        ((ei1.c) a()).getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Cursor cursor3 = null;
                        int iJ2 = K().j(null, g3.S);
                        K();
                        long jLongValue = jCurrentTimeMillis - ((Long) g3.e.a(null)).longValue();
                        for (int i7 = 0; i7 < iJ2 && E(jLongValue); i7++) {
                        }
                        long jA = this.i.g.a();
                        if (jA != 0) {
                            d().m.b(Long.valueOf(Math.abs(jCurrentTimeMillis - jA)), "Uploading events. Elapsed time since last upload attempt (ms)");
                        }
                        j jVar3 = this.c;
                        I(jVar3);
                        String strF = jVar3.F();
                        long j2 = -1;
                        if (TextUtils.isEmpty(strF)) {
                            this.z = -1L;
                            j jVar4 = this.c;
                            I(jVar4);
                            x4 x4Var3 = jVar4.a;
                            try {
                                K();
                                long jLongValue2 = jCurrentTimeMillis - ((Long) g3.e.a(null)).longValue();
                                jVar4.g();
                                jVar4.h();
                                try {
                                    cursorRawQuery = jVar4.y().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jLongValue2)});
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            String string = cursorRawQuery.getString(0);
                                            cursorRawQuery.close();
                                            str = string;
                                        } else {
                                            x4Var3.d().l().a("No expired configs for apps with pending events");
                                            cursorRawQuery.close();
                                            str = null;
                                        }
                                    } catch (SQLiteException e) {
                                        e = e;
                                        x4Var3.d().k().b(e, "Error selecting expired configs");
                                        if (cursorRawQuery != null) {
                                        }
                                        str = null;
                                        if (!TextUtils.isEmpty(str)) {
                                            j jVar5 = this.c;
                                            I(jVar5);
                                            t5VarZ = jVar5.z(str);
                                            if (t5VarZ != null) {
                                                i(t5VarZ);
                                            }
                                        }
                                        this.u = false;
                                        B();
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    cursorRawQuery = null;
                                } catch (Throwable th) {
                                    th = th;
                                    r10 = 0;
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    throw th;
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    j jVar6 = this.c;
                                    I(jVar6);
                                    t5VarZ = jVar6.z(str);
                                    if (t5VarZ != null) {
                                        i(t5VarZ);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r10 = u3Var;
                            }
                        } else {
                            if (this.z == -1) {
                                j jVar7 = this.c;
                                I(jVar7);
                                try {
                                    cursorRawQuery2 = jVar7.y().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    try {
                                        try {
                                            if (cursorRawQuery2.moveToFirst()) {
                                                j2 = cursorRawQuery2.getLong(0);
                                            }
                                        } catch (SQLiteException e3) {
                                            e = e3;
                                            p3 p3Var = jVar7.a.i;
                                            x4.k(p3Var);
                                            p3Var.f.b(e, "Error querying raw events");
                                            if (cursorRawQuery2 != null) {
                                            }
                                            this.z = j2;
                                            iJ = K().j(strF, g3.h);
                                            iMax = Math.max(0, K().j(strF, g3.i));
                                            jVar = this.c;
                                            I(jVar);
                                            x4Var = jVar.a;
                                            jVar.g();
                                            jVar.h();
                                            if (iJ > 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            com.google.android.gms.common.internal.g.b(z);
                                            if (iMax > 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            com.google.android.gms.common.internal.g.b(z2);
                                            com.google.android.gms.common.internal.g.e(strF);
                                            cursorQuery = jVar.y().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strF}, null, null, "rowid", String.valueOf(iJ));
                                            try {
                                                try {
                                                    if (cursorQuery.moveToFirst()) {
                                                        arrayList2 = new ArrayList();
                                                        length = 0;
                                                        while (true) {
                                                            j = cursorQuery.getLong(i6);
                                                            try {
                                                                byte[] blob = cursorQuery.getBlob(i5);
                                                                try {
                                                                    try {
                                                                        o9 o9Var2 = jVar.b.g;
                                                                        I(o9Var2);
                                                                        try {
                                                                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                            jVar2 = jVar;
                                                                            try {
                                                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                bArr = new byte[1024];
                                                                                i3 = length;
                                                                                while (true) {
                                                                                    try {
                                                                                        i4 = gZIPInputStream.read(bArr);
                                                                                        if (i4 <= 0) {
                                                                                            break;
                                                                                        }
                                                                                        cursor2 = cursorQuery;
                                                                                        try {
                                                                                            byteArrayOutputStream.write(bArr, 0, i4);
                                                                                            cursorQuery = cursor2;
                                                                                        } catch (IOException e4) {
                                                                                            e = e4;
                                                                                        }
                                                                                    } catch (IOException e5) {
                                                                                        e = e5;
                                                                                        cursor2 = cursorQuery;
                                                                                    }
                                                                                }
                                                                                gZIPInputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                byteArray = byteArrayOutputStream.toByteArray();
                                                                                if (arrayList2.isEmpty()) {
                                                                                }
                                                                                try {
                                                                                    zzgcVar2 = (zzgc) o9.A(zzgd.zzu(), byteArray);
                                                                                    if (!cursorQuery.isNull(2)) {
                                                                                        zzgcVar2.zzaf(cursorQuery.getInt(2));
                                                                                    }
                                                                                    length = i3 + byteArray.length;
                                                                                    arrayList2.add(Pair.create((zzgd) zzgcVar2.zzaD(), Long.valueOf(j)));
                                                                                    cursor2 = cursorQuery;
                                                                                } catch (IOException e6) {
                                                                                    p3 p3Var2 = x4Var.i;
                                                                                    x4.k(p3Var2);
                                                                                    p3Var2.f.c(p3.n(strF), e6, "Failed to merge queued bundle. appId");
                                                                                    cursor2 = cursorQuery;
                                                                                    length = i3;
                                                                                }
                                                                                try {
                                                                                    if (cursor2.moveToNext()) {
                                                                                        break;
                                                                                    } else {
                                                                                        break;
                                                                                    }
                                                                                    jVar = jVar2;
                                                                                    cursorQuery = cursor2;
                                                                                    i5 = 1;
                                                                                    i6 = 0;
                                                                                } catch (SQLiteException e7) {
                                                                                    e = e7;
                                                                                    cursor = cursor2;
                                                                                    try {
                                                                                        p3 p3Var3 = x4Var.i;
                                                                                        x4.k(p3Var3);
                                                                                        p3Var3.f.c(p3.n(strF), e, "Error querying bundles. appId");
                                                                                        listSubList = Collections.EMPTY_LIST;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    cursor = cursor2;
                                                                                    if (cursor != null) {
                                                                                        cursor.close();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            } catch (IOException e8) {
                                                                                e = e8;
                                                                                cursor2 = cursorQuery;
                                                                                i3 = length;
                                                                            }
                                                                        } catch (IOException e9) {
                                                                            e = e9;
                                                                            jVar2 = jVar;
                                                                        }
                                                                    } catch (IOException e10) {
                                                                        e = e10;
                                                                        jVar2 = jVar;
                                                                        cursor2 = cursorQuery;
                                                                        i3 = length;
                                                                    }
                                                                } catch (SQLiteException e11) {
                                                                    e = e11;
                                                                    cursor2 = cursorQuery;
                                                                    cursor = cursor2;
                                                                    p3 p3Var4 = x4Var.i;
                                                                    x4.k(p3Var4);
                                                                    p3Var4.f.c(p3.n(strF), e, "Error querying bundles. appId");
                                                                    listSubList = Collections.EMPTY_LIST;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                    }
                                                                    if (!listSubList.isEmpty()) {
                                                                        if (N(strF).f(zzha.AD_STORAGE)) {
                                                                            it = listSubList.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    strZzK = null;
                                                                                    break;
                                                                                }
                                                                                zzgdVar2 = (zzgd) ((Pair) it.next()).first;
                                                                                if (!zzgdVar2.zzK().isEmpty()) {
                                                                                    strZzK = zzgdVar2.zzK();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (strZzK != null) {
                                                                                for (i2 = 0; i2 < listSubList.size(); i2++) {
                                                                                    zzgdVar = (zzgd) ((Pair) listSubList.get(i2)).first;
                                                                                    if (!zzgdVar.zzK().isEmpty()) {
                                                                                        listSubList = listSubList.subList(0, i2);
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        zzgaVarZza = zzgb.zza();
                                                                        size = listSubList.size();
                                                                        arrayList = new ArrayList(listSubList.size());
                                                                        if ("1".equals(K().c.e(strF, "gaia_collection_enabled"))) {
                                                                            z3 = false;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        zF = N(strF).f(zzha.AD_STORAGE);
                                                                        zF2 = N(strF).f(zzha.ANALYTICS_STORAGE);
                                                                        zzqu.zzc();
                                                                        zO = K().o(strF, g3.l0);
                                                                        i = 0;
                                                                        while (true) {
                                                                            o9Var = this.g;
                                                                            if (i < size) {
                                                                                break;
                                                                            }
                                                                            zzgcVar = (zzgc) ((zzgd) ((Pair) listSubList.get(i)).first).zzbB();
                                                                            List list = listSubList;
                                                                            arrayList.add((Long) ((Pair) listSubList.get(i)).second);
                                                                            K().k();
                                                                            z4 = z3;
                                                                            z5 = zF;
                                                                            zzgcVar.zzam(79000L);
                                                                            zzgcVar.zzal(jCurrentTimeMillis);
                                                                            zzgcVar.zzag(false);
                                                                            if (!z4) {
                                                                                zzgcVar.zzq();
                                                                            }
                                                                            if (!z5) {
                                                                                zzgcVar.zzx();
                                                                                zzgcVar.zzt();
                                                                            }
                                                                            if (!zF2) {
                                                                                zzgcVar.zzn();
                                                                            }
                                                                            h(zzgcVar, strF);
                                                                            if (!zO) {
                                                                                zzgcVar.zzy();
                                                                            }
                                                                            if (K().o(strF, g3.V)) {
                                                                                byte[] bArrZzbx = ((zzgd) zzgcVar.zzaD()).zzbx();
                                                                                I(o9Var);
                                                                                zzgcVar.zzJ(o9Var.v(bArrZzbx));
                                                                            }
                                                                            zzgaVarZza.zza(zzgcVar);
                                                                            i++;
                                                                            z3 = z4;
                                                                            zF = z5;
                                                                            listSubList = list;
                                                                        }
                                                                        if (Log.isLoggable(d().r(), 2)) {
                                                                            I(o9Var);
                                                                            strB = o9Var.B((zzgb) zzgaVarZza.zzaD());
                                                                        } else {
                                                                            strB = null;
                                                                        }
                                                                        I(o9Var);
                                                                        byte[] bArrZzbx2 = ((zzgb) zzgaVarZza.zzaD()).zzbx();
                                                                        d9VarH = this.j.h(strF);
                                                                        try {
                                                                            com.google.android.gms.common.internal.g.b(!arrayList.isEmpty());
                                                                            if (this.x != null) {
                                                                                d().f.a("Set uploading progress before finishing the previous upload");
                                                                            } else {
                                                                                this.x = new ArrayList(arrayList);
                                                                            }
                                                                            this.i.h.b(jCurrentTimeMillis);
                                                                            d().n.d("Uploading data. app, uncompressed size, data", size > 0 ? zzgaVarZza.zzb(0).zzy() : "?", Integer.valueOf(bArrZzbx2.length), strB);
                                                                            this.t = true;
                                                                            I(u3Var);
                                                                            URL url = new URL(d9VarH.a);
                                                                            HashMap map = d9VarH.b;
                                                                            g9 g9Var = new g9(this, strF);
                                                                            u3Var.g();
                                                                            u3Var.h();
                                                                            v4 v4Var = u3Var.a.j;
                                                                            x4.k(v4Var);
                                                                            str2 = strF;
                                                                            try {
                                                                                v4Var.n(new t3(u3Var, str2, url, bArrZzbx2, map, g9Var));
                                                                            } catch (MalformedURLException unused) {
                                                                                d().k().c(p3.n(str2), d9VarH.a, "Failed to parse upload URL. Not uploading. appId");
                                                                            }
                                                                        } catch (MalformedURLException unused2) {
                                                                            str2 = strF;
                                                                        }
                                                                    }
                                                                    this.u = false;
                                                                    B();
                                                                }
                                                            } catch (IOException e12) {
                                                                e = e12;
                                                                jVar2 = jVar;
                                                                cursor2 = cursorQuery;
                                                                i3 = length;
                                                            }
                                                        }
                                                        cursor2.close();
                                                        listSubList = arrayList2;
                                                    } else {
                                                        listSubList = Collections.EMPTY_LIST;
                                                        cursorQuery.close();
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    cursor2 = cursorQuery;
                                                }
                                            } catch (SQLiteException e13) {
                                                e = e13;
                                                cursor2 = cursorQuery;
                                            }
                                            if (!listSubList.isEmpty()) {
                                                if (N(strF).f(zzha.AD_STORAGE)) {
                                                    it = listSubList.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            strZzK = null;
                                                            break;
                                                        }
                                                        zzgdVar2 = (zzgd) ((Pair) it.next()).first;
                                                        if (!zzgdVar2.zzK().isEmpty()) {
                                                            strZzK = zzgdVar2.zzK();
                                                            break;
                                                        }
                                                    }
                                                    if (strZzK != null) {
                                                        while (i2 < listSubList.size()) {
                                                            zzgdVar = (zzgd) ((Pair) listSubList.get(i2)).first;
                                                            if (!zzgdVar.zzK().isEmpty()) {
                                                                listSubList = listSubList.subList(0, i2);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                zzgaVarZza = zzgb.zza();
                                                size = listSubList.size();
                                                arrayList = new ArrayList(listSubList.size());
                                                if ("1".equals(K().c.e(strF, "gaia_collection_enabled"))) {
                                                    z3 = false;
                                                } else {
                                                    z3 = false;
                                                }
                                                zF = N(strF).f(zzha.AD_STORAGE);
                                                zF2 = N(strF).f(zzha.ANALYTICS_STORAGE);
                                                zzqu.zzc();
                                                zO = K().o(strF, g3.l0);
                                                i = 0;
                                                while (true) {
                                                    o9Var = this.g;
                                                    if (i < size) {
                                                        break;
                                                        break;
                                                    }
                                                    zzgcVar = (zzgc) ((zzgd) ((Pair) listSubList.get(i)).first).zzbB();
                                                    List list2 = listSubList;
                                                    arrayList.add((Long) ((Pair) listSubList.get(i)).second);
                                                    K().k();
                                                    z4 = z3;
                                                    z5 = zF;
                                                    zzgcVar.zzam(79000L);
                                                    zzgcVar.zzal(jCurrentTimeMillis);
                                                    zzgcVar.zzag(false);
                                                    if (!z4) {
                                                        zzgcVar.zzq();
                                                    }
                                                    if (!z5) {
                                                        zzgcVar.zzx();
                                                        zzgcVar.zzt();
                                                    }
                                                    if (!zF2) {
                                                        zzgcVar.zzn();
                                                    }
                                                    h(zzgcVar, strF);
                                                    if (!zO) {
                                                        zzgcVar.zzy();
                                                    }
                                                    if (K().o(strF, g3.V)) {
                                                        byte[] bArrZzbx3 = ((zzgd) zzgcVar.zzaD()).zzbx();
                                                        I(o9Var);
                                                        zzgcVar.zzJ(o9Var.v(bArrZzbx3));
                                                    }
                                                    zzgaVarZza.zza(zzgcVar);
                                                    i++;
                                                    z3 = z4;
                                                    zF = z5;
                                                    listSubList = list2;
                                                }
                                                if (Log.isLoggable(d().r(), 2)) {
                                                    I(o9Var);
                                                    strB = o9Var.B((zzgb) zzgaVarZza.zzaD());
                                                } else {
                                                    strB = null;
                                                }
                                                I(o9Var);
                                                byte[] bArrZzbx4 = ((zzgb) zzgaVarZza.zzaD()).zzbx();
                                                d9VarH = this.j.h(strF);
                                                com.google.android.gms.common.internal.g.b(!arrayList.isEmpty());
                                                if (this.x != null) {
                                                    d().f.a("Set uploading progress before finishing the previous upload");
                                                } else {
                                                    this.x = new ArrayList(arrayList);
                                                }
                                                this.i.h.b(jCurrentTimeMillis);
                                                d().n.d("Uploading data. app, uncompressed size, data", size > 0 ? zzgaVarZza.zzb(0).zzy() : "?", Integer.valueOf(bArrZzbx4.length), strB);
                                                this.t = true;
                                                I(u3Var);
                                                URL url2 = new URL(d9VarH.a);
                                                HashMap map2 = d9VarH.b;
                                                g9 g9Var2 = new g9(this, strF);
                                                u3Var.g();
                                                u3Var.h();
                                                v4 v4Var2 = u3Var.a.j;
                                                x4.k(v4Var2);
                                                str2 = strF;
                                                v4Var2.n(new t3(u3Var, str2, url2, bArrZzbx4, map2, g9Var2));
                                            }
                                            this.u = false;
                                            B();
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor3 = cursorRawQuery2;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e14) {
                                    e = e14;
                                    cursorRawQuery2 = null;
                                } catch (Throwable th7) {
                                    th = th7;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    throw th;
                                }
                                cursorRawQuery2.close();
                                this.z = j2;
                            }
                            iJ = K().j(strF, g3.h);
                            iMax = Math.max(0, K().j(strF, g3.i));
                            jVar = this.c;
                            I(jVar);
                            x4Var = jVar.a;
                            jVar.g();
                            jVar.h();
                            if (iJ > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            com.google.android.gms.common.internal.g.b(z);
                            if (iMax > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            com.google.android.gms.common.internal.g.b(z2);
                            com.google.android.gms.common.internal.g.e(strF);
                            try {
                                cursorQuery = jVar.y().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{strF}, null, null, "rowid", String.valueOf(iJ));
                                if (cursorQuery.moveToFirst()) {
                                    listSubList = Collections.EMPTY_LIST;
                                    cursorQuery.close();
                                } else {
                                    arrayList2 = new ArrayList();
                                    length = 0;
                                    while (true) {
                                        j = cursorQuery.getLong(i6);
                                        byte[] blob2 = cursorQuery.getBlob(i5);
                                        o9 o9Var3 = jVar.b.g;
                                        I(o9Var3);
                                        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(blob2);
                                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                                        jVar2 = jVar;
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        bArr = new byte[1024];
                                        i3 = length;
                                        while (true) {
                                            i4 = gZIPInputStream.read(bArr);
                                            if (i4 <= 0) {
                                                break;
                                                break;
                                            } else {
                                                cursor2 = cursorQuery;
                                                byteArrayOutputStream.write(bArr, 0, i4);
                                                cursorQuery = cursor2;
                                            }
                                            try {
                                                p3 p3Var5 = o9Var3.a.i;
                                                x4.k(p3Var5);
                                                p3Var5.f.b(e, "Failed to ungzip content");
                                                throw e;
                                            } catch (IOException e15) {
                                                e = e15;
                                                p3 p3Var6 = x4Var.i;
                                                x4.k(p3Var6);
                                                p3Var6.f.c(p3.n(strF), e, "Failed to unzip queued bundle. appId");
                                                length = i3;
                                                if (cursor2.moveToNext()) {
                                                    break;
                                                    break;
                                                } else {
                                                    break;
                                                    break;
                                                }
                                                cursor2.close();
                                                listSubList = arrayList2;
                                                if (!listSubList.isEmpty()) {
                                                    if (N(strF).f(zzha.AD_STORAGE)) {
                                                        it = listSubList.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                strZzK = null;
                                                                break;
                                                            }
                                                            zzgdVar2 = (zzgd) ((Pair) it.next()).first;
                                                            if (!zzgdVar2.zzK().isEmpty()) {
                                                                strZzK = zzgdVar2.zzK();
                                                                break;
                                                            }
                                                        }
                                                        if (strZzK != null) {
                                                            while (i2 < listSubList.size()) {
                                                                zzgdVar = (zzgd) ((Pair) listSubList.get(i2)).first;
                                                                if (!zzgdVar.zzK().isEmpty()) {
                                                                    listSubList = listSubList.subList(0, i2);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    zzgaVarZza = zzgb.zza();
                                                    size = listSubList.size();
                                                    arrayList = new ArrayList(listSubList.size());
                                                    if ("1".equals(K().c.e(strF, "gaia_collection_enabled"))) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    zF = N(strF).f(zzha.AD_STORAGE);
                                                    zF2 = N(strF).f(zzha.ANALYTICS_STORAGE);
                                                    zzqu.zzc();
                                                    zO = K().o(strF, g3.l0);
                                                    i = 0;
                                                    while (true) {
                                                        o9Var = this.g;
                                                        if (i < size) {
                                                            break;
                                                            break;
                                                        }
                                                        zzgcVar = (zzgc) ((zzgd) ((Pair) listSubList.get(i)).first).zzbB();
                                                        List list3 = listSubList;
                                                        arrayList.add((Long) ((Pair) listSubList.get(i)).second);
                                                        K().k();
                                                        z4 = z3;
                                                        z5 = zF;
                                                        zzgcVar.zzam(79000L);
                                                        zzgcVar.zzal(jCurrentTimeMillis);
                                                        zzgcVar.zzag(false);
                                                        if (!z4) {
                                                            zzgcVar.zzq();
                                                        }
                                                        if (!z5) {
                                                            zzgcVar.zzx();
                                                            zzgcVar.zzt();
                                                        }
                                                        if (!zF2) {
                                                            zzgcVar.zzn();
                                                        }
                                                        h(zzgcVar, strF);
                                                        if (!zO) {
                                                            zzgcVar.zzy();
                                                        }
                                                        if (K().o(strF, g3.V)) {
                                                            byte[] bArrZzbx5 = ((zzgd) zzgcVar.zzaD()).zzbx();
                                                            I(o9Var);
                                                            zzgcVar.zzJ(o9Var.v(bArrZzbx5));
                                                        }
                                                        zzgaVarZza.zza(zzgcVar);
                                                        i++;
                                                        z3 = z4;
                                                        zF = z5;
                                                        listSubList = list3;
                                                    }
                                                    if (Log.isLoggable(d().r(), 2)) {
                                                        I(o9Var);
                                                        strB = o9Var.B((zzgb) zzgaVarZza.zzaD());
                                                    } else {
                                                        strB = null;
                                                    }
                                                    I(o9Var);
                                                    byte[] bArrZzbx6 = ((zzgb) zzgaVarZza.zzaD()).zzbx();
                                                    d9VarH = this.j.h(strF);
                                                    com.google.android.gms.common.internal.g.b(!arrayList.isEmpty());
                                                    if (this.x != null) {
                                                        d().f.a("Set uploading progress before finishing the previous upload");
                                                    } else {
                                                        this.x = new ArrayList(arrayList);
                                                    }
                                                    this.i.h.b(jCurrentTimeMillis);
                                                    d().n.d("Uploading data. app, uncompressed size, data", size > 0 ? zzgaVarZza.zzb(0).zzy() : "?", Integer.valueOf(bArrZzbx6.length), strB);
                                                    this.t = true;
                                                    I(u3Var);
                                                    URL url3 = new URL(d9VarH.a);
                                                    HashMap map3 = d9VarH.b;
                                                    g9 g9Var3 = new g9(this, strF);
                                                    u3Var.g();
                                                    u3Var.h();
                                                    v4 v4Var3 = u3Var.a.j;
                                                    x4.k(v4Var3);
                                                    str2 = strF;
                                                    v4Var3.n(new t3(u3Var, str2, url3, bArrZzbx6, map3, g9Var3));
                                                }
                                                this.u = false;
                                                B();
                                            }
                                        }
                                        gZIPInputStream.close();
                                        byteArrayInputStream2.close();
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        if (arrayList2.isEmpty() && i3 + byteArray.length > iMax) {
                                            cursor2 = cursorQuery;
                                            break;
                                        }
                                        zzgcVar2 = (zzgc) o9.A(zzgd.zzu(), byteArray);
                                        if (!cursorQuery.isNull(2)) {
                                            zzgcVar2.zzaf(cursorQuery.getInt(2));
                                        }
                                        length = i3 + byteArray.length;
                                        arrayList2.add(Pair.create((zzgd) zzgcVar2.zzaD(), Long.valueOf(j)));
                                        cursor2 = cursorQuery;
                                        if (cursor2.moveToNext() || length > iMax) {
                                            break;
                                            break;
                                        }
                                        jVar = jVar2;
                                        cursorQuery = cursor2;
                                        i5 = 1;
                                        i6 = 0;
                                    }
                                    cursor2.close();
                                    listSubList = arrayList2;
                                }
                            } catch (SQLiteException e16) {
                                e = e16;
                                cursor = null;
                            } catch (Throwable th8) {
                                th = th8;
                                cursor = null;
                            }
                            if (!listSubList.isEmpty()) {
                                if (N(strF).f(zzha.AD_STORAGE)) {
                                    it = listSubList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            strZzK = null;
                                            break;
                                        }
                                        zzgdVar2 = (zzgd) ((Pair) it.next()).first;
                                        if (!zzgdVar2.zzK().isEmpty()) {
                                            strZzK = zzgdVar2.zzK();
                                            break;
                                        }
                                    }
                                    if (strZzK != null) {
                                        while (i2 < listSubList.size()) {
                                            zzgdVar = (zzgd) ((Pair) listSubList.get(i2)).first;
                                            if (!zzgdVar.zzK().isEmpty() && !zzgdVar.zzK().equals(strZzK)) {
                                                listSubList = listSubList.subList(0, i2);
                                                break;
                                            }
                                        }
                                    }
                                }
                                zzgaVarZza = zzgb.zza();
                                size = listSubList.size();
                                arrayList = new ArrayList(listSubList.size());
                                if ("1".equals(K().c.e(strF, "gaia_collection_enabled")) || !N(strF).f(zzha.AD_STORAGE)) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                zF = N(strF).f(zzha.AD_STORAGE);
                                zF2 = N(strF).f(zzha.ANALYTICS_STORAGE);
                                zzqu.zzc();
                                zO = K().o(strF, g3.l0);
                                i = 0;
                                while (true) {
                                    o9Var = this.g;
                                    if (i < size) {
                                        break;
                                        break;
                                    }
                                    zzgcVar = (zzgc) ((zzgd) ((Pair) listSubList.get(i)).first).zzbB();
                                    List list4 = listSubList;
                                    arrayList.add((Long) ((Pair) listSubList.get(i)).second);
                                    K().k();
                                    z4 = z3;
                                    z5 = zF;
                                    zzgcVar.zzam(79000L);
                                    zzgcVar.zzal(jCurrentTimeMillis);
                                    zzgcVar.zzag(false);
                                    if (!z4) {
                                        zzgcVar.zzq();
                                    }
                                    if (!z5) {
                                        zzgcVar.zzx();
                                        zzgcVar.zzt();
                                    }
                                    if (!zF2) {
                                        zzgcVar.zzn();
                                    }
                                    h(zzgcVar, strF);
                                    if (!zO) {
                                        zzgcVar.zzy();
                                    }
                                    if (K().o(strF, g3.V)) {
                                        byte[] bArrZzbx7 = ((zzgd) zzgcVar.zzaD()).zzbx();
                                        I(o9Var);
                                        zzgcVar.zzJ(o9Var.v(bArrZzbx7));
                                    }
                                    zzgaVarZza.zza(zzgcVar);
                                    i++;
                                    z3 = z4;
                                    zF = z5;
                                    listSubList = list4;
                                }
                                if (Log.isLoggable(d().r(), 2)) {
                                    I(o9Var);
                                    strB = o9Var.B((zzgb) zzgaVarZza.zzaD());
                                } else {
                                    strB = null;
                                }
                                I(o9Var);
                                byte[] bArrZzbx8 = ((zzgb) zzgaVarZza.zzaD()).zzbx();
                                d9VarH = this.j.h(strF);
                                com.google.android.gms.common.internal.g.b(!arrayList.isEmpty());
                                if (this.x != null) {
                                    d().f.a("Set uploading progress before finishing the previous upload");
                                } else {
                                    this.x = new ArrayList(arrayList);
                                }
                                this.i.h.b(jCurrentTimeMillis);
                                d().n.d("Uploading data. app, uncompressed size, data", size > 0 ? zzgaVarZza.zzb(0).zzy() : "?", Integer.valueOf(bArrZzbx8.length), strB);
                                this.t = true;
                                I(u3Var);
                                URL url4 = new URL(d9VarH.a);
                                HashMap map4 = d9VarH.b;
                                g9 g9Var4 = new g9(this, strF);
                                u3Var.g();
                                u3Var.h();
                                v4 v4Var4 = u3Var.a.j;
                                x4.k(v4Var4);
                                str2 = strF;
                                v4Var4.n(new t3(u3Var, str2, url4, bArrZzbx8, map4, g9Var4));
                            }
                        }
                        this.u = false;
                    } else {
                        d().n.a("Network not connected, ignoring upload request");
                        D();
                        this.u = false;
                    }
                }
            }
            B();
        } catch (Throwable th9) {
            this.u = false;
            B();
            throw th9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0219  */
    /* JADX WARN: Code duplicated, block: B:61:0x0235 A[Catch: all -> 0x0208, TRY_ENTER, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x024c A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0299 A[Catch: all -> 0x0208, TRY_ENTER, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02a9 A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02b7 A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x02c8 A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x02dc A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0372 A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:41:0x01e2, B:44:0x01f2, B:46:0x01fc, B:52:0x020b, B:94:0x039e, B:103:0x03dc, B:105:0x0414, B:107:0x0419, B:108:0x0430, B:112:0x0443, B:114:0x045d, B:116:0x0463, B:117:0x047a, B:122:0x049f, B:126:0x04c2, B:127:0x04d9, B:131:0x04ec, B:137:0x051b, B:138:0x052f, B:140:0x0539, B:142:0x0546, B:144:0x054c, B:145:0x0555, B:147:0x055c, B:148:0x0565, B:150:0x0576, B:159:0x05a6, B:160:0x05bb, B:162:0x05e1, B:165:0x060a, B:168:0x0652, B:170:0x067d, B:172:0x06b4, B:173:0x06b9, B:175:0x06c1, B:176:0x06c6, B:178:0x06ce, B:179:0x06d3, B:181:0x06de, B:183:0x06eb, B:185:0x06f9, B:186:0x06fe, B:188:0x0707, B:189:0x070b, B:191:0x0718, B:192:0x071d, B:194:0x0743, B:196:0x074b, B:197:0x0750, B:199:0x0756, B:200:0x0759, B:202:0x077b, B:205:0x0784, B:208:0x078d, B:209:0x07a7, B:211:0x07ad, B:213:0x07c1, B:215:0x07cd, B:217:0x07da, B:220:0x07f1, B:221:0x07ff, B:225:0x0808, B:226:0x080b, B:228:0x0828, B:230:0x082c, B:232:0x0839, B:234:0x0847, B:236:0x0851, B:238:0x0855, B:240:0x0860, B:233:0x083e, B:241:0x0869, B:243:0x08a8, B:244:0x08ad, B:246:0x08b3, B:248:0x08bd, B:249:0x08c0, B:251:0x08cd, B:253:0x08eb, B:254:0x08f8, B:255:0x092e, B:257:0x0936, B:259:0x0940, B:260:0x094a, B:262:0x0954, B:263:0x095e, B:264:0x096a, B:266:0x0970, B:268:0x09a8, B:270:0x09b8, B:272:0x09ca, B:276:0x09e6, B:278:0x09f7, B:275:0x09d8, B:280:0x09ff, B:281:0x0a46, B:282:0x0a51, B:284:0x0a58, B:285:0x0a66, B:287:0x0a6c, B:296:0x0abd, B:297:0x0b09, B:299:0x0b18, B:313:0x0b77, B:304:0x0b30, B:305:0x0b33, B:290:0x0a7a, B:292:0x0aa8, B:310:0x0b4a, B:311:0x0b61, B:312:0x0b62, B:203:0x077e, B:169:0x066f, B:156:0x058f, B:134:0x0509, B:97:0x03b4, B:98:0x03c2, B:100:0x03c8, B:102:0x03d6, B:58:0x0228, B:61:0x0235, B:63:0x024c, B:68:0x0265, B:75:0x02a3, B:77:0x02a9, B:79:0x02b7, B:81:0x02c8, B:84:0x02dc, B:91:0x0367, B:93:0x0372, B:85:0x030f, B:86:0x0329, B:90:0x034f, B:89:0x033c, B:71:0x0273, B:74:0x0299), top: B:323:0x01e2, inners: #0, #3, #4, #5 }] */
    @WorkerThread
    public final void v(zzau zzauVar, zzq zzqVar) {
        String strZzg;
        long jLongValue;
        String upperCase;
        String strConcat;
        q9 q9VarD;
        j jVar;
        q9 q9Var;
        j jVar2;
        r9 r9Var;
        Object obj;
        double dDoubleValue;
        long length;
        long j;
        long jDelete;
        o oVar;
        p pVarB;
        zzgc zzgcVarZzu;
        ArrayList arrayList;
        j jVar3;
        zzgd zzgdVar;
        long jV;
        ContentValues contentValues;
        String str;
        String str2;
        Iterator<String> it;
        int i;
        String str3 = "metadata_fingerprint";
        String str4 = HiAnalyticsConstant.BI_KEY_APP_ID;
        com.google.android.gms.common.internal.g.e(zzqVar.zza);
        long jNanoTime = System.nanoTime();
        f().g();
        g();
        String str5 = zzqVar.zza;
        o9 o9Var = this.g;
        I(o9Var);
        x4 x4Var = o9Var.a;
        if (TextUtils.isEmpty(zzqVar.zzb) && TextUtils.isEmpty(zzqVar.zzq)) {
            return;
        }
        if (!zzqVar.zzh) {
            J(zzqVar);
            return;
        }
        q4 q4Var = this.a;
        I(q4Var);
        boolean zT = q4Var.t(str5, zzauVar.zza);
        x4 x4Var2 = x4Var;
        r9 r9Var2 = this.E;
        String str6 = "_err";
        x4 x4Var3 = this.l;
        if (zT) {
            d().m().c(p3.n(str5), x4Var3.q().d(zzauVar.zza), "Dropping blocked event. appId");
            I(q4Var);
            if (!"1".equals(q4Var.e(str5, "measurement.upload.blacklist_internal"))) {
                I(q4Var);
                if (!"1".equals(q4Var.e(str5, "measurement.upload.blacklist_public"))) {
                    if ("_err".equals(zzauVar.zza)) {
                        return;
                    }
                    Q();
                    s9.w(r9Var2, str5, 11, "_ev", zzauVar.zza, 0);
                    return;
                }
            }
            j jVar4 = this.c;
            I(jVar4);
            t5 t5VarZ = jVar4.z(str5);
            if (t5VarZ != null) {
                x4 x4Var4 = t5VarZ.a;
                v4 v4Var = x4Var4.j;
                x4.k(v4Var);
                v4Var.g();
                long j2 = t5VarZ.H;
                v4 v4Var2 = x4Var4.j;
                x4.k(v4Var2);
                v4Var2.g();
                long jMax = Math.max(j2, t5VarZ.G);
                ((ei1.c) a()).getClass();
                long jAbs = Math.abs(System.currentTimeMillis() - jMax);
                K();
                if (jAbs > ((Long) g3.A.a(null)).longValue()) {
                    d().m.a("Fetching config for blocked app");
                    i(t5VarZ);
                    return;
                }
                return;
            }
            return;
        }
        q3 q3VarB = q3.b(zzauVar);
        s9 s9VarQ = Q();
        f fVarK = K();
        fVarK.getClass();
        s9VarQ.v(q3VarB, Math.max(Math.min(fVarK.j(str5, g3.J), 100), 25));
        zzpq.zzc();
        int iMax = K().o(null, g3.u0) ? Math.max(Math.min(K().j(str5, g3.R), 35), 10) : 0;
        Bundle bundle = q3VarB.d;
        q4 q4Var2 = q4Var;
        Iterator it2 = new TreeSet(bundle.keySet()).iterator();
        while (it2.hasNext()) {
            String str7 = (String) it2.next();
            it2 = it2;
            if (FirebaseAnalytics.Param.ITEMS.equals(str7)) {
                s9 s9VarQ2 = Q();
                Parcelable[] parcelableArray = bundle.getParcelableArray(str7);
                zzpq.zzc();
                s9VarQ2.u(parcelableArray, iMax, K().o(null, g3.u0));
                bundle = bundle;
                x4Var2 = x4Var2;
                str6 = str6;
            }
        }
        x4 x4Var5 = x4Var2;
        String str8 = str6;
        zzau zzauVarA = q3VarB.a();
        if (Log.isLoggable(d().r(), 2)) {
            d().l().b(x4Var3.q().c(zzauVarA), "Logging event");
        }
        zzpn.zzc();
        K().o(null, g3.r0);
        j jVar5 = this.c;
        I(jVar5);
        jVar5.K();
        try {
            J(zzqVar);
            boolean z = "ecommerce_purchase".equals(zzauVarA.zza) || FirebaseAnalytics.Event.PURCHASE.equals(zzauVarA.zza) || FirebaseAnalytics.Event.REFUND.equals(zzauVarA.zza);
            if ("_iap".equals(zzauVarA.zza)) {
                strZzg = zzauVarA.zzb.zzg(FirebaseAnalytics.Param.CURRENCY);
                if (z) {
                    dDoubleValue = zzauVarA.zzb.zzd("value").doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = zzauVarA.zzb.zze("value").longValue() * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                        d().m().c(p3.n(str5), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                        j jVar6 = this.c;
                        I(jVar6);
                        jVar6.l();
                        j jVar7 = this.c;
                        I(jVar7);
                        jVar7.L();
                        return;
                    }
                    jLongValue = Math.round(dDoubleValue);
                    if (FirebaseAnalytics.Event.REFUND.equals(zzauVarA.zza)) {
                        jLongValue = -jLongValue;
                    }
                } else {
                    jLongValue = zzauVarA.zzb.zze("value").longValue();
                }
                if (TextUtils.isEmpty(strZzg)) {
                    str3 = "metadata_fingerprint";
                    str4 = HiAnalyticsConstant.BI_KEY_APP_ID;
                    q4Var2 = q4Var2;
                    x4Var5 = x4Var5;
                    str8 = str8;
                    r9Var = r9Var2;
                } else {
                    upperCase = strZzg.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        j jVar8 = this.c;
                        I(jVar8);
                        q9VarD = jVar8.D(str5, strConcat);
                        if (q9VarD != null) {
                            obj = q9VarD.e;
                            if (obj instanceof Long) {
                                long jLongValue2 = ((Long) obj).longValue();
                                String str9 = zzauVarA.zzc;
                                ((ei1.c) a()).getClass();
                                q9Var = new q9(str5, str9, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue2 + jLongValue));
                            } else {
                                long j3 = jLongValue;
                                jVar = this.c;
                                I(jVar);
                                int iJ = K().j(str5, g3.F) - 1;
                                com.google.android.gms.common.internal.g.e(str5);
                                jVar.g();
                                jVar.h();
                                try {
                                    jVar.y().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str5, str5, String.valueOf(iJ)});
                                } catch (SQLiteException e) {
                                    jVar.a.d().k().c(p3.n(str5), e, "Error pruning currencies. appId");
                                }
                                String str10 = zzauVarA.zzc;
                                ((ei1.c) a()).getClass();
                                q9Var = new q9(str5, str10, strConcat, System.currentTimeMillis(), Long.valueOf(j3));
                            }
                            jVar2 = this.c;
                            I(jVar2);
                            if (!jVar2.q(q9Var)) {
                                d().k().d("Too many unique user properties are set. Ignoring user property. appId", p3.n(str5), x4Var3.q().f(q9Var.c), q9Var.e);
                                Q();
                                s9.w(r9Var2, str5, 9, null, null, 0);
                                r9Var = r9Var2;
                            }
                        } else {
                            long j4 = jLongValue;
                            jVar = this.c;
                            I(jVar);
                            int iJ2 = K().j(str5, g3.F) - 1;
                            com.google.android.gms.common.internal.g.e(str5);
                            jVar.g();
                            jVar.h();
                            jVar.y().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str5, str5, String.valueOf(iJ2)});
                            String str11 = zzauVarA.zzc;
                            ((ei1.c) a()).getClass();
                            q9Var = new q9(str5, str11, strConcat, System.currentTimeMillis(), Long.valueOf(j4));
                            jVar2 = this.c;
                            I(jVar2);
                            if (!jVar2.q(q9Var)) {
                                d().k().d("Too many unique user properties are set. Ignoring user property. appId", p3.n(str5), x4Var3.q().f(q9Var.c), q9Var.e);
                                Q();
                                s9.w(r9Var2, str5, 9, null, null, 0);
                                r9Var = r9Var2;
                            }
                        }
                    } else {
                        str3 = "metadata_fingerprint";
                        str4 = HiAnalyticsConstant.BI_KEY_APP_ID;
                        q4Var2 = q4Var2;
                        x4Var5 = x4Var5;
                        str8 = str8;
                    }
                    r9Var = r9Var2;
                }
            } else {
                if (z) {
                    z = true;
                    strZzg = zzauVarA.zzb.zzg(FirebaseAnalytics.Param.CURRENCY);
                    if (z) {
                        dDoubleValue = zzauVarA.zzb.zzd("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = zzauVarA.zzb.zze("value").longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d) {
                        }
                        d().m().c(p3.n(str5), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                        j jVar9 = this.c;
                        I(jVar9);
                        jVar9.l();
                        j jVar10 = this.c;
                        I(jVar10);
                        jVar10.L();
                        return;
                    }
                    jLongValue = zzauVarA.zzb.zze("value").longValue();
                    if (TextUtils.isEmpty(strZzg)) {
                        upperCase = strZzg.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strConcat = "_ltv_".concat(upperCase);
                            j jVar11 = this.c;
                            I(jVar11);
                            q9VarD = jVar11.D(str5, strConcat);
                            if (q9VarD != null) {
                                obj = q9VarD.e;
                                if (obj instanceof Long) {
                                    long j5 = jLongValue;
                                    jVar = this.c;
                                    I(jVar);
                                    int iJ3 = K().j(str5, g3.F) - 1;
                                    com.google.android.gms.common.internal.g.e(str5);
                                    jVar.g();
                                    jVar.h();
                                    jVar.y().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str5, str5, String.valueOf(iJ3)});
                                    String str12 = zzauVarA.zzc;
                                    ((ei1.c) a()).getClass();
                                    q9Var = new q9(str5, str12, strConcat, System.currentTimeMillis(), Long.valueOf(j5));
                                } else {
                                    long jLongValue3 = ((Long) obj).longValue();
                                    String str13 = zzauVarA.zzc;
                                    ((ei1.c) a()).getClass();
                                    q9Var = new q9(str5, str13, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue3 + jLongValue));
                                }
                                jVar2 = this.c;
                                I(jVar2);
                                if (!jVar2.q(q9Var)) {
                                    d().k().d("Too many unique user properties are set. Ignoring user property. appId", p3.n(str5), x4Var3.q().f(q9Var.c), q9Var.e);
                                    Q();
                                    s9.w(r9Var2, str5, 9, null, null, 0);
                                    r9Var = r9Var2;
                                }
                            } else {
                                long j6 = jLongValue;
                                jVar = this.c;
                                I(jVar);
                                int iJ4 = K().j(str5, g3.F) - 1;
                                com.google.android.gms.common.internal.g.e(str5);
                                jVar.g();
                                jVar.h();
                                jVar.y().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str5, str5, String.valueOf(iJ4)});
                                String str14 = zzauVarA.zzc;
                                ((ei1.c) a()).getClass();
                                q9Var = new q9(str5, str14, strConcat, System.currentTimeMillis(), Long.valueOf(j6));
                                jVar2 = this.c;
                                I(jVar2);
                                if (!jVar2.q(q9Var)) {
                                    d().k().d("Too many unique user properties are set. Ignoring user property. appId", p3.n(str5), x4Var3.q().f(q9Var.c), q9Var.e);
                                    Q();
                                    s9.w(r9Var2, str5, 9, null, null, 0);
                                    r9Var = r9Var2;
                                }
                            }
                        } else {
                            str3 = "metadata_fingerprint";
                            str4 = HiAnalyticsConstant.BI_KEY_APP_ID;
                            q4Var2 = q4Var2;
                            x4Var5 = x4Var5;
                            str8 = str8;
                        }
                    } else {
                        str3 = "metadata_fingerprint";
                        str4 = HiAnalyticsConstant.BI_KEY_APP_ID;
                        q4Var2 = q4Var2;
                        x4Var5 = x4Var5;
                        str8 = str8;
                    }
                } else {
                    str3 = "metadata_fingerprint";
                    str4 = HiAnalyticsConstant.BI_KEY_APP_ID;
                    q4Var2 = q4Var2;
                    x4Var5 = x4Var5;
                    str8 = str8;
                }
                r9Var = r9Var2;
            }
            boolean zS = s9.S(zzauVarA.zza);
            boolean zEquals = str8.equals(zzauVarA.zza);
            Q();
            zzas zzasVar = zzauVarA.zzb;
            if (zzasVar == null) {
                length = 0;
            } else {
                Iterator<String> it3 = zzasVar.zza.keySet().iterator();
                length = 0;
                while (it3.hasNext()) {
                    Object objZzf = zzasVar.zzf(it3.next());
                    if (objZzf instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objZzf).length;
                    }
                }
            }
            j jVar12 = this.c;
            I(jVar12);
            h hVarB = jVar12.B(w(), str5, length + 1, true, zS, false, zEquals, false);
            long j7 = hVarB.b;
            K();
            long jIntValue = j7 - ((long) ((Integer) g3.l.a(null)).intValue());
            if (jIntValue > 0) {
                if (jIntValue % 1000 == 1) {
                    d().k().c(p3.n(str5), Long.valueOf(hVarB.b), "Data loss. Too many events logged. appId, count");
                }
                j jVar13 = this.c;
                I(jVar13);
                jVar13.l();
                j jVar14 = this.c;
                I(jVar14);
                jVar14.L();
                return;
            }
            if (zS) {
                long j8 = hVarB.a;
                K();
                long jIntValue2 = j8 - ((long) ((Integer) g3.n.a(null)).intValue());
                if (jIntValue2 > 0) {
                    if (jIntValue2 % 1000 == 1) {
                        d().k().c(p3.n(str5), Long.valueOf(hVarB.a), "Data loss. Too many public events logged. appId, count");
                    }
                    Q();
                    s9.w(r9Var, str5, 16, "_ev", zzauVarA.zza, 0);
                    j jVar15 = this.c;
                    I(jVar15);
                    jVar15.l();
                    j jVar16 = this.c;
                    I(jVar16);
                    jVar16.L();
                    return;
                }
            }
            if (zEquals) {
                j = 0;
                long jMax2 = hVarB.d - ((long) Math.max(0, Math.min(CardType.OFFICIAL_MESSAGE_SYSTEM_TEXT, K().j(zzqVar.zza, g3.m))));
                if (jMax2 > 0) {
                    if (jMax2 == 1) {
                        d().k().c(p3.n(str5), Long.valueOf(hVarB.d), "Too many error events logged. appId, count");
                    }
                    j jVar17 = this.c;
                    I(jVar17);
                    jVar17.l();
                    j jVar18 = this.c;
                    I(jVar18);
                    jVar18.L();
                    return;
                }
            } else {
                j = 0;
            }
            Bundle bundleZzc = zzauVarA.zzb.zzc();
            Q().x("_o", bundleZzc, zzauVarA.zzc);
            if (TextUtils.isEmpty(str5) ? false : Q().a.g.h("debug.firebase.analytics.app").equals(str5)) {
                Q().x("_dbg", bundleZzc, 1L);
                Q().x("_r", bundleZzc, 1L);
            }
            if ("_s".equals(zzauVarA.zza)) {
                j jVar19 = this.c;
                I(jVar19);
                q9 q9VarD2 = jVar19.D(zzqVar.zza, "_sno");
                if (q9VarD2 != null && (q9VarD2.e instanceof Long)) {
                    Q().x("_sno", bundleZzc, q9VarD2.e);
                }
            }
            j jVar20 = this.c;
            I(jVar20);
            x4 x4Var6 = jVar20.a;
            com.google.android.gms.common.internal.g.e(str5);
            jVar20.g();
            jVar20.h();
            try {
                try {
                    try {
                        try {
                            jDelete = jVar20.y().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str5, String.valueOf(Math.max(0, Math.min(CardType.OFFICIAL_MESSAGE_SYSTEM_TEXT, x4Var6.g.j(str5, g3.q))))});
                            while (true) {
                                if (!it.hasNext()) {
                                    I(q4Var2);
                                    boolean zS2 = q4Var2.s(oVar.a, oVar.b);
                                    j jVar21 = this.c;
                                    I(jVar21);
                                    h hVarB2 = jVar21.B(w(), oVar.a, 1L, false, false, false, false, false);
                                    if (!zS2 || hVarB2.e >= K().j(oVar.a, g3.p)) {
                                        i = 0;
                                        break;
                                    }
                                } else if ("_r".equals(it.next())) {
                                }
                                i = 1;
                                break;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            x4Var6.d().k().c(p3.n(str5), e, "Error deleting over the limit events. appId");
                            jDelete = j;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                    }
                    jVar3.y().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                    j jVar22 = this.c;
                    I(jVar22);
                    x4 x4Var7 = jVar22.a;
                    it = oVar.f.zza.keySet().iterator();
                    jVar22.g();
                    jVar22.h();
                    com.google.android.gms.common.internal.g.e(oVar.a);
                    o9 o9Var2 = jVar22.b.g;
                    I(o9Var2);
                    byte[] bArrZzbx = o9Var2.z(oVar).zzbx();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(str, oVar.a);
                    contentValues2.put(AuthenticationTokenClaims.JSON_KEY_NAME, oVar.b);
                    contentValues2.put("timestamp", Long.valueOf(oVar.d));
                    contentValues2.put(str2, Long.valueOf(jV));
                    contentValues2.put("data", bArrZzbx);
                    contentValues2.put("realtime", Integer.valueOf(i));
                    try {
                        if (jVar22.y().insert("raw_events", null, contentValues2) == -1) {
                            x4Var7.d().k().b(p3.n(oVar.a), "Failed to insert raw event (got -1). appId");
                        } else {
                            this.o = 0L;
                        }
                    } catch (SQLiteException e4) {
                        x4Var7.d().k().c(p3.n(oVar.a), e4, "Error storing raw event. appId");
                    }
                    j jVar23 = this.c;
                    I(jVar23);
                    jVar23.l();
                    j jVar24 = this.c;
                    I(jVar24);
                    jVar24.L();
                    D();
                    d().l().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                    return;
                } catch (SQLiteException e5) {
                    jVar3.a.d().k().c(p3.n(zzgdVar.zzy()), e5, "Error storing raw event metadata. appId");
                    throw e5;
                }
                jVar3 = this.c;
                I(jVar3);
                zzgdVar = (zzgd) zzgcVarZzu.zzaD();
                jVar3.g();
                jVar3.h();
                com.google.android.gms.common.internal.g.i(zzgdVar);
                com.google.android.gms.common.internal.g.e(zzgdVar.zzy());
                byte[] bArrZzbx2 = zzgdVar.zzbx();
                o9 o9Var3 = jVar3.b.g;
                I(o9Var3);
                jV = o9Var3.v(bArrZzbx2);
                contentValues = new ContentValues();
                str = str4;
                contentValues.put(str, zzgdVar.zzy());
                str2 = str3;
                contentValues.put(str2, Long.valueOf(jV));
                contentValues.put("metadata", bArrZzbx2);
            } catch (IOException e6) {
                d().k().c(p3.n(zzgcVarZzu.zzaq()), e6, "Data loss. Failed to insert raw event metadata. appId");
            }
            if (jDelete > j) {
                d().m().c(p3.n(str5), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
            }
            o oVar2 = new o(this.l, zzauVarA.zzc, str5, zzauVarA.zza, zzauVarA.zzd, bundleZzc);
            String str15 = oVar2.b;
            j jVar25 = this.c;
            I(jVar25);
            p pVarC = jVar25.C(str5, str15);
            if (pVarC == null) {
                j jVar26 = this.c;
                I(jVar26);
                long jX = jVar26.x(str5);
                f fVarK2 = K();
                fVarK2.getClass();
                f3 f3Var = g3.I;
                if (jX >= Math.max(Math.min(fVarK2.j(str5, f3Var), 2000), 500) && zS) {
                    n3 n3VarK = d().k();
                    o3 o3VarN = p3.n(str5);
                    String strD = x4Var3.q().d(str15);
                    f fVarK3 = K();
                    fVarK3.getClass();
                    n3VarK.d("Too many event names used, ignoring event. appId, name, supported count", o3VarN, strD, Integer.valueOf(Math.max(Math.min(fVarK3.j(str5, f3Var), 2000), 500)));
                    Q();
                    s9.w(r9Var, str5, 8, null, null, 0);
                    j jVar27 = this.c;
                    I(jVar27);
                    jVar27.L();
                    return;
                }
                pVarB = new p(str5, oVar2.b, 0L, 0L, 0L, oVar2.d, 0L, null, null, null, null);
                oVar = oVar2;
            } else {
                o oVarA = oVar2.a(x4Var3, pVarC.f);
                oVar = oVarA;
                pVarB = pVarC.b(oVarA.d);
            }
            j jVar28 = this.c;
            I(jVar28);
            jVar28.n(pVarB);
            f().g();
            g();
            com.google.android.gms.common.internal.g.e(oVar.a);
            com.google.android.gms.common.internal.g.b(oVar.a.equals(zzqVar.zza));
            zzgcVarZzu = zzgd.zzu();
            zzgcVarZzu.zzad(1);
            zzgcVarZzu.zzZ("android");
            if (!TextUtils.isEmpty(zzqVar.zza)) {
                zzgcVarZzu.zzD(zzqVar.zza);
            }
            if (!TextUtils.isEmpty(zzqVar.zzd)) {
                zzgcVarZzu.zzF(zzqVar.zzd);
            }
            if (!TextUtils.isEmpty(zzqVar.zzc)) {
                zzgcVarZzu.zzG(zzqVar.zzc);
            }
            zzqu.zzc();
            if (!TextUtils.isEmpty(zzqVar.zzx) && (K().o(null, g3.j0) || K().o(zzqVar.zza, g3.l0))) {
                zzgcVarZzu.zzah(zzqVar.zzx);
            }
            long j9 = zzqVar.zzj;
            if (j9 != -2147483648L) {
                zzgcVarZzu.zzH((int) j9);
            }
            zzgcVarZzu.zzV(zzqVar.zze);
            if (!TextUtils.isEmpty(zzqVar.zzb)) {
                zzgcVarZzu.zzU(zzqVar.zzb);
            }
            String str16 = zzqVar.zza;
            com.google.android.gms.common.internal.g.i(str16);
            zzgcVarZzu.zzL(N(str16).c(u5.b(100, zzqVar.zzv)).e());
            if (zzgcVarZzu.zzar().isEmpty() && !TextUtils.isEmpty(zzqVar.zzq)) {
                zzgcVarZzu.zzC(zzqVar.zzq);
            }
            long j10 = zzqVar.zzf;
            if (j10 != j) {
                zzgcVarZzu.zzM(j10);
            }
            zzgcVarZzu.zzP(zzqVar.zzs);
            I(o9Var);
            zzhf zzhfVarZza = zzhf.zza(o9Var.b.l.c().getContentResolver(), zzhq.zza("com.google.android.gms.measurement"), t.a);
            Map mapZzc = zzhfVarZza == null ? Collections.EMPTY_MAP : zzhfVarZza.zzc();
            if (mapZzc != null && !mapZzc.isEmpty()) {
                arrayList = new ArrayList();
                int iIntValue = ((Integer) g3.Q.a(null)).intValue();
                for (Map.Entry entry : mapZzc.entrySet()) {
                    if (((String) entry.getKey()).startsWith("measurement.id.")) {
                        try {
                            int i2 = Integer.parseInt((String) entry.getValue());
                            if (i2 != 0) {
                                arrayList.add(Integer.valueOf(i2));
                                if (arrayList.size() >= iIntValue) {
                                    x4Var5.d().m().b(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                                    break;
                                }
                                continue;
                            } else {
                                continue;
                            }
                        } catch (NumberFormatException e7) {
                            x4Var5.d().m().b(e7, "Experiment ID NumberFormatException");
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                j jVar29 = this.c;
                I(jVar29);
                jVar29.L();
                throw th;
            }
            arrayList = null;
            if (arrayList != null) {
                zzgcVarZzu.zzh(arrayList);
            }
            String str17 = zzqVar.zza;
            com.google.android.gms.common.internal.g.i(str17);
            u5 u5VarC = N(str17).c(u5.b(100, zzqVar.zzv));
            zzha zzhaVar = zzha.AD_STORAGE;
            if (u5VarC.f(zzhaVar) && zzqVar.zzo) {
                j8 j8Var = this.i;
                String str18 = zzqVar.zza;
                j8Var.getClass();
                Pair pairK = u5VarC.f(zzhaVar) ? j8Var.k(str18) : new Pair("", Boolean.FALSE);
                if (!TextUtils.isEmpty((CharSequence) pairK.first) && zzqVar.zzo) {
                    zzgcVarZzu.zzae((String) pairK.first);
                    Object obj2 = pairK.second;
                    if (obj2 != null) {
                        zzgcVarZzu.zzX(((Boolean) obj2).booleanValue());
                    }
                }
            }
            x4Var3.n().i();
            zzgcVarZzu.zzN(Build.MODEL);
            x4Var3.n().i();
            zzgcVarZzu.zzY(Build.VERSION.RELEASE);
            zzgcVarZzu.zzak((int) x4Var3.n().l());
            zzgcVarZzu.zzao(x4Var3.n().m());
            zzpz.zzc();
            if (K().o(null, g3.x0)) {
                zzgcVarZzu.zzaj(zzqVar.zzz);
            }
            if (x4Var3.g()) {
                zzgcVarZzu.zzaq();
                if (!TextUtils.isEmpty(null)) {
                    zzgcVarZzu.zzO(null);
                }
            }
            j jVar30 = this.c;
            I(jVar30);
            t5 t5VarZ2 = jVar30.z(zzqVar.zza);
            if (t5VarZ2 == null) {
                t5VarZ2 = new t5(x4Var3, zzqVar.zza);
                t5VarZ2.d(R(u5VarC));
                t5VarZ2.r(zzqVar.zzk);
                t5VarZ2.s(zzqVar.zzb);
                if (u5VarC.f(zzhaVar)) {
                    t5VarZ2.z(this.i.l(zzqVar.zza, zzqVar.zzo));
                }
                long j11 = j;
                t5VarZ2.w(j11);
                t5VarZ2.x(j11);
                t5VarZ2.v(j11);
                t5VarZ2.f(zzqVar.zzc);
                t5VarZ2.g(zzqVar.zzj);
                t5VarZ2.e(zzqVar.zzd);
                t5VarZ2.t(zzqVar.zze);
                t5VarZ2.o(zzqVar.zzf);
                t5VarZ2.y(zzqVar.zzh);
                t5VarZ2.p(zzqVar.zzs);
                j jVar31 = this.c;
                I(jVar31);
                jVar31.m(t5VarZ2);
            }
            if (u5VarC.f(zzha.ANALYTICS_STORAGE) && !TextUtils.isEmpty(t5VarZ2.K())) {
                String strK = t5VarZ2.K();
                com.google.android.gms.common.internal.g.i(strK);
                zzgcVarZzu.zzE(strK);
            }
            if (!TextUtils.isEmpty(t5VarZ2.M())) {
                String strM = t5VarZ2.M();
                com.google.android.gms.common.internal.g.i(strM);
                zzgcVarZzu.zzT(strM);
            }
            j jVar32 = this.c;
            I(jVar32);
            List listI = jVar32.I(zzqVar.zza);
            for (int i3 = 0; i3 < listI.size(); i3++) {
                zzgl zzglVarZzd = zzgm.zzd();
                zzglVarZzd.zzf(((q9) listI.get(i3)).c);
                zzglVarZzd.zzg(((q9) listI.get(i3)).d);
                I(o9Var);
                o9Var.H(zzglVarZzd, ((q9) listI.get(i3)).e);
                zzgcVarZzu.zzl(zzglVarZzd);
                if (K().o(null, g3.A0) && "_sid".equals(((q9) listI.get(i3)).c)) {
                    v4 v4Var3 = t5VarZ2.a.j;
                    x4.k(v4Var3);
                    v4Var3.g();
                    if (t5VarZ2.x != 0) {
                        I(o9Var);
                        String str19 = zzqVar.zzx;
                        long jV2 = TextUtils.isEmpty(str19) ? 0L : o9Var.v(str19.getBytes(Charset.forName("UTF-8")));
                        v4 v4Var4 = t5VarZ2.a.j;
                        x4.k(v4Var4);
                        v4Var4.g();
                        if (jV2 != t5VarZ2.x) {
                            zzgcVarZzu.zzy();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            j jVar210 = this.c;
            I(jVar210);
            jVar210.L();
            throw th;
        }
    }

    public final long w() {
        ((ei1.c) a()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        j8 j8Var = this.i;
        j8Var.h();
        j8Var.g();
        a4 a4Var = j8Var.i;
        long jA = a4Var.a();
        if (jA == 0) {
            s9 s9Var = j8Var.a.l;
            x4.i(s9Var);
            jA = ((long) s9Var.o().nextInt(86400000)) + 1;
            a4Var.b(jA);
        }
        return ((((jCurrentTimeMillis + jA) / 1000) / 60) / 60) / 24;
    }

    @WorkerThread
    public final zzq z(String str) {
        j jVar = this.c;
        I(jVar);
        t5 t5VarZ = jVar.z(str);
        if (t5VarZ == null || TextUtils.isEmpty(t5VarZ.L())) {
            d().m.b(str, "No app data available; dropping");
            return null;
        }
        Boolean boolA = A(t5VarZ);
        if (boolA != null && !boolA.booleanValue()) {
            p3 p3VarD = d();
            p3VarD.f.b(p3.n(str), "App version does not match; dropping. appId");
            return null;
        }
        String strA = t5VarZ.a();
        String strL = t5VarZ.L();
        long jF = t5VarZ.F();
        x4 x4Var = t5VarZ.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        String str2 = t5VarZ.l;
        v4 v4Var2 = x4Var.j;
        x4.k(v4Var2);
        v4Var2.g();
        long j = t5VarZ.m;
        v4 v4Var3 = x4Var.j;
        x4.k(v4Var3);
        v4Var3.g();
        long j2 = t5VarZ.n;
        v4 v4Var4 = x4Var.j;
        x4.k(v4Var4);
        v4Var4.g();
        boolean z = t5VarZ.o;
        String strM = t5VarZ.M();
        v4 v4Var5 = x4Var.j;
        x4.k(v4Var5);
        v4Var5.g();
        boolean zD = t5VarZ.D();
        String strH = t5VarZ.H();
        v4 v4Var6 = x4Var.j;
        x4.k(v4Var6);
        v4Var6.g();
        Boolean bool = t5VarZ.r;
        long jG = t5VarZ.G();
        v4 v4Var7 = x4Var.j;
        x4.k(v4Var7);
        v4Var7.g();
        ArrayList arrayList = t5VarZ.t;
        String strE = N(str).e();
        boolean zE = t5VarZ.E();
        v4 v4Var8 = x4Var.j;
        x4.k(v4Var8);
        v4Var8.g();
        return new zzq(str, strA, strL, jF, str2, j, j2, (String) null, z, false, strM, 0L, 0L, 0, zD, false, strH, bool, jG, (List) arrayList, (String) null, strE, "", (String) null, zE, t5VarZ.w);
    }
}
