package com.aliexpress.android.aesearch.category.module.content.feedback;

import com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class NegativeFeedbackDismissHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final NegativeFeedbackDismissHelper a = new NegativeFeedbackDismissHelper();

    @NotNull
    public static final e b = f.b(new a<Class<?>>() { // from class: com.aliexpress.android.aesearch.category.module.content.feedback.NegativeFeedbackDismissHelper$managerClass$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Class<?> m335invoke() {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "589034508")) {
                return (Class) iSurgeon.surgeon$dispatch("589034508", new Object[]{this});
            }
            NegativeFeedbackDismissHelper negativeFeedbackDismissHelper = NegativeFeedbackDismissHelper.a;
            try {
                obj = Result.constructor-impl(NegativeFeedBackManager.class);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            return (Class) obj;
        }
    });

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540788202")) {
            iSurgeon.surgeon$dispatch("-540788202", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Class cls = InstrumentAPI.support(iSurgeon2, "675083906") ? (Class) iSurgeon2.surgeon$dispatch("675083906", new Object[]{this}) : (Class) b.getValue();
        if (cls == null) {
            return;
        }
        try {
            Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                return;
            }
            Object objInvoke2 = cls.getMethod("hasNegativeFeedBackView", new Class[0]).invoke(objInvoke, new Object[0]);
            if (i.a(objInvoke2 instanceof Boolean ? (Boolean) objInvoke2 : null, Boolean.TRUE)) {
                cls.getMethod("removeFeedBack", new Class[0]).invoke(objInvoke, new Object[0]);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
