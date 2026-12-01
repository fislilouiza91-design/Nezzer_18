package com.aliexpress.android.aesearch.common.addcartoverlay.repo;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.z0;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.RemoteAddCartOverlayDataSource;
import com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$trigger$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import ix.c;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.builders.MapBuilder;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.a;
import oc.b;
import org.jetbrains.annotations.NotNull;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RemoteAddCartOverlayDataSource implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new a<Handler>() { // from class: com.aliexpress.android.aesearch.common.addcartoverlay.repo.RemoteAddCartOverlayDataSource$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m366invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-495825957") ? (Handler) iSurgeon.surgeon$dispatch("-495825957", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    public static void b(AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$1, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861597892")) {
            iSurgeon.surgeon$dispatch("861597892", new Object[]{addCartOverlayRequestUseCase$trigger$1, exc});
            return;
        }
        String message = exc.getMessage();
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        addCartOverlayRequestUseCase$trigger$1.invoke((Object) null, -1, message);
    }

    public static Boolean c(ix.e eVar, RemoteAddCartOverlayDataSource remoteAddCartOverlayDataSource, AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$1, d61.f.e eVar2) {
        boolean zPost;
        Triple triple;
        int i = 4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345417053")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1345417053", new Object[]{eVar, remoteAddCartOverlayDataSource, addCartOverlayRequestUseCase$trigger$1, eVar2});
        }
        i.f(remoteAddCartOverlayDataSource, "this$0");
        try {
            Object objB = b.a.a().b(eVar);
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
            zPost = remoteAddCartOverlayDataSource.g().post(new com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.c(addCartOverlayRequestUseCase$trigger$1, triple, i));
        } catch (GdmServerStatusException e) {
            zPost = remoteAddCartOverlayDataSource.g().post(new z0(addCartOverlayRequestUseCase$trigger$1, e, 2));
        } catch (GdmBaseException e2) {
            zPost = remoteAddCartOverlayDataSource.g().post(new com.aliexpress.module.onboard.b(addCartOverlayRequestUseCase$trigger$1, e2, 1));
        } catch (Exception e3) {
            zPost = remoteAddCartOverlayDataSource.g().post(new com.aliexpress.component.webview.whitescreen.f(addCartOverlayRequestUseCase$trigger$1, e3, 5));
        }
        return Boolean.valueOf(zPost);
    }

    public static void d(AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$1, GdmServerStatusException gdmServerStatusException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904543861")) {
            iSurgeon.surgeon$dispatch("1904543861", new Object[]{addCartOverlayRequestUseCase$trigger$1, gdmServerStatusException});
            return;
        }
        Integer numValueOf = Integer.valueOf(gdmServerStatusException.code);
        String message = gdmServerStatusException.getMessage();
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        addCartOverlayRequestUseCase$trigger$1.invoke((Object) null, numValueOf, message);
    }

    public static void e(AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$1, Triple triple) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563427504")) {
            iSurgeon.surgeon$dispatch("1563427504", new Object[]{addCartOverlayRequestUseCase$trigger$1, triple});
        } else {
            addCartOverlayRequestUseCase$trigger$1.invoke(triple.getFirst(), triple.getSecond(), triple.getThird());
        }
    }

    public static void f(AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$1, GdmBaseException gdmBaseException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196916848")) {
            iSurgeon.surgeon$dispatch("-1196916848", new Object[]{addCartOverlayRequestUseCase$trigger$1, gdmBaseException});
            return;
        }
        String message = gdmBaseException.getMessage();
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        addCartOverlayRequestUseCase$trigger$1.invoke((Object) null, -1, message);
    }

    @Override // ix.c
    public final void a(@NotNull jx.c cVar, @NotNull final AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$1) {
        Object obj;
        Object obj2;
        Map mapBuild;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "678868750")) {
            iSurgeon.surgeon$dispatch("678868750", new Object[]{this, cVar, addCartOverlayRequestUseCase$trigger$1});
            return;
        }
        final ix.e eVar = new ix.e(cVar.a(), cVar.a(), cVar.d(), NetType.POST);
        eVar.setEnableThreadSwitchOpt(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1758341728")) {
            mapBuild = (Map) iSurgeon2.surgeon$dispatch("1758341728", new Object[]{this, cVar});
        } else {
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("appId", cVar.b());
            String jSONString = JSON.toJSONString(cVar.c());
            i.e(jSONString, "toJSONString(request.params)");
            mapBuilder.put("params", jSONString);
            String str = cVar.c().get("utd_id");
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("utd_id", str);
            String str3 = cVar.c().get("os_version");
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("os_version", str3);
            String str4 = cVar.c().get("app_client_v");
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("app_client_v", str4);
            String str5 = cVar.c().get("sversion");
            if (str5 == null) {
                str5 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("sversion", str5);
            Map<String, String> mapC = cVar.c();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2090936812")) {
                iSurgeon3.surgeon$dispatch("2090936812", new Object[]{this, mapBuilder, mapC});
            } else {
                String str6 = mapC.get("_city");
                if (str6 == null) {
                    str6 = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("_city", str6);
                try {
                    City cityA = tg0.b.c().a();
                    String str7 = cityA != null ? cityA.name : null;
                    if (str7 == null) {
                        str7 = InitSecurityBridge.BLANK_STRING;
                    }
                    obj = Result.constructor-impl(str7);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("_cityName", obj);
                String str8 = mapC.get("currency");
                if (str8 == null) {
                    str8 = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("_currency", str8);
                mapBuilder.put("_isDarkMode", dh0.f.d() ? "1" : "0");
                String str9 = mapC.get("_lang");
                if (str9 == null) {
                    str9 = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("_lang", str9);
                mapBuilder.put("_saasRegion", "aeg");
                String str10 = mapC.get("_state");
                if (str10 == null) {
                    str10 = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("_state", str10);
                try {
                    Province provinceB = k.a().b();
                    String str11 = provinceB != null ? provinceB.name : null;
                    if (str11 == null) {
                        str11 = InitSecurityBridge.BLANK_STRING;
                    }
                    obj2 = Result.constructor-impl(str11);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("_stateName", obj2);
                String string = Locale.getDefault().toString();
                i.e(string, "getDefault().toString()");
                mapBuilder.put("_systemLang", string);
                String str12 = mapC.get("locale");
                if (str12 == null) {
                    str12 = InitSecurityBridge.BLANK_STRING;
                }
                mapBuilder.put("locale", str12);
                String str13 = mapC.get("ttid");
                if (str13 != null) {
                    str2 = str13;
                }
                mapBuilder.put("ttid", str2);
            }
            mapBuild = mapBuilder.build();
        }
        for (Map.Entry entry : mapBuild.entrySet()) {
            eVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        if (GdmNetConfig.e().l()) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(eVar);
        }
        d61.e.b().b(new d61.f.a() { // from class: ix.d
            public final Object run(d61.f.b bVar) {
                AddCartOverlayRequestUseCase$trigger$1 addCartOverlayRequestUseCase$trigger$2 = addCartOverlayRequestUseCase$trigger$1;
                return RemoteAddCartOverlayDataSource.c(eVar, this, addCartOverlayRequestUseCase$trigger$2, (d61.f.e) bVar);
            }
        });
    }

    public final Handler g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1758795773") ? (Handler) iSurgeon.surgeon$dispatch("-1758795773", new Object[]{this}) : (Handler) this.a.getValue();
    }
}
