package com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0010\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/categoryfilter/CategoryFilterBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "Lzz/a;", "items", "Lkotlin/Function2;", "Lkotlin/l;", "onItemClick", "bindData", "(Ljava/util/List;Lkv1/p;)V", "updateOptimistic", "(Ljava/util/List;)V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryFilterBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    @Nullable
    public p<? super zz.a, ? super Integer, l> b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryFilterBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindData$default(CategoryFilterBarView categoryFilterBarView, List list, p pVar, int i, Object obj) {
        if ((i & 2) != 0) {
            pVar = null;
        }
        categoryFilterBarView.bindData(list, pVar);
    }

    public final void bindData(@NotNull List<zz.a> items, @Nullable p<? super zz.a, ? super Integer, l> onItemClick) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1632158498")) {
            iSurgeon.surgeon$dispatch("-1632158498", new Object[]{this, items, onItemClick});
            return;
        }
        i.f(items, "items");
        if (onItemClick != null) {
            this.b = onItemClick;
        }
        this.a.submitList(items);
    }

    public final void updateOptimistic(@NotNull List<zz.a> items) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925557814")) {
            iSurgeon.surgeon$dispatch("-1925557814", new Object[]{this, items});
        } else {
            i.f(items, "items");
            this.a.p(items);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryFilterBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ CategoryFilterBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.CategoryFilterBarView$1] */
    @JvmOverloads
    public CategoryFilterBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        LayoutInflater.from(context).inflate(2131559259, (ViewGroup) this, true);
        iy.a aVar = new iy.a(this);
        setImportantForAccessibility(1);
        c cVar = new c(new p<zz.a, Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.CategoryFilterBarView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((zz.a) obj, ((Number) obj2).intValue());
                return l.a;
            }

            public final void invoke(@NotNull zz.a aVar2, int i2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-361317024")) {
                    iSurgeon.surgeon$dispatch("-361317024", new Object[]{this, aVar2, Integer.valueOf(i2)});
                    return;
                }
                i.f(aVar2, "item");
                p pVar = CategoryFilterBarView.this.b;
                if (pVar != null) {
                    pVar.invoke(aVar2, Integer.valueOf(i2));
                }
            }
        });
        this.a = cVar;
        RecyclerView recyclerViewB = aVar.b(2131362662);
        if (recyclerViewB != null) {
            recyclerViewB.setLayoutManager(new LinearLayoutManager(context, 0, false));
            recyclerViewB.setAdapter(cVar);
            recyclerViewB.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
    }
}
