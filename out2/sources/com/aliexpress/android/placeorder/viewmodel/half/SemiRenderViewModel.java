package com.aliexpress.android.placeorder.viewmodel.half;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase;
import com.aliexpress.android.placeorder.usecase.b;
import com.aliexpress.android.placeorder.usecase.d;
import com.aliexpress.android.placeorder.usecase.half.e;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.taobao.tao.log.TLog;
import d80.g;
import d80.h;
import f80.c;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SemiRenderViewModel extends PlaceOrderViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a R = new a();

    @NotNull
    public final e Q;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull com.aliexpress.android.placeorder.viewmodel.half.a aVar, @NotNull h hVar, @NotNull SemiRenderViewModel$loadSemi$1.AnonymousClass2 anonymousClass2, @NotNull SemiRenderViewModel$loadSemi$1.AnonymousClass3 anonymousClass3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-160700329")) {
                iSurgeon.surgeon$dispatch("-160700329", new Object[]{this, aVar, hVar, anonymousClass2, anonymousClass3});
                return;
            }
            i.f(aVar, "route");
            i.f(hVar, "sharedStore");
            if (aVar instanceof com.aliexpress.android.placeorder.viewmodel.half.a.b) {
                hVar.i0();
                hVar.e0();
                anonymousClass2.invoke(((com.aliexpress.android.placeorder.viewmodel.half.a.b) aVar).a());
            } else if (aVar instanceof com.aliexpress.android.placeorder.viewmodel.half.a.C0080a) {
                anonymousClass3.invoke();
            }
        }

        @NotNull
        public final com.aliexpress.android.placeorder.viewmodel.half.a b(@Nullable c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-278716033")) {
                return (com.aliexpress.android.placeorder.viewmodel.half.a) iSurgeon.surgeon$dispatch("-278716033", new Object[]{this, cVar});
            }
            return cVar != null ? new com.aliexpress.android.placeorder.viewmodel.half.a.b(cVar.a()) : com.aliexpress.android.placeorder.viewmodel.half.a.C0080a.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemiRenderViewModel(@NotNull e eVar, @NotNull d dVar, @NotNull com.aliexpress.android.placeorder.usecase.c cVar, @NotNull com.aliexpress.android.placeorder.usecase.a aVar, @NotNull SubmitOrderUseCase submitOrderUseCase, @NotNull h hVar, @NotNull g gVar, @NotNull Context context, @Nullable b bVar) {
        super(dVar, cVar, aVar, submitOrderUseCase, hVar, gVar, context, bVar, false);
        i.f(dVar, "parseIntentUseCase");
        i.f(cVar, "loadPageUseCase");
        i.f(aVar, "asyncRefreshUseCase");
        this.Q = eVar;
        hVar.d0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1] */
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
    public final void X1(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820124573")) {
            iSurgeon.surgeon$dispatch("1820124573", new Object[]{this, map});
        } else {
            i.f(map, "routeParams");
            this.Q.a(map, f1(), new l<c, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((c) obj);
                    return kotlin.l.a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1$2] */
                /* JADX WARN: Type inference failed for: r3v2, types: [com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1$3] */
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
                public final void invoke(@Nullable c cVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1655229815")) {
                        iSurgeon2.surgeon$dispatch("1655229815", new Object[]{this, cVar});
                        return;
                    }
                    SemiRenderViewModel.a aVar = SemiRenderViewModel.R;
                    a aVarB = aVar.b(cVar);
                    try {
                        TLog.logi("SemiPrefetch", "stage=ROUTE route=".concat(aVarB instanceof a.b ? "CACHE" : "NETWORK"));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                    h hVarU1 = this.this$0.u1();
                    final SemiRenderViewModel semiRenderViewModel = this.this$0;
                    final Map<String, String> map2 = map;
                    ?? r2 = new l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1.2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((JSONObject) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull JSONObject jSONObject) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1807637585")) {
                                iSurgeon3.surgeon$dispatch("-1807637585", new Object[]{this, jSONObject});
                                return;
                            }
                            i.f(jSONObject, "response");
                            semiRenderViewModel.G1(map2);
                            semiRenderViewModel.I1(jSONObject);
                            semiRenderViewModel.S1();
                        }
                    };
                    final SemiRenderViewModel semiRenderViewModel2 = this.this$0;
                    final Map<String, String> map3 = map;
                    aVar.a(aVarB, hVarU1, r2, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.half.SemiRenderViewModel$loadSemi$1.3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m950invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m950invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "702311616")) {
                                iSurgeon3.surgeon$dispatch("702311616", new Object[]{this});
                            } else {
                                semiRenderViewModel2.D1(map3);
                            }
                        }
                    });
                }
            });
        }
    }
}
