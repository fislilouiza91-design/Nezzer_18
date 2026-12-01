package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kv1.r;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003\"\u0004\b\u0004\u0010\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"S1", "S2", "S3", "S4", "T", "Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class TransformationsExt$switchMapExt$updateWrapper$3 extends Lambda implements kv1.a<kotlin.l> {
    final /* synthetic */ Ref.ObjectRef $d1;
    final /* synthetic */ Ref.ObjectRef $d2;
    final /* synthetic */ Ref.ObjectRef $d3;
    final /* synthetic */ Ref.ObjectRef $d4;
    final /* synthetic */ d0 $res;
    final /* synthetic */ Ref.ObjectRef $source;
    final /* synthetic */ r $update;

    public static final class a implements f0 {
        public a() {
        }

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(@Nullable Object obj) {
            TransformationsExt$switchMapExt$updateWrapper$3.this.$res.m(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformationsExt$switchMapExt$updateWrapper$3(r rVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, d0 d0Var) {
        super(0);
        this.$update = rVar;
        this.$d1 = objectRef;
        this.$d2 = objectRef2;
        this.$d3 = objectRef3;
        this.$d4 = objectRef4;
        this.$source = objectRef5;
        this.$res = d0Var;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m204invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m204invoke() {
        LiveData liveData = (LiveData) this.$update.invoke(this.$d1.element, this.$d2.element, this.$d3.element, this.$d4.element);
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
