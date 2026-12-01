package android.taobao.windvane.extra.uc;

import android.content.Context;
import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.WebView;
import com.uc.webview.export.extension.INetworkHostingService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends INetworkHostingService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.taobao.windvane.extra.uc.c f353b = new android.taobao.windvane.extra.uc.c();

    public class a implements anetwork.channel.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final INetworkHostingService.IUploadStream f354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public INetworkHostingService.IUploadStream f355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f356c = false;

        public a(INetworkHostingService.IUploadStream iUploadStream) {
            this.f354a = iUploadStream;
            this.f355b = iUploadStream;
        }

        @Override // anetwork.channel.b
        public final boolean isCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1566716458")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1566716458", new Object[]{this})).booleanValue();
            }
            boolean z10 = this.f356c;
            if (!z10) {
                return z10;
            }
            this.f356c = false;
            return true;
        }

        @Override // anetwork.channel.b
        public final synchronized int read(byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2076386631")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2076386631", new Object[]{this, bArr})).intValue();
            }
            try {
                if (this.f355b == null) {
                    this.f354a.rewind();
                    this.f355b = this.f354a;
                }
                int length = bArr.length;
                if (length >= 4096) {
                    length = 4096;
                }
                byte[] bArr2 = new byte[length];
                int i10 = this.f355b.read(bArr2);
                if (i10 == 0) {
                    this.f356c = true;
                    this.f355b = null;
                } else if (i10 > 0) {
                    System.arraycopy(bArr2, 0, bArr, 0, i10);
                }
                return i10;
            } catch (Throwable unused) {
                Object[] objArr = new Object[0];
                if (c1.n.g() && c1.n.f4590b != null) {
                    c1.n.d("readUploadStream failed", objArr);
                }
                return 0;
            }
        }
    }

    public class b implements EventHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final INetworkHostingService.IDelegate f357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public IRequest f358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f360d;

        public b(String str, INetworkHostingService.IDelegate iDelegate) {
            this.f357a = iDelegate;
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void data(byte[] bArr, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-985582585")) {
                iSurgeon.surgeon$dispatch("-985582585", new Object[]{this, bArr, Integer.valueOf(i10)});
            } else {
                this.f357a.onDataReceived(bArr, i10);
            }
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void endData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "663676550")) {
                iSurgeon.surgeon$dispatch("663676550", new Object[]{this});
            } else {
                this.f357a.onFinished();
            }
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void error(int i10, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "161198826")) {
                iSurgeon.surgeon$dispatch("161198826", new Object[]{this, Integer.valueOf(i10), str});
            } else {
                this.f357a.onError(i10, str);
            }
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final int getResourceType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1317482976") ? ((Integer) iSurgeon.surgeon$dispatch("-1317482976", new Object[]{this})).intValue() : this.f359c;
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void headers(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon, "-1334456543")) {
                throw new RuntimeException("UNSUPPORT");
            }
            iSurgeon.surgeon$dispatch("-1334456543", new Object[]{this, obj});
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final boolean isSynchronous() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "597360432")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("597360432", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void setRequest(IRequest iRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1975874172")) {
                iSurgeon.surgeon$dispatch("-1975874172", new Object[]{this, iRequest});
            } else {
                this.f358b = iRequest;
            }
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void setResourceType(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "564002690")) {
                iSurgeon.surgeon$dispatch("564002690", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f359c = i10;
            }
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void status(int i10, int i11, int i12, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1141405536")) {
                iSurgeon.surgeon$dispatch("-1141405536", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), str});
                return;
            }
            StringBuilder sb2 = new StringBuilder("HTTP/");
            sb2.append(2 == i10 ? "2.0" : "1.1");
            sb2.append(" ");
            sb2.append(i12);
            sb2.append(" ");
            sb2.append(str);
            this.f360d = sb2.toString();
        }

        @Override // android.taobao.windvane.extra.uc.interfaces.EventHandler
        public final void headers(Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-562771360")) {
                iSurgeon.surgeon$dispatch("-562771360", new Object[]{this, map});
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Objects.toString(map);
            c1.n.a();
            String str = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                if (entry.getKey() == null || !entry.getKey().equalsIgnoreCase("content-encoding") || entry.getValue() == null || !entry.getValue().get(0).equalsIgnoreCase("gzip")) {
                    for (String str2 : entry.getValue()) {
                        if (entry.getKey() == null) {
                            str = entry.getValue().get(0);
                        } else {
                            arrayList.add(entry.getKey());
                            arrayList2.add(str2);
                        }
                    }
                } else {
                    c1.n.a();
                }
            }
            if (!TextUtils.isEmpty(str)) {
                this.f360d = str;
            }
            String[] strArr = new String[arrayList.size()];
            String[] strArr2 = new String[arrayList2.size()];
            c1.n.a();
            this.f357a.onResponseReceived(this.f360d, (String[]) arrayList.toArray(strArr), (String[]) arrayList2.toArray(strArr2));
            c1.n.a();
        }
    }

    public class c extends INetworkHostingService.ITransaction {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentHashMap f361a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentHashMap f362b = new ConcurrentHashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f364d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f365e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public INetworkHostingService.IDelegate f366f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public INetworkHostingService.IUploadStream f367g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.taobao.windvane.extra.uc.b f368h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public IRequest f369i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final k0.g f370j;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-560115054")) {
                    iSurgeon.surgeon$dispatch("-560115054", new Object[]{this});
                } else {
                    c.this.f366f.onError(-2104, "req send failed");
                }
            }
        }

        public c(d dVar, WebView webView, int i10, String str) {
            this.f363c = d.a(i10);
            this.f364d = str;
            boolean z10 = i10 == 0;
            WVUCWebView wVUCWebView = webView instanceof WVUCWebView ? (WVUCWebView) webView : null;
            Context context = dVar.f352a;
            if (wVUCWebView != null && z10) {
                WVUCWebView wVUCWebView2 = (WVUCWebView) webView;
                this.f368h = new android.taobao.windvane.extra.uc.b(context, wVUCWebView.bizCode, wVUCWebView2);
                this.f370j = wVUCWebView2.getWvPerformance();
            }
            if (this.f368h == null) {
                this.f368h = new android.taobao.windvane.extra.uc.b(context, wVUCWebView);
            }
        }

        public final void cancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "542799968")) {
                iSurgeon.surgeon$dispatch("542799968", new Object[]{this});
                return;
            }
            IRequest iRequest = this.f369i;
            if (iRequest != null) {
                iRequest.cancel();
            }
        }

        public final void setDelegate(INetworkHostingService.IDelegate iDelegate) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1245814348")) {
                iSurgeon.surgeon$dispatch("1245814348", new Object[]{this, iDelegate});
            } else {
                this.f366f = iDelegate;
            }
        }

        public final void setExtraInfo(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "87712594")) {
                iSurgeon.surgeon$dispatch("87712594", new Object[]{this, str, str2});
            } else {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                this.f362b.put(str, str2);
            }
        }

        public final void setHeader(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "114522197")) {
                iSurgeon.surgeon$dispatch("114522197", new Object[]{this, str, str2});
                return;
            }
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (this.f361a.containsKey(str)) {
                synchronized (this.f361a) {
                    str2 = ((String) this.f361a.get(str)) + "; " + str2;
                }
            }
            this.f361a.put(str, str2);
        }

        public final void setMethod(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1998158199")) {
                iSurgeon.surgeon$dispatch("1998158199", new Object[]{this, str});
            } else {
                this.f365e = str;
            }
        }

        public final void setRequestFlags(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2051899213")) {
                iSurgeon.surgeon$dispatch("2051899213", new Object[]{this, Integer.valueOf(i10)});
            }
        }

        public final void setUploadStream(INetworkHostingService.IUploadStream iUploadStream) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1654802580")) {
                iSurgeon.surgeon$dispatch("1654802580", new Object[]{this, iUploadStream});
            } else {
                this.f367g = iUploadStream;
            }
        }

        public final void start() {
            anetwork.channel.k kVarB;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1873069454")) {
                iSurgeon.surgeon$dispatch("1873069454", new Object[]{this});
                return;
            }
            INetworkHostingService.IDelegate iDelegate = this.f366f;
            if (iDelegate == null) {
                c1.n.g();
                return;
            }
            String str2 = this.f364d;
            b bVar = new b(str2, iDelegate);
            IRequest request = this.f368h.formatRequest(bVar, str2, this.f365e, false, this.f361a, this.f362b, null, null, 0L, this.f363c, 0);
            bVar.setRequest(request);
            bVar.setResourceType(this.f363c);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1222354684")) {
                iSurgeon2.surgeon$dispatch("-1222354684", new Object[]{this, request});
            } else if (this.f367g != null) {
                if (request instanceof e) {
                    kVarB = ((e) request).b();
                } else {
                    Objects.toString(request);
                    c1.n.g();
                    kVarB = null;
                }
                if (kVarB != null) {
                    kVarB.g(new a(this.f367g));
                }
            }
            if (request != null && this.f368h.sendRequest(request, this.f370j) && ((str = this.f365e) == null || !str.equalsIgnoreCase("OPTIONS"))) {
                this.f369i = request;
                return;
            }
            Objects.toString(request);
            c1.n.g();
            a1.b.b().a(new a());
        }
    }

    public d(Context context) {
        this.f352a = context;
    }

    public static int a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543333450")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1543333450", new Object[]{Integer.valueOf(i10)})).intValue();
        }
        int i11 = 2;
        if (i10 == 2) {
            return 3;
        }
        if (i10 == 3) {
            return 4;
        }
        if (i10 == 4) {
            return 6;
        }
        if (i10 != 6) {
            i11 = 13;
            if (i10 != 12) {
                if (i10 != 13) {
                    return i10;
                }
                return 14;
            }
        }
        return i11;
    }

    public final INetworkHostingService.ITransaction createTransaction(int i10, String str, WebView webView) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781703339")) {
            return (INetworkHostingService.ITransaction) iSurgeon.surgeon$dispatch("-781703339", new Object[]{this, Integer.valueOf(i10), str, webView});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "903995260")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("903995260", new Object[]{this, str})).booleanValue();
        } else if (2 != this.f353b.chooseNetwork(str)) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return new c(this, webView, i10, str);
        }
        return null;
    }

    public final int type() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-297675501")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-297675501", new Object[]{this})).intValue();
        }
        return 2;
    }

    public final String version() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056329544") ? (String) iSurgeon.surgeon$dispatch("2056329544", new Object[]{this}) : "1.0.0.0";
    }
}
