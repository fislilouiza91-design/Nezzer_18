package com.aliexpress.channel.hybrid.multitab.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpress.android.search.widget.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.tab2.CenterLayoutManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.ju.track.constants.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 .2\u00020\u0001:\u0005/0123B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\tH\u0007¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\"\u0010!J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b,\u0010-¨\u00064"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ProtocolConst.VAL_CORNER_TYPE_TOP, ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "Lkotlin/l;", "setContentPadding", "(II)V", "Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$c;", "onTabClickListener", "setOnTabClick", "(Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$c;)V", "Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$b;", "onTabChangeListener", "setOnTabChangeListener", "(Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$b;)V", "clear", "()V", "Landroidx/viewpager/widget/ViewPager;", "viewpager", "setupWithViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", Constants.PARAM_POS, "onTabChanged", "(I)V", "setTabSelect", "Lra0/b;", "tabLayoutBean", "setData", "(Lra0/b;)V", "", "textColor", "updateTabData", "(Ljava/lang/String;)V", "", "isSelectedTab", "(I)Z", "Companion", "a", "b", "c", "d", "e", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class TabLayoutV2 extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "UITabLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f25248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f25249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f25250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f25251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f25252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f25253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ra0.b f25254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f25255h;

    public interface b {
        void a(int i12);
    }

    public interface c {
        void a(int i12);
    }

    public static final class d extends RecyclerView.Adapter<e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f25256a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public f f25257b;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-193995297") ? ((Integer) iSurgeon.surgeon$dispatch("-193995297", new Object[]{this})).intValue() : this.f25256a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1861873955") ? ((Long) iSurgeon.surgeon$dispatch("1861873955", new Object[]{this, Integer.valueOf(i12)})).longValue() : super.getItemId(i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
            e holder = (e) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1647572597")) {
                iSurgeon.surgeon$dispatch("1647572597", new Object[]{this, holder, Integer.valueOf(i12)});
                return;
            }
            i.f(holder, "holder");
            ArrayList arrayList = this.f25256a;
            holder.S((MultiTabTitle) arrayList.get(i12), i12, i12 == 0, i12 == arrayList.size() - 1);
            holder.itemView.setOnClickListener(new a(this, i12));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-643331615")) {
                return (e) iSurgeon.surgeon$dispatch("-643331615", new Object[]{this, parent, Integer.valueOf(i12)});
            }
            i.f(parent, "parent");
            return new ra0.c(j.a(2131560833, parent, parent, "LayoutInflater.from(pare…item_view, parent, false)", false));
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void p() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1759178091")) {
                iSurgeon.surgeon$dispatch("1759178091", new Object[]{this});
            } else {
                this.f25256a.clear();
                notifyDataSetChanged();
            }
        }

        @Nullable
        public final c q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "797708299") ? (c) iSurgeon.surgeon$dispatch("797708299", new Object[]{this}) : this.f25257b;
        }

        public final void s(@Nullable f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "513773153")) {
                iSurgeon.surgeon$dispatch("513773153", new Object[]{this, fVar});
            } else {
                this.f25257b = fVar;
            }
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void t(@NotNull List<MultiTabTitle> data) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1479278005")) {
                iSurgeon.surgeon$dispatch("-1479278005", new Object[]{this, data});
                return;
            }
            i.f(data, "data");
            ArrayList arrayList = this.f25256a;
            arrayList.clear();
            arrayList.addAll(data);
            notifyDataSetChanged();
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void u(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "616436837")) {
                iSurgeon.surgeon$dispatch("616436837", new Object[]{this, str});
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<MultiTabTitle> arrayList2 = this.f25256a;
            for (MultiTabTitle multiTabTitle : arrayList2) {
                multiTabTitle.setTitleColor(str);
                arrayList.add(multiTabTitle);
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            notifyDataSetChanged();
        }
    }

    public static abstract class e extends RecyclerView.ViewHolder {
        public abstract void S(@NotNull MultiTabTitle multiTabTitle, int i12, boolean z12, boolean z13);
    }

    public static final class f implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f25259b;

        public f(c cVar) {
            this.f25259b = cVar;
        }

        @Override // com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2.c
        public final void a(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1341025402")) {
                iSurgeon.surgeon$dispatch("1341025402", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            TabLayoutV2 tabLayoutV2 = TabLayoutV2.this;
            tabLayoutV2.setTabSelect(i12);
            c cVar = this.f25259b;
            if (cVar != null) {
                cVar.a(i12);
            }
            b bVar = tabLayoutV2.f25253f;
            if (bVar != null) {
                bVar.a(i12);
            }
        }
    }

    public static final class g implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-499612483")) {
                iSurgeon.surgeon$dispatch("-499612483", new Object[]{this, Integer.valueOf(i12)});
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-683008420")) {
                iSurgeon.surgeon$dispatch("-683008420", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Integer.valueOf(i13)});
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1015628728")) {
                iSurgeon.surgeon$dispatch("-1015628728", new Object[]{this, Integer.valueOf(i12)});
            } else {
                TabLayoutV2.this.onTabChanged(i12);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabLayoutV2(@NotNull Context context) {
        this(context, null, 0);
        i.f(context, "context");
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996434259")) {
            iSurgeon.surgeon$dispatch("996434259", new Object[]{this});
            return;
        }
        HashMap map = this.f25255h;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921624799")) {
            return (View) iSurgeon.surgeon$dispatch("1921624799", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f25255h == null) {
            this.f25255h = new HashMap();
        }
        View view = (View) this.f25255h.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f25255h.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251703877")) {
            iSurgeon.surgeon$dispatch("1251703877", new Object[]{this});
            return;
        }
        d dVar = this.f25250c;
        if (dVar != null) {
            dVar.p();
        }
    }

    public final boolean isSelectedTab(int pos) {
        List<MultiTabTitle> listA;
        MultiTabTitle multiTabTitle;
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678783995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-678783995", new Object[]{this, Integer.valueOf(pos)})).booleanValue();
        }
        try {
            ra0.b bVar = this.f25254g;
            boolean z13 = (bVar == null || (listA = bVar.a()) == null || (multiTabTitle = listA.get(pos)) == null || !multiTabTitle.isSelected()) ? false : true;
            try {
                Result.m197constructorimpl(l.f58020a);
                return z13;
            } catch (Throwable th2) {
                th = th2;
                z12 = z13;
                Result.m197constructorimpl(kotlin.g.a(th));
                return z12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void onTabChanged(int pos) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905799945")) {
            iSurgeon.surgeon$dispatch("905799945", new Object[]{this, Integer.valueOf(pos)});
            return;
        }
        try {
            ra0.b bVar = this.f25254g;
            if (bVar != null && pos < bVar.a().size()) {
                int iB = bVar.b();
                if (iB >= 0) {
                    bVar.a().get(iB).setSelected(false);
                }
                bVar.a().get(pos).setSelected(true);
                bVar.c(pos);
                d dVar = this.f25250c;
                if (dVar != null) {
                    dVar.notifyDataSetChanged();
                }
                RecyclerView recyclerView = this.f25251d;
                l lVar = null;
                if (recyclerView == null) {
                    i.o("recycleView");
                    throw null;
                }
                recyclerView.smoothScrollToPosition(pos);
                b bVar2 = this.f25253f;
                if (bVar2 != null) {
                    bVar2.a(pos);
                    lVar = l.f58020a;
                }
                objM197constructorimpl = Result.m197constructorimpl(lVar);
                Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
                if (thM200exceptionOrNullimpl != null) {
                    com.aliexpress.service.utils.l.c("UITabLayout", String.valueOf(thM200exceptionOrNullimpl), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void setContentPadding(int top, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801455624")) {
            iSurgeon.surgeon$dispatch("-1801455624", new Object[]{this, Integer.valueOf(top), Integer.valueOf(bottom)});
            return;
        }
        RecyclerView recyclerView = this.f25251d;
        if (recyclerView != null) {
            recyclerView.setPadding(0, top, 0, bottom);
        } else {
            i.o("recycleView");
            throw null;
        }
    }

    public final void setData(@NotNull ra0.b tabLayoutBean) {
        RecyclerView recyclerView = this.f25251d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398601994")) {
            iSurgeon.surgeon$dispatch("-1398601994", new Object[]{this, tabLayoutBean});
            return;
        }
        i.f(tabLayoutBean, "tabLayoutBean");
        this.f25254g = tabLayoutBean;
        d dVar = new d();
        f fVar = this.f25252e;
        if (fVar != null) {
            dVar.s(fVar);
        }
        if (recyclerView == null) {
            i.o("recycleView");
            throw null;
        }
        recyclerView.setAdapter(dVar);
        this.f25250c = dVar;
        dVar.t(tabLayoutBean.a());
        try {
            if (recyclerView == null) {
                i.o("recycleView");
                throw null;
            }
            recyclerView.scrollToPosition(0);
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void setOnTabChangeListener(@Nullable b onTabChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435685953")) {
            iSurgeon.surgeon$dispatch("-1435685953", new Object[]{this, onTabChangeListener});
        } else {
            this.f25253f = onTabChangeListener;
        }
    }

    public final void setOnTabClick(@Nullable c onTabClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699281265")) {
            iSurgeon.surgeon$dispatch("-1699281265", new Object[]{this, onTabClickListener});
            return;
        }
        f fVar = new f(onTabClickListener);
        this.f25252e = fVar;
        d dVar = this.f25250c;
        if (dVar != null) {
            dVar.s(fVar);
        }
    }

    public final void setTabSelect(int pos) {
        ViewPager viewPager;
        List<MultiTabTitle> listA;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114345830")) {
            iSurgeon.surgeon$dispatch("-1114345830", new Object[]{this, Integer.valueOf(pos)});
            return;
        }
        if (pos >= 0) {
            ra0.b bVar = this.f25254g;
            if (bVar != null && (listA = bVar.a()) != null) {
                size = listA.size();
            }
            if (pos < size && (viewPager = this.f25249b) != null) {
                viewPager.setCurrentItem(pos, true);
            }
        }
    }

    public final void setupWithViewPager(@NotNull ViewPager viewpager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894519398")) {
            iSurgeon.surgeon$dispatch("-894519398", new Object[]{this, viewpager});
            return;
        }
        i.f(viewpager, "viewpager");
        this.f25249b = viewpager;
        viewpager.addOnPageChangeListener(new g());
    }

    public final void updateTabData(@NotNull String textColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261601818")) {
            iSurgeon.surgeon$dispatch("-1261601818", new Object[]{this, textColor});
            return;
        }
        i.f(textColor, "textColor");
        d dVar = this.f25250c;
        if (dVar != null) {
            dVar.u(textColor);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabLayoutV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLayoutV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468324975")) {
            iSurgeon.surgeon$dispatch("468324975", new Object[]{this, context, Boolean.TRUE});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131560176, (ViewGroup) this, true);
        i.e(viewInflate, "LayoutInflater.from(cont…ab_layout_v2, this, true)");
        this.f25248a = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131366680);
        i.e(viewFindViewById, "mRootView.findViewById(R.id.tab_layout_rv)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f25251d = recyclerView;
        recyclerView.setLayoutManager(new CenterLayoutManager(context, 0, false));
    }
}
