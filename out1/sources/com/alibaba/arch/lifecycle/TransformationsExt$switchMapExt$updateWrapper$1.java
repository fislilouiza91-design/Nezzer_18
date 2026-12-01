package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"S1", "S2", "T", "Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class TransformationsExt$switchMapExt$updateWrapper$1 extends Lambda implements kv1.a<kotlin.l> {
    final /* synthetic */ Ref.ObjectRef $d1;
    final /* synthetic */ Ref.ObjectRef $d2;
    final /* synthetic */ d0 $res;
    final /* synthetic */ Ref.ObjectRef $source;
    final /* synthetic */ kv1.p $update;

    public static final class a implements f0 {
        public a() {
        }

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(@Nullable Object obj) {
            TransformationsExt$switchMapExt$updateWrapper$1.this.$res.m(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformationsExt$switchMapExt$updateWrapper$1(kv1.p pVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, d0 d0Var) {
        super(0);
        this.$update = pVar;
        this.$d1 = objectRef;
        this.$d2 = objectRef2;
        this.$source = objectRef3;
        this.$res = d0Var;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m202invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m202invoke() {
        LiveData liveData = (LiveData) this.$update.invoke(this.$d1.element, this.$d2.element);
        LiveData liveData2 = (LiveData) this.$source.element;
        if (liveData2 != liveData) {
            if (liveData2 != null) {
                this.$res.o(liveData2);
            }
            this.$source.element = liveData;
            if (liveData != null) {
                this.$res.n(liveData, new a());
            }
        }
    }
}
