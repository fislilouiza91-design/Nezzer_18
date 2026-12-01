package com.aliexpress.android.aesearch.recommend.common;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.service.recommend.ICommonRecommendModuleService;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import lz.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/common/CommonRecommendModuleServiceImpl;", "Lcom/aliexpress/android/aesearch/service/recommend/ICommonRecommendModuleService;", "Lcom/aliexpress/android/aesearch/recommend/common/CommonRecommendModuleServiceImpl$a;", "coordinatorFactory", "<init>", "(Lcom/aliexpress/android/aesearch/recommend/common/CommonRecommendModuleServiceImpl$a;)V", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Lcom/aliexpress/framework/base/AEBasicFragment;", "fragment", "Llz/b;", ManifestProperty.FetchType.CONFIG, "Llz/c;", "hostCallback", "Llz/a;", "createBridge", "(Lcom/aliexpress/framework/base/AEBasicFragment;Llz/b;Llz/c;)Llz/a;", "Lcom/aliexpress/android/aesearch/recommend/common/CommonRecommendModuleServiceImpl$a;", "a", "b", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRecommendModuleServiceImpl extends ICommonRecommendModuleService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final a coordinatorFactory;

    public interface a {
        @NotNull
        CommonRecommendCoordinator a(@NotNull AEBasicFragment aEBasicFragment, @NotNull lz.b bVar, @NotNull c cVar);
    }

    public static final class b implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final b a = new b();

        @Override // com.aliexpress.android.aesearch.recommend.common.CommonRecommendModuleServiceImpl.a
        @NotNull
        public final CommonRecommendCoordinator a(@NotNull AEBasicFragment aEBasicFragment, @NotNull lz.b bVar, @NotNull c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "406389459") ? (CommonRecommendCoordinator) iSurgeon.surgeon$dispatch("406389459", new Object[]{this, aEBasicFragment, bVar, cVar}) : new CommonRecommendCoordinator(aEBasicFragment, bVar, cVar);
        }
    }

    public CommonRecommendModuleServiceImpl(@NotNull a aVar) {
        i.f(aVar, "coordinatorFactory");
        this.coordinatorFactory = aVar;
    }

    @Override // com.aliexpress.android.aesearch.service.recommend.ICommonRecommendModuleService
    @NotNull
    public lz.a createBridge(@NotNull AEBasicFragment fragment, @NotNull lz.b config, @NotNull c hostCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1781159784")) {
            return (lz.a) iSurgeon.surgeon$dispatch("1781159784", new Object[]{this, fragment, config, hostCallback});
        }
        i.f(fragment, "fragment");
        i.f(config, ManifestProperty.FetchType.CONFIG);
        i.f(hostCallback, "hostCallback");
        return this.coordinatorFactory.a(fragment, config, hostCallback);
    }

    @Override // com.aliexpress.android.aesearch.service.recommend.ICommonRecommendModuleService
    public void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210512800")) {
            iSurgeon.surgeon$dispatch("-1210512800", new Object[]{this, application});
        } else {
            i.f(application, "application");
        }
    }

    public CommonRecommendModuleServiceImpl() {
        this(b.a);
    }
}
