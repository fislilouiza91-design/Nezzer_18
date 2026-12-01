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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.view.tab2.CenterLayoutManager;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 .2\u00020\u0001:\u0005/0123B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\tH\u0007¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\"\u0010!J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b,\u0010-¨\u00064"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "top", "bottom", "Lkotlin/l;", "setContentPadding", "(II)V", "Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$c;", "onTabClickListener", "setOnTabClick", "(Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$c;)V", "Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$b;", "onTabChangeListener", "setOnTabChangeListener", "(Lcom/aliexpress/channel/hybrid/multitab/view/TabLayoutV2$b;)V", "clear", "()V", "Landroidx/viewpager/widget/ViewPager;", "viewpager", "setupWithViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "pos", "onTabChanged", "(I)V", "setTabSelect", "Lra0/b;", "tabLayoutBean", "setData", "(Lra0/b;)V", InitSecurityBridge.BLANK_STRING, "textColor", "updateTabData", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "isSelectedTab", "(I)Z", "Companion", "a", "b", "c", "d", "e", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class TabLayoutV2 extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "UITabLayout";
    public final View a;
    public ViewPager b;
    public d c;
    public final RecyclerView d;
    public f e;
    public b f;
    public ra0.b g;
    public HashMap h;

    public interface b {
        void a(int i);
    }

    public interface c {
        void a(int i);
    }

    public static final class d extends RecyclerView.Adapter<e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final ArrayList a = new ArrayList();

        @Nullable
        public f b;

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-193995297") ? ((Integer) iSurgeon.surgeon$dispatch("-193995297", new Object[]{this})).intValue() : this.a.size();
        }

        public final long getItemId(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1861873955") ? ((Long) iSurgeon.surgeon$dispatch("1861873955", new Object[]{this, Integer.valueOf(i)})).longValue() : super.getItemId(i);
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            e eVar = (e) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1647572597")) {
                iSurgeon.surgeon$dispatch("1647572597", new Object[]{this, eVar, Integer.valueOf(i)});
                return;
            }
            i.f(eVar, "holder");
            ArrayList arrayList = this.a;
            eVar.S((MultiTabTitle) arrayList.get(i), i, i == 0, i == arrayList.size() - 1);
            ((RecyclerView.ViewHolder) eVar).itemView.setOnClickListener(new a(this, i));
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-643331615")) {
                return (e) iSurgeon.surgeon$dispatch("-643331615", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            i.f(viewGroup, "parent");
            return new ra0.c(j.a(2131560833, viewGroup, viewGroup, "LayoutInflater.from(pare…item_view, parent, false)", false));
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void p() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1759178091")) {
                iSurgeon.surgeon$dispatch("1759178091", new Object[]{this});
            } else {
                this.a.clear();
                notifyDataSetChanged();
            }
        }

        @Nullable
        public final c q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "797708299") ? (c) iSurgeon.surgeon$dispatch("797708299", new Object[]{this}) : this.b;
        }

        public final void s(@Nullable f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "513773153")) {
                iSurgeon.surgeon$dispatch("513773153", new Object[]{this, fVar});
            } else {
                this.b = fVar;
            }
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void t(@NotNull List<MultiTabTitle> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1479278005")) {
                iSurgeon.surgeon$dispatch("-1479278005", new Object[]{this, list});
                return;
            }
            i.f(list, AHEWrapperView.DATA);
            ArrayList arrayList = this.a;
            arrayList.clear();
            arrayList.addAll(list);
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
            ArrayList<MultiTabTitle> arrayList2 = this.a;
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
        public abstract void S(@NotNull MultiTabTitle multiTabTitle, int i, boolean z, boolean z2);
    }

    public static final class f implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ c b;

        public f(c cVar) {
            this.b = cVar;
        }

        @Override // com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2.c
        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1341025402")) {
                iSurgeon.surgeon$dispatch("1341025402", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            TabLayoutV2 tabLayoutV2 = TabLayoutV2.this;
            tabLayoutV2.setTabSelect(i);
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(i);
            }
            b bVar = tabLayoutV2.f;
            if (bVar != null) {
                bVar.a(i);
            }
        }
    }

    public static final class g implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-499612483")) {
                iSurgeon.surgeon$dispatch("-499612483", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-683008420")) {
                iSurgeon.surgeon$dispatch("-683008420", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1015628728")) {
                iSurgeon.surgeon$dispatch("-1015628728", new Object[]{this, Integer.valueOf(i)});
            } else {
                TabLayoutV2.this.onTabChanged(i);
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
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921624799")) {
            return (View) iSurgeon.surgeon$dispatch("1921624799", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) this.h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.h.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251703877")) {
            iSurgeon.surgeon$dispatch("1251703877", new Object[]{this});
            return;
        }
        d dVar = this.c;
        if (dVar != null) {
            dVar.p();
        }
    }

    public final boolean isSelectedTab(int pos) {
        List<MultiTabTitle> listA;
        MultiTabTitle multiTabTitle;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678783995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-678783995", new Object[]{this, Integer.valueOf(pos)})).booleanValue();
        }
        try {
            ra0.b bVar = this.g;
            boolean z2 = (bVar == null || (listA = bVar.a()) == null || (multiTabTitle = listA.get(pos)) == null || !multiTabTitle.isSelected()) ? false : true;
            try {
                Result.constructor-impl(l.a);
                return z2;
            } catch (Throwable th) {
                th = th;
                z = z2;
                Result.constructor-impl(kotlin.g.a(th));
                return z;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void onTabChanged(int pos) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905799945")) {
            iSurgeon.surgeon$dispatch("905799945", new Object[]{this, Integer.valueOf(pos)});
            return;
        }
        try {
            ra0.b bVar = this.g;
            if (bVar != null && pos < bVar.a().size()) {
                int iB = bVar.b();
                if (iB >= 0) {
                    bVar.a().get(iB).setSelected(false);
                }
                bVar.a().get(pos).setSelected(true);
                bVar.c(pos);
                d dVar = this.c;
                if (dVar != null) {
                    dVar.notifyDataSetChanged();
                }
                RecyclerView recyclerView = this.d;
                l lVar = null;
                if (recyclerView == null) {
                    i.o("recycleView");
                    throw null;
                }
                recyclerView.smoothScrollToPosition(pos);
                b bVar2 = this.f;
                if (bVar2 != null) {
                    bVar2.a(pos);
                    lVar = l.a;
                }
                obj = Result.constructor-impl(lVar);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    com.aliexpress.service.utils.l.c(TAG, String.valueOf(th), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void setContentPadding(int top, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801455624")) {
            iSurgeon.surgeon$dispatch("-1801455624", new Object[]{this, Integer.valueOf(top), Integer.valueOf(bottom)});
            return;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setPadding(0, top, 0, bottom);
        } else {
            i.o("recycleView");
            throw null;
        }
    }

    public final void setData(@NotNull ra0.b tabLayoutBean) {
        RecyclerView recyclerView = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398601994")) {
            iSurgeon.surgeon$dispatch("-1398601994", new Object[]{this, tabLayoutBean});
            return;
        }
        i.f(tabLayoutBean, "tabLayoutBean");
        this.g = tabLayoutBean;
        d dVar = new d();
        f fVar = this.e;
        if (fVar != null) {
            dVar.s(fVar);
        }
        if (recyclerView == null) {
            i.o("recycleView");
            throw null;
        }
        recyclerView.setAdapter(dVar);
        this.c = dVar;
        dVar.t(tabLayoutBean.a());
        try {
            if (recyclerView == null) {
                i.o("recycleView");
                throw null;
            }
            recyclerView.scrollToPosition(0);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void setOnTabChangeListener(@Nullable b onTabChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435685953")) {
            iSurgeon.surgeon$dispatch("-1435685953", new Object[]{this, onTabChangeListener});
        } else {
            this.f = onTabChangeListener;
        }
    }

    public final void setOnTabClick(@Nullable c onTabClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699281265")) {
            iSurgeon.surgeon$dispatch("-1699281265", new Object[]{this, onTabClickListener});
            return;
        }
        f fVar = new f(onTabClickListener);
        this.e = fVar;
        d dVar = this.c;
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
            ra0.b bVar = this.g;
            if (bVar != null && (listA = bVar.a()) != null) {
                size = listA.size();
            }
            if (pos < size && (viewPager = this.b) != null) {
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
        this.b = viewpager;
        viewpager.addOnPageChangeListener(new g());
    }

    public final void updateTabData(@NotNull String textColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261601818")) {
            iSurgeon.surgeon$dispatch("-1261601818", new Object[]{this, textColor});
            return;
        }
        i.f(textColor, "textColor");
        d dVar = this.c;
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
    public TabLayoutV2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468324975")) {
            iSurgeon.surgeon$dispatch("468324975", new Object[]{this, context, Boolean.TRUE});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131560176, (ViewGroup) this, true);
        i.e(viewInflate, "LayoutInflater.from(cont…ab_layout_v2, this, true)");
        this.a = viewInflate;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131366680);
        i.e(recyclerViewFindViewById, "mRootView.findViewById(R.id.tab_layout_rv)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.d = recyclerView;
        recyclerView.setLayoutManager(new CenterLayoutManager(context, 0, false));
    }
}
