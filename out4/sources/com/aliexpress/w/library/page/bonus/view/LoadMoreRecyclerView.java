package com.aliexpress.w.library.page.bonus.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.LoadSate;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/view/LoadMoreRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Lkotlin/l;", "onScrollStateChanged", "(I)V", "dx", "dy", "onScrolled", "(II)V", "Ljd1/a;", "listener", "setLoadMoreListener", "(Ljd1/a;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LoadMoreRecyclerView extends RecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    @Nullable
    public jd1.a b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadSate.values().length];
            try {
                iArr[LoadSate.LoadComplete.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadSate.InitState.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public LoadMoreRecyclerView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public void onScrollStateChanged(int state) {
        jd1.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445787999")) {
            iSurgeon.surgeon$dispatch("-445787999", new Object[]{this, Integer.valueOf(state)});
            return;
        }
        super.onScrollStateChanged(state);
        LinearLayoutManager layoutManager = getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && state == 0) {
            LinearLayoutManager linearLayoutManager = layoutManager;
            if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
                RecyclerView.Adapter adapter = getAdapter();
                if ((adapter instanceof kd1.a) && this.a) {
                    int i = a.a[((kd1.a) adapter).x().ordinal()];
                    if ((i == 1 || i == 2) && (aVar = this.b) != null) {
                        aVar.a();
                    }
                }
            }
        }
    }

    public void onScrolled(int dx, int dy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945165414")) {
            iSurgeon.surgeon$dispatch("945165414", new Object[]{this, Integer.valueOf(dx), Integer.valueOf(dy)});
        } else {
            super.onScrolled(dx, dy);
            this.a = dy > 0;
        }
    }

    public final void setLoadMoreListener(@NotNull jd1.a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509424262")) {
            iSurgeon.surgeon$dispatch("1509424262", new Object[]{this, listener});
        } else {
            i.f(listener, "listener");
            this.b = listener;
        }
    }

    public /* synthetic */ LoadMoreRecyclerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoadMoreRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
    }
}
