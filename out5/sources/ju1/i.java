package ju1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import org.android.agoo.message.MessageService;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends ju1.a {
    public final ArrayList<Pair<Integer, Integer>> e;
    public long f;
    public int g;
    public int h;
    public e i;
    public String j;
    public ju1.c k;
    public volatile ku1.b l;
    public final hu1.g m;
    public final hu1.b n;
    public final Handler o;
    public final int p;
    public final iu1.c q;

    public static final class a implements Handler.Callback {
        public static final int c = a.class.hashCode();
        public final WeakReference<qu1.a> a;
        public final WeakReference<ju1.a> b;

        public a(i iVar, qu1.a aVar) {
            this.b = new WeakReference<>(iVar);
            this.a = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            qu1.a aVar;
            ju1.a aVar2;
            if (message.what != c || (aVar = this.a.get()) == null || (aVar2 = this.b.get()) == null) {
                return false;
            }
            pu1.a aVar3 = (pu1.a) message.obj;
            if (aVar2.d == 3) {
                if (iu1.b.b(8)) {
                    iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(aVar2.a, " begin, state is finish", new StringBuilder()), null);
                }
                return true;
            }
            if (aVar3 != null) {
                aVar2.e(aVar, aVar3, 1);
                return true;
            }
            aVar2.l(aVar);
            return true;
        }
    }

    public static class b implements hu1.c {
        public Map<String, String> a;
        public String b;
        public String c;

        @Override // hu1.c
        public final String a() {
            return this.c;
        }

        @Override // hu1.c
        public final String b() {
            return this.b;
        }

        @Override // hu1.c
        public final Map<String, String> getResult() {
            return this.a;
        }
    }

    public static final class c implements Runnable {
        public final WeakReference<i> a;
        public final WeakReference<Looper> b = new WeakReference<>(Looper.myLooper());
        public final a c;

        public c(i iVar, a aVar) {
            this.a = new WeakReference<>(iVar);
            this.c = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00d4 A[Catch: Exception -> 0x007f, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:8:0x0032, B:10:0x003c, B:13:0x0048, B:15:0x006f, B:18:0x0081, B:20:0x008b, B:21:0x009a, B:22:0x00d4), top: B:41:0x0032 }] */
        @Override // java.lang.Runnable
        public final void run() {
            Pair pair;
            i iVar = this.a.get();
            Looper looper = this.b.get();
            if (looper == null || iVar == null) {
                return;
            }
            Handler handler = new Handler(looper, this.c);
            int i = a.c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            hu1.g gVar = iVar.m;
            if (gVar != null) {
                try {
                    if (TextUtils.isEmpty(gVar.getFilePath()) || TextUtils.isEmpty(gVar.getBizType())) {
                        pair = new Pair(new pu1.a("200", MessageService.MSG_ACCS_READY_REPORT, "task getFilePath == null || getBizType == null", false), null);
                    } else {
                        ku1.b bVar = new ku1.b();
                        bVar.a = gVar.getFilePath();
                        bVar.e = gVar.getBizType();
                        bVar.h = gVar.getMetaInfo();
                        gVar.getFileType();
                        File file = new File(bVar.a);
                        if (!file.exists()) {
                            pair = new Pair(new pu1.a("200", MessageService.MSG_DB_NOTIFY_DISMISS, "!file.exists()", false), null);
                        } else if (file.length() == 0) {
                            pair = new Pair(new pu1.a("200", MessageService.MSG_ACCS_NOTIFY_DISMISS, "file.length() == 0", false), null);
                        } else {
                            bVar.b = file;
                            bVar.c = file.getName();
                            Pair<String, byte[]> pairA = mu1.b.a(file);
                            bVar.g = (String) pairA.first;
                            bVar.k = (byte[]) pairA.second;
                            bVar.d = UUID.randomUUID().toString().replaceAll("-", "");
                            bVar.f = file.length();
                            bVar.j = file.lastModified();
                            pair = new Pair(null, bVar);
                        }
                    }
                } catch (Exception e) {
                    if (iu1.b.b(16)) {
                        iu1.b.a(16, "ProtocolUtils", "createFileDescription", e);
                    }
                    pair = new Pair(new pu1.a("200", MessageService.MSG_ACCS_READY_REPORT, e.toString(), false), null);
                }
            } else {
                pair = new Pair(new pu1.a("200", MessageService.MSG_ACCS_READY_REPORT, "task getFilePath == null || getBizType == null", false), null);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            Object obj = pair.second;
            if (obj != null) {
                ku1.b bVar2 = (ku1.b) obj;
                bVar2.i = jCurrentTimeMillis2;
                iVar.l = bVar2;
            }
            if (iu1.b.b(8)) {
                StringBuilder sb = new StringBuilder();
                sb.append(iVar.a);
                sb.append(" createFileDescription, elapsed:");
                sb.append(jCurrentTimeMillis2);
                sb.append(" error:");
                Object obj2 = pair.first;
                sb.append(obj2 != null ? ((pu1.a) obj2).toString() : "");
                iu1.b.a(8, "UploaderAction", sb.toString(), null);
            }
            handler.obtainMessage(i, (pu1.a) pair.first).sendToTarget();
        }
    }

    public i(iu1.c cVar, hu1.g gVar, int i, hu1.b bVar, Handler handler) {
        super(cVar.c);
        this.e = new ArrayList<>();
        this.q = cVar;
        this.m = gVar;
        this.n = bVar;
        this.o = handler;
        this.p = i;
    }

    @Override // ju1.a
    public final pu1.a a(qu1.a aVar, @Nullable e eVar) {
        return this.d == 2 ? o(aVar, eVar, true) : n(aVar, eVar, true);
    }

    @Override // ju1.a
    public final pu1.a b(qu1.a aVar, e eVar, pu1.a aVar2) {
        ju1.c cVar = this.k;
        if (cVar != null) {
            cVar.m = System.currentTimeMillis();
        }
        if (iu1.b.b(8)) {
            iu1.b.a(8, "UploaderAction", this.a + " onActionRetry, session:" + aVar.hashCode() + " request:" + eVar.hashCode(), null);
        }
        if (this.d == 2) {
            int i = this.h;
            int i2 = this.a;
            if (i < 5) {
                if (MessageService.MSG_DB_COMPLETE.equalsIgnoreCase(aVar2.a)) {
                    if (iu1.b.b(8)) {
                        StringBuilder sbA = androidx.recyclerview.widget.a.a(i2, " retryFile, try to connect next, request:");
                        sbA.append(eVar.hashCode());
                        iu1.b.a(8, "UploaderAction", sbA.toString(), null);
                    }
                    iu1.c cVar2 = this.q;
                    iu1.c.b bVar = cVar2.a;
                    ((iu1.c.b.a) bVar.b(bVar.d.a()).first).d++;
                    if (iu1.b.b(8)) {
                        StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i2, " ConnectionStrategy, after nextUploadTarget:");
                        sbA2.append(cVar2.a.toString());
                        iu1.b.a(8, "UploaderAction", sbA2.toString(), null);
                    }
                }
                pu1.a aVarO = o(aVar, eVar, false);
                if (aVarO == null) {
                    this.h++;
                    if (iu1.b.b(2)) {
                        StringBuilder sbA3 = androidx.recyclerview.widget.a.a(i2, " retryFile, request:");
                        sbA3.append(eVar.hashCode());
                        sbA3.append(" fileRetryCounter:");
                        sbA3.append(this.h);
                        iu1.b.a(2, "UploaderAction", sbA3.toString(), null);
                    }
                    ju1.c cVar3 = this.k;
                    if (cVar3 != null) {
                        cVar3.r = this.h;
                    }
                }
                return aVarO;
            }
            if (iu1.b.b(2)) {
                StringBuilder sbA4 = androidx.recyclerview.widget.a.a(i2, " retryFile, retry failed, request:");
                sbA4.append(eVar.hashCode());
                sbA4.append(" error:");
                sbA4.append(aVar2);
                sbA4.append(" fileRetryCounter:");
                sbA4.append(this.h);
                iu1.b.a(2, "UploaderAction", sbA4.toString(), null);
                return aVar2;
            }
        } else {
            int i3 = this.g;
            int i4 = this.a;
            if (i3 < 4) {
                if (MessageService.MSG_DB_COMPLETE.equalsIgnoreCase(aVar2.a) || "400".equalsIgnoreCase(aVar2.a)) {
                    if (iu1.b.b(8)) {
                        StringBuilder sbA5 = androidx.recyclerview.widget.a.a(i4, " onActionRetry, try to connect next, request:");
                        sbA5.append(eVar.hashCode());
                        iu1.b.a(8, "UploaderAction", sbA5.toString(), null);
                    }
                    iu1.c cVar4 = this.q;
                    iu1.c.b bVar2 = cVar4.a;
                    ((iu1.c.b.a) bVar2.b(bVar2.d.a()).first).b++;
                    if (iu1.b.b(8)) {
                        StringBuilder sbA6 = androidx.recyclerview.widget.a.a(i4, " ConnectionStrategy, after nextDeclareTarget:");
                        sbA6.append(cVar4.a.toString());
                        iu1.b.a(8, "UploaderAction", sbA6.toString(), null);
                    }
                }
                pu1.a aVarN = n(aVar, eVar, false);
                if (aVarN == null) {
                    this.g++;
                    if (iu1.b.b(2)) {
                        StringBuilder sbA7 = androidx.recyclerview.widget.a.a(i4, " onActionRetry, retry, request:");
                        sbA7.append(eVar.hashCode());
                        sbA7.append(" declareRetryCounter:");
                        sbA7.append(this.g);
                        iu1.b.a(2, "UploaderAction", sbA7.toString(), null);
                    }
                    ju1.c cVar5 = this.k;
                    if (cVar5 != null) {
                        cVar5.r = this.g;
                    }
                }
                return aVarN;
            }
            if (iu1.b.b(2)) {
                StringBuilder sbA8 = androidx.recyclerview.widget.a.a(i4, " retryDeclare, retry failed, request:");
                sbA8.append(eVar.hashCode());
                sbA8.append(" error:");
                sbA8.append(aVar2);
                sbA8.append(" declareRetryCounter:");
                sbA8.append(this.g);
                iu1.b.a(2, "UploaderAction", sbA8.toString(), null);
            }
        }
        return aVar2;
    }

    @Override // ju1.a
    public final void c() {
        this.i = null;
        this.e.clear();
    }

    @Override // ju1.a
    public final void d(int i, Object obj) {
        hu1.b bVar = this.n;
        if (bVar != null) {
            ju1.b bVar2 = new ju1.b(i, this.m, bVar, obj);
            Handler handler = this.o;
            if (handler == null) {
                try {
                    ru1.a.a().submit(bVar2);
                } catch (Throwable unused) {
                }
            } else {
                handler.post(bVar2);
            }
        }
        if (this.k == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iu1.b.b(8)) {
            iu1.b.a(8, "UploaderAction", this.a + " onActionNotify, notifyType:" + i + " statistics:" + this.k.hashCode() + " costTimeMillisEnd:" + jCurrentTimeMillis, null);
        }
        if (i == 1) {
            ju1.c cVar = this.k;
            cVar.g = 2;
            cVar.m = jCurrentTimeMillis;
            cVar.a();
            this.k = null;
            return;
        }
        if (i != 2) {
            if (i != 7) {
                return;
            }
            this.k.m = jCurrentTimeMillis;
            return;
        }
        pu1.a aVar = (pu1.a) obj;
        ju1.c cVar2 = this.k;
        cVar2.g = 0;
        cVar2.h = aVar.a;
        cVar2.i = aVar.b;
        cVar2.j = aVar.c;
        cVar2.m = jCurrentTimeMillis;
        cVar2.a();
        this.k = null;
    }

    @Override // ju1.a
    public final boolean g(qu1.a aVar) {
        boolean z = this.l == null;
        if (z) {
            try {
                ru1.a.a().submit(new c(this, new a(this, aVar)));
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    @Override // ju1.a
    public final boolean i() {
        iu1.c cVar = this.q;
        Pair<String, Long> pairA = cVar.a.a();
        if (pairA == null) {
            return false;
        }
        iu1.c.b bVar = cVar.a;
        return (System.currentTimeMillis() / 1000) + ((iu1.c.b.a) bVar.b(bVar.d.a()).first).f < ((Long) pairA.second).longValue();
    }

    public final pu1.a m(qu1.a aVar, e eVar, Pair<Integer, Integer> pair) {
        if (this.i != null) {
            this.e.add(pair);
            if (iu1.b.b(8)) {
                iu1.b.a(8, "UploaderAction", this.a + " onActionContinue, add offset, session:" + aVar.hashCode(), null);
                return null;
            }
        } else {
            try {
                ku1.c cVar = new ku1.c(this.q, this.l, "patch", ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), false);
                aVar.g(eVar, cVar, true);
                if (iu1.b.b(4)) {
                    iu1.b.a(4, "UploaderAction", this.a + " onActionContinue, session:" + aVar.hashCode() + " send request:" + cVar.hashCode(), null);
                }
            } catch (UnsupportedEncodingException e) {
                if (iu1.b.b(16)) {
                    iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onActionContinue", new StringBuilder()), e);
                }
                return new pu1.a("200", "1", e.toString(), false);
            } catch (Exception e2) {
                if (iu1.b.b(16)) {
                    iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onActionContinue", new StringBuilder()), e2);
                }
                return new pu1.a("200", "5", e2.toString(), false);
            }
        }
        return null;
    }

    public final pu1.a n(qu1.a aVar, @Nullable e eVar, boolean z) {
        try {
            ku1.a aVar2 = new ku1.a(this.q);
            if (eVar == null) {
                aVar.h(aVar2);
            } else {
                aVar.g(eVar, aVar2, z);
            }
            ou1.h hVarD = aVar2.a();
            ju1.c cVar = new ju1.c(true, this.k);
            this.k = cVar;
            cVar.d = this.l.e;
            this.k.p = this.l.d;
            ju1.c cVar2 = this.k;
            cVar2.e = hVarD.a;
            cVar2.f = hVarD.b;
            cVar2.k = this.l.f;
            this.k.s = this.l.i;
            if (iu1.b.b(8)) {
                iu1.b.a(8, "UploaderAction", this.a + " beginDeclare statistics create:" + this.k.hashCode(), null);
            }
            return null;
        } catch (JSONException e) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onActionBegin", new StringBuilder()), e);
            }
            return new pu1.a("200", "1", e.toString(), false);
        } catch (Exception e2) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onActionBegin", new StringBuilder()), e2);
            }
            return new pu1.a("200", "5", e2.toString(), false);
        }
    }

    public final pu1.a o(qu1.a aVar, @Nullable e eVar, boolean z) {
        long j;
        long j2 = this.f;
        long j3 = this.l.f - this.f;
        if (j3 < 0) {
            j2 = this.l.f;
            j = 0;
        } else {
            j = j3;
        }
        long j4 = j2;
        try {
            ku1.c cVar = new ku1.c(this.q, this.l, j4 == 0 ? "put" : "patch", j4, j, true);
            if (eVar == null) {
                aVar.h(cVar);
            } else {
                aVar.g(eVar, cVar, z);
            }
            ou1.g gVarC = cVar.a();
            ju1.c cVar2 = new ju1.c(false, this.k);
            this.k = cVar2;
            cVar2.d = this.l.e;
            this.k.p = this.l.d;
            this.k.q = (String) this.q.a.a().first;
            ju1.c cVar3 = this.k;
            cVar3.e = gVarC.a;
            cVar3.f = gVarC.b;
            cVar3.k = this.l.f;
            this.k.t = gVarC.d ? 1 : 0;
            if (iu1.b.b(8)) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append(" beginFile, request:");
                sb.append(eVar == null ? "" : Integer.valueOf(eVar.hashCode()));
                sb.append(" newRequest:");
                sb.append(Integer.valueOf(cVar.hashCode()));
                sb.append(" statistics:");
                sb.append(this.k.hashCode());
                iu1.b.a(8, "UploaderAction", sb.toString(), null);
            }
            return null;
        } catch (UnsupportedEncodingException e) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onActionStartFile", new StringBuilder()), e);
            }
            return new pu1.a("200", "1", e.toString(), false);
        } catch (Exception e2) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "UploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onActionStartFile", new StringBuilder()), e2);
            }
            return new pu1.a("200", "5", e2.toString(), false);
        }
    }

    public final void p(qu1.a aVar, e eVar) {
        long jCurrentTimeMillis;
        String str;
        ju1.c cVar = this.k;
        if (cVar == null || cVar.l != 0) {
            jCurrentTimeMillis = 0;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            this.k.l = jCurrentTimeMillis;
        }
        this.i = eVar;
        if (iu1.b.b(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(" onSendBegin, session:");
            sb.append(aVar.hashCode());
            sb.append(" request and set current:");
            sb.append(eVar.hashCode());
            if (jCurrentTimeMillis == 0) {
                str = "";
            } else {
                str = " statistics:" + this.k.hashCode() + " costTimeMillisStart:" + jCurrentTimeMillis;
            }
            sb.append(str);
            iu1.b.a(2, "UploaderAction", sb.toString(), null);
        }
    }
}
