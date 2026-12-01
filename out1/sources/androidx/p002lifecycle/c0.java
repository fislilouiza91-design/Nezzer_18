package androidx.p002lifecycle;

import com.alibaba.global.payment.sdk.repo.PaymentRepository$submit$1;
import kotlin.coroutines.e;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c0<T> {
    @Nullable
    Object a(@NotNull LiveData liveData, @NotNull PaymentRepository$submit$1 paymentRepository$submit$1);

    @Nullable
    Object emit(T t7, @NotNull e<? super l> eVar);
}
