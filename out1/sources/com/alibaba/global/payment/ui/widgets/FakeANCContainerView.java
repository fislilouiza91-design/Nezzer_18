package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.p002lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.base.AbstractVH;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCLifeDelegate;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001f\u0010\u001b¨\u0006 "}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/FakeANCContainerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/aliexpress/anc/core/container/ANCLifeDelegate$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", AHEScrollableLayout.MSG_PROPERTY_data, "Lkotlin/l;", "setBody", "(Ljava/util/List;)V", "Lcom/aliexpress/anc/core/container/ANCAdapterHelper;", "getAdapterHelper", "()Lcom/aliexpress/anc/core/container/ANCAdapterHelper;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "bindObserver", "(Landroidx/lifecycle/Lifecycle;)V", "Lcom/aliexpress/anc/core/container/vm/o;", "ancViewModel", "setViewModel", "(Lcom/aliexpress/anc/core/container/vm/o;)V", "onResume", "()V", "onPause", "onStop", "onDestroy", "onDetachedFromWindow", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FakeANCContainerView extends RecyclerView implements ANCLifeDelegate.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public com.aliexpress.anc.core.container.vm.o f12021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ANCLifeDelegate f12022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final h0 f12023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ANCAdapterHelper f12024d;

    public static final class a implements RecyclerView.OnChildAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1349919910")) {
                iSurgeon.surgeon$dispatch("1349919910", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            FakeANCContainerView fakeANCContainerView = FakeANCContainerView.this;
            AbstractANCViewHolder childViewHolder = fakeANCContainerView.getChildViewHolder(view);
            AbstractANCViewHolder abstractANCViewHolder = childViewHolder instanceof AbstractANCViewHolder ? childViewHolder : null;
            if (abstractANCViewHolder != null) {
                abstractANCViewHolder.onAttachedStateChange(true);
                AbstractVH.exposure$default(abstractANCViewHolder, true, fakeANCContainerView.f12023c.a(abstractANCViewHolder), false, false, 4, (Object) null);
                fakeANCContainerView.f12023c.f(abstractANCViewHolder);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "316413859")) {
                iSurgeon.surgeon$dispatch("316413859", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            FakeANCContainerView fakeANCContainerView = FakeANCContainerView.this;
            AbstractANCViewHolder childViewHolder = fakeANCContainerView.getChildViewHolder(view);
            AbstractANCViewHolder abstractANCViewHolder = childViewHolder instanceof AbstractANCViewHolder ? childViewHolder : null;
            if (abstractANCViewHolder != null) {
                abstractANCViewHolder.onAttachedStateChange(false);
                AbstractVH.exposure$default(abstractANCViewHolder, false, (Rect) null, false, false, 14, (Object) null);
                fakeANCContainerView.f12023c.b(abstractANCViewHolder);
            }
        }
    }

    public static final class b extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(@NotNull RecyclerView recyclerView, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1605758262")) {
                iSurgeon.surgeon$dispatch("1605758262", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
                FakeANCContainerView.this.f12023c.c();
            }
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12027a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12027a = iArr;
        }
    }

    public static final /* synthetic */ class d implements androidx.p002lifecycle.f0, kotlin.jvm.internal.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FakeANCContainerView$observer$1$1 f12028a;

        public d(FakeANCContainerView$observer$1$1 fakeANCContainerView$observer$1$1) {
            this.f12028a = fakeANCContainerView$observer$1$1;
        }

        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1028419180") ? (kotlin.c) iSurgeon.surgeon$dispatch("1028419180", new Object[]{this}) : this.f12028a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "496810487")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("496810487", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof androidx.p002lifecycle.f0) && (obj instanceof kotlin.jvm.internal.f)) {
                return kotlin.jvm.internal.i.a(b(), ((kotlin.jvm.internal.f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "741440430") ? ((Integer) iSurgeon.surgeon$dispatch("741440430", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public FakeANCContainerView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBody(List<? extends IAncItemModel> data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2128575485")) {
            iSurgeon.surgeon$dispatch("2128575485", new Object[]{this, data});
            return;
        }
        ANCAdapterHelper aNCAdapterHelper = this.f12024d;
        aNCAdapterHelper.x(data);
        ct.b bVarG = aNCAdapterHelper.g();
        com.aliexpress.anc.core.container.vm.j jVar = this.f12021a;
        com.aliexpress.anc.core.container.vm.j jVar2 = jVar instanceof com.aliexpress.anc.core.container.vm.j ? jVar : null;
        bVarG.z(jVar2 != null ? jVar2.n1() : null, data);
        this.f12023c.e(this.f12021a);
    }

    public final void a(Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605136637")) {
            iSurgeon.surgeon$dispatch("605136637", new Object[]{this, event});
            return;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            AbstractANCViewHolder abstractANCViewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            AbstractANCViewHolder abstractANCViewHolder = abstractANCViewHolderFindViewHolderForAdapterPosition instanceof AbstractANCViewHolder ? abstractANCViewHolderFindViewHolderForAdapterPosition : null;
            if (abstractANCViewHolder != null) {
                int i10 = c.f12027a[event.ordinal()];
                if (i10 == 1) {
                    abstractANCViewHolder.viewWillAppear();
                } else if (i10 == 2) {
                    abstractANCViewHolder.viewWillDisappear();
                } else if (i10 == 3) {
                    abstractANCViewHolder.ctxStopInternal();
                } else if (i10 == 4) {
                    abstractANCViewHolder.ctxDestroyInternal();
                }
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final void bindObserver(@NotNull Lifecycle lifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68934679")) {
            iSurgeon.surgeon$dispatch("68934679", new Object[]{this, lifecycle});
        } else {
            kotlin.jvm.internal.i.f(lifecycle, "lifecycle");
            lifecycle.a(this.f12022b);
        }
    }

    @NotNull
    public final ANCAdapterHelper getAdapterHelper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1472655467") ? (ANCAdapterHelper) iSurgeon.surgeon$dispatch("-1472655467", new Object[]{this}) : this.f12024d;
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790924021")) {
            iSurgeon.surgeon$dispatch("1790924021", new Object[]{this});
        } else {
            this.f12023c.clear();
            a(Lifecycle.Event.ON_DESTROY);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964671663")) {
            iSurgeon.surgeon$dispatch("1964671663", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            this.f12023c.clear();
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073500679")) {
            iSurgeon.surgeon$dispatch("-2073500679", new Object[]{this});
        } else {
            a(Lifecycle.Event.ON_PAUSE);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793774894")) {
            iSurgeon.surgeon$dispatch("1793774894", new Object[]{this});
        } else {
            a(Lifecycle.Event.ON_RESUME);
        }
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1471320761")) {
            iSurgeon.surgeon$dispatch("1471320761", new Object[]{this});
        } else {
            a(Lifecycle.Event.ON_STOP);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.alibaba.global.payment.ui.widgets.FakeANCContainerView$observer$1$1] */
    @MainThread
    public final void setViewModel(@NotNull com.aliexpress.anc.core.container.vm.o ancViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668293902")) {
            iSurgeon.surgeon$dispatch("-1668293902", new Object[]{this, ancViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(ancViewModel, "ancViewModel");
        if (kotlin.jvm.internal.i.a(this.f12021a, ancViewModel)) {
            return;
        }
        this.f12021a = ancViewModel;
        this.f12024d.t(ancViewModel);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-525360892")) {
            iSurgeon2.surgeon$dispatch("-525360892", new Object[]{this});
            return;
        }
        com.aliexpress.anc.core.container.vm.o oVar = this.f12021a;
        if (oVar != null) {
            oVar.L().f(this.f12022b, new d(new kv1.l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.FakeANCContainerView$observer$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List<? extends IAncItemModel>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(List<? extends IAncItemModel> list) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "712061395")) {
                        iSurgeon3.surgeon$dispatch("712061395", new Object[]{this, list});
                    } else if (list != null) {
                        this.this$0.setBody(list);
                    } else {
                        this.this$0.setBody(EmptyList.INSTANCE);
                    }
                }
            }));
        }
    }

    public /* synthetic */ FakeANCContainerView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FakeANCContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        ANCLifeDelegate aNCLifeDelegate = new ANCLifeDelegate(this);
        this.f12022b = aNCLifeDelegate;
        this.f12023c = new h0(this);
        ANCAdapterHelper aNCAdapterHelper = new ANCAdapterHelper(aNCLifeDelegate);
        setLayoutManager(new LinearLayoutManager(context));
        setAdapter(aNCAdapterHelper.g());
        this.f12024d = aNCAdapterHelper;
        addOnChildAttachStateChangeListener(new a());
        addOnScrollListener(new b());
    }
}
