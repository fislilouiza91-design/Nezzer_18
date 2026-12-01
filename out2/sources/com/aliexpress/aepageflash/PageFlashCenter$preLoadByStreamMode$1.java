package com.aliexpress.aepageflash;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.track.PageFlashTrackUtil;
import d61.e;
import d61.f;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PageFlashCenter$preLoadByStreamMode$1 implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PageFlashCenter a;
    public final /* synthetic */ String b;
    public final /* synthetic */ js.c c;
    public final /* synthetic */ IPageFlash d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ String f;

    public static final class a<T> implements f.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ PageFlashCenter$preLoadByStreamMode$1$onReceiveData$$inlined$runCatching$lambda$1 a;

        public a(PageFlashCenter$preLoadByStreamMode$1$onReceiveData$$inlined$runCatching$lambda$1 pageFlashCenter$preLoadByStreamMode$1$onReceiveData$$inlined$runCatching$lambda$1) {
            this.a = pageFlashCenter$preLoadByStreamMode$1$onReceiveData$$inlined$runCatching$lambda$1;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1564385443") ? (l) iSurgeon.surgeon$dispatch("1564385443", new Object[]{this, bVar}) : (l) invoke();
        }
    }

    public PageFlashCenter$preLoadByStreamMode$1(PageFlashCenter pageFlashCenter, String str, js.c cVar, IPageFlash iPageFlash, Map map, String str2) {
        this.a = pageFlashCenter;
        this.b = str;
        this.c = cVar;
        this.d = iPageFlash;
        this.e = map;
        this.f = str2;
    }

    public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726104833")) {
            iSurgeon.surgeon$dispatch("-726104833", new Object[]{this, gdmMtopStreamErrorResponse});
            return;
        }
        i.f(gdmMtopStreamErrorResponse, "response");
        PageFlashTrackUtil.a aVar = PageFlashTrackUtil.b;
        aVar.g(this.b, this.c.b(), aVar.b(gdmMtopStreamErrorResponse.statisticData), false);
    }

    public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556135749")) {
            iSurgeon.surgeon$dispatch("1556135749", new Object[]{this, gdmMtopStreamFinishResponse});
        } else {
            this.a.f.remove(this.f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0066 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x0017, B:9:0x001f, B:11:0x0023, B:13:0x003f, B:15:0x0056, B:20:0x007c, B:18:0x0066, B:19:0x006b), top: B:24:0x0017 }] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.aepageflash.PageFlashCenter$preLoadByStreamMode$1$onReceiveData$$inlined$runCatching$lambda$1, kv1.a] */
    public final void onReceiveData(@NotNull final GdmMtopStreamResponse gdmMtopStreamResponse) {
        Object objInvoke;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796456162")) {
            iSurgeon.surgeon$dispatch("796456162", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        try {
            boolean z = gdmMtopStreamResponse.isSuccess;
            js.c cVar = this.c;
            String str = this.b;
            if (!z || gdmMtopStreamResponse.jsonObject == null) {
                PageFlashTrackUtil.a aVar = PageFlashTrackUtil.b;
                aVar.g(str, cVar.b(), aVar.b(gdmMtopStreamResponse.statisticData), false);
                objInvoke = l.a;
            } else {
                PageFlashTrackUtil.a aVar2 = PageFlashTrackUtil.b;
                aVar2.g(str, cVar.b(), aVar2.b(gdmMtopStreamResponse.statisticData), true);
                ?? r0 = new kv1.a<l>() { // from class: com.aliexpress.aepageflash.PageFlashCenter$preLoadByStreamMode$1$onReceiveData$$inlined$runCatching$lambda$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Nullable
                    public final l invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1065396800")) {
                            return (l) iSurgeon2.surgeon$dispatch("1065396800", new Object[]{this});
                        }
                        PageFlashCenter$preLoadByStreamMode$1 pageFlashCenter$preLoadByStreamMode$1 = this.this$0;
                        Map<String, Object> batchChunkData = pageFlashCenter$preLoadByStreamMode$1.d.parseBatchChunkData(gdmMtopStreamResponse.jsonObject, pageFlashCenter$preLoadByStreamMode$1.e);
                        if (batchChunkData == null) {
                            return null;
                        }
                        for (Map.Entry<String, Object> entry : batchChunkData.entrySet()) {
                            PageFlashCenter$preLoadByStreamMode$1 pageFlashCenter$preLoadByStreamMode$2 = this.this$0;
                            PageFlashCenter.b(pageFlashCenter$preLoadByStreamMode$2.a, pageFlashCenter$preLoadByStreamMode$2.b, pageFlashCenter$preLoadByStreamMode$2.d, entry.getKey(), entry.getValue());
                        }
                        return l.a;
                    }
                };
                if (is.a.m.i()) {
                    Thread threadCurrentThread = Thread.currentThread();
                    i.e(threadCurrentThread, "Thread.currentThread()");
                    if (i.a(threadCurrentThread.getName(), "main")) {
                        objInvoke = e.b().b(new a(r0));
                    } else {
                        objInvoke = r0.invoke();
                    }
                } else {
                    objInvoke = r0.invoke();
                }
            }
            Result.constructor-impl(objInvoke);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
