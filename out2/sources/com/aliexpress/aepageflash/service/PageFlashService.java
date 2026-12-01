package com.aliexpress.aepageflash.service;

import android.app.Application;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.IPageFlash;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.aepageflash.model.LocalNetData;
import com.aliexpress.aepageflash.model.LocalWebData;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.pageflashservice.IPageFlashService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u000e\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019JE\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u0018\u0010\u001eJ#\u0010 \u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b \u0010\u0019R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/aliexpress/aepageflash/service/PageFlashService;", "Lcom/aliexpress/pageflashservice/IPageFlashService;", "<init>", "()V", "Landroid/app/Application;", "p0", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "apiName", "traceId", "saveLocalDataFromNetIfNeed", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "paramMap", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", InitSecurityBridge.BLANK_STRING, "enableGetRequestParam", "()Z", "enableLocalDataFromNet", PhotoPickerActivity.BIZ_CODE, "saveLocalDataForBiz", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "fromTag", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "extParam", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/util/HashMap;)V", "params", "preLoadBatchForBiz", "Lks/a;", "executor", "Lks/a;", "Ljava/util/concurrent/ExecutorService;", "singleThreadExecutor", "Ljava/util/concurrent/ExecutorService;", "getSingleThreadExecutor", "()Ljava/util/concurrent/ExecutorService;", "setSingleThreadExecutor", "(Ljava/util/concurrent/ExecutorService;)V", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public class PageFlashService extends IPageFlashService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final ks.a executor = new ks.a();

    @Nullable
    private ExecutorService singleThreadExecutor;

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ String b;

        public a(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-962986022")) {
                iSurgeon.surgeon$dispatch("-962986022", new Object[]{this});
                return;
            }
            try {
                PageFlashCenter.j.a().s(this.a, this.b);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ String b;

        public b(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1524526811")) {
                iSurgeon.surgeon$dispatch("1524526811", new Object[]{this});
                return;
            }
            try {
                PageFlashCenter.j.a().s(this.a, this.b);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public static final class c<T> implements d61.f.a<Result<? extends l>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ String b;

        public c(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        public final Object run(d61.f.b bVar) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-635037051")) {
                return (Result) iSurgeon.surgeon$dispatch("-635037051", new Object[]{this, bVar});
            }
            try {
                PageFlashCenter.j.a().s(this.a, this.b);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            return Result.box-impl(obj);
        }
    }

    public static final class d<T> implements d61.f.a<Result<? extends l>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ String c;
        public final /* synthetic */ HashMap d;

        public d(String str, JSONObject jSONObject, String str2, HashMap map) {
            this.a = str;
            this.b = jSONObject;
            this.c = str2;
            this.d = map;
        }

        public final Object run(d61.f.b bVar) {
            Object obj;
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-997949604")) {
                return (Result) iSurgeon.surgeon$dispatch("-997949604", new Object[]{this, bVar});
            }
            try {
                IPageFlash iPageFlashO = PageFlashCenter.j.a().o(this.a);
                if (iPageFlashO != null) {
                    JSONObject jSONObject = this.b;
                    iPageFlashO.saveNeededLocalDataFromWeb(jSONObject, jSONObject.getString(DialogData.ActionBtn.ACTION_URL), new LocalWebData(this.c, this.d));
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            return Result.box-impl(obj);
        }
    }

    public static final class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ String c;

        public e(JSONObject jSONObject, String str, String str2) {
            this.a = str;
            this.b = jSONObject;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1102310541")) {
                iSurgeon.surgeon$dispatch("1102310541", new Object[]{this});
                return;
            }
            try {
                PageFlashCenter.a aVar = PageFlashCenter.j;
                IPageFlash iPageFlashO = aVar.a().o("C-Detail-local");
                if (iPageFlashO != null && iPageFlashO.enableFlashDataFromNet()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    IPageFlash iPageFlashO2 = aVar.a().o("C-Detail-local");
                    if (iPageFlashO2 != null) {
                        boolean zA = i.a(iPageFlashO2.getSourceCacheNetApi(), str);
                        String str2 = this.c;
                        JSONObject jSONObject = this.b;
                        if (zA) {
                            iPageFlashO2.saveNeededLocalDataFromNet(jSONObject, str2, new LocalNetData(str, null, null, null, 14, null));
                        } else {
                            List<String> sourceCacheNetApis = iPageFlashO2.getSourceCacheNetApis();
                            if (sourceCacheNetApis != null && sourceCacheNetApis.contains(str)) {
                                iPageFlashO2.saveNeededLocalDataFromNet(jSONObject, str2, new LocalNetData(str, null, null, null, 14, null));
                            }
                        }
                    }
                    com.aliexpress.service.utils.l.e("pageFlashRunTaskTime", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public static final class f implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Ref.ObjectRef d;
        public final /* synthetic */ Ref.ObjectRef e;

        public f(String str, JSONObject jSONObject, String str2, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
            this.a = str;
            this.b = jSONObject;
            this.c = str2;
            this.d = objectRef;
            this.e = objectRef2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1832540015")) {
                iSurgeon.surgeon$dispatch("-1832540015", new Object[]{this});
                return;
            }
            try {
                PageFlashCenter.a aVar = PageFlashCenter.j;
                IPageFlash iPageFlashO = aVar.a().o("C-Detail-local");
                if (iPageFlashO != null && iPageFlashO.enableFlashDataFromNet()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    IPageFlash iPageFlashO2 = aVar.a().o("C-Detail-local");
                    if (iPageFlashO2 != null) {
                        boolean zA = i.a(iPageFlashO2.getSourceCacheNetApi(), str);
                        Ref.ObjectRef objectRef = this.e;
                        Ref.ObjectRef objectRef2 = this.d;
                        String str2 = this.c;
                        JSONObject jSONObject = this.b;
                        if (zA) {
                            iPageFlashO2.saveNeededLocalDataFromNet(jSONObject, str2, new LocalNetData(str, (String) objectRef2.element, null, (String) objectRef.element, 4, null));
                        } else {
                            List<String> sourceCacheNetApis = iPageFlashO2.getSourceCacheNetApis();
                            if (sourceCacheNetApis != null && sourceCacheNetApis.contains(str)) {
                                iPageFlashO2.saveNeededLocalDataFromNet(jSONObject, str2, new LocalNetData(str, (String) objectRef2.element, null, (String) objectRef.element, 4, null));
                            }
                        }
                    }
                    com.aliexpress.service.utils.l.e("pageFlashRunTaskTime", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public boolean enableGetRequestParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "992640838") ? ((Boolean) iSurgeon.surgeon$dispatch("992640838", new Object[]{this})).booleanValue() : is.a.m.b();
    }

    public boolean enableLocalDataFromNet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596043450") ? ((Boolean) iSurgeon.surgeon$dispatch("596043450", new Object[]{this})).booleanValue() : is.a.m.l();
    }

    @Nullable
    public final ExecutorService getSingleThreadExecutor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2113108797") ? (ExecutorService) iSurgeon.surgeon$dispatch("-2113108797", new Object[]{this}) : this.singleThreadExecutor;
    }

    public void init(@Nullable Application p0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709991224")) {
            iSurgeon.surgeon$dispatch("709991224", new Object[]{this, p0});
        }
    }

    public void preLoadBatchForBiz(@Nullable String bizCode, @Nullable JSONObject params) {
        IPageFlash iPageFlashO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897880790")) {
            iSurgeon.surgeon$dispatch("-1897880790", new Object[]{this, bizCode, params});
            return;
        }
        if (bizCode == null || bizCode.length() == 0 || params == null || (iPageFlashO = PageFlashCenter.j.a().o(bizCode)) == null || !iPageFlashO.enableFlash() || !iPageFlashO.enableBatchPreload(params)) {
            return;
        }
        if (iPageFlashO.enableBatchPreLoadThreadOpt()) {
            BatchHandlerThread.c.b().a().post(new a(params, bizCode));
            return;
        }
        if (!is.a.m.g()) {
            d61.e.b().b(new c(params, bizCode));
            return;
        }
        if (this.singleThreadExecutor == null) {
            this.singleThreadExecutor = Executors.newSingleThreadExecutor();
        }
        ExecutorService executorService = this.singleThreadExecutor;
        if (executorService != null) {
            executorService.submit(new b(params, bizCode));
        }
    }

    public void saveLocalDataForBiz(@Nullable String bizCode, @Nullable JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239357013")) {
            iSurgeon.surgeon$dispatch("1239357013", new Object[]{this, bizCode, data});
        } else {
            saveLocalDataForBiz(bizCode, data, null, null);
        }
    }

    public void saveLocalDataFromNetIfNeed(@Nullable JSONObject data, @Nullable String apiName, @Nullable String traceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2029162949")) {
            iSurgeon.surgeon$dispatch("-2029162949", new Object[]{this, data, apiName, traceId});
        } else {
            if (apiName == null || !is.a.m.n().contains(apiName)) {
                return;
            }
            this.executor.a(new e(data, apiName, traceId));
        }
    }

    public final void setSingleThreadExecutor(@Nullable ExecutorService executorService) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740482257")) {
            iSurgeon.surgeon$dispatch("1740482257", new Object[]{this, executorService});
        } else {
            this.singleThreadExecutor = executorService;
        }
    }

    public void saveLocalDataForBiz(@Nullable String bizCode, @Nullable JSONObject data, @Nullable String fromTag, @Nullable HashMap<String, Object> extParam) {
        String strO;
        IPageFlash iPageFlashO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810509708")) {
            iSurgeon.surgeon$dispatch("-810509708", new Object[]{this, bizCode, data, fromTag, extParam});
            return;
        }
        if (bizCode == null || data == null || (strO = is.a.m.o()) == null || strO.length() == 0 || (iPageFlashO = PageFlashCenter.j.a().o(strO)) == null || !iPageFlashO.enableFlashDataFromWeb()) {
            return;
        }
        d61.e.b().b(new d(strO, data, fromTag, extParam));
    }

    public void saveLocalDataFromNetIfNeed(@Nullable JSONObject data, @Nullable String apiName, @Nullable String traceId, @Nullable Map<String, String> paramMap) {
        String str;
        Object obj;
        String str2;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080504342")) {
            iSurgeon.surgeon$dispatch("-1080504342", new Object[]{this, data, apiName, traceId, paramMap});
            return;
        }
        if (apiName != null) {
            is.a aVar = is.a.m;
            if (aVar.n().contains(apiName)) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                if (aVar.b()) {
                    if (paramMap != null) {
                        try {
                            str = paramMap.get("params");
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(g.a(th));
                        }
                    } else {
                        str = null;
                    }
                    obj = Result.constructor-impl(str);
                    Throwable th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        String jSONString = JSON.toJSONString(th2);
                        if (jSONString == null) {
                            jSONString = "fail";
                        }
                        ke.i.u("pageFlashParseParamFail", h0.b(new Pair("error", jSONString)));
                        l lVar = l.a;
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    objectRef.element = (String) obj;
                    if (apiName.equals("mtop.ae.gop.render")) {
                        if (paramMap != null) {
                            try {
                                str2 = paramMap.get("sceneId");
                            } catch (Throwable th3) {
                                obj2 = Result.constructor-impl(g.a(th3));
                            }
                        } else {
                            str2 = null;
                        }
                        obj2 = Result.constructor-impl(str2);
                        objectRef2.element = (String) (Result.isFailure-impl(obj2) ? null : obj2);
                    }
                }
                this.executor.a(new f(apiName, data, traceId, objectRef, objectRef2));
            }
        }
    }
}
