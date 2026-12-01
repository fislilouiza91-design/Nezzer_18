package com.ahe.android.preview.devtools;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.annotation.NonNull;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.x;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.preview.AHETemplatePreviewActivity;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.biz.task.s;
import com.alipay.android.phone.mobilesdk.socketcraft.client.WebSocketClient;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.Framedata;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.FramedataImpl1;
import com.alipay.android.phone.mobilesdk.socketcraft.handshake.ServerHandshake;
import java.net.URI;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f6203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AHETemplatePreviewActivity f6205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AHETemplatePreviewActivity f6206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0060a f6207e = new HandlerC0060a(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f6208f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f6209g = new c();

    /* JADX INFO: renamed from: com.ahe.android.preview.devtools.a$a, reason: collision with other inner class name */
    public class HandlerC0060a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public HandlerC0060a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            AHETemplatePreviewActivity aHETemplatePreviewActivity;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1529537226")) {
                iSurgeon.surgeon$dispatch("1529537226", new Object[]{this, message});
            } else if (message.what == 1000 && (aHETemplatePreviewActivity = a.this.f6205c) != null) {
                aHETemplatePreviewActivity.onHotReload();
            }
        }
    }

    public class b extends q6.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
            super(1000L, 120);
        }

        @Override // q6.a
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1862993888")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1862993888", new Object[]{this})).booleanValue();
            }
            a aVar = a.this;
            d dVar = aVar.f6203a;
            return (dVar == null || dVar.isClosing() || aVar.f6203a.isClosed()) ? false : true;
        }

        @Override // q6.a
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2018281745")) {
                iSurgeon.surgeon$dispatch("2018281745", new Object[]{this});
                return;
            }
            FramedataImpl1 framedataImpl1 = new FramedataImpl1(Framedata.Opcode.PING);
            framedataImpl1.setFin(true);
            d dVar = a.this.f6203a;
            if (dVar != null) {
                dVar.sendFrame(framedataImpl1);
            }
        }
    }

    public class c extends q6.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
            super(1500L, 200);
        }

        @Override // q6.a
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-924421599")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-924421599", new Object[]{this})).booleanValue();
            }
            a aVar = a.this;
            boolean zIsAtLeast = aVar.f6206d.getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED);
            d dVar = aVar.f6203a;
            return zIsAtLeast && (dVar == null || dVar.isClosed());
        }

        @Override // q6.a
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-769133742")) {
                iSurgeon.surgeon$dispatch("-769133742", new Object[]{this});
            } else {
                a.this.b(true);
            }
        }
    }

    public class d extends WebSocketClient {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f6213a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(URI uri, AtomicBoolean atomicBoolean) {
            super(uri);
            this.f6213a = atomicBoolean;
        }

        public final void onClose(int i10, String str, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "228224200")) {
                iSurgeon.surgeon$dispatch("228224200", new Object[]{this, Integer.valueOf(i10), str, Boolean.valueOf(z10)});
                return;
            }
            StringBuilder sbB = s.b(i10, "ahe socketClient onClose: ", " ", str, " ");
            sbB.append(z10);
            LogUtil.d(sbB.toString());
            if (this.f6213a.getAndSet(false)) {
                a.this.f6209g.e();
            }
        }

        public final void onError(Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744391765")) {
                iSurgeon.surgeon$dispatch("744391765", new Object[]{this, exc});
                return;
            }
            LogUtil.d("ahe socketClient onError " + exc.getMessage());
            if (this.f6213a.getAndSet(false)) {
                a.this.f6209g.e();
            }
        }

        public final void onMessage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-187233092")) {
                iSurgeon.surgeon$dispatch("-187233092", new Object[]{this, str});
                return;
            }
            LogUtil.d("ahe socketClient onMessage: " + str);
            if ("Dev.reload".equals(JSON.parseObject(str).getString(WVPluginManager.KEY_METHOD))) {
                a.this.f6207e.sendEmptyMessage(1000);
            }
        }

        public final void onOpen(ServerHandshake serverHandshake) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1847422603")) {
                iSurgeon.surgeon$dispatch("1847422603", new Object[]{this, serverHandshake});
                return;
            }
            LogUtil.d("ahe socketClient onOpen: $p0 ");
            a aVar = a.this;
            aVar.f6208f.e();
            AtomicBoolean atomicBoolean = this.f6213a;
            if (!atomicBoolean.get()) {
                aVar.f6207e.sendEmptyMessage(1000);
            }
            atomicBoolean.set(true);
        }
    }

    public interface e {
        void onHotReload();
    }

    public a(String str, AHETemplatePreviewActivity aHETemplatePreviewActivity, AHETemplatePreviewActivity aHETemplatePreviewActivity2) {
        this.f6204b = str;
        this.f6205c = aHETemplatePreviewActivity;
        this.f6206d = aHETemplatePreviewActivity2;
        aHETemplatePreviewActivity2.getLifecycle().a(new AHEDefaultLifecycleObserver() { // from class: com.ahe.android.preview.devtools.HotReloadServer$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.ahe.android.preview.devtools.AHEDefaultLifecycleObserver, androidx.p002lifecycle.i
            public final void onDestroy(@NonNull x xVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "75539887")) {
                    iSurgeon.surgeon$dispatch("75539887", new Object[]{this, xVar});
                } else {
                    this.f6202a.f6208f.a();
                }
            }

            @Override // com.ahe.android.preview.devtools.AHEDefaultLifecycleObserver, androidx.p002lifecycle.i
            public final void onPause(@NonNull x xVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "565848555")) {
                    iSurgeon.surgeon$dispatch("565848555", new Object[]{this, xVar});
                } else {
                    this.f6202a.f6209g.a();
                }
            }

            @Override // com.ahe.android.preview.devtools.AHEDefaultLifecycleObserver, androidx.p002lifecycle.i
            public final void onResume(@NonNull x xVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-992935928")) {
                    iSurgeon.surgeon$dispatch("-992935928", new Object[]{this, xVar});
                } else {
                    this.f6202a.f6209g.e();
                }
            }
        });
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064393889")) {
            iSurgeon.surgeon$dispatch("-1064393889", new Object[]{this});
        } else {
            b(false);
        }
    }

    public final void b(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363573589")) {
            iSurgeon.surgeon$dispatch("1363573589", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (!AHEngine.y()) {
            LogUtil.d("hot reload only supported in debug mode");
            return;
        }
        try {
            d dVar = new d(URI.create(this.f6204b), new AtomicBoolean(!z10));
            this.f6203a = dVar;
            dVar.connect();
        } catch (Exception unused) {
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035626866")) {
            iSurgeon.surgeon$dispatch("-2035626866", new Object[]{this});
            return;
        }
        d dVar = this.f6203a;
        if (dVar != null) {
            dVar.close();
        }
    }
}
