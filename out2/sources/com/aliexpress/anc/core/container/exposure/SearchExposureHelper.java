package com.aliexpress.anc.core.container.exposure;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.base.AbstractVH;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.anc.core.container.vm.j;
import com.aliexpress.anc.core.container.vm.o;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchExposureHelper implements com.aliexpress.anc.core.container.exposure.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ANCContainerView a;

    @NotNull
    public final e b = f.b(new kv1.a<RecyclerView>() { // from class: com.aliexpress.anc.core.container.exposure.SearchExposureHelper$mRecyclerView$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RecyclerView m80invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1747662327") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1747662327", new Object[]{this}) : this.this$0.a.getRecyclerView();
        }
    });

    @NotNull
    public final e c = f.b(new kv1.a<Handler>() { // from class: com.aliexpress.anc.core.container.exposure.SearchExposureHelper$mHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m79invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1796879750") ? (Handler) iSurgeon.surgeon$dispatch("-1796879750", new Object[]{this}) : new Handler(Looper.getMainLooper(), new SearchExposureHelper.a(new WeakReference(this.this$0)));
        }
    });

    @NotNull
    public final e d = f.b(new kv1.a<ANCAdapterHelper>() { // from class: com.aliexpress.anc.core.container.exposure.SearchExposureHelper$adapterHelper$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ANCAdapterHelper m78invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "468202802") ? (ANCAdapterHelper) iSurgeon.surgeon$dispatch("468202802", new Object[]{this}) : this.this$0.a.getAdapterHelper();
        }
    });

    @NotNull
    public final LinkedHashMap e = new LinkedHashMap();

    @NotNull
    public final b f = new b();

    public static final class a implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WeakReference<SearchExposureHelper> a;

        public a(@NotNull WeakReference<SearchExposureHelper> weakReference) {
            this.a = weakReference;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NotNull Message message) {
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1089279263")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1089279263", new Object[]{this, message})).booleanValue();
            }
            i.f(message, "msg");
            if (message.what != 0) {
                return false;
            }
            try {
                SearchExposureHelper searchExposureHelper = this.a.get();
                if (searchExposureHelper == null) {
                    lVar = null;
                } else {
                    SearchExposureHelper.g(searchExposureHelper);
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
            if (InstrumentAPI.support(iSurgeon, "355561879")) {
                iSurgeon.surgeon$dispatch("355561879", new Object[]{this});
                return;
            }
            SearchExposureHelper searchExposureHelper = SearchExposureHelper.this;
            searchExposureHelper.c();
            RecyclerView recyclerViewI = searchExposureHelper.i();
            if (recyclerViewI == null || (viewTreeObserver = recyclerViewI.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }

    public static final class c implements dt.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ DataSourceCallbackManager a;
        public final /* synthetic */ SearchExposureHelper b;

        public static final class a implements dt.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ SearchExposureHelper a;

            public a(SearchExposureHelper searchExposureHelper) {
                this.a = searchExposureHelper;
            }

            @Override // dt.b
            public final void a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1178186612")) {
                    iSurgeon.surgeon$dispatch("-1178186612", new Object[]{this});
                } else {
                    this.a.c();
                }
            }
        }

        public c(DataSourceCallbackManager dataSourceCallbackManager, SearchExposureHelper searchExposureHelper) {
            this.a = dataSourceCallbackManager;
            this.b = searchExposureHelper;
        }

        @Override // dt.c
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "279706926")) {
                iSurgeon.surgeon$dispatch("279706926", new Object[]{this});
            } else {
                this.a.f(new a(this.b));
            }
        }
    }

    public SearchExposureHelper(@NotNull ANCContainerView aNCContainerView) {
        this.a = aNCContainerView;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    public static final void g(SearchExposureHelper searchExposureHelper) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182561978")) {
            iSurgeon.surgeon$dispatch("-1182561978", new Object[]{searchExposureHelper});
            return;
        }
        if (searchExposureHelper.i() == null) {
            return;
        }
        for (AbstractANCViewHolder abstractANCViewHolder : searchExposureHelper.e.keySet()) {
            Rect rectA = searchExposureHelper.a(abstractANCViewHolder);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-250635935")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-250635935", new Object[]{searchExposureHelper, abstractANCViewHolder})).booleanValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                List<dt.a> listS = (InstrumentAPI.support(iSurgeon3, "-1837818022") ? (ANCAdapterHelper) iSurgeon3.surgeon$dispatch("-1837818022", new Object[]{searchExposureHelper}) : (ANCAdapterHelper) searchExposureHelper.d.getValue()).g().s();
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
        if (InstrumentAPI.support(iSurgeon, "-2120707738")) {
            return (Rect) iSurgeon.surgeon$dispatch("-2120707738", new Object[]{this, abstractANCViewHolder});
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
        if (InstrumentAPI.support(iSurgeon, "-100269486")) {
            iSurgeon.surgeon$dispatch("-100269486", new Object[]{this, abstractANCViewHolder});
        } else {
            this.e.remove(abstractANCViewHolder);
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963554548")) {
            iSurgeon.surgeon$dispatch("1963554548", new Object[]{this});
            return;
        }
        if (h().hasMessages(0)) {
            return;
        }
        Handler handlerH = h();
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        l lVar = l.a;
        handlerH.sendMessage(messageObtain);
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972426104")) {
            iSurgeon.surgeon$dispatch("-1972426104", new Object[]{this});
        } else {
            h().removeCallbacksAndMessages(null);
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "634326586")) {
            iSurgeon.surgeon$dispatch("634326586", new Object[]{this});
            return;
        }
        Iterator it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            ((AbstractANCViewHolder) ((Map.Entry) it.next()).getKey()).resetExposureState();
        }
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void e(@Nullable o oVar) {
        RecyclerView recyclerViewI;
        ViewTreeObserver viewTreeObserver;
        DataSourceCallbackManager dataSourceCallbackManagerN1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1007885544")) {
            iSurgeon.surgeon$dispatch("1007885544", new Object[]{this, oVar});
            return;
        }
        l lVar = null;
        j jVar = oVar instanceof j ? (j) oVar : null;
        if (jVar != null && (dataSourceCallbackManagerN1 = jVar.n1()) != null) {
            dataSourceCallbackManagerN1.e(new c(dataSourceCallbackManagerN1, this));
            lVar = l.a;
        }
        if (lVar != null || (recyclerViewI = i()) == null || (viewTreeObserver = recyclerViewI.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.f);
    }

    @Override // com.aliexpress.anc.core.container.exposure.b
    public final void f(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809541201")) {
            iSurgeon.surgeon$dispatch("-1809541201", new Object[]{this, abstractANCViewHolder});
        } else {
            this.e.put(abstractANCViewHolder, abstractANCViewHolder.getVisibleRect());
        }
    }

    public final Handler h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267810308") ? (Handler) iSurgeon.surgeon$dispatch("1267810308", new Object[]{this}) : (Handler) this.c.getValue();
    }

    public final RecyclerView i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "855351777") ? (RecyclerView) iSurgeon.surgeon$dispatch("855351777", new Object[]{this}) : (RecyclerView) this.b.getValue();
    }
}
