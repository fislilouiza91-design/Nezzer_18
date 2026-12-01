package com.alibaba.aliexpress.android.search.util.widget.loop;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0017\u001a\u00020\u00102\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/alibaba/aliexpress/android/search/util/widget/loop/LoopRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "e", CodeInputView.EMPTY_TEXT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "Lkotlin/l;", "startAutoScroll", "()V", "stopAutoScroll", "onDestroy", "Lkotlin/Function1;", "listener", "setLoopItemChange", "(Lkv1/l;)V", "a", "module-search-util_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LoopRecyclerView extends RecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public a f7543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public l<? super Integer, kotlin.l> f7544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7545c;

    public static final class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final WeakReference<LoopRecyclerView> f7546a;

        public a(@NotNull LoopRecyclerView loopRecyclerView) {
            super(Looper.getMainLooper());
            this.f7546a = new WeakReference<>(loopRecyclerView);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NotNull Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1544011342")) {
                iSurgeon.surgeon$dispatch("1544011342", new Object[]{this, message});
                return;
            }
            i.f(message, "msg");
            LoopRecyclerView loopRecyclerView = this.f7546a.get();
            if (loopRecyclerView == null || message.what != 1) {
                return;
            }
            LoopRecyclerView.handleAutoScroll$default(loopRecyclerView, false, 1, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoopRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static /* synthetic */ void handleAutoScroll$default(LoopRecyclerView loopRecyclerView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        loopRecyclerView.a(z10);
    }

    public final void a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630651070")) {
            iSurgeon.surgeon$dispatch("630651070", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            int i10 = iFindFirstVisibleItemPosition + 1;
            if (!z10) {
                smoothScrollToPosition(i10);
            }
            a aVar = this.f7543a;
            if (aVar != null) {
                aVar.sendEmptyMessageDelayed(1, 3000L);
            }
            l<? super Integer, kotlin.l> lVar = this.f7544b;
            if (lVar != null) {
                if (!z10) {
                    iFindFirstVisibleItemPosition = i10;
                }
                lVar.invoke(Integer.valueOf(iFindFirstVisibleItemPosition));
            }
        }
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038788245")) {
            iSurgeon.surgeon$dispatch("1038788245", new Object[]{this});
            return;
        }
        a aVar = this.f7543a;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
        }
        this.f7543a = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent e10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171841717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-171841717", new Object[]{this, e10})).booleanValue();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent e10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473504391")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-473504391", new Object[]{this, e10})).booleanValue();
        }
        return false;
    }

    public final void setLoopItemChange(@NotNull l<? super Integer, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123264589")) {
            iSurgeon.surgeon$dispatch("1123264589", new Object[]{this, listener});
        } else {
            i.f(listener, "listener");
            this.f7544b = listener;
        }
    }

    public final void startAutoScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636549326")) {
            iSurgeon.surgeon$dispatch("-1636549326", new Object[]{this});
            return;
        }
        if (this.f7545c) {
            return;
        }
        this.f7545c = true;
        a aVar = this.f7543a;
        if (aVar != null) {
            aVar.sendEmptyMessageDelayed(1, 3000L);
        } else {
            this.f7543a = new a(this);
            a(true);
        }
    }

    public final void stopAutoScroll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352182396")) {
            iSurgeon.surgeon$dispatch("1352182396", new Object[]{this});
        } else if (this.f7545c) {
            a aVar = this.f7543a;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.f7545c = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoopRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ LoopRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoopRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
    }
}
