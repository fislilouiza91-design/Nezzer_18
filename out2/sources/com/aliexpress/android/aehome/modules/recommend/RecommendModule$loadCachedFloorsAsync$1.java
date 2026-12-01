package com.aliexpress.android.aehome.modules.recommend;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aehome.modules.recommend.RecommendModule$loadCachedFloorsAsync$1", f = "RecommendModule.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_STA_STORE_DATA_FILE_MISMATCH}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendModule$loadCachedFloorsAsync$1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ lz.e $bridge;
    final /* synthetic */ a.C0036a $token;
    int label;
    final /* synthetic */ RecommendModule this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.recommend.RecommendModule$loadCachedFloorsAsync$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements kv1.l<e<? super List<? extends IAncItemModel>>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass1(Object obj) {
            super(1, obj, lz.e.class, "loadCachedFloorData", "loadCachedFloorData()Ljava/util/List;", 4);
        }

        @Nullable
        public final Object invoke(@NotNull e<? super List<? extends IAncItemModel>> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "966359849") ? iSurgeon.surgeon$dispatch("966359849", new Object[]{this, eVar}) : RecommendModule$loadCachedFloorsAsync$1.invokeSuspend$loadCachedFloorData((lz.e) ((AdaptedFunctionReference) this).receiver, eVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendModule$loadCachedFloorsAsync$1(RecommendModule recommendModule, a.C0036a c0036a, lz.e eVar, e<? super RecommendModule$loadCachedFloorsAsync$1> eVar2) {
        super(2, eVar2);
        this.this$0 = recommendModule;
        this.$token = c0036a;
        this.$bridge = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$loadCachedFloorData(lz.e eVar, e eVar2) {
        return eVar.e();
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-783977862") ? (e) iSurgeon.surgeon$dispatch("-783977862", new Object[]{this, obj, eVar}) : new RecommendModule$loadCachedFloorsAsync$1(this.this$0, this.$token, this.$bridge, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.aliexpress.android.aehome.modules.recommend.RecommendModule$loadCachedFloorsAsync$1$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491180")) {
            return iSurgeon.surgeon$dispatch("491180", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            g.b(obj);
            a aVar = this.this$0.e;
            a.C0036a c0036a = this.$token;
            ax1.a aVar2 = q0.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bridge);
            final RecommendModule recommendModule = this.this$0;
            final lz.e eVar = this.$bridge;
            ?? r6 = new kv1.l<List<? extends IAncItemModel>, l>() { // from class: com.aliexpress.android.aehome.modules.recommend.RecommendModule$loadCachedFloorsAsync$1.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((List<? extends IAncItemModel>) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull List<? extends IAncItemModel> list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-855431129")) {
                        iSurgeon2.surgeon$dispatch("-855431129", new Object[]{this, list});
                        return;
                    }
                    i.f(list, "floors");
                    RecommendModule recommendModule2 = recommendModule;
                    if (recommendModule2.c == eVar) {
                        recommendModule2.k(list, "home.page.recommend.cachedFloorsReady");
                        vw.e eVar2 = vw.e.a;
                        if (eVar2.f()) {
                            String str = "loadCachedFloorData returned " + list.size() + " floors (cache)";
                            StringBuilder sb = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
                            sb.append("loadCachedFloorData returned " + list.size() + " floors (cache)");
                            System.out.println((Object) sb.toString());
                            if (eVar2.g()) {
                                eVar2.a().add(str);
                            }
                        }
                    }
                }
            };
            this.label = 1;
            if (aVar.c(c0036a, aVar2, anonymousClass1, r6, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1289935675") ? iSurgeon.surgeon$dispatch("1289935675", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
