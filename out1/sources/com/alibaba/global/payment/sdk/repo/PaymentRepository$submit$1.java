package com.alibaba.global.payment.sdk.repo;

import androidx.p002lifecycle.c0;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.arch.i;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/lifecycle/c0;", "Lcom/alibaba/arch/i;", "Lkotlin/Pair;", "Lcom/alibaba/global/payment/sdk/floorcontainer/e;", CodeInputView.EMPTY_TEXT, "Lkotlin/l;", "<anonymous>", "(Landroidx/lifecycle/c0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.alibaba.global.payment.sdk.repo.PaymentRepository$submit$1", f = "PaymentRepository.kt", i = {0, 0}, l = {AgooPushMessageRecallInfo.STATUS_DISMISS_BY_CONFLICT, 113}, m = "invokeSuspend", n = {"$this$liveData", "marker"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nPaymentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRepository.kt\ncom/alibaba/global/payment/sdk/repo/PaymentRepository$submit$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public final class PaymentRepository$submit$1 extends SuspendLambda implements p<c0<i<? extends Pair<? extends e, ? extends byte[]>>>, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Map<String, String> $params;
    final /* synthetic */ hk.a $ultronModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PaymentRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRepository$submit$1(Map<String, String> map, PaymentRepository paymentRepository, hk.a aVar, kotlin.coroutines.e<? super PaymentRepository$submit$1> eVar) {
        super(2, eVar);
        this.$params = map;
        this.this$0 = paymentRepository;
        this.$ultronModel = aVar;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892909311")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("892909311", new Object[]{this, obj, eVar});
        }
        PaymentRepository$submit$1 paymentRepository$submit$1 = new PaymentRepository$submit$1(this.$params, this.this$0, this.$ultronModel, eVar);
        paymentRepository$submit$1.L$0 = obj;
        return paymentRepository$submit$1;
    }

    @Nullable
    public final Object invoke(@NotNull c0<i<Pair<e, byte[]>>> c0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "183422181") ? iSurgeon.surgeon$dispatch("183422181", new Object[]{this, c0Var, eVar}) : create(c0Var, eVar).invokeSuspend(l.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x010c, code lost:
    
        if (r6.a(r12, r11) == r3) goto L27;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.global.payment.sdk.repo.PaymentRepository$submit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
