package com.aliexpress.module.view.tab2;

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
import com.aliexpress.module.view.tablayout.UITabStyle;
import com.aliexpress.module.view.tablayout.UITabTitle;
import com.aliexpress.module.view.tablayout.UITabsData;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.ju.track.constants.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 D2\u00020\u0001:\u0006EF0GHIB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\f¢\u0006\u0004\b'\u0010\u0010J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b(\u0010%J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\f2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b-\u0010.R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010C\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\u0010¨\u0006J"}, d2 = {"Lcom/aliexpress/module/view/tab2/UITabLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onlyText", "Lkotlin/l;", "initView", "(Z)V", ProtocolConst.VAL_CORNER_TYPE_TOP, ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "setContentPadding", "(II)V", "Lcom/aliexpress/module/view/tab2/UITabLayout$d;", "onTabClickListener", "setOnTabClick", "(Lcom/aliexpress/module/view/tab2/UITabLayout$d;)V", "Lcom/aliexpress/module/view/tab2/UITabLayout$c;", "onTabChangeListener", "setOnTabChangeListener", "(Lcom/aliexpress/module/view/tab2/UITabLayout$c;)V", "clear", "()V", "Landroidx/viewpager/widget/ViewPager;", "viewpager", "setupWithViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", Constants.PARAM_POS, "onTabChanged", "(I)V", "visible", "setSplitLineVisible", "setTabSelect", "Lcom/aliexpress/module/view/tablayout/UITabsData;", "tabLayoutBean", "setData", "(Lcom/aliexpress/module/view/tablayout/UITabsData;)V", "isSelectedTab", "(I)Z", "Lcom/aliexpress/module/view/tab2/UITabLayout$b;", "c", "Lcom/aliexpress/module/view/tab2/UITabLayout$b;", "getOnViewMoreListener", "()Lcom/aliexpress/module/view/tab2/UITabLayout$b;", "setOnViewMoreListener", "(Lcom/aliexpress/module/view/tab2/UITabLayout$b;)V", "onViewMoreListener", "k", "Lcom/aliexpress/module/view/tab2/UITabLayout;", "getShadowLayout", "()Lcom/aliexpress/module/view/tab2/UITabLayout;", "setShadowLayout", "(Lcom/aliexpress/module/view/tab2/UITabLayout;)V", "shadowLayout", kg0.a.PARA_FROM_PACKAGEINFO_LENGTH, "Z", "getAncContainer", "()Z", "setAncContainer", "ancContainer", "Companion", "a", "b", "d", "e", "f", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class UITabLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "UITabLayout";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f38990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f38991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b onViewMoreListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UITabsData f38993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewPager f38994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f38995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView f38996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f38997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f38998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f38999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public UITabLayout shadowLayout;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean ancContainer;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f39002m;

    public interface b {
        void a(@Nullable UITabsData uITabsData);
    }

    public interface c {
        void a(int i12);
    }

    public interface d {
        void a(int i12);
    }

    public static final class e extends RecyclerView.Adapter<f> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f39003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f39004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public g f39005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f39006d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f39007e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final UITabStyle f39008f;

        public e(@NotNull UITabStyle style) {
            kotlin.jvm.internal.i.f(style, "style");
            this.f39008f = style;
            this.f39003a = new ArrayList();
            this.f39007e = "";
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1230815197") ? ((Integer) iSurgeon.surgeon$dispatch("-1230815197", new Object[]{this})).intValue() : this.f39003a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-798419865") ? ((Long) iSurgeon.surgeon$dispatch("-798419865", new Object[]{this, Integer.valueOf(i12)})).longValue() : super.getItemId(i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
            f holder = (f) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "802003900")) {
                iSurgeon.surgeon$dispatch("802003900", new Object[]{this, holder, Integer.valueOf(i12)});
                return;
            }
            kotlin.jvm.internal.i.f(holder, "holder");
            ArrayList arrayList = this.f39003a;
            holder.S((UITabTitle) arrayList.get(i12), i12, i12 == 0, i12 == arrayList.size() - 1, this.f39008f);
            holder.itemView.setOnClickListener(new a(this, i12));
            if (holder instanceof v41.a) {
                ((v41.a) holder).T(this.f39007e);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "950517754")) {
                return (f) iSurgeon.surgeon$dispatch("950517754", new Object[]{this, parent, Integer.valueOf(i12)});
            }
            kotlin.jvm.internal.i.f(parent, "parent");
            if (this.f39004b) {
                return new v41.b(j.a(2131560869, parent, parent, "LayoutInflater.from(pare…view_text, parent, false)", false));
            }
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.f39006d ? 2131560868 : 2131560867, parent, false);
            kotlin.jvm.internal.i.e(viewInflate, "LayoutInflater.from(pare…iew_image, parent, false)");
            return new v41.a(viewInflate);
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void p() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-217329753")) {
                iSurgeon.surgeon$dispatch("-217329753", new Object[]{this});
            } else {
                this.f39003a.clear();
                notifyDataSetChanged();
            }
        }

        @Nullable
        public final d q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "363663250") ? (d) iSurgeon.surgeon$dispatch("363663250", new Object[]{this}) : this.f39005c;
        }

        public final void s(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1994323277")) {
                iSurgeon.surgeon$dispatch("1994323277", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.f39006d = z12;
            }
        }

        public final void t(@Nullable g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-387827040")) {
                iSurgeon.surgeon$dispatch("-387827040", new Object[]{this, gVar});
            } else {
                this.f39005c = gVar;
            }
        }

        public final void u(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1868947288")) {
                iSurgeon.surgeon$dispatch("1868947288", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.f39004b = z12;
            }
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final void v(@NotNull List<UITabTitle> data) {
            int length = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1619763313")) {
                iSurgeon.surgeon$dispatch("-1619763313", new Object[]{this, data});
                return;
            }
            kotlin.jvm.internal.i.f(data, "data");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1727259802")) {
                iSurgeon2.surgeon$dispatch("1727259802", new Object[]{this, data});
            } else {
                this.f39007e = "";
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    String textTitle = ((UITabTitle) it.next()).getTextTitle();
                    if (textTitle.length() > length) {
                        length = textTitle.length();
                        this.f39007e = textTitle;
                    }
                }
            }
            ArrayList arrayList = this.f39003a;
            arrayList.clear();
            arrayList.addAll(data);
            notifyDataSetChanged();
        }
    }

    public static abstract class f extends RecyclerView.ViewHolder {
        public abstract void S(@NotNull UITabTitle uITabTitle, int i12, boolean z12, boolean z13, @NotNull UITabStyle uITabStyle);
    }

    public static final class g implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f39010b;

        public g(d dVar) {
            this.f39010b = dVar;
        }

        @Override // com.aliexpress.module.view.tab2.UITabLayout.d
        public final void a(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "694095038")) {
                iSurgeon.surgeon$dispatch("694095038", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            UITabLayout uITabLayout = UITabLayout.this;
            uITabLayout.setTabSelect(i12);
            d dVar = this.f39010b;
            if (dVar != null) {
                dVar.a(i12);
            }
            c cVar = uITabLayout.f38998i;
            if (cVar != null) {
                cVar.a(i12);
            }
        }
    }

    public static final class h implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1519014944")) {
                iSurgeon.surgeon$dispatch("-1519014944", new Object[]{this, view});
                return;
            }
            UITabLayout uITabLayout = UITabLayout.this;
            b onViewMoreListener = uITabLayout.getOnViewMoreListener();
            if (onViewMoreListener != null) {
                onViewMoreListener.a(uITabLayout.f38993d);
            }
        }
    }

    public static final class i implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public i() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-541010439")) {
                iSurgeon.surgeon$dispatch("-541010439", new Object[]{this, Integer.valueOf(i12)});
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-899322984")) {
                iSurgeon.surgeon$dispatch("-899322984", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Integer.valueOf(i13)});
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1379674244")) {
                iSurgeon.surgeon$dispatch("1379674244", new Object[]{this, Integer.valueOf(i12)});
            } else {
                UITabLayout.this.onTabChanged(i12);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UITabLayout(@NotNull Context context) {
        this(context, null, 0);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static /* synthetic */ void initView$default(UITabLayout uITabLayout, boolean z12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z12 = true;
        }
        uITabLayout.initView(z12);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044923031")) {
            iSurgeon.surgeon$dispatch("1044923031", new Object[]{this});
            return;
        }
        HashMap map = this.f39002m;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "201759003")) {
            return (View) iSurgeon.surgeon$dispatch("201759003", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f39002m == null) {
            this.f39002m = new HashMap();
        }
        View view = (View) this.f39002m.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f39002m.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void a(Context context, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408247723")) {
            iSurgeon.surgeon$dispatch("408247723", new Object[]{this, context, Boolean.valueOf(z12)});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131560870, (ViewGroup) this, true);
        kotlin.jvm.internal.i.e(viewInflate, "LayoutInflater.from(cont…ab_layout_v2, this, true)");
        this.f38990a = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131366680);
        kotlin.jvm.internal.i.e(viewFindViewById, "mRootView.findViewById(R.id.tab_layout_rv)");
        this.f38996g = (RecyclerView) viewFindViewById;
        View view = this.f38990a;
        if (view == null) {
            kotlin.jvm.internal.i.o("mRootView");
            throw null;
        }
        this.f38999j = view.findViewById(2131366485);
        RecyclerView recyclerView = this.f38996g;
        if (recyclerView == null) {
            kotlin.jvm.internal.i.o("recycleView");
            throw null;
        }
        recyclerView.setLayoutManager(new CenterLayoutManager(context, 0, false));
        View view2 = this.f38990a;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("mRootView");
            throw null;
        }
        View viewFindViewById2 = view2.findViewById(2131365077);
        kotlin.jvm.internal.i.e(viewFindViewById2, "mRootView.findViewById(R.id.moreLayout)");
        this.f38991b = viewFindViewById2;
    }

    public final void b(int i12, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373786328")) {
            iSurgeon.surgeon$dispatch("373786328", new Object[]{this, list, Integer.valueOf(i12)});
            return;
        }
        boolean z12 = list.size() > i12;
        View view = this.f38991b;
        if (view == null) {
            kotlin.jvm.internal.i.o("mViewMore");
            throw null;
        }
        view.setVisibility(z12 ? 0 : 8);
        if (z12) {
            RecyclerView recyclerView = this.f38996g;
            if (recyclerView == null) {
                kotlin.jvm.internal.i.o("recycleView");
                throw null;
            }
            int paddingStart = recyclerView.getPaddingStart();
            RecyclerView recyclerView2 = this.f38996g;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.i.o("recycleView");
                throw null;
            }
            recyclerView2.setPadding(paddingStart, 0, 0, 0);
        } else {
            RecyclerView recyclerView3 = this.f38996g;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.i.o("recycleView");
                throw null;
            }
            int paddingStart2 = recyclerView3.getPaddingStart();
            RecyclerView recyclerView4 = this.f38996g;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.i.o("recycleView");
                throw null;
            }
            recyclerView4.setPadding(paddingStart2, 0, paddingStart2, 0);
        }
        if (z12) {
            View view2 = this.f38991b;
            if (view2 != null) {
                view2.setOnClickListener(new h());
            } else {
                kotlin.jvm.internal.i.o("mViewMore");
                throw null;
            }
        }
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103335031")) {
            iSurgeon.surgeon$dispatch("-2103335031", new Object[]{this});
            return;
        }
        e eVar = this.f38995f;
        if (eVar != null) {
            eVar.p();
        }
        UITabLayout uITabLayout = this.shadowLayout;
        if (uITabLayout != null) {
            uITabLayout.clear();
        }
    }

    public final boolean getAncContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-536390055") ? ((Boolean) iSurgeon.surgeon$dispatch("-536390055", new Object[]{this})).booleanValue() : this.ancContainer;
    }

    @Nullable
    public final b getOnViewMoreListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774211303") ? (b) iSurgeon.surgeon$dispatch("774211303", new Object[]{this}) : this.onViewMoreListener;
    }

    @Nullable
    public final UITabLayout getShadowLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "317249720") ? (UITabLayout) iSurgeon.surgeon$dispatch("317249720", new Object[]{this}) : this.shadowLayout;
    }

    public final void initView(boolean onlyText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659126357")) {
            iSurgeon.surgeon$dispatch("659126357", new Object[]{this, Boolean.valueOf(onlyText)});
            return;
        }
        if (getChildCount() > 0) {
            removeAllViews();
        }
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        a(context, onlyText);
    }

    public final boolean isSelectedTab(int pos) {
        List<UITabTitle> list;
        UITabTitle uITabTitle;
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2143737153")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2143737153", new Object[]{this, Integer.valueOf(pos)})).booleanValue();
        }
        try {
            UITabsData uITabsData = this.f38993d;
            boolean z13 = (uITabsData == null || (list = uITabsData.getList()) == null || (uITabTitle = list.get(pos)) == null || !uITabTitle.isSelected()) ? false : true;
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
        if (InstrumentAPI.support(iSurgeon, "-388624307")) {
            iSurgeon.surgeon$dispatch("-388624307", new Object[]{this, Integer.valueOf(pos)});
            return;
        }
        try {
            UITabsData uITabsData = this.f38993d;
            if (uITabsData != null && pos < uITabsData.getList().size()) {
                int selectPost = uITabsData.getSelectPost();
                if (selectPost >= 0) {
                    uITabsData.getList().get(selectPost).setSelected(false);
                }
                uITabsData.getList().get(pos).setSelected(true);
                e eVar = this.f38995f;
                if (eVar != null) {
                    eVar.notifyDataSetChanged();
                }
                RecyclerView recyclerView = this.f38996g;
                l lVar = null;
                if (recyclerView == null) {
                    kotlin.jvm.internal.i.o("recycleView");
                    throw null;
                }
                recyclerView.smoothScrollToPosition(pos);
                c cVar = this.f38998i;
                if (cVar != null) {
                    cVar.a(pos);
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

    public final void setAncContainer(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991904725")) {
            iSurgeon.surgeon$dispatch("-991904725", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.ancContainer = z12;
        }
    }

    public final void setContentPadding(int top, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54991932")) {
            iSurgeon.surgeon$dispatch("54991932", new Object[]{this, Integer.valueOf(top), Integer.valueOf(bottom)});
            return;
        }
        RecyclerView recyclerView = this.f38996g;
        if (recyclerView != null) {
            recyclerView.setPadding(0, top, 0, bottom);
        } else {
            kotlin.jvm.internal.i.o("recycleView");
            throw null;
        }
    }

    public final void setData(@NotNull UITabsData tabLayoutBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272081003")) {
            iSurgeon.surgeon$dispatch("-272081003", new Object[]{this, tabLayoutBean});
            return;
        }
        kotlin.jvm.internal.i.f(tabLayoutBean, "tabLayoutBean");
        this.f38993d = tabLayoutBean;
        e eVar = new e(tabLayoutBean.getStyle());
        eVar.s(this.ancContainer);
        eVar.u(tabLayoutBean.isTextOnly());
        eVar.v(tabLayoutBean.getList());
        g gVar = this.f38997h;
        if (gVar != null) {
            eVar.t(gVar);
        }
        RecyclerView recyclerView = this.f38996g;
        if (recyclerView == null) {
            kotlin.jvm.internal.i.o("recycleView");
            throw null;
        }
        recyclerView.setAdapter(eVar);
        b(tabLayoutBean.getStyle().getMaxItemCount(), tabLayoutBean.getList());
        this.f38995f = eVar;
        UITabLayout uITabLayout = this.shadowLayout;
        if (uITabLayout != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "155469279")) {
                iSurgeon2.surgeon$dispatch("155469279", new Object[]{uITabLayout, tabLayoutBean, Boolean.TRUE});
                return;
            }
            uITabLayout.f38993d = tabLayoutBean;
            e eVar2 = new e(tabLayoutBean.getStyle());
            eVar2.u(true);
            eVar2.v(tabLayoutBean.getList());
            g gVar2 = uITabLayout.f38997h;
            if (gVar2 != null) {
                eVar2.t(gVar2);
            }
            RecyclerView recyclerView2 = uITabLayout.f38996g;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.i.o("recycleView");
                throw null;
            }
            recyclerView2.setAdapter(eVar2);
            uITabLayout.b(tabLayoutBean.getStyle().getMaxItemCount(), tabLayoutBean.getList());
            uITabLayout.f38995f = eVar2;
        }
    }

    public final void setOnTabChangeListener(@Nullable c onTabChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004862048")) {
            iSurgeon.surgeon$dispatch("2004862048", new Object[]{this, onTabChangeListener});
        } else {
            this.f38998i = onTabChangeListener;
        }
    }

    public final void setOnTabClick(@Nullable d onTabClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143571670")) {
            iSurgeon.surgeon$dispatch("1143571670", new Object[]{this, onTabClickListener});
            return;
        }
        g gVar = new g(onTabClickListener);
        this.f38997h = gVar;
        e eVar = this.f38995f;
        if (eVar != null) {
            eVar.t(gVar);
        }
        UITabLayout uITabLayout = this.shadowLayout;
        if (uITabLayout != null) {
            uITabLayout.setOnTabClick(onTabClickListener);
        }
    }

    public final void setOnViewMoreListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965414211")) {
            iSurgeon.surgeon$dispatch("-1965414211", new Object[]{this, bVar});
        } else {
            this.onViewMoreListener = bVar;
        }
    }

    public final void setShadowLayout(@Nullable UITabLayout uITabLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849379752")) {
            iSurgeon.surgeon$dispatch("849379752", new Object[]{this, uITabLayout});
        } else {
            this.shadowLayout = uITabLayout;
        }
    }

    public final void setSplitLineVisible(boolean visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607126084")) {
            iSurgeon.surgeon$dispatch("607126084", new Object[]{this, Boolean.valueOf(visible)});
            return;
        }
        if (visible) {
            View view = this.f38999j;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.f38999j;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        }
        UITabLayout uITabLayout = this.shadowLayout;
        if (uITabLayout != null) {
            uITabLayout.setSplitLineVisible(visible);
        }
    }

    public final void setTabSelect(int pos) {
        List<UITabTitle> list;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886197214")) {
            iSurgeon.surgeon$dispatch("1886197214", new Object[]{this, Integer.valueOf(pos)});
            return;
        }
        if (pos >= 0) {
            UITabsData uITabsData = this.f38993d;
            if (uITabsData != null && (list = uITabsData.getList()) != null) {
                size = list.size();
            }
            if (pos >= size) {
                return;
            }
            ViewPager viewPager = this.f38994e;
            if (viewPager != null) {
                viewPager.setCurrentItem(pos, true);
            }
            UITabLayout uITabLayout = this.shadowLayout;
            if (uITabLayout != null) {
                uITabLayout.setTabSelect(pos);
            }
        }
    }

    public final void setupWithViewPager(@NotNull ViewPager viewpager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69732830")) {
            iSurgeon.surgeon$dispatch("69732830", new Object[]{this, viewpager});
            return;
        }
        kotlin.jvm.internal.i.f(viewpager, "viewpager");
        this.f38994e = viewpager;
        viewpager.addOnPageChangeListener(new i());
        UITabLayout uITabLayout = this.shadowLayout;
        if (uITabLayout != null) {
            uITabLayout.setupWithViewPager(viewpager);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UITabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UITabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        kotlin.jvm.internal.i.f(context, "context");
        a(context, false);
    }
}
