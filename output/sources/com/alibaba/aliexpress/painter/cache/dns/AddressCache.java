package com.alibaba.aliexpress.painter.cache.dns;

import androidx.collection.f;
import androidx.work.PeriodicWorkRequest;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.InetAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AddressCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f<b, a> f9995b = new f<>(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9994a = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;

    public enum From {
        httpdns,
        lookup
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InetAddress[] f9996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9997b;

        public a(InetAddress[] inetAddressArr, long j12) {
            this.f9996a = inetAddressArr;
            this.f9997b = System.currentTimeMillis() + j12;
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final From f9999b;

        public b(String str, From from) {
            this.f9998a = str;
            this.f9999b = from;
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
            String str = this.f9998a;
            if (str == null ? bVar.f9998a == null : str.equals(bVar.f9998a)) {
                return this.f9999b == bVar.f9999b;
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-655796656")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-655796656", new Object[]{this})).intValue();
            }
            String str = this.f9998a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            From from = this.f9999b;
            return iHashCode + (from != null ? from.hashCode() : 0);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296240264")) {
            iSurgeon.surgeon$dispatch("-296240264", new Object[]{this});
        } else {
            this.f9995b.evictAll();
        }
    }

    public final InetAddress[] b(String str, From from) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743952402")) {
            return (InetAddress[]) iSurgeon.surgeon$dispatch("-1743952402", new Object[]{this, str, from});
        }
        a aVar = this.f9995b.get(new b(str, from));
        if (aVar == null || aVar.f9997b < System.currentTimeMillis()) {
            return null;
        }
        return aVar.f9996a;
    }

    public final void c(From from, String str, InetAddress[] inetAddressArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876244001")) {
            iSurgeon.surgeon$dispatch("876244001", new Object[]{this, str, from, inetAddressArr});
        } else {
            this.f9995b.put(new b(str, from), new a(inetAddressArr, this.f9994a));
        }
    }
}
