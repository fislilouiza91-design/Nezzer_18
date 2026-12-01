package sr;

import anetwork.channel.aidl.DefaultProgressEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.ssr.debug.DebugCollector;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAliNetworkForSsrService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliNetworkForSsrService.kt\ncom/aliexpress/adc/ssr/AliNetworkForSsrService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1855#2,2:130\n*S KotlinDebug\n*F\n+ 1 AliNetworkForSsrService.kt\ncom/aliexpress/adc/ssr/AliNetworkForSsrService\n*L\n58#1:130,2\n*E\n"})
public final class e implements k0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ur.g a;

    public static final class a extends android.taobao.windvane.extra.uc.a.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g0.a g;

        @NotNull
        public final ur.b h;

        @NotNull
        public final DebugCollector i;

        public a(@NotNull g0.a aVar, @NotNull ur.b bVar) {
            super(aVar.a());
            this.g = aVar;
            this.h = bVar;
            this.i = new DebugCollector();
        }

        public final void c(int i, @Nullable byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-443688106")) {
                iSurgeon.surgeon$dispatch("-443688106", new Object[]{this, bArr, Integer.valueOf(i)});
            } else {
                super.c(i, bArr);
            }
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0054  */
        public final void onDataReceived(@Nullable anetwork.channel.h hVar, @Nullable Object obj) throws IOException {
            byte[] bytedata;
            boolean z;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1654301842")) {
                iSurgeon.surgeon$dispatch("-1654301842", new Object[]{this, hVar, obj});
                return;
            }
            if (!this.h.h(hVar != null ? hVar.getSize() : 0, hVar != null ? hVar.getBytedata() : null)) {
                if ((hVar != null ? hVar.getSize() : 0) <= 0) {
                    return;
                }
                if ((hVar != null ? hVar.getBytedata() : null) == null) {
                    return;
                }
                byte[] bytedata2 = hVar.getBytedata();
                if (bytedata2 != null) {
                    z = bytedata2.length == 0;
                }
                if (z) {
                    return;
                } else {
                    this.g.onDataReceived(hVar, obj);
                }
            }
            if (!com.aliexpress.adc.utils.j.a.f() || hVar == null || (bytedata = hVar.getBytedata()) == null) {
                return;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bytedata, hVar.getSize());
            kotlin.jvm.internal.i.e(bArrCopyOf, "copyOf(this, newSize)");
            this.i.b(bArrCopyOf);
        }

        public final void onFinished(@Nullable anetwork.channel.g gVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-843145253")) {
                iSurgeon.surgeon$dispatch("-843145253", new Object[]{this, gVar, obj});
                return;
            }
            int httpCode = gVar != null ? gVar.getHttpCode() : 0;
            String desc = gVar != null ? gVar.getDesc() : null;
            if (desc == null) {
                desc = InitSecurityBridge.BLANK_STRING;
            }
            this.h.m(httpCode, desc);
            this.g.onFinished(gVar, obj);
            this.i.a();
        }

        public final boolean onResponseCode(int i, @Nullable Map<String, List<String>> map, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809322741")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-809322741", new Object[]{this, Integer.valueOf(i), map, obj})).booleanValue();
            }
            this.h.l(i, map);
            this.i.c(i, map);
            return this.g.onResponseCode(i, map, obj);
        }
    }

    public static final class b implements com.aliexpress.adc.ssr.chunk.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g0.a a;

        public b(@NotNull g0.a aVar) {
            this.a = aVar;
        }

        @Override // com.aliexpress.adc.ssr.chunk.e
        public final void a(@NotNull byte[] bArr, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "283218336")) {
                iSurgeon.surgeon$dispatch("283218336", new Object[]{this, bArr, Integer.valueOf(i)});
            } else {
                if (bArr.length == 0 || i == 0) {
                    return;
                }
                this.a.onDataReceived(new DefaultProgressEvent(0, bArr.length, 0, bArr), (Object) null);
            }
        }

        @Override // com.aliexpress.adc.ssr.chunk.e
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-226538983")) {
                iSurgeon.surgeon$dispatch("-226538983", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("Content-Type", r.i(new String[]{"text/html"}));
            this.a.onResponseCode(200, linkedHashMap, (Object) null);
        }
    }

    public e(@NotNull AEApp aEApp) {
        kotlin.jvm.internal.i.f(aEApp, "context");
        this.a = new ur.g(aEApp);
    }

    @NotNull
    public final Future a(@NotNull anetwork.channel.k kVar, @NotNull g0.a aVar) {
        Map linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775701630")) {
            return (Future) iSurgeon.surgeon$dispatch("775701630", new Object[]{this, kVar, null, null, aVar});
        }
        kotlin.jvm.internal.i.f(kVar, "request");
        boolean zB = StreamingSsrConfig.a.b();
        ur.g gVar = this.a;
        if (!zB) {
            return gVar.a(kVar, null, aVar);
        }
        ur.b bVar = new ur.b(new b(aVar), aVar.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-740839031")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-740839031", new Object[]{this, kVar});
        } else {
            linkedHashMap = new LinkedHashMap();
            List<anetwork.channel.a> headers = kVar.getHeaders();
            kotlin.jvm.internal.i.e(headers, "request.headers");
            for (anetwork.channel.a aVar2 : headers) {
                String name = aVar2.getName();
                kotlin.jvm.internal.i.e(name, "it.name");
                String value = aVar2.getValue();
                kotlin.jvm.internal.i.e(value, "it.value");
                linkedHashMap.put(name, value);
            }
        }
        String strJ = kVar.j();
        kotlin.jvm.internal.i.e(strJ, "request.urlString");
        ur.f fVar = new ur.f(linkedHashMap, strJ);
        bVar.f(fVar);
        bVar.j(fVar);
        return gVar.a(kVar, null, new a(aVar, bVar));
    }
}
