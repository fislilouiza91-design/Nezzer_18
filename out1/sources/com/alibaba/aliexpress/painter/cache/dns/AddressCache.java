package com.alibaba.aliexpress.painter.cache.dns;

import androidx.collection.f;
import androidx.p004work.PeriodicWorkRequest;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.InetAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AddressCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f<b, a> f7888b = new f<>(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7887a = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;

    public enum From {
        httpdns,
        lookup
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InetAddress[] f7889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f7890b;

        public a(InetAddress[] inetAddressArr, long j10) {
            this.f7889a = inetAddressArr;
            this.f7890b = System.currentTimeMillis() + j10;
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final From f7892b;

        public b(String str, From from) {
            this.f7891a = str;
            this.f7892b = from;
        }

        public final boolean equals(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "786370713")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("786370713", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            String str = this.f7891a;
            if (str == null ? bVar.f7891a == null : str.equals(bVar.f7891a)) {
                return this.f7892b == bVar.f7892b;
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-655796656")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-655796656", new Object[]{this})).intValue();
            }
            String str = this.f7891a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            From from = this.f7892b;
            return iHashCode + (from != null ? from.hashCode() : 0);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296240264")) {
            iSurgeon.surgeon$dispatch("-296240264", new Object[]{this});
        } else {
            this.f7888b.evictAll();
        }
    }

    public final InetAddress[] b(String str, From from) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743952402")) {
            return (InetAddress[]) iSurgeon.surgeon$dispatch("-1743952402", new Object[]{this, str, from});
        }
        a aVar = this.f7888b.get(new b(str, from));
        if (aVar == null || aVar.f7890b < System.currentTimeMillis()) {
            return null;
        }
        return aVar.f7889a;
    }

    public final void c(From from, String str, InetAddress[] inetAddressArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876244001")) {
            iSurgeon.surgeon$dispatch("876244001", new Object[]{this, str, from, inetAddressArr});
        } else {
            this.f7888b.put(new b(str, from), new a(inetAddressArr, this.f7887a));
        }
    }
}
