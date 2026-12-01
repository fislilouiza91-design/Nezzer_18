package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model;

import android.content.SharedPreferences;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import kv1.a;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040#2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b$\u0010%J%\u0010(\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u001d¢\u0006\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010.\u001a\u00020-8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010/R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0017008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010+¨\u00068"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFloorHelper;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "jsonObjectA", "jsonObjectB", "mergeJsonObjects", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/fastjson/JSONObject;", "Lkotlin/l;", "initFSLocalData", "getFSLocalData", "()Lcom/alibaba/fastjson/JSONObject;", "newData", "updateFSLocalData", "(Lcom/alibaba/fastjson/JSONObject;)V", "initAllFloors", InitSecurityBridge.BLANK_STRING, "id", "Lkotlin/Function0;", "afterInitAction", "initFSFloor", "(Ljava/lang/String;Lkv1/a;)V", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFloors;", "getFSFloor", "(Ljava/lang/String;)Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFloors;", InitSecurityBridge.BLANK_STRING, "isFSFloorInited", "(Ljava/lang/String;)Z", InitSecurityBridge.BLANK_STRING, "getFSFloorsVersion", "(Ljava/lang/String;)J", InitSecurityBridge.BLANK_STRING, "getFSFloorList", "(Ljava/lang/String;)Ljava/util/List;", InitSecurityBridge.BLANK_STRING, "getFSFloorContainerInfoMap", "(Ljava/lang/String;)Ljava/util/Map;", "oriData", "newVersion", "updateFloor", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;J)V", "SP_NAME", "Ljava/lang/String;", "SP_CLEAR_TEMPLATE_VERSION_KEY", InitSecurityBridge.BLANK_STRING, "removeVersion", "I", InitSecurityBridge.BLANK_STRING, "firstScreenFloors", "Ljava/util/Map;", "firstScreenLocalData", "Lcom/alibaba/fastjson/JSONObject;", "hasInitAll", "Z", "PRICE_CACHE_KEY", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FirstScreenFloorHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String PRICE_CACHE_KEY = "priceCache";

    @Nullable
    private static JSONObject firstScreenLocalData;
    private static boolean hasInitAll;

    @NotNull
    public static final FirstScreenFloorHelper INSTANCE = new FirstScreenFloorHelper();

    @NotNull
    private static final String SP_NAME = "detail_local_page_flash";

    @NotNull
    private static final String SP_CLEAR_TEMPLATE_VERSION_KEY = "clear_template_version_key";
    private static final int removeVersion = 2;

    @NotNull
    private static final Map<String, FirstScreenFloors> firstScreenFloors = new LinkedHashMap();

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper$initAllFloors$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper$initAllFloors$1", f = "FirstScreenFloorHelper.kt", i = {0, 0}, l = {91, 96}, m = "invokeSuspend", n = {"scene", INoCaptchaComponent.token}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper$initAllFloors$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
        @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper$initAllFloors$1$1", f = "FirstScreenFloorHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00601 extends SuspendLambda implements p<e0, e<? super l>, Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            final /* synthetic */ List<String> $idList;
            final /* synthetic */ String $scene;
            final /* synthetic */ Ref.ObjectRef<JSONObject> $token;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00601(Ref.ObjectRef<JSONObject> objectRef, String str, List<String> list, e<? super C00601> eVar) {
                super(2, eVar);
                this.$token = objectRef;
                this.$scene = str;
                this.$idList = list;
            }

            @NotNull
            public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "670426002") ? (e) iSurgeon.surgeon$dispatch("670426002", new Object[]{this, obj, eVar}) : new C00601(this.$token, this.$scene, this.$idList, eVar);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1848326292")) {
                    return iSurgeon.surgeon$dispatch("1848326292", new Object[]{this, obj});
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
                b.a.q((JSONObject) this.$token.element, this.$scene, true);
                Iterator<String> it = this.$idList.iterator();
                while (it.hasNext()) {
                    FirstScreenFloorHelper.initFSFloor$default(FirstScreenFloorHelper.INSTANCE, it.next(), null, 2, null);
                }
                return l.a;
            }

            @Nullable
            public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1805366051") ? iSurgeon.surgeon$dispatch("1805366051", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
            }
        }

        public AnonymousClass1(e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1696969403") ? (e) iSurgeon.surgeon$dispatch("-1696969403", new Object[]{this, obj, eVar}) : new AnonymousClass1(eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00c9, code lost:
        
            if (kotlinx.coroutines.f.c(r0, r5, r9) == r3) goto L23;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1908143984") ? iSurgeon.surgeon$dispatch("-1908143984", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    private FirstScreenFloorHelper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initFSFloor$default(FirstScreenFloorHelper firstScreenFloorHelper, String str, a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = null;
        }
        firstScreenFloorHelper.initFSFloor(str, aVar);
    }

    private final JSONObject mergeJsonObjects(JSONObject jsonObjectA, JSONObject jsonObjectB) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809191230")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1809191230", new Object[]{this, jsonObjectA, jsonObjectB});
        }
        if (jsonObjectB == null) {
            return jsonObjectA;
        }
        JSONObject jSONObject = (jsonObjectA == null || jsonObjectA.getInnerMap() == null || jsonObjectA.getInnerMap().isEmpty()) ? new JSONObject() : new JSONObject(jsonObjectA);
        for (Map.Entry entry : jsonObjectB.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    @Nullable
    public final FirstScreenFloors getFSFloor(@NotNull String id) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360727514")) {
            return (FirstScreenFloors) iSurgeon.surgeon$dispatch("-1360727514", new Object[]{this, id});
        }
        i.f(id, "id");
        Map<String, FirstScreenFloors> map = firstScreenFloors;
        if (map.get(id) == null) {
            map.put(id, new FirstScreenFloors(id));
        }
        FirstScreenFloors firstScreenFloors2 = map.get(id);
        i.c(firstScreenFloors2);
        return firstScreenFloors2;
    }

    @NotNull
    public final Map<String, JSONObject> getFSFloorContainerInfoMap(@NotNull String id) {
        Map<String, JSONObject> floorContainerInfoMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561078533")) {
            return (Map) iSurgeon.surgeon$dispatch("-561078533", new Object[]{this, id});
        }
        i.f(id, "id");
        FirstScreenFloors fSFloor = getFSFloor(id);
        return (fSFloor == null || (floorContainerInfoMap = fSFloor.getFloorContainerInfoMap()) == null) ? i0.e() : floorContainerInfoMap;
    }

    @NotNull
    public final List<String> getFSFloorList(@NotNull String id) {
        List<String> floorList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349265326")) {
            return (List) iSurgeon.surgeon$dispatch("-349265326", new Object[]{this, id});
        }
        i.f(id, "id");
        FirstScreenFloors fSFloor = getFSFloor(id);
        return (fSFloor == null || (floorList = fSFloor.getFloorList()) == null) ? EmptyList.INSTANCE : floorList;
    }

    public final long getFSFloorsVersion(@NotNull String id) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885628290")) {
            return ((Long) iSurgeon.surgeon$dispatch("1885628290", new Object[]{this, id})).longValue();
        }
        i.f(id, "id");
        FirstScreenFloors fSFloor = getFSFloor(id);
        if (fSFloor != null) {
            return fSFloor.getVersion();
        }
        return -1L;
    }

    @Nullable
    public final JSONObject getFSLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1831912800") ? (JSONObject) iSurgeon.surgeon$dispatch("-1831912800", new Object[]{this}) : firstScreenLocalData;
    }

    public final void initAllFloors() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420869504")) {
            iSurgeon.surgeon$dispatch("420869504", new Object[]{this});
        } else {
            if (!b.a.c() || hasInitAll) {
                return;
            }
            hasInitAll = true;
            f.a(f0.a(q0.b), (z) null, (CoroutineStart) null, new AnonymousClass1(null), 3);
        }
    }

    public final void initFSFloor(@NotNull String id, @Nullable a<l> afterInitAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063284570")) {
            iSurgeon.surgeon$dispatch("2063284570", new Object[]{this, id, afterInitAction});
            return;
        }
        i.f(id, "id");
        FirstScreenFloors fSFloor = getFSFloor(id);
        if (fSFloor != null) {
            fSFloor.initData(afterInitAction);
        }
    }

    public final void initFSLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499517920")) {
            iSurgeon.surgeon$dispatch("-1499517920", new Object[]{this});
            return;
        }
        try {
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("PdpFirstScreenLocalData", 0) : null;
            String string = sharedPreferences != null ? sharedPreferences.getString("localDataJson", InitSecurityBridge.BLANK_STRING) : null;
            if (string == null || string.length() <= 0) {
                firstScreenLocalData = new JSONObject();
            } else {
                firstScreenLocalData = JSON.parseObject(string);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean isFSFloorInited(@NotNull String id) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203521310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1203521310", new Object[]{this, id})).booleanValue();
        }
        i.f(id, "id");
        FirstScreenFloors fSFloor = getFSFloor(id);
        if (fSFloor != null) {
            return fSFloor.isInitialized();
        }
        return false;
    }

    public final void updateFSLocalData(@Nullable JSONObject newData) {
        SharedPreferences.Editor editorPutString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415563593")) {
            iSurgeon.surgeon$dispatch("-1415563593", new Object[]{this, newData});
            return;
        }
        if (newData == null || newData.equals(firstScreenLocalData)) {
            return;
        }
        try {
            FirstScreenFloorHelper firstScreenFloorHelper = INSTANCE;
            JSONObject jSONObject = firstScreenLocalData;
            l lVar = null;
            JSONObject jSONObjectMergeJsonObjects = firstScreenFloorHelper.mergeJsonObjects(jSONObject != null ? jSONObject.getJSONObject(PRICE_CACHE_KEY) : null, newData.getJSONObject(PRICE_CACHE_KEY));
            JSONObject jSONObjectMergeJsonObjects2 = firstScreenFloorHelper.mergeJsonObjects(firstScreenLocalData, newData);
            if (jSONObjectMergeJsonObjects2 != null) {
                jSONObjectMergeJsonObjects2.put(PRICE_CACHE_KEY, jSONObjectMergeJsonObjects);
            }
            firstScreenLocalData = jSONObjectMergeJsonObjects2;
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("PdpFirstScreenLocalData", 0) : null;
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            JSONObject jSONObject2 = firstScreenLocalData;
            if (jSONObject2 != null && editorEdit != null && (editorPutString = editorEdit.putString("localDataJson", jSONObject2.toJSONString())) != null) {
                editorPutString.apply();
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void updateFloor(@NotNull String id, @NotNull JSONObject oriData, long newVersion) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656615437")) {
            iSurgeon.surgeon$dispatch("-1656615437", new Object[]{this, id, oriData, Long.valueOf(newVersion)});
            return;
        }
        i.f(id, "id");
        i.f(oriData, "oriData");
        FirstScreenFloors fSFloor = getFSFloor(id);
        if (fSFloor != null) {
            fSFloor.update(oriData, newVersion);
        }
    }
}
