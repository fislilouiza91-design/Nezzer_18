package ye;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.entity.j;
import anetwork.channel.f;
import anetwork.channel.g;
import com.alibaba.aliexpress.painter.exception.BadHttpConnectException;
import com.alibaba.aliexpress.painter.exception.NoneNetWorkConnectException;
import com.alibaba.aliexpress.painter.exception.TNetConnectException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.model.GlideUrl;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements com.bumptech.glide.load.data.d<InputStream> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GlideUrl f17295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f17296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f17297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public uf1.c f17298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public anetwork.channel.aidl.adapter.a f17299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.bumptech.glide.load.data.d.a<? super InputStream> f17300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicInteger f17301g = new AtomicInteger(-1);

    public class a implements anetwork.channel.c, f, anetwork.channel.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<String, List<String>> f17303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ParcelableInputStream f17304c;

        public a() {
        }

        @Override // anetwork.channel.c
        public final void onFinished(g gVar, Object obj) {
            b bVar = b.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1235074175")) {
                iSurgeon.surgeon$dispatch("-1235074175", new Object[]{this, gVar, obj});
                return;
            }
            this.f17302a = gVar.getHttpCode();
            try {
                if (gVar.getStatisticData() != null) {
                    bVar.f17296b.f17310a.f13185k = gVar.getStatisticData();
                }
                bVar.f17296b.f17310a.f13193s = this.f17302a;
                int netErrorCode = gVar.getNetErrorCode();
                Map<String, List<String>> map = this.f17303b;
                d dVar = bVar.f17296b;
                if (map != null) {
                    dVar.f17310a.f13181g = map;
                }
                if (bVar.a(gVar.getHttpCode())) {
                    if (this.f17304c == null) {
                        bVar.f17300f.onLoadFailed(new TNetConnectException("InputStream is Empty", netErrorCode));
                        return;
                    }
                    if (gVar.getStatisticData() != null && gVar.getStatisticData().reqTaskStart > 0) {
                        dVar.f17310a.f13178d = gVar.getStatisticData().reqTaskStart;
                    }
                    long length = this.f17304c.length();
                    dVar.f17310a.f13194t = length;
                    bVar.f17298d = new uf1.c(new e(new ve.a(this.f17304c), dVar.f17310a), length);
                    if (com.alibaba.aliexpress.painter.util.c.d()) {
                        String str = dVar.f17310a.f13188n;
                        Objects.toString(this.f17303b);
                        long j10 = gVar.getStatisticData().oneWayTime_ANet;
                        System.currentTimeMillis();
                        long j11 = dVar.f17310a.f13178d;
                    }
                    if (bVar.f17301g.compareAndSet(-1, 1)) {
                        bVar.f17300f.onDataReady(bVar.f17298d);
                        return;
                    } else {
                        bVar.f17300f.onLoadFailed(new IOException("Request failed with cancel"));
                        return;
                    }
                }
                int i10 = this.f17302a;
                if (i10 == 404 || i10 == 403) {
                    bVar.f17300f.onLoadFailed(new BadHttpConnectException("Request failed with code " + this.f17302a, netErrorCode));
                    return;
                }
                if (i10 == -405 || i10 == -200) {
                    bVar.f17300f.onLoadFailed(new NoneNetWorkConnectException("Request failed with code " + this.f17302a, netErrorCode));
                    return;
                }
                bVar.f17300f.onLoadFailed(new TNetConnectException("Request failed with code " + this.f17302a, netErrorCode));
            } catch (RemoteException e10) {
                e = e10;
                bVar.f17300f.onLoadFailed(e);
            } catch (RuntimeException e11) {
                e = e11;
                bVar.f17300f.onLoadFailed(e);
            }
        }

        @Override // anetwork.channel.d
        public final void onInputStreamGet(ParcelableInputStream parcelableInputStream, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "487844002")) {
                iSurgeon.surgeon$dispatch("487844002", new Object[]{this, parcelableInputStream, obj});
            } else {
                this.f17304c = parcelableInputStream;
            }
        }

        @Override // anetwork.channel.f
        public final boolean onResponseCode(int i10, Map<String, List<String>> map, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2131184091")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2131184091", new Object[]{this, Integer.valueOf(i10), map, obj})).booleanValue();
            }
            if (com.alibaba.aliexpress.painter.util.c.d()) {
                Objects.toString(map);
            }
            this.f17303b = map;
            return false;
        }
    }

    public b(GlideUrl glideUrl, d dVar, Context context) {
        this.f17295a = glideUrl;
        this.f17296b = dVar;
        this.f17297c = context;
    }

    public final boolean a(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768447010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1768447010", new Object[]{this, Long.valueOf(j10)})).booleanValue();
        }
        return j10 >= 200 && j10 < 300;
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814304788")) {
            iSurgeon.surgeon$dispatch("1814304788", new Object[]{this});
        } else {
            if (this.f17299e == null || !this.f17301g.compareAndSet(-1, 2)) {
                return;
            }
            this.f17299e.cancel(true);
        }
    }

    public final void cleanup() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989396504")) {
            iSurgeon.surgeon$dispatch("1989396504", new Object[]{this});
        }
    }

    @NonNull
    public final Class<InputStream> getDataClass() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-930451837") ? (Class) iSurgeon.surgeon$dispatch("-930451837", new Object[]{this}) : InputStream.class;
    }

    @NonNull
    public final DataSource getDataSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1826471125") ? (DataSource) iSurgeon.surgeon$dispatch("1826471125", new Object[]{this}) : DataSource.REMOTE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c7  */
    public final void loadData(Priority priority, com.bumptech.glide.load.data.d.a<? super InputStream> aVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806818416")) {
            iSurgeon.surgeon$dispatch("-1806818416", new Object[]{this, priority, aVar});
            return;
        }
        this.f17300f = aVar;
        d dVar = this.f17296b;
        dVar.f17310a.f13178d = System.currentTimeMillis();
        GlideUrl glideUrl = this.f17295a;
        String stringUrl = glideUrl.toStringUrl();
        j jVarA = ve.b.a(stringUrl);
        dVar.f17310a.G = true;
        if (com.alibaba.aliexpress.painter.util.c.d()) {
            l.e("NetWorkStreamFetcher loadImg", "load url:" + glideUrl.toStringUrl() + " && tag: " + dVar.f17310a.f13197w + " && startTimeStamp:" + dVar.f17310a.f13175a + priority.name(), new Object[0]);
        }
        for (Map.Entry entry : glideUrl.getHeaders().entrySet()) {
            String str2 = (String) entry.getKey();
            if (!"User-Agent".equals(str2)) {
                jVarA.addHeader(str2, (String) entry.getValue());
            }
        }
        ef.b bVar = dVar.f17310a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "855300712")) {
            str = (String) iSurgeon2.surgeon$dispatch("855300712", new Object[]{this, stringUrl});
        } else if (stringUrl != null) {
            str = "https";
            if (!stringUrl.startsWith("https")) {
                str = "http";
            }
        } else {
            str = "http";
        }
        bVar.f13187m = str;
        if (dVar.l() != null) {
            for (Pair<String, String> pair : dVar.l()) {
                if (!TextUtils.isEmpty(pair.f1868a)) {
                    String str3 = pair.f1869b;
                    if (!TextUtils.isEmpty(str3)) {
                        jVarA.addHeader(pair.f1868a, str3);
                    }
                }
            }
        }
        jVarA.addHeader("User-Agent", "painter-sdk");
        jVarA.addHeader("f-refer", "picture");
        this.f17299e = (anetwork.channel.aidl.adapter.a) new y3.a(this.f17297c, 1).a(jVarA, null, new a());
    }
}
