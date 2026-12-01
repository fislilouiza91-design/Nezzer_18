package com.aliexpress.anc.recyclerview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.anc.sticky.StickyHeaderHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ut.d;
import vt.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\t¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u000e¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000e¢\u0006\u0004\b5\u00104J\u0019\u00107\u001a\u00020\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b7\u0010\u0018J\r\u00108\u001a\u00020\u000e¢\u0006\u0004\b8\u00104R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/aliexpress/anc/recyclerview/BaseRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "adapter", "Lkotlin/l;", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V", "Lcom/aliexpress/anc/recyclerview/c;", "listConfig", "setListConfig", "(Lcom/aliexpress/anc/recyclerview/c;)V", InitSecurityBridge.BLANK_STRING, "stickyType", "setStickyType", "(Ljava/lang/String;)V", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layout", "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "Landroid/view/View;", "view", "addHeader", "(Landroid/view/View;)V", "addFooter", "Lut/b;", "loadMore", "setLoadMoreProvider", "(Lut/b;)V", "getLoadMoreProvider", "()Lut/b;", "Lut/d;", "loadMoreListener", "setLoadMoreListener", "(Lut/d;)V", "number", "setPreloadNumber", "(I)V", InitSecurityBridge.BLANK_STRING, "enable", "enableLoadMore", "(Z)V", "startLoadMore", "()V", "loadMoreComplete", "msg", "loadMoreError", "loadMoreEnd", "Lcom/aliexpress/anc/recyclerview/FooterHeaderHelper;", "f", "Lkotlin/e;", "getMFooterHeader", "()Lcom/aliexpress/anc/recyclerview/FooterHeaderHelper;", "mFooterHeader", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseRecyclerView extends RecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WrapperAdapter<?> a;

    @Nullable
    public d b;

    @Nullable
    public ut.b c;

    @Nullable
    public StickyHeaderHandler d;

    @NotNull
    public String e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final e mFooterHeader;

    public static final class a extends GridLayoutManager.SpanSizeLookup {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ GridLayoutManager b;

        public a(GridLayoutManager gridLayoutManager) {
            this.b = gridLayoutManager;
        }

        public final int getSpanSize(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1433528110")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1433528110", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            if (BaseRecyclerView.this.getMFooterHeader().j(i)) {
                return this.b.getSpanCount();
            }
            return 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecyclerView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.e = "sticky_type_replace";
        this.mFooterHeader = f.b(new kv1.a<FooterHeaderHelper>() { // from class: com.aliexpress.anc.recyclerview.BaseRecyclerView$mFooterHeader$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final FooterHeaderHelper m86invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "72605655") ? (FooterHeaderHelper) iSurgeon.surgeon$dispatch("72605655", new Object[]{this}) : new FooterHeaderHelper(this.this$0);
            }
        });
    }

    public static void a(BaseRecyclerView baseRecyclerView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202650961")) {
            iSurgeon.surgeon$dispatch("-1202650961", new Object[]{baseRecyclerView, view});
            return;
        }
        ut.c.j(baseRecyclerView.getMFooterHeader().f(), LoadMoreState.STATE_LOADING);
        d dVar = baseRecyclerView.b;
        if (dVar == null) {
            return;
        }
        dVar.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FooterHeaderHelper getMFooterHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1694584129") ? (FooterHeaderHelper) iSurgeon.surgeon$dispatch("-1694584129", new Object[]{this}) : (FooterHeaderHelper) this.mFooterHeader.getValue();
    }

    public static /* synthetic */ void loadMoreError$default(BaseRecyclerView baseRecyclerView, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreError");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        baseRecyclerView.loadMoreError(str);
    }

    public final void addFooter(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310243920")) {
            iSurgeon.surgeon$dispatch("310243920", new Object[]{this, view});
        } else {
            i.f(view, "view");
            getMFooterHeader().a(view);
        }
    }

    public final void addHeader(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510866370")) {
            iSurgeon.surgeon$dispatch("1510866370", new Object[]{this, view});
        } else {
            i.f(view, "view");
            getMFooterHeader().b(view);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534148480")) {
            iSurgeon.surgeon$dispatch("-1534148480", new Object[]{this});
            return;
        }
        GridLayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            layoutManager.setSpanSizeLookup(new a(layoutManager));
        }
        WrapperAdapter<?> wrapperAdapter = this.a;
        if (wrapperAdapter != null && (layoutManager instanceof vt.b)) {
            StickyHeaderHandler stickyHeaderHandler = this.d;
            if (stickyHeaderHandler == null) {
                this.d = new StickyHeaderHandler(this, this.e, new g(this));
            } else {
                stickyHeaderHandler.z(this.e);
            }
            StickyHeaderHandler stickyHeaderHandler2 = this.d;
            i.c(stickyHeaderHandler2);
            ((vt.b) layoutManager).j(wrapperAdapter, stickyHeaderHandler2);
        }
    }

    public final void enableLoadMore(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988794662")) {
            iSurgeon.surgeon$dispatch("988794662", new Object[]{this, Boolean.valueOf(enable)});
        } else if (enable) {
            loadMoreComplete();
        } else {
            ut.c.j(getMFooterHeader().f(), LoadMoreState.STATE_DISABLE);
        }
    }

    @Nullable
    public final ut.b getLoadMoreProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-446221376") ? (ut.b) iSurgeon.surgeon$dispatch("-446221376", new Object[]{this}) : this.c;
    }

    public final void loadMoreComplete() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429615160")) {
            iSurgeon.surgeon$dispatch("429615160", new Object[]{this});
        } else {
            ut.c.j(getMFooterHeader().f(), LoadMoreState.STATE_COMPLETE);
        }
    }

    public final void loadMoreEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415152994")) {
            iSurgeon.surgeon$dispatch("-1415152994", new Object[]{this});
        } else {
            ut.c.j(getMFooterHeader().f(), LoadMoreState.STATE_NO_MORE);
        }
    }

    public final void loadMoreError(@Nullable String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1077474523")) {
            iSurgeon.surgeon$dispatch("1077474523", new Object[]{this, msg});
        } else {
            ut.c.j(getMFooterHeader().f(), LoadMoreState.STATE_FAILURE);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void setAdapter(@Nullable RecyclerView.Adapter<?> adapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020732589")) {
            iSurgeon.surgeon$dispatch("2020732589", new Object[]{this, adapter});
            return;
        }
        if (adapter == null) {
            super.setAdapter((RecyclerView.Adapter) null);
            return;
        }
        getMFooterHeader().l(adapter);
        WrapperAdapter<?> wrapperAdapter = new WrapperAdapter<>(getMFooterHeader(), adapter);
        this.a = wrapperAdapter;
        super.setAdapter(wrapperAdapter);
        b();
        WrapperAdapter<?> wrapperAdapter2 = this.a;
        if (wrapperAdapter2 == null) {
            return;
        }
        wrapperAdapter2.notifyDataSetChanged();
    }

    public void setLayoutManager(@Nullable RecyclerView.LayoutManager layout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558747629")) {
            iSurgeon.surgeon$dispatch("558747629", new Object[]{this, layout});
        } else {
            super.setLayoutManager(layout);
            b();
        }
    }

    public final void setListConfig(@Nullable c listConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032087896")) {
            iSurgeon.surgeon$dispatch("-1032087896", new Object[]{this, listConfig});
        } else {
            getMFooterHeader().k(listConfig);
        }
    }

    public final void setLoadMoreListener(@Nullable d loadMoreListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597790068")) {
            iSurgeon.surgeon$dispatch("1597790068", new Object[]{this, loadMoreListener});
        } else {
            this.b = loadMoreListener;
            getMFooterHeader().f().g(loadMoreListener);
        }
    }

    public final void setLoadMoreProvider(@Nullable ut.b loadMore) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71586282")) {
            iSurgeon.surgeon$dispatch("-71586282", new Object[]{this, loadMore});
            return;
        }
        this.c = loadMore;
        getMFooterHeader().f().h(loadMore);
        if (loadMore == null) {
            return;
        }
        loadMore.d(new com.aliexpress.anc.recyclerview.a(this, 0));
    }

    public final void setPreloadNumber(int number) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330652551")) {
            iSurgeon.surgeon$dispatch("1330652551", new Object[]{this, Integer.valueOf(number)});
        } else {
            getMFooterHeader().f().i(number);
        }
    }

    public final void setStickyType(@NotNull String stickyType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1405947523")) {
            iSurgeon.surgeon$dispatch("1405947523", new Object[]{this, stickyType});
        } else {
            i.f(stickyType, "stickyType");
            this.e = stickyType;
        }
    }

    public final void startLoadMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808845087")) {
            iSurgeon.surgeon$dispatch("-808845087", new Object[]{this});
        } else {
            ut.c.j(getMFooterHeader().f(), LoadMoreState.STATE_LOADING);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.e = "sticky_type_replace";
        this.mFooterHeader = f.b(new kv1.a<FooterHeaderHelper>() { // from class: com.aliexpress.anc.recyclerview.BaseRecyclerView$mFooterHeader$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final FooterHeaderHelper m86invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "72605655") ? (FooterHeaderHelper) iSurgeon.surgeon$dispatch("72605655", new Object[]{this}) : new FooterHeaderHelper(this.this$0);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.e = "sticky_type_replace";
        this.mFooterHeader = f.b(new kv1.a<FooterHeaderHelper>() { // from class: com.aliexpress.anc.recyclerview.BaseRecyclerView$mFooterHeader$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final FooterHeaderHelper m86invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "72605655") ? (FooterHeaderHelper) iSurgeon.surgeon$dispatch("72605655", new Object[]{this}) : new FooterHeaderHelper(this.this$0);
            }
        });
    }
}
