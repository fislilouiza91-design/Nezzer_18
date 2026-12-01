package tu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.config.CartFloorRegistry;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceANCContainerView;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel;
import com.aliexpress.android.aeaicart.viewmodel.ahe.CartAheAdapterDelegate;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context h;

    @NotNull
    public final ChoiceANCContainerView i;

    @NotNull
    public final TextView j;

    @Nullable
    public com.alibaba.global.verifysdk.password.c k;

    @Nullable
    public PageViewModel l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Context context, @NotNull View view) {
        super(context, view);
        kotlin.jvm.internal.i.f(view, "anchorView");
        this.h = context;
        View viewInflate = LayoutInflater.from(context).inflate(2131559450, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.tv_title)");
        this.j = (TextView) viewFindViewById;
        Object objFindViewById = viewInflate.findViewById(2131362224);
        kotlin.jvm.internal.i.e(objFindViewById, "rootView.findViewById(R.…anc_mini_floor_container)");
        this.i = (ChoiceANCContainerView) objFindViewById;
        viewInflate.findViewById(2131362760).setOnClickListener(new com.aliexpress.anc.recyclerview.a(this, 5));
        f(viewInflate);
    }

    public static void i(CartAheAdapterDelegate cartAheAdapterDelegate, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845650351")) {
            iSurgeon.surgeon$dispatch("845650351", new Object[]{cartAheAdapterDelegate, list});
        } else {
            kotlin.jvm.internal.i.f(list, "templates");
            cartAheAdapterDelegate.x(list);
        }
    }

    public static void j(g gVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351987406")) {
            iSurgeon.surgeon$dispatch("1351987406", new Object[]{gVar, view});
        } else {
            kotlin.jvm.internal.i.f(gVar, "this$0");
            gVar.c();
        }
    }

    @Override // tu.k
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-186481801")) {
            iSurgeon.surgeon$dispatch("-186481801", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1582401668")) {
            iSurgeon2.surgeon$dispatch("1582401668", new Object[]{this});
        } else {
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build("CartEvent", 3004);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pageId", (Object) null);
            jSONObject.put("fromRepoType", "none");
            kotlin.l lVar = kotlin.l.a;
            eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject));
        }
        super.c();
    }

    public final void k(@NotNull PageViewModel pageViewModel, @NotNull x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028601877")) {
            iSurgeon.surgeon$dispatch("-2028601877", new Object[]{this, pageViewModel, x0Var});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "pageViewModel");
        kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
        ChoiceANCContainerView choiceANCContainerView = this.i;
        RecyclerView recyclerView = choiceANCContainerView.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        RecyclerView recyclerView2 = choiceANCContainerView.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setItemViewCacheSize(12);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-481981515");
        AppCompatActivity appCompatActivity = this.h;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-481981515", new Object[]{this, pageViewModel, x0Var});
        } else {
            CartAheAdapterDelegate cartAheAdapterDelegate = new CartAheAdapterDelegate(x0Var);
            cartAheAdapterDelegate.h = xu.b.a.a();
            ANCAdapterHelper adapterHelper = choiceANCContainerView.getAdapterHelper();
            cartAheAdapterDelegate.setLifecycleOwner(adapterHelper.h());
            adapterHelper.g().E().k(IAncItemModel.class, cartAheAdapterDelegate);
            com.alibaba.global.verifysdk.password.c cVar = new com.alibaba.global.verifysdk.password.c(cartAheAdapterDelegate, 2);
            this.l = pageViewModel;
            this.k = cVar;
            x xVar = appCompatActivity instanceof x ? (x) appCompatActivity : null;
            if (xVar != null) {
                pageViewModel.u().f(xVar, cVar);
            }
        }
        choiceANCContainerView.setViewModel(pageViewModel);
        AppCompatActivity appCompatActivity2 = appCompatActivity instanceof AppCompatActivity ? appCompatActivity : null;
        if (appCompatActivity2 != null) {
            Lifecycle lifecycle = appCompatActivity2.getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "it.lifecycle");
            choiceANCContainerView.bindObserver(lifecycle);
        }
        CartFloorRegistry.a.b(choiceANCContainerView.getAdapterHelper());
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void l() {
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824338050")) {
            iSurgeon.surgeon$dispatch("824338050", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = this.i.getRecyclerView();
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void m() {
        PageViewModel pageViewModel;
        e0<List<AHETemplateItem>> e0VarU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942864090")) {
            iSurgeon.surgeon$dispatch("1942864090", new Object[]{this});
            return;
        }
        com.alibaba.global.verifysdk.password.c cVar = this.k;
        if (cVar != null && (pageViewModel = this.l) != null && (e0VarU = pageViewModel.u()) != null) {
            e0VarU.k(cVar);
        }
        this.k = null;
        this.l = null;
    }

    public final void n(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544283262")) {
            iSurgeon.surgeon$dispatch("-1544283262", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "s");
        TextView textView = this.j;
        if (z) {
            textView.setText(com.aliexpress.htmlspannable.a.a(textView, str));
        } else {
            textView.setText(str);
        }
    }
}
