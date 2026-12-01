package android.taobao.windvane.extra.uc;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.INetwork;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import android.text.TextUtils;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements INetwork {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final anetwork.channel.aidl.adapter.b f327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f328c = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k0.g f331f;

    /* JADX INFO: renamed from: android.taobao.windvane.extra.uc.a$a, reason: collision with other inner class name */
    public class C0004a implements anetwork.channel.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f336e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f337f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f339h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Map f340i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Map f341j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f332a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f333b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f334c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f335d = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f338g = false;

        public C0004a(int i10, Map map, Map map2) {
            this.f339h = i10;
            this.f340i = map;
            this.f341j = map2;
            this.f336e = new byte[a.this.f328c];
            this.f337f = new ArrayList(i10);
        }

        @Override // anetwork.channel.b
        public final boolean isCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1333255958")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1333255958", new Object[]{this})).booleanValue();
            }
            boolean z10 = this.f332a;
            if (!z10) {
                return z10;
            }
            this.f332a = false;
            this.f338g = false;
            ArrayList arrayList = this.f337f;
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InputStream) it.next()).close();
                }
                arrayList.clear();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return true;
        }

        @Override // anetwork.channel.b
        public final int read(byte[] bArr) {
            byte[] bArr2;
            byte[] bArr3 = this.f336e;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-50850597")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-50850597", new Object[]{this, bArr})).intValue();
            }
            boolean z10 = this.f338g;
            ArrayList<InputStream> arrayList = this.f337f;
            a aVar = a.this;
            if (!z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "348828039")) {
                    iSurgeon2.surgeon$dispatch("348828039", new Object[]{this});
                } else {
                    try {
                        this.f333b = 0;
                        while (true) {
                            int i10 = this.f333b;
                            if (i10 >= this.f339h) {
                                break;
                            }
                            this.f334c = (String) this.f340i.get(String.valueOf(i10));
                            this.f335d = (byte[]) this.f341j.get(String.valueOf(this.f333b));
                            if (c1.n.e() && (bArr2 = this.f335d) != null) {
                                int length = bArr2.length;
                                new String(bArr2, 0, bArr2.length);
                                c1.n.a();
                            }
                            String str = this.f334c;
                            if (str == null) {
                                arrayList.add(this.f333b, new ByteArrayInputStream(this.f335d));
                            } else if (str.toLowerCase().startsWith("content://")) {
                                arrayList.add(this.f333b, aVar.f326a.getContentResolver().openInputStream(Uri.parse(this.f334c)));
                            } else {
                                arrayList.add(this.f333b, new FileInputStream(this.f334c));
                            }
                            this.f333b++;
                        }
                    } catch (Exception unused) {
                    }
                }
                if (arrayList == null || arrayList.size() == 0) {
                    this.f332a = true;
                    return 0;
                }
                this.f338g = true;
            }
            for (InputStream inputStream : arrayList) {
                try {
                    aVar.getClass();
                    int i11 = inputStream.read(bArr3, 0, 1024 > bArr.length ? bArr.length : 1024);
                    if (i11 != -1) {
                        System.arraycopy(bArr3, 0, bArr, 0, i11);
                        c1.n.f();
                        return i11;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    c1.n.f();
                    this.f332a = true;
                    return 0;
                }
            }
            c1.n.f();
            this.f332a = true;
            return 0;
        }
    }

    public static class b extends g0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public EventHandler f343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f347f;

        public b(k0.g gVar) {
            super(gVar);
            this.f346e = 0;
            this.f347f = 0;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1851781832")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1851781832", new Object[]{this})).booleanValue();
            }
            EventHandler eventHandler = this.f343b;
            return eventHandler != null && eventHandler.getResourceType() == 0;
        }

        public void c(int i10, byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1101956676")) {
                iSurgeon.surgeon$dispatch("-1101956676", new Object[]{this, bArr, Integer.valueOf(i10)});
            } else {
                this.f343b.data(bArr, i10);
                this.f346e += i10;
            }
        }

        public final void d(EventHandler eventHandler) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-24557692")) {
                iSurgeon.surgeon$dispatch("-24557692", new Object[]{this, eventHandler});
            } else {
                this.f343b = eventHandler;
            }
        }

        public final void e(e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1145001471")) {
                iSurgeon.surgeon$dispatch("-1145001471", new Object[]{this, eVar});
            } else {
                this.f345d = eVar;
            }
        }

        public final void f(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-980481447")) {
                iSurgeon.surgeon$dispatch("-980481447", new Object[]{this, str});
            } else {
                this.f344c = str;
            }
        }

        @Override // anetwork.channel.e
        public void onDataReceived(anetwork.channel.h hVar, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1699149512")) {
                iSurgeon.surgeon$dispatch("1699149512", new Object[]{this, hVar, obj});
                return;
            }
            if (c1.n.e()) {
                Objects.toString(hVar);
                hVar.getSize();
                int length = hVar.getBytedata().length;
                c1.n.a();
            }
            c(hVar.getSize(), hVar.getBytedata());
            if (this.f347f == 0) {
                this.f347f = hVar.getTotal();
            }
        }

        @Override // anetwork.channel.c
        public void onFinished(anetwork.channel.g gVar, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "409355957")) {
                iSurgeon.surgeon$dispatch("409355957", new Object[]{this, gVar, obj});
                return;
            }
            if (c1.n.e()) {
                Objects.toString(gVar);
                c1.n.a();
                gVar.getHttpCode();
                c1.n.g();
            }
            if (q0.o.getPerformanceMonitor() != null) {
                try {
                    String str = gVar.getStatisticData().connectionType;
                    long j10 = gVar.getStatisticData().tcpConnTime;
                    q0.o.getPerformanceMonitor().didResourceFinishLoadAtTime(this.f344c, System.currentTimeMillis(), str, 0L);
                } catch (Throwable th2) {
                    q0.o.getPerformanceMonitor().didResourceFinishLoadAtTime(this.f344c, System.currentTimeMillis(), AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN, 0L);
                    th2.getMessage();
                    c1.n.g();
                }
            }
            e eVar = this.f345d;
            int httpCode = gVar.getHttpCode();
            h.d().e(httpCode, this.f344c);
            if (httpCode < 0) {
                if (c1.n.e()) {
                    gVar.getDesc();
                    c1.n.g();
                }
                this.f343b.error(httpCode, gVar.getDesc());
                eVar.a();
                return;
            }
            if (c1.n.e()) {
                c1.n.a();
            }
            eVar.getClass();
            this.f343b.endData();
            eVar.a();
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
        @Override // anetwork.channel.f
        public boolean onResponseCode(int i10, Map<String, List<String>> map, Object obj) {
            String str;
            String strD;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "646135153")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("646135153", new Object[]{this, Integer.valueOf(i10), map, obj})).booleanValue();
            }
            try {
                String strD2 = c1.p.d(c1.p.c(this.f344c));
                Map<String, String> headers = this.f345d.getHeaders();
                if (headers != null) {
                    str = headers.get("Referer");
                    if (TextUtils.isEmpty(str)) {
                        str = headers.get("referer");
                    }
                } else {
                    str = CodeInputView.EMPTY_TEXT;
                }
                String str2 = SplashScreen.track.spmD;
                if (strD2 != null && (strD2.endsWith(".htm") || strD2.endsWith(".html") || strD2.endsWith("/"))) {
                    str2 = "1";
                }
                if ((i10 < 200 || i10 > 304) && i10 != 307) {
                    q0.a.commitStatusCode(this.f344c, str, String.valueOf(i10), str2, h.d().c(strD2));
                } else if (i10 == 302) {
                    if (map == null) {
                        strD = CodeInputView.EMPTY_TEXT;
                    } else {
                        List<String> list = map.get("Location");
                        if (list == null) {
                            list = map.get("location");
                        }
                        if (list != null) {
                            strD = list.get(0);
                            if (!TextUtils.isEmpty(strD)) {
                                strD = c1.p.d(c1.p.c(strD));
                            }
                        } else {
                            strD = CodeInputView.EMPTY_TEXT;
                        }
                    }
                    if (!TextUtils.isEmpty(strD)) {
                        if (strD.equals("//err.tmall.com/error1.html") || strD.equals("//err.taobao.com/error1.html")) {
                            q0.a.commitStatusCode(this.f344c, str, String.valueOf(AHECallBackContext.FAIL_CODE_404), str2, h.d().c(strD2));
                        } else if (strD.equals("//err.tmall.com/error2.html")) {
                            q0.a.commitStatusCode(this.f344c, str, String.valueOf(500), str2, h.d().c(strD2));
                        }
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                c1.n.g();
            }
            if (map.containsKey("x-protocol") && map.get("x-protocol").size() != 0) {
                String str3 = map.get("x-protocol").get(0);
                if (str3.equals("http") || str3.equals("https")) {
                    this.f343b.status(0, 0, i10, CodeInputView.EMPTY_TEXT);
                } else {
                    this.f343b.status(2, 0, i10, CodeInputView.EMPTY_TEXT);
                }
            } else if (map.containsKey(":status")) {
                this.f343b.status(2, 0, i10, CodeInputView.EMPTY_TEXT);
            } else {
                this.f343b.status(0, 0, i10, CodeInputView.EMPTY_TEXT);
            }
            this.f343b.headers(map);
            return false;
        }
    }

    public a(Context context, String str, k0.g gVar) {
        this.f329d = true;
        this.f330e = CodeInputView.EMPTY_TEXT;
        this.f331f = null;
        new HashSet();
        this.f326a = context;
        this.f330e = str;
        if (y.f.f16985a.f16992f > Math.random()) {
            this.f329d = true;
        } else {
            this.f329d = false;
        }
        h0.b bVarA = h0.a.a();
        if (bVarA != null) {
            this.f327b = bVarA.a(context);
        }
        if (this.f327b == null) {
            this.f327b = new y3.a(context, 1);
        }
        this.f331f = gVar;
    }

    public final boolean a(e eVar) {
        k0.a aVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109586859")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-109586859", new Object[]{this, eVar})).booleanValue();
        }
        anetwork.channel.k kVarB = eVar.b();
        EventHandler eventHandler = eVar.getEventHandler();
        if (c1.n.e()) {
            eVar.getEventHandler().hashCode();
            eVar.getUrl();
            eventHandler.isSynchronous();
            c1.n.a();
        }
        b bVar = new b(this.f331f);
        bVar.d(eventHandler);
        bVar.f(eVar.getUrl());
        bVar.e(eVar);
        Future futureA = (eVar.getEventHandler().getResourceType() == 0 && (aVarB = k0.c.d().b()) != null && k0.f.c(eVar.getUrl())) ? aVarB.a(kVarB, bVar) : null;
        if (futureA == null) {
            futureA = this.f327b.a(kVarB, null, bVar);
        }
        eVar.c(futureA);
        return true;
    }

    public final void b(anetwork.channel.k kVar, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1426346936")) {
            iSurgeon.surgeon$dispatch("-1426346936", new Object[]{this, kVar, eVar});
        } else if (eVar.getUploadFileTotalLen() != 0) {
            Map<String, String> uploadFileMap = eVar.getUploadFileMap();
            Map<String, byte[]> uploadDataMap = eVar.getUploadDataMap();
            kVar.g(new C0004a(uploadDataMap.size() + uploadFileMap.size(), uploadFileMap, uploadDataMap));
        }
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875673074")) {
            return (IRequest) iSurgeon.surgeon$dispatch("-1875673074", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        e eVar = new e(eventHandler, f.b(str), str2, z10, map, map2, map3, map4, j10, i10, i11, this.f329d, this.f330e);
        b(eVar.b(), eVar);
        eventHandler.setRequest(eVar);
        eventHandler.setResourceType(i10);
        return eVar;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final int getNetworkType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796717499")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-796717499", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1686415454") ? (String) iSurgeon.surgeon$dispatch("1686415454", new Object[]{this}) : "1.0";
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896507156")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("896507156", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
        }
        c1.n.a();
        e eVar = new e(eventHandler, f.b(str), str2, z10, map, map2, map3, map4, j10, i10, i11, this.f329d, this.f330e);
        b(eVar.b(), eVar);
        eventHandler.setRequest(eVar);
        return a(eVar);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean sendRequest(IRequest iRequest, k0.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539623392") ? ((Boolean) iSurgeon.surgeon$dispatch("-539623392", new Object[]{this, iRequest, gVar})).booleanValue() : a((e) iRequest);
    }
}
