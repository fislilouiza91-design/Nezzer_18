package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavDisplayType;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/SmartNavBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/c;", "viewModel", "Lkotlin/Function2;", "Lf00/a;", "Lkotlin/l;", "onItemClick", "bindData", "(Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/c;Lkv1/p;)V", "updateOptimistic", "(Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/c;)V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SmartNavBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @Nullable
    public p<? super f00.a, ? super Integer, l> b;

    @NotNull
    public final RecyclerView c;

    @NotNull
    public final ImageView d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartNavBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindData$default(SmartNavBarView smartNavBarView, c cVar, p pVar, int i, Object obj) {
        if ((i & 2) != 0) {
            pVar = null;
        }
        smartNavBarView.bindData(cVar, pVar);
    }

    public final void bindData(@NotNull c viewModel, @Nullable p<? super f00.a, ? super Integer, l> onItemClick) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580266563")) {
            iSurgeon.surgeon$dispatch("580266563", new Object[]{this, viewModel, onItemClick});
            return;
        }
        i.f(viewModel, "viewModel");
        if (onItemClick != null) {
            this.b = onItemClick;
        }
        boolean z = viewModel.b1() == SmartNavSubType.SMART_FILTER && viewModel.U0() == SmartNavDisplayType.TEXT;
        this.d.setVisibility(z ? 0 : 8);
        float f = getContext().getResources().getDisplayMetrics().density;
        this.c.setPadding(z ? (int) (28 * f) : 0, 0, 0, (int) (6 * f));
        int i = z ? 0 : (int) (8 * f);
        b bVar = this.a;
        bVar.t(i);
        bVar.submitList(e.a.a(viewModel));
    }

    public final void updateOptimistic(@NotNull c viewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331722899")) {
            iSurgeon.surgeon$dispatch("-331722899", new Object[]{this, viewModel});
        } else {
            i.f(viewModel, "viewModel");
            this.a.submitList(e.a.a(viewModel));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartNavBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ SmartNavBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.aliexpress.android.aesearch.srp.module.appbar.smartnav.SmartNavBarView$adapter$1] */
    @JvmOverloads
    public SmartNavBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        b bVar = new b(new kv1.l<d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.SmartNavBarView$adapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((d) obj);
                return l.a;
            }

            public final void invoke(@NotNull d dVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "275655422")) {
                    iSurgeon.surgeon$dispatch("275655422", new Object[]{this, dVar});
                    return;
                }
                i.f(dVar, "model");
                p pVar = this.this$0.b;
                if (pVar != null) {
                    pVar.invoke(dVar.g(), Integer.valueOf(dVar.c()));
                }
            }
        });
        this.a = bVar;
        setImportantForAccessibility(1);
        setBackgroundColor(-1);
        float f = context.getResources().getDisplayMetrics().density;
        View recyclerView = new RecyclerView(context);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(bVar);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setOverScrollMode(2);
        recyclerView.setClipToPadding(true);
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.c = recyclerView;
        addView(recyclerView);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131233963);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setVisibility(8);
        int i2 = (int) (16 * f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 16;
        layoutParams.setMarginStart((int) (8 * f));
        layoutParams.bottomMargin = (int) (3 * f);
        imageView.setLayoutParams(layoutParams);
        this.d = imageView;
        addView(imageView);
    }
}
