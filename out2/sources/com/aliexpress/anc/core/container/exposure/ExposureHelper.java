package com.aliexpress.anc.core.container.exposure;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.base.AbstractVH;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ExposureHelper implements com.aliexpress.anc.core.container.exposure.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ANCContainerView a;

    @NotNull
    public final e b = f.b(new kv1.a<RecyclerView>() { // from class: com.aliexpress.anc.core.container.exposure.ExposureHelper$mRecyclerView$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RecyclerView m77invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "981089105") ? (RecyclerView) iSurgeon.surgeon$dispatch("981089105", new Object[]{this}) : this.this$0.a.getRecyclerView();
        }
    });

    @NotNull
    public final e c = f.b(new kv1.a<Handler>() { // from class: com.aliexpress.anc.core.container.exposure.ExposureHelper$mHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m76invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-223840318") ? (Handler) iSurgeon.surgeon$dispatch("-223840318", new Object[]{this}) : new Handler(Looper.getMainLooper(), new ExposureHelper.a(new WeakReference(this.this$0)));
        }
    });

    @NotNull
    public final ArrayList<Integer> d = new ArrayList<>();

    @NotNull
    public final e e = f.b(new kv1.a<ANCAdapterHelper>() { // from class: com.aliexpress.anc.core.container.exposure.ExposureHelper$adapterHelper$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ANCAdapterHelper m75invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1032211222") ? (ANCAdapterHelper) iSurgeon.surgeon$dispatch("-1032211222", new Object[]{this}) : this.this$0.a.getAdapterHelper();
        }
    });

    @NotNull
    public final LinkedHashMap f = new LinkedHashMap();

    @NotNull
    public final b g = new b();

    @NotNull
    public final com.aliexpress.anc.core.container.exposure.a h = new View.OnLayoutChangeListener() { // from class: com.aliexpress.anc.core.container.exposure.a
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ExposureHelper.g(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    };

    public static final class a implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WeakReference<ExposureHelper> a;

        public a(@NotNull WeakReference<ExposureHelper> weakReference) {
            this.a = weakReference;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NotNull Message message) {
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-273488793")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-273488793", new Object[]{this, message})).booleanValue();
            }
            i.f(message, "msg");
            if (message.what != 0) {
                return false;
            }
            try {
                ExposureHelper exposureHelper = this.a.get();
                if (exposureHelper == null) {
                    lVar = null;
                } else {
                    ExposureHelper.h(exposureHelper);
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            return true;
        }
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1875144015")) {
                iSurgeon.surgeon$dispatch("1875144015", new Object[]{this});
                return;
            }
            ExposureHelper exposureHelper = ExposureHelper.this;
            exposureHelper.c();
            RecyclerView recyclerViewJ = exposureHelper.j();
            if (recyclerViewJ == null || (viewTreeObserver = recyclerViewJ.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.aliexpress.anc.core.container.exposure.a] */
    public ExposureHelper(@NotNull ANCContainerView aNCContainerView) {
        this.a = aNCContainerView;
    }

    public static void g(ExposureHelper exposureHelper, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749754896")) {
            iSurgeon.surgeon$dispatch("-1749754896", new Object[]{exposureHelper, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
        } else {
            i.f(exposureHelper, "this$0");
            exposureHelper.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    public static final void h(ExposureHelper exposureHelper) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094933646")) {
            iSurgeon.surgeon$dispatch("1094933646", new Object[]{exposureHelper});
            return;
        }
        if (exposureHelper.j() == null) {
            return;
        }
        for (AbstractANCViewHolder abstractANCViewHolder : exposureHelper.f.keySet()) {
            Rect rectA = exposureHelper.a(abstractANCViewHolder);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1762810087")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1762810087", new Object[]{exposureHelper, abstractANCViewHolder})).booleanValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                List<dt.a> listS = (InstrumentAPI.support(iSurgeon3, "-449918702") ? (ANCAdapterHelper) iSurgeon3.surgeon$dispatch("-449918702", new Object[]{exposureHelper}) : (ANCAdapterHelper) exposureHelper.e.getValue()).g().s();
                int bindingAdapterPosition = abstractANCViewHolder.getBindingAdapterPosition();
                if (bindingAdapterPosition < 0 || bindingAdapterPosition >= listS.size()) {
                    zBooleanValue = false;
                } else {
                    dt.a aVar = listS.get(bindingAdapterPosition);
                    IAncItemModel iAncItemModel = aVar instanceof IAncItemModel ? (IAncItemModel) aVar : null;
                    if ((iAncItemModel != null && iAncItemModel.isScrollable()) || abstractANCViewHolder.isExposureAlways()) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                }
            }
            AbstractVH.exposure$default(abstractANCViewHolder, true, rectA, zBooleanValue, false, 8, null);
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    @NotNull
    public final Rect a(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591644958")) {
            return (Rect) iSurgeon.surgeon$dispatch("1591644958", new Object[]{this, abstractANCViewHolder});
        }
        i.f(abstractANCViewHolder, "vh");
        Rect visibleRect = abstractANCViewHolder.getVisibleRect();
        if (!((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.getLocalVisibleRect(visibleRect)) {
            visibleRect.setEmpty();
        }
        return visibleRect;
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void b(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600683510")) {
            iSurgeon.surgeon$dispatch("-1600683510", new Object[]{this, abstractANCViewHolder});
        } else {
            ((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.removeOnLayoutChangeListener(this.h);
            this.f.remove(abstractANCViewHolder);
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793084356")) {
            iSurgeon.surgeon$dispatch("-1793084356", new Object[]{this});
            return;
        }
        if (i().hasMessages(0)) {
            return;
        }
        Handler handlerI = i();
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        l lVar = l.a;
        handlerI.sendMessageDelayed(messageObtain, 200L);
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612645952")) {
            iSurgeon.surgeon$dispatch("1612645952", new Object[]{this});
        } else {
            i().removeCallbacksAndMessages(null);
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234616334")) {
            iSurgeon.surgeon$dispatch("-1234616334", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void e(@Nullable o oVar) {
        ViewTreeObserver viewTreeObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913519776")) {
            iSurgeon.surgeon$dispatch("1913519776", new Object[]{this, oVar});
            return;
        }
        this.d.clear();
        RecyclerView recyclerViewJ = j();
        if (recyclerViewJ == null || (viewTreeObserver = recyclerViewJ.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.g);
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void f(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743909623")) {
            iSurgeon.surgeon$dispatch("1743909623", new Object[]{this, abstractANCViewHolder});
        } else {
            ((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.addOnLayoutChangeListener(this.h);
            this.f.put(abstractANCViewHolder, abstractANCViewHolder.getVisibleRect());
        }
    }

    public final Handler i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "655459148") ? (Handler) iSurgeon.surgeon$dispatch("655459148", new Object[]{this}) : (Handler) this.c.getValue();
    }

    public final RecyclerView j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1438755113") ? (RecyclerView) iSurgeon.surgeon$dispatch("1438755113", new Object[]{this}) : (RecyclerView) this.b.getValue();
    }
}
