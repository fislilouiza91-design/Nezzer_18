package mtopsdk.network.impl;

import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.ParcelableInputStream;
import com.braintreepayments.api.c3;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements anetwork.channel.f, anetwork.channel.d, anetwork.channel.c {
    public Map<String, List<String>> a;
    public final String b;
    public volatile boolean c = false;
    public DefaultFinishEvent d = null;
    public boolean e = false;
    public ByteArrayOutputStream f = null;
    public int g = 0;
    public final b h;
    public final by1.e i;

    public class a implements Runnable {
        public final /* synthetic */ ParcelableInputStream a;
        public final /* synthetic */ Object b;

        public a(ParcelableInputStream parcelableInputStream, Object obj) {
            this.a = parcelableInputStream;
            this.b = obj;
        }

        /* JADX WARN: Code duplicated, block: B:75:0x007f A[EXC_TOP_SPLITTER, PHI: r0
          0x007f: PHI (r0v6 java.io.ByteArrayOutputStream) = (r0v4 java.io.ByteArrayOutputStream), (r0v19 java.io.ByteArrayOutputStream) binds: [B:33:0x009e, B:25:0x007d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        @Override // java.lang.Runnable
        public final void run() {
            ByteArrayOutputStream byteArrayOutputStream;
            try {
                try {
                    if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.b("mtopsdk.NetworkListenerAdapter", d.this.b, "[onInputStreamGet]start to read input stream");
                    }
                    d.this.f = new ByteArrayOutputStream(this.a.length() > 0 ? this.a.length() : d.this.g);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = this.a.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                            TBSdkLog.b("mtopsdk.NetworkListenerAdapter", d.this.b, "[onInputStreamGet]data chunk content: " + new String(bArr, 0, i));
                        }
                        d.this.f.write(bArr, 0, i);
                    }
                    ParcelableInputStream parcelableInputStream = this.a;
                    if (parcelableInputStream != null) {
                        try {
                            parcelableInputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    byteArrayOutputStream = d.this.f;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th) {
                    ParcelableInputStream parcelableInputStream2 = this.a;
                    if (parcelableInputStream2 != null) {
                        try {
                            parcelableInputStream2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    ByteArrayOutputStream byteArrayOutputStream2 = d.this.f;
                    if (byteArrayOutputStream2 == null) {
                        throw th;
                    }
                    try {
                        byteArrayOutputStream2.close();
                        throw th;
                    } catch (Exception unused4) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.NetworkListenerAdapter", d.this.b, "[onInputStreamGet]Read data from inputstream failed.", e);
                d.this.f = null;
                ParcelableInputStream parcelableInputStream3 = this.a;
                if (parcelableInputStream3 != null) {
                    try {
                        parcelableInputStream3.close();
                    } catch (Exception unused5) {
                    }
                }
                byteArrayOutputStream = d.this.f;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
            }
            synchronized (d.this) {
                try {
                    d dVar = d.this;
                    DefaultFinishEvent defaultFinishEvent = dVar.d;
                    if (defaultFinishEvent != null) {
                        Object obj = this.b;
                        String str = dVar.b;
                        mtopsdk.mtop.util.e.i(str != null ? str.hashCode() : dVar.hashCode(), new e(dVar, defaultFinishEvent, obj));
                    } else {
                        dVar.e = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public d(b bVar, by1.e eVar, String str) {
        this.h = bVar;
        this.i = eVar;
        this.b = str;
    }

    public final void a(DefaultFinishEvent defaultFinishEvent) {
        by1.e eVar = this.i;
        ByteArrayOutputStream byteArrayOutputStream = this.f;
        f fVar = new f(byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null);
        NetworkStats networkStatsA = dy1.a.a(defaultFinishEvent.getStatisticData());
        cy1.c.a aVar = new cy1.c.a();
        aVar.a = this.h.a;
        aVar.b = defaultFinishEvent.getHttpCode();
        aVar.c = defaultFinishEvent.getNetErrorCode();
        aVar.d = defaultFinishEvent.getDesc();
        aVar.e = this.a;
        aVar.f = fVar;
        aVar.g = networkStatsA;
        eVar.a(aVar.a());
    }

    public final void onFinished(anetwork.channel.g gVar, Object obj) {
        synchronized (this) {
            try {
                this.d = (DefaultFinishEvent) gVar;
                if (this.e || !this.c) {
                    DefaultFinishEvent defaultFinishEvent = (DefaultFinishEvent) gVar;
                    String str = this.b;
                    mtopsdk.mtop.util.e.i(str != null ? str.hashCode() : hashCode(), new e(this, defaultFinishEvent, obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onInputStreamGet(ParcelableInputStream parcelableInputStream, Object obj) {
        this.c = true;
        try {
            mtopsdk.mtop.util.e.e().submit(new a(parcelableInputStream, obj));
        } catch (Throwable th) {
            anet.channel.session.h.e(th, new StringBuilder("[submitRequestTask]submit runnable to Mtop Request ThreadPool error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
        }
    }

    public final boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        this.a = map;
        try {
            String strA = fx1.a.a("content-length", map);
            if (c3.c(strA)) {
                strA = fx1.a.a("x-bin-length", this.a);
            }
            if (c3.e(strA)) {
                this.g = Integer.parseInt(strA);
            }
        } catch (Exception unused) {
            TBSdkLog.d("mtopsdk.NetworkListenerAdapter", this.b, "[onResponseCode]parse Response HeaderField ContentLength error ");
        }
        by1.e eVar = this.i;
        if (!(eVar instanceof vx1.b)) {
            return false;
        }
        mtopsdk.mtop.util.f fVar = ((vx1.b) eVar).c.g;
        fVar.getClass();
        fVar.N = mtopsdk.mtop.util.f.e();
        return false;
    }
}
