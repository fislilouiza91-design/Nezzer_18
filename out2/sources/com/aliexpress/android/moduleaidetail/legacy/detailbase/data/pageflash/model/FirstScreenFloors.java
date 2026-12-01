package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFloors;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "id", "<init>", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "originData", InitSecurityBridge.BLANK_STRING, "newFloorList", InitSecurityBridge.BLANK_STRING, "newVersion", "Lkotlin/l;", "doUpdate", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/List;JLkotlin/coroutines/e;)Ljava/lang/Object;", "updateFSFloorList", "(Ljava/util/List;)V", "Lkotlin/Function0;", "afterInitAction", "initData", "(Lkv1/a;)V", InitSecurityBridge.BLANK_STRING, "isInitialized", "()Z", "getVersion", "()J", InitSecurityBridge.BLANK_STRING, "getFloorContainerInfoMap", "()Ljava/util/Map;", "getFloorList", "()Ljava/util/List;", "oriData", ManifestProperty.FetchType.UPDATE, "(Lcom/alibaba/fastjson/JSONObject;J)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "isInited", "Z", "version", "J", InitSecurityBridge.BLANK_STRING, "fSFloorList", "Ljava/util/List;", InitSecurityBridge.BLANK_STRING, "fSFloorContainerInfoMap", "Ljava/util/Map;", "Lkotlinx/coroutines/sync/a;", "mutex", "Lkotlinx/coroutines/sync/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FirstScreenFloors {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final Map<String, JSONObject> fSFloorContainerInfoMap;

    @NotNull
    private final List<String> fSFloorList;

    @NotNull
    private final String id;
    private volatile boolean isInited;

    @NotNull
    private final a mutex;
    private long version;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$doUpdate$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$doUpdate$2", f = "FirstScreenFloors.kt", i = {0, 0}, l = {172}, m = "invokeSuspend", n = {"newData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass2 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ List<String> $newFloorList;
        final /* synthetic */ long $newVersion;
        final /* synthetic */ JSONObject $originData;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ FirstScreenFloors this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JSONObject jSONObject, FirstScreenFloors firstScreenFloors, List<String> list, long j, e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$originData = jSONObject;
            this.this$0 = firstScreenFloors;
            this.$newFloorList = list;
            this.$newVersion = j;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1268955031") ? (e) iSurgeon.surgeon$dispatch("-1268955031", new Object[]{this, obj, eVar}) : new AnonymousClass2(this.$originData, this.this$0, this.$newFloorList, this.$newVersion, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            JSONObject jSONObject;
            a aVar;
            FirstScreenFloors firstScreenFloors;
            List<String> list;
            JSONObject jSONObject2;
            long j;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "956165021")) {
                return iSurgeon.surgeon$dispatch("956165021", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                g.b(obj);
                if (this.$originData.isEmpty()) {
                    return l.a;
                }
                jSONObject = new JSONObject();
                aVar = this.this$0.mutex;
                firstScreenFloors = this.this$0;
                list = this.$newFloorList;
                long j2 = this.$newVersion;
                JSONObject jSONObject3 = this.$originData;
                this.L$0 = jSONObject;
                this.L$1 = aVar;
                this.L$2 = firstScreenFloors;
                this.L$3 = list;
                this.L$4 = jSONObject3;
                this.J$0 = j2;
                this.label = 1;
                if (aVar.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jSONObject2 = jSONObject3;
                j = j2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                jSONObject2 = (JSONObject) this.L$4;
                list = (List) this.L$3;
                firstScreenFloors = (FirstScreenFloors) this.L$2;
                aVar = (a) this.L$1;
                jSONObject = (JSONObject) this.L$0;
                g.b(obj);
            }
            try {
                firstScreenFloors.updateFSFloorList(list);
                for (String str : firstScreenFloors.fSFloorList) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("components");
                    if (jSONArray != null) {
                        for (Object obj2 : jSONArray) {
                            i.d(obj2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                            JSONObject jSONObject4 = (JSONObject) obj2;
                            String string = jSONObject4.getString("compName");
                            i.e(string, "floorInfo.getString(\"compName\")");
                            if (w.u(str, string, false)) {
                                firstScreenFloors.fSFloorContainerInfoMap.put(str, jSONObject4);
                            }
                        }
                    }
                }
                firstScreenFloors.version = j;
                jSONObject.put("version", new Long(firstScreenFloors.version));
                jSONObject.put("fSFloorList", firstScreenFloors.fSFloorList);
                jSONObject.put("fSFloorContainerInfoMap", firstScreenFloors.fSFloorContainerInfoMap);
                l lVar = l.a;
                aVar.b((Object) null);
                com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.a aVar2 = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.a.a;
                AEApp aEApp = com.aidc.immortal.a.a;
                i.e(aEApp, "getContext()");
                aVar2.d(aEApp, this.this$0.getId(), jSONObject, "detail_local_perf_cache");
                return l.a;
            } catch (Throwable th) {
                aVar.b((Object) null);
                throw th;
            }
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1605077740") ? iSurgeon.surgeon$dispatch("1605077740", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$initData$1", f = "FirstScreenFloors.kt", i = {0, 1}, l = {172, 45, 73}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ kv1.a<l> $afterInitAction;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$initData$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
        @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$initData$1$2", f = "FirstScreenFloors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements p<e0, e<? super l>, Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            final /* synthetic */ kv1.a<l> $afterInitAction;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(kv1.a<l> aVar, e<? super AnonymousClass2> eVar) {
                super(2, eVar);
                this.$afterInitAction = aVar;
            }

            @NotNull
            public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1891491228") ? (e) iSurgeon.surgeon$dispatch("1891491228", new Object[]{this, obj, eVar}) : new AnonymousClass2(this.$afterInitAction, eVar);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1095602742")) {
                    return iSurgeon.surgeon$dispatch("-1095602742", new Object[]{this, obj});
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
                kv1.a<l> aVar = this.$afterInitAction;
                if (aVar != null) {
                    aVar.invoke();
                }
                return l.a;
            }

            @Nullable
            public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "186516697") ? iSurgeon.surgeon$dispatch("186516697", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(kv1.a<l> aVar, e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$afterInitAction = aVar;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1100826354") ? (e) iSurgeon.surgeon$dispatch("-1100826354", new Object[]{this, obj, eVar}) : FirstScreenFloors.this.new AnonymousClass1(this.$afterInitAction, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0098 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003c, B:30:0x0094, B:32:0x0098, B:34:0x00af, B:35:0x00b6, B:37:0x00d3, B:40:0x00da, B:41:0x00e9, B:43:0x00f2, B:46:0x00fa, B:49:0x0101, B:50:0x0109, B:52:0x010f, B:54:0x011d, B:56:0x0129, B:59:0x012f, B:60:0x0134, B:61:0x0138), top: B:80:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00af A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003c, B:30:0x0094, B:32:0x0098, B:34:0x00af, B:35:0x00b6, B:37:0x00d3, B:40:0x00da, B:41:0x00e9, B:43:0x00f2, B:46:0x00fa, B:49:0x0101, B:50:0x0109, B:52:0x010f, B:54:0x011d, B:56:0x0129, B:59:0x012f, B:60:0x0134, B:61:0x0138), top: B:80:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00f2 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003c, B:30:0x0094, B:32:0x0098, B:34:0x00af, B:35:0x00b6, B:37:0x00d3, B:40:0x00da, B:41:0x00e9, B:43:0x00f2, B:46:0x00fa, B:49:0x0101, B:50:0x0109, B:52:0x010f, B:54:0x011d, B:56:0x0129, B:59:0x012f, B:60:0x0134, B:61:0x0138), top: B:80:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:52:0x010f A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003c, B:30:0x0094, B:32:0x0098, B:34:0x00af, B:35:0x00b6, B:37:0x00d3, B:40:0x00da, B:41:0x00e9, B:43:0x00f2, B:46:0x00fa, B:49:0x0101, B:50:0x0109, B:52:0x010f, B:54:0x011d, B:56:0x0129, B:59:0x012f, B:60:0x0134, B:61:0x0138), top: B:80:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0129 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003c, B:30:0x0094, B:32:0x0098, B:34:0x00af, B:35:0x00b6, B:37:0x00d3, B:40:0x00da, B:41:0x00e9, B:43:0x00f2, B:46:0x00fa, B:49:0x0101, B:50:0x0109, B:52:0x010f, B:54:0x011d, B:56:0x0129, B:59:0x012f, B:60:0x0134, B:61:0x0138), top: B:80:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:57:0x012c  */
        /* JADX WARN: Code duplicated, block: B:59:0x012f A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003c, B:30:0x0094, B:32:0x0098, B:34:0x00af, B:35:0x00b6, B:37:0x00d3, B:40:0x00da, B:41:0x00e9, B:43:0x00f2, B:46:0x00fa, B:49:0x0101, B:50:0x0109, B:52:0x010f, B:54:0x011d, B:56:0x0129, B:59:0x012f, B:60:0x0134, B:61:0x0138), top: B:80:0x003c }] */
        /* JADX WARN: Code duplicated, block: B:89:0x011d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0109 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x016c, code lost:
        
            if (kotlinx.coroutines.f.c(r13, r0, r12) == r3) goto L75;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 374
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1900340185") ? iSurgeon.surgeon$dispatch("-1900340185", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$isInitialized$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$isInitialized$1", f = "FirstScreenFloors.kt", i = {0}, l = {172}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class C02641 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ Ref.BooleanRef $result;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02641(Ref.BooleanRef booleanRef, e<? super C02641> eVar) {
            super(2, eVar);
            this.$result = booleanRef;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-153909132") ? (e) iSurgeon.surgeon$dispatch("-153909132", new Object[]{this, obj, eVar}) : FirstScreenFloors.this.new C02641(this.$result, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            Ref.BooleanRef booleanRef;
            FirstScreenFloors firstScreenFloors;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2002557454")) {
                return iSurgeon.surgeon$dispatch("-2002557454", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                g.b(obj);
                aVar = FirstScreenFloors.this.mutex;
                Ref.BooleanRef booleanRef2 = this.$result;
                FirstScreenFloors firstScreenFloors2 = FirstScreenFloors.this;
                this.L$0 = aVar;
                this.L$1 = booleanRef2;
                this.L$2 = firstScreenFloors2;
                this.label = 1;
                if (aVar.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                booleanRef = booleanRef2;
                firstScreenFloors = firstScreenFloors2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                firstScreenFloors = (FirstScreenFloors) this.L$2;
                booleanRef = (Ref.BooleanRef) this.L$1;
                aVar = (a) this.L$0;
                g.b(obj);
            }
            try {
                booleanRef.element = firstScreenFloors.isInited;
                l lVar = l.a;
                return l.a;
            } finally {
                aVar.b((Object) null);
            }
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1634579711") ? iSurgeon.surgeon$dispatch("-1634579711", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$update$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors$update$1", f = "FirstScreenFloors.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT}, m = "invokeSuspend", n = {}, s = {})
    public static final class C02651 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ long $newVersion;
        final /* synthetic */ JSONObject $oriData;
        int label;
        final /* synthetic */ FirstScreenFloors this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02651(JSONObject jSONObject, FirstScreenFloors firstScreenFloors, long j, e<? super C02651> eVar) {
            super(2, eVar);
            this.$oriData = jSONObject;
            this.this$0 = firstScreenFloors;
            this.$newVersion = j;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1257991677") ? (e) iSurgeon.surgeon$dispatch("1257991677", new Object[]{this, obj, eVar}) : new C02651(this.$oriData, this.this$0, this.$newVersion, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            l lVar;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "696571017")) {
                return iSurgeon.surgeon$dispatch("696571017", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    g.b(obj);
                    JSONObject jSONObject2 = this.$oriData;
                    FirstScreenFloors firstScreenFloors = this.this$0;
                    long j = this.$newVersion;
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("page");
                    lVar = null;
                    JSONArray jSONArray = (jSONObject3 == null || (jSONObject = jSONObject3.getJSONObject("structure")) == null) ? null : jSONObject.getJSONArray("root_0");
                    if (jSONArray != null) {
                        ArrayList arrayList = new ArrayList(s.m(jSONArray));
                        Iterator it = jSONArray.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().toString());
                        }
                        List listD = b.a.d(arrayList);
                        if (listD != null) {
                            this.label = 1;
                            if (firstScreenFloors.doUpdate(jSONObject2, listD, j, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    Result.constructor-impl(lVar);
                    return l.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
                lVar = l.a;
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-312308520") ? iSurgeon.surgeon$dispatch("-312308520", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    public FirstScreenFloors(@NotNull String str) {
        i.f(str, "id");
        this.id = str;
        this.version = -1L;
        this.fSFloorList = new ArrayList();
        this.fSFloorContainerInfoMap = new LinkedHashMap();
        this.mutex = new kotlinx.coroutines.sync.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object doUpdate(JSONObject jSONObject, List<String> list, long j, e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118512580")) {
            return iSurgeon.surgeon$dispatch("-2118512580", new Object[]{this, jSONObject, list, Long.valueOf(j), eVar});
        }
        Object objC = f.c(q0.b, new AnonymousClass2(jSONObject, this, list, j, null), eVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : l.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initData$default(FirstScreenFloors firstScreenFloors, kv1.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        firstScreenFloors.initData(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFSFloorList(List<String> newFloorList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543929842")) {
            iSurgeon.surgeon$dispatch("1543929842", new Object[]{this, newFloorList});
            return;
        }
        List<String> list = newFloorList;
        if (list.isEmpty()) {
            return;
        }
        this.fSFloorList.clear();
        this.fSFloorList.addAll(list);
    }

    @NotNull
    public final Map<String, JSONObject> getFloorContainerInfoMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1585231705") ? (Map) iSurgeon.surgeon$dispatch("-1585231705", new Object[]{this}) : this.fSFloorContainerInfoMap;
    }

    @NotNull
    public final List<String> getFloorList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-898392218") ? (List) iSurgeon.surgeon$dispatch("-898392218", new Object[]{this}) : this.fSFloorList;
    }

    @NotNull
    public final String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1604533308") ? (String) iSurgeon.surgeon$dispatch("1604533308", new Object[]{this}) : this.id;
    }

    public final long getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "228653415") ? ((Long) iSurgeon.surgeon$dispatch("228653415", new Object[]{this})).longValue() : this.version;
    }

    public final void initData(@Nullable kv1.a<l> afterInitAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637110878")) {
            iSurgeon.surgeon$dispatch("-1637110878", new Object[]{this, afterInitAction});
        } else {
            if (this.isInited) {
                return;
            }
            f.a(f0.a(q0.b), (z) null, (CoroutineStart) null, new AnonymousClass1(afterInitAction, null), 3);
        }
    }

    public final boolean isInitialized() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086846961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2086846961", new Object[]{this})).booleanValue();
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z = this.isInited;
        booleanRef.element = z;
        if (!z) {
            ax1.b bVar = q0.a;
            f.a(f0.a(u.a), (z) null, (CoroutineStart) null, new C02641(booleanRef, null), 3);
        }
        return booleanRef.element;
    }

    public final void update(@NotNull JSONObject oriData, long newVersion) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330224448")) {
            iSurgeon.surgeon$dispatch("-1330224448", new Object[]{this, oriData, Long.valueOf(newVersion)});
        } else {
            i.f(oriData, "oriData");
            f.a(f0.a(q0.b), (z) null, (CoroutineStart) null, new C02651(oriData, this, newVersion, null), 3);
        }
    }
}
