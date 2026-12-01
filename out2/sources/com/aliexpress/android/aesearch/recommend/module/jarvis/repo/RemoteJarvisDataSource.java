package com.aliexpress.android.aesearch.recommend.module.jarvis.repo;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.android.search.recommend.c;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.jarvis.repo.RemoteJarvisDataSource;
import com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase$executeRequest$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.google.firebase.messaging.p;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.i0;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import oc.b;
import org.jetbrains.annotations.NotNull;
import ry.a;
import ry.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RemoteJarvisDataSource implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new kv1.a<Handler>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.repo.RemoteJarvisDataSource$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m422invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-549280332") ? (Handler) iSurgeon.surgeon$dispatch("-549280332", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    public static Boolean b(d dVar, RemoteJarvisDataSource remoteJarvisDataSource, JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$1, d61.f.e eVar) {
        boolean zPost;
        Triple triple;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064507636")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-2064507636", new Object[]{dVar, remoteJarvisDataSource, jarvisRequestUseCase$executeRequest$1, eVar});
        }
        i.f(remoteJarvisDataSource, "this$0");
        try {
            Object objB = b.a.a().b(dVar);
            if (objB instanceof JSONObject) {
                i.e(objB, "resultObject");
                triple = new Triple(objB, 0, InitSecurityBridge.BLANK_STRING);
            } else if (objB instanceof String) {
                JSONObject object = JSON.parseObject((String) objB);
                triple = object != null ? new Triple(object, 0, InitSecurityBridge.BLANK_STRING) : new Triple((Object) null, -1, "response parse failed");
            } else {
                StringBuilder sb = new StringBuilder("unknown response type: ");
                sb.append(objB != null ? objB.getClass().getSimpleName() : null);
                triple = new Triple((Object) null, -1, sb.toString());
            }
            zPost = remoteJarvisDataSource.g().post(new a9.b(jarvisRequestUseCase$executeRequest$1, triple, 5));
        } catch (GdmServerStatusException e) {
            zPost = remoteJarvisDataSource.g().post(new com.alibaba.aliexpress.android.search.recommend.b(jarvisRequestUseCase$executeRequest$1, e, 2));
        } catch (GdmBaseException e2) {
            zPost = remoteJarvisDataSource.g().post(new c(jarvisRequestUseCase$executeRequest$1, e2, 3));
        } catch (Exception e3) {
            zPost = remoteJarvisDataSource.g().post(new p(jarvisRequestUseCase$executeRequest$1, e3, 2));
        }
        return Boolean.valueOf(zPost);
    }

    public static void c(JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$1, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381391157")) {
            iSurgeon.surgeon$dispatch("-1381391157", new Object[]{jarvisRequestUseCase$executeRequest$1, exc});
            return;
        }
        String message = exc.getMessage();
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        jarvisRequestUseCase$executeRequest$1.invoke((Object) null, -1, message);
    }

    public static void d(JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$1, GdmServerStatusException gdmServerStatusException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307446542")) {
            iSurgeon.surgeon$dispatch("1307446542", new Object[]{jarvisRequestUseCase$executeRequest$1, gdmServerStatusException});
            return;
        }
        Integer numValueOf = Integer.valueOf(gdmServerStatusException.code);
        String message = gdmServerStatusException.getMessage();
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        jarvisRequestUseCase$executeRequest$1.invoke((Object) null, numValueOf, message);
    }

    public static void e(JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$1, GdmBaseException gdmBaseException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473762007")) {
            iSurgeon.surgeon$dispatch("-1473762007", new Object[]{jarvisRequestUseCase$executeRequest$1, gdmBaseException});
            return;
        }
        String message = gdmBaseException.getMessage();
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        jarvisRequestUseCase$executeRequest$1.invoke((Object) null, -1, message);
    }

    public static void f(JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$1, Triple triple) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360450039")) {
            iSurgeon.surgeon$dispatch("360450039", new Object[]{jarvisRequestUseCase$executeRequest$1, triple});
        } else {
            jarvisRequestUseCase$executeRequest$1.invoke(triple.getFirst(), triple.getSecond(), triple.getThird());
        }
    }

    @Override // ry.a
    public final void a(@NotNull sy.d dVar, @NotNull final JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525663241")) {
            iSurgeon.surgeon$dispatch("1525663241", new Object[]{this, dVar, jarvisRequestUseCase$executeRequest$1});
            return;
        }
        i.f(dVar, "request");
        final d dVar2 = new d(dVar.a(), dVar.a(), dVar.d(), NetType.POST);
        dVar2.setEnableThreadSwitchOpt(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        for (Map.Entry entry : (InstrumentAPI.support(iSurgeon2, "730398107") ? (Map) iSurgeon2.surgeon$dispatch("730398107", new Object[]{this, dVar}) : i0.i(new Pair[]{new Pair("appId", dVar.b()), new Pair("params", JSON.toJSONString(dVar.c()))})).entrySet()) {
            dVar2.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        if (GdmNetConfig.e().l()) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(dVar2);
        }
        d61.e.b().b(new d61.f.a() { // from class: ry.c
            public final Object run(d61.f.b bVar) {
                JarvisRequestUseCase$executeRequest$1 jarvisRequestUseCase$executeRequest$2 = jarvisRequestUseCase$executeRequest$1;
                return RemoteJarvisDataSource.b(dVar2, this, jarvisRequestUseCase$executeRequest$2, (d61.f.e) bVar);
            }
        });
    }

    public final Handler g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1504323428") ? (Handler) iSurgeon.surgeon$dispatch("-1504323428", new Object[]{this}) : (Handler) this.a.getValue();
    }
}
