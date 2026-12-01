package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class ShadingRepository$request$1 extends Lambda implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ i $callback;
    final /* synthetic */ p $request;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadingRepository$request$1(m mVar, p pVar, i iVar) {
        super(0);
        this.this$0 = mVar;
        this.$request = pVar;
        this.$callback = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m392invoke$lambda0(m mVar, final i iVar, final j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377621608")) {
            iSurgeon.surgeon$dispatch("377621608", new Object[]{mVar, iVar, jVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(iVar, "$callback");
        kotlin.jvm.internal.i.f(jVar, "result");
        mVar.e.set(false);
        mVar.d.invoke(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingRepository$request$1$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m394invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m394invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-794913680")) {
                    iSurgeon2.surgeon$dispatch("-794913680", new Object[]{this});
                } else {
                    iVar.a(jVar);
                }
            }
        });
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m393invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m393invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769803894")) {
            iSurgeon.surgeon$dispatch("-769803894", new Object[]{this});
        } else {
            m mVar = this.this$0;
            mVar.a.a(this.$request, new l(mVar, this.$callback));
        }
    }
}
