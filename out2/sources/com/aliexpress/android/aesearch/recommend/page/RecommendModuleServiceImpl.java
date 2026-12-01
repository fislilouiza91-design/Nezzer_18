package com.aliexpress.android.aesearch.recommend.page;

import android.app.Application;
import android.content.Context;
import bz.d;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import lz.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002!\"B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006#"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/page/RecommendModuleServiceImpl;", "Lcom/aliexpress/android/aesearch/service/recommend/IRecommendModuleService;", "Lcom/aliexpress/android/aesearch/recommend/page/RecommendModuleServiceImpl$a;", "coordinatorFactory", "<init>", "(Lcom/aliexpress/android/aesearch/recommend/page/RecommendModuleServiceImpl$a;)V", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Lcom/aliexpress/framework/base/AEBasicFragment;", "fragment", InitSecurityBridge.BLANK_STRING, "bizType", "Llz/f;", "hostCallback", "Llz/e;", "createBridge", "(Lcom/aliexpress/framework/base/AEBasicFragment;Ljava/lang/String;Llz/f;)Llz/e;", "spmUrl", InitSecurityBridge.BLANK_STRING, "Lcom/alibaba/fastjson/JSONObject;", "buildInitialRequestParams", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "loadSnapshotData", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;", "Lcom/aliexpress/android/aesearch/recommend/page/RecommendModuleServiceImpl$a;", "a", "b", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RecommendModuleServiceImpl extends IRecommendModuleService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final a coordinatorFactory;

    public interface a {
        @NotNull
        RecommendCoordinator a(@NotNull AEBasicFragment aEBasicFragment, @NotNull String str, @NotNull f fVar);
    }

    public static final class b implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final b a = new b();

        @Override // com.aliexpress.android.aesearch.recommend.page.RecommendModuleServiceImpl.a
        @NotNull
        public final RecommendCoordinator a(@NotNull AEBasicFragment aEBasicFragment, @NotNull String str, @NotNull f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "286913337") ? (RecommendCoordinator) iSurgeon.surgeon$dispatch("286913337", new Object[]{this, aEBasicFragment, str, fVar}) : new RecommendCoordinator(aEBasicFragment, str, fVar);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.page.RecommendModuleServiceImpl$loadSnapshotData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/e0;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendModuleServiceImpl$loadSnapshotData$1", f = "RecommendModuleServiceImpl.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements p<e0, e<? super List<? extends IAncItemModel>>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a $cacheUseCase;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a aVar, Context context, e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$cacheUseCase = aVar;
            this.$context = context;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1431383567") ? (e) iSurgeon.surgeon$dispatch("-1431383567", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.$cacheUseCase, this.$context, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-629904619")) {
                return iSurgeon.surgeon$dispatch("-629904619", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                g.b(obj);
                com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a aVar = this.$cacheUseCase;
                Context context = this.$context;
                this.label = 1;
                obj = aVar.d(context, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            i.d(obj, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.anc.core.container.pojo.IAncItemModel>");
            return (List) obj;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super List<? extends IAncItemModel>> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1170262940") ? iSurgeon.surgeon$dispatch("-1170262940", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    public RecommendModuleServiceImpl(@NotNull a aVar) {
        i.f(aVar, "coordinatorFactory");
        this.coordinatorFactory = aVar;
    }

    @Override // com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService
    @NotNull
    public Map<String, JSONObject> buildInitialRequestParams(@NotNull String bizType, @NotNull String spmUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243442986")) {
            return (Map) iSurgeon.surgeon$dispatch("-1243442986", new Object[]{this, bizType, spmUrl});
        }
        i.f(bizType, "bizType");
        i.f(spmUrl, "spmUrl");
        return new iz.b().a(bizType, "recommendThemeTab", spmUrl, null);
    }

    @Override // com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService
    @NotNull
    public lz.e createBridge(@NotNull AEBasicFragment fragment, @NotNull String bizType, @NotNull f hostCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024806000")) {
            return (lz.e) iSurgeon.surgeon$dispatch("-1024806000", new Object[]{this, fragment, bizType, hostCallback});
        }
        i.f(fragment, "fragment");
        i.f(bizType, "bizType");
        i.f(hostCallback, "hostCallback");
        return this.coordinatorFactory.a(fragment, bizType, hostCallback);
    }

    public void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219483889")) {
            iSurgeon.surgeon$dispatch("1219483889", new Object[]{this, application});
        } else {
            i.f(application, "application");
        }
    }

    @Override // com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService
    @NotNull
    public List<IAncItemModel> loadSnapshotData(@NotNull Context context, @NotNull String bizType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526239969")) {
            return (List) iSurgeon.surgeon$dispatch("-526239969", new Object[]{this, context, bizType});
        }
        i.f(context, "context");
        i.f(bizType, "bizType");
        d dVar = new d(bizType);
        if (!dVar.a()) {
            return EmptyList.INSTANCE;
        }
        try {
            return (List) kotlinx.coroutines.f.b(new AnonymousClass1(new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a(dVar), context, null));
        } catch (Exception unused) {
            return EmptyList.INSTANCE;
        }
    }

    public RecommendModuleServiceImpl() {
        this(b.a);
    }
}
