package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CategoryLv3FloorHolder$bindFoldToggle$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ hx.f $model;
    final /* synthetic */ c $vm;
    final /* synthetic */ CategoryLv3FloorHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryLv3FloorHolder$bindFoldToggle$1(c cVar, CategoryLv3FloorHolder categoryLv3FloorHolder, hx.f fVar) {
        super(0);
        this.$vm = cVar;
        this.this$0 = categoryLv3FloorHolder;
        this.$model = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m339invoke$lambda0(CategoryLv3FloorHolder categoryLv3FloorHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412362783")) {
            iSurgeon.surgeon$dispatch("-412362783", new Object[]{categoryLv3FloorHolder});
        } else {
            i.f(categoryLv3FloorHolder, "this$0");
            ((RecyclerView.ViewHolder) categoryLv3FloorHolder).itemView.requestLayout();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m340invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m340invoke() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "328466040")) {
            iSurgeon.surgeon$dispatch("328466040", new Object[]{this});
            return;
        }
        boolean zW0 = this.$vm.W0();
        CategoryLv3FloorHolder categoryLv3FloorHolder = this.this$0;
        categoryLv3FloorHolder.d.d(this.$model, categoryLv3FloorHolder.U(), zW0);
        this.this$0.T(this.$model, this.$vm.U0());
        this.this$0.S(this.$vm.U0());
        CategoryLv3FloorHolder categoryLv3FloorHolder2 = this.this$0;
        ((RecyclerView.ViewHolder) categoryLv3FloorHolder2).itemView.post(new b(categoryLv3FloorHolder2, i));
    }
}
