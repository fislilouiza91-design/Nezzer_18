package com.aliexpress.android.aesearch.recommend.module.tabbar;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001f2\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R0\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R0\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019¨\u0006!"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/tabbar/TabBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "Lkz/b;", "tabs", "Lkotlin/l;", "setTabs", "(Ljava/util/List;)V", "position", "setSelected", "(I)V", "Lkotlin/Function1;", "d", "Lkv1/l;", "getOnTabClick", "()Lkv1/l;", "setOnTabClick", "(Lkv1/l;)V", "onTabClick", "e", "getOnTabExpose", "setOnTabExpose", "onTabExpose", "Companion", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TabBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RecyclerView a;

    @NotNull
    public final a b;
    public int c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public l<? super Integer, kotlin.l> onTabClick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public l<? super kz.b, kotlin.l> onTabExpose;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(int i, TabBarView tabBarView, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316653866")) {
            iSurgeon.surgeon$dispatch("316653866", new Object[]{Integer.valueOf(i), tabBarView, Integer.valueOf(i2)});
            return;
        }
        i.f(tabBarView, "this$0");
        if (i != tabBarView.c) {
            return;
        }
        tabBarView.d(i2, i);
    }

    public static void b(final int i, final TabBarView tabBarView, final int i2) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632270190")) {
            iSurgeon.surgeon$dispatch("1632270190", new Object[]{Integer.valueOf(i), tabBarView, Integer.valueOf(i2)});
            return;
        }
        if (i == tabBarView.c && (layoutManager = (recyclerView = tabBarView.a).getLayoutManager()) != null) {
            View viewFindViewByPosition = layoutManager.findViewByPosition(i2);
            if (viewFindViewByPosition == null) {
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ky.b.a("TabBarView"));
                    sb.append(": ");
                    sb.append("scrollToCenter: position=" + i2 + ", targetView=null, retry, gen=" + i);
                    System.out.println((Object) sb.toString());
                }
                recyclerView.scrollToPosition(i2);
                recyclerView.post(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        TabBarView.c(i, tabBarView, i2);
                    }
                });
                return;
            }
            int right = ((viewFindViewByPosition.getRight() + viewFindViewByPosition.getLeft()) / 2) - (((recyclerView.getWidth() + recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight()) / 2);
            if (ky.b.a.b()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ky.b.a("TabBarView"));
                sb2.append(": ");
                sb2.append("scrollToCenter: position=" + i2 + ", dx=" + right + ", gen=" + i);
                System.out.println((Object) sb2.toString());
            }
            recyclerView.smoothScrollBy(right, 0);
        }
    }

    public static void c(int i, TabBarView tabBarView, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657603675")) {
            iSurgeon.surgeon$dispatch("1657603675", new Object[]{Integer.valueOf(i), tabBarView, Integer.valueOf(i2)});
        } else {
            if (i != tabBarView.c) {
                return;
            }
            tabBarView.d(i2, i);
        }
    }

    public final void d(final int i, final int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082241075")) {
            iSurgeon.surgeon$dispatch("2082241075", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        RecyclerView recyclerView = this.a;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(i);
        if (viewFindViewByPosition == null) {
            recyclerView.scrollToPosition(i);
            recyclerView.post(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.f
                @Override // java.lang.Runnable
                public final void run() {
                    TabBarView.a(i2, this, i);
                }
            });
            return;
        }
        int right = ((viewFindViewByPosition.getRight() + viewFindViewByPosition.getLeft()) / 2) - (((recyclerView.getWidth() + recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight()) / 2);
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("TabBarView"));
            sb.append(": ");
            sb.append("scrollToCenterInternal: position=" + i + ", dx=" + right + ", gen=" + i2);
            System.out.println((Object) sb.toString());
        }
        recyclerView.smoothScrollBy(right, 0);
    }

    @Nullable
    public final l<Integer, kotlin.l> getOnTabClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-53241337") ? (l) iSurgeon.surgeon$dispatch("-53241337", new Object[]{this}) : this.onTabClick;
    }

    @Nullable
    public final l<kz.b, kotlin.l> getOnTabExpose() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1450452013") ? (l) iSurgeon.surgeon$dispatch("-1450452013", new Object[]{this}) : this.onTabExpose;
    }

    public final void setOnTabClick(@Nullable l<? super Integer, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143187439")) {
            iSurgeon.surgeon$dispatch("143187439", new Object[]{this, lVar});
        } else {
            this.onTabClick = lVar;
        }
    }

    public final void setOnTabExpose(@Nullable l<? super kz.b, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936146747")) {
            iSurgeon.surgeon$dispatch("936146747", new Object[]{this, lVar});
        } else {
            this.onTabExpose = lVar;
        }
    }

    public final void setSelected(final int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345883997")) {
            iSurgeon.surgeon$dispatch("-345883997", new Object[]{this, Integer.valueOf(position)});
            return;
        }
        this.c++;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("TabBarView"));
            sb.append(": ");
            sb.append("setSelected: position=" + position + ", gen=" + this.c);
            System.out.println((Object) sb.toString());
        }
        this.b.s(position);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "626652019")) {
            iSurgeon2.surgeon$dispatch("626652019", new Object[]{this, Integer.valueOf(position)});
        } else {
            final int i = this.c;
            this.a.post(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.d
                @Override // java.lang.Runnable
                public final void run() {
                    TabBarView.b(i, this, position);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0090 A[EDGE_INSN: B:22:0x0090->B:33:0x00e3 BREAK  A[LOOP:0: B:29:0x00cb->B:45:?]] */
    public final void setTabs(@NotNull List<kz.b> tabs) {
        int iIntValue = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581643122")) {
            iSurgeon.surgeon$dispatch("-1581643122", new Object[]{this, tabs});
            return;
        }
        i.f(tabs, "tabs");
        boolean z = tabs.size() == 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1033787798");
        RecyclerView recyclerView = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1033787798", new Object[]{this, Boolean.valueOf(z)});
        } else {
            Context context = getContext();
            int iA = com.aliexpress.service.utils.a.a(context, 12.0f);
            if (z) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), com.aliexpress.service.utils.a.a(context, 12.0f), iA, com.aliexpress.service.utils.a.a(context, 8.0f));
            } else {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), com.aliexpress.service.utils.a.a(context, 4.0f), iA, com.aliexpress.service.utils.a.a(context, 12.0f));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "915635591")) {
            if (!tabs.isEmpty()) {
                float f = getResources().getDisplayMetrics().density * 78.0f;
                Paint paint = new Paint();
                paint.setTextSize(getResources().getDisplayMetrics().scaledDensity * 11.0f);
                List<kz.b> list = tabs;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            iIntValue = 1;
                            break;
                        }
                    } while (paint.measureText(((kz.b) it.next()).f()) <= f);
                } else {
                    iIntValue = 1;
                    break;
                }
            } else {
                iIntValue = 1;
                break;
            }
        } else {
            iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("915635591", new Object[]{this, tabs})).intValue();
        }
        this.b.q(iIntValue, tabs, z);
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        this.c++;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("TabBarView", ": ", "setTabs: size=", sb);
            sbA.append(tabs.size());
            sbA.append(", scrollToPositionWithOffset(0,0), gen=");
            sbA.append(this.c);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ TabBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.aliexpress.android.aesearch.recommend.module.tabbar.TabBarView$1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aliexpress.android.aesearch.recommend.module.tabbar.TabBarView$adapter$1] */
    @JvmOverloads
    public TabBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        a aVar = new a(new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.TabBarView$adapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return kotlin.l.a;
            }

            public final void invoke(int i2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "135190918")) {
                    iSurgeon.surgeon$dispatch("135190918", new Object[]{this, Integer.valueOf(i2)});
                    return;
                }
                l<Integer, kotlin.l> onTabClick = this.this$0.getOnTabClick();
                if (onTabClick != null) {
                    onTabClick.invoke(Integer.valueOf(i2));
                }
            }
        });
        this.b = aVar;
        LayoutInflater.from(context).inflate(2131560628, (ViewGroup) this, true);
        RecyclerView recyclerViewB = new iy.a(this).b(2131365739);
        i.c(recyclerViewB);
        RecyclerView recyclerView = recyclerViewB;
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        aVar.p(new l<kz.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.tabbar.TabBarView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kz.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull kz.b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "321466199")) {
                    iSurgeon.surgeon$dispatch("321466199", new Object[]{this, bVar});
                    return;
                }
                i.f(bVar, "tab");
                l<kz.b, kotlin.l> onTabExpose = TabBarView.this.getOnTabExpose();
                if (onTabExpose != null) {
                    onTabExpose.invoke(bVar);
                }
            }
        });
        recyclerView.setAdapter(aVar);
        recyclerView.setNestedScrollingEnabled(false);
    }
}
