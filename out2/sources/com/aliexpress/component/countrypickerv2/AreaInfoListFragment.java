package com.aliexpress.component.countrypickerv2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.felin.core.quickscroll.MaterialDesignQuickScroller;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import hc0.k;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "a", "b", "c", "RENDER_TYPE", "Status", "library_release"}, k = 1, mv = {1, 4, 0})
public final class AreaInfoListFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final b r = new b();
    public ListView b;
    public RelativeLayout c;
    public MaterialDesignQuickScroller d;
    public ViewGroup e;
    public ViewGroup f;
    public ViewGroup g;
    public hc0.a h;
    public HierarchyNode j;
    public HierarchyNode k;
    public String l;
    public String m;
    public boolean n;
    public a o;
    public ShippingAddressSelectV2Activity p;
    public final int a = 100;
    public Status i = Status.INIT;
    public final d q = new d();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment$RENDER_TYPE;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "UNKNOW", "HAS_CHILDREN", "NO_CHILDREN", "library_release"}, k = 1, mv = {1, 1, 15})
    public enum RENDER_TYPE {
        UNKNOW,
        HAS_CHILDREN,
        NO_CHILDREN
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment$Status;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "INIT", "INIT_LOADING", "SUC", "ERROR", "POP_LOADING", "library_release"}, k = 1, mv = {1, 1, 15})
    public enum Status {
        INIT,
        INIT_LOADING,
        SUC,
        ERROR,
        POP_LOADING
    }

    public interface a {
        @NotNull
        Map<String, k> getCacheMap();

        @Nullable
        HierarchyNode getChildHierarchyNode(@NotNull HierarchyNode hierarchyNode);

        @Nullable
        HierarchyNode getParentHierarchyNode(@NotNull HierarchyNode hierarchyNode);
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AreaInfoListFragment a(@NotNull HierarchyNode hierarchyNode, @Nullable String str, @NotNull String str2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1242056822")) {
                return (AreaInfoListFragment) iSurgeon.surgeon$dispatch("1242056822", new Object[]{this, hierarchyNode, str, str2, Boolean.valueOf(z)});
            }
            i.g(str2, "countryCode");
            AreaInfoListFragment areaInfoListFragment = new AreaInfoListFragment();
            Bundle bundle = new Bundle();
            areaInfoListFragment.setArguments(bundle);
            bundle.putSerializable("key_address_display_mode", hierarchyNode);
            if (str != null) {
                bundle.putString("key_address_target_language", str);
            }
            bundle.putString("key_address_country_code", str2);
            bundle.putBoolean("key_address_use_local_address", z);
            return areaInfoListFragment;
        }
    }

    public interface c {
        void onInitSuc(@NotNull HierarchyNode hierarchyNode);

        void onNodeSelected(@NotNull HierarchyNode hierarchyNode, boolean z);

        void onStatusChanged(@NotNull Status status);
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(@NotNull AddressNode addressNode, @NotNull AREA_LEVEL area_level) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-872817007")) {
                iSurgeon.surgeon$dispatch("-872817007", new Object[]{this, addressNode, area_level});
                return;
            }
            i.g(addressNode, "node");
            i.g(area_level, "clickedAreaLevel");
            RENDER_TYPE render_type = addressNode.hasChildren ? RENDER_TYPE.HAS_CHILDREN : RENDER_TYPE.NO_CHILDREN;
            String str = addressNode.code;
            i.b(str, "node.code");
            String name = addressNode.getName();
            i.b(name, "node.getName()");
            AreaInfoListFragment.this.I2(new HierarchyNode(str, name, area_level), render_type);
        }
    }

    public static final class e implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws TypeCastException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1144858223")) {
                iSurgeon.surgeon$dispatch("-1144858223", new Object[]{this, view});
            } else {
                AreaInfoListFragment.this.G2();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void E2(k kVar, HierarchyNode hierarchyNode) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2120736069")) {
            iSurgeon.surgeon$dispatch("2120736069", new Object[]{this, kVar, hierarchyNode});
            return;
        }
        if (!kVar.b()) {
            a aVar = this.o;
            if (aVar != null) {
                H2(aVar.getParentHierarchyNode(hierarchyNode));
                return;
            } else {
                i.o("cacheProvider");
                throw null;
            }
        }
        P2(Status.SUC);
        N2(false);
        L2(true);
        M2(false);
        ShippingAddressSelectV2Activity shippingAddressSelectV2Activity = this.p;
        if (shippingAddressSelectV2Activity != null) {
            shippingAddressSelectV2Activity.onInitSuc(hierarchyNode);
        }
        AREA_LEVEL area_levelB = AREA_LEVEL.INSTANCE.b(hierarchyNode.getAreaLevel());
        if (area_levelB != null) {
            hc0.a aVar2 = this.h;
            if (aVar2 == null) {
                i.o("adapter");
                throw null;
            }
            a aVar3 = this.o;
            if (aVar3 == null) {
                i.o("cacheProvider");
                throw null;
            }
            aVar2.g(aVar3.getChildHierarchyNode(hierarchyNode));
            hc0.a aVar4 = this.h;
            if (aVar4 == null) {
                i.o("adapter");
                throw null;
            }
            aVar4.e(area_levelB);
            hc0.a aVar5 = this.h;
            if (aVar5 == null) {
                i.o("adapter");
                throw null;
            }
            AddressNode addressNodeA = kVar.a();
            if (addressNodeA == null) {
                i.m();
                throw null;
            }
            List<? extends AddressNode> list = addressNodeA.children;
            i.b(list, "cachedNodeInfo.nodesResult!!.children");
            aVar5.d(list);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void F2(k kVar, HierarchyNode hierarchyNode) throws TypeCastException {
        AREA_LEVEL area_levelB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084771198")) {
            iSurgeon.surgeon$dispatch("-1084771198", new Object[]{this, kVar, hierarchyNode});
            return;
        }
        P2(Status.SUC);
        O2(false);
        if (!kVar.c() || kVar.a() == null) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                i.m();
                throw null;
            }
            Toast.makeText((Context) activity, 2131890789, 0).show();
        } else {
            if (kVar.b() && (area_levelB = AREA_LEVEL.INSTANCE.b(hierarchyNode.getAreaLevel())) != null) {
                hc0.a aVar = this.h;
                if (aVar == null) {
                    i.o("adapter");
                    throw null;
                }
                a aVar2 = this.o;
                if (aVar2 == null) {
                    i.o("cacheProvider");
                    throw null;
                }
                aVar.g(aVar2.getChildHierarchyNode(hierarchyNode));
                hc0.a aVar3 = this.h;
                if (aVar3 == null) {
                    i.o("adapter");
                    throw null;
                }
                aVar3.e(area_levelB);
                hc0.a aVar4 = this.h;
                if (aVar4 == null) {
                    i.o("adapter");
                    throw null;
                }
                AddressNode addressNodeA = kVar.a();
                if (addressNodeA == null) {
                    i.m();
                    throw null;
                }
                List<? extends AddressNode> list = addressNodeA.children;
                i.b(list, "cachedNodeInfo.nodesResult!!.children");
                aVar4.d(list);
            }
            ShippingAddressSelectV2Activity shippingAddressSelectV2Activity = this.p;
            if (shippingAddressSelectV2Activity != null) {
                shippingAddressSelectV2Activity.onNodeSelected(hierarchyNode, kVar.b());
            }
        }
        this.j = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void G2() throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939257676")) {
            iSurgeon.surgeon$dispatch("-939257676", new Object[]{this});
            return;
        }
        P2(Status.INIT_LOADING);
        N2(true);
        L2(false);
        M2(false);
        H2(this.k);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void H2(HierarchyNode hierarchyNode) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011099585")) {
            iSurgeon.surgeon$dispatch("-1011099585", new Object[]{this, hierarchyNode});
            return;
        }
        if (hierarchyNode == null) {
            finishActivity();
            return;
        }
        if (AREA_LEVEL.INSTANCE.b(hierarchyNode.getAreaLevel()) == null) {
            a aVar = this.o;
            if (aVar == null) {
                i.o("cacheProvider");
                throw null;
            }
            HierarchyNode parentHierarchyNode = aVar.getParentHierarchyNode(hierarchyNode);
            if (parentHierarchyNode == null) {
                finishActivity();
                return;
            }
            this.j = parentHierarchyNode;
        } else {
            this.j = hierarchyNode;
        }
        a aVar2 = this.o;
        if (aVar2 == null) {
            i.o("cacheProvider");
            throw null;
        }
        k kVar = aVar2.getCacheMap().get(hierarchyNode.getCode());
        if (kVar != null) {
            HierarchyNode hierarchyNode2 = this.j;
            if (hierarchyNode2 != null) {
                E2(kVar, hierarchyNode2);
                return;
            } else {
                i.m();
                throw null;
            }
        }
        HierarchyNode hierarchyNode3 = this.j;
        if (hierarchyNode3 != null) {
            J2(hierarchyNode3);
        } else {
            i.m();
            throw null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void I2(@NotNull HierarchyNode hierarchyNode, @NotNull RENDER_TYPE render_type) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518985356")) {
            iSurgeon.surgeon$dispatch("1518985356", new Object[]{this, hierarchyNode, render_type});
            return;
        }
        i.g(hierarchyNode, "displayNode");
        i.g(render_type, "renderType");
        if (this.i != Status.SUC) {
            return;
        }
        if (AREA_LEVEL.INSTANCE.b(hierarchyNode.getAreaLevel()) == null || render_type == RENDER_TYPE.NO_CHILDREN) {
            ShippingAddressSelectV2Activity shippingAddressSelectV2Activity = this.p;
            if (shippingAddressSelectV2Activity != null) {
                shippingAddressSelectV2Activity.onNodeSelected(hierarchyNode, false);
                return;
            }
            return;
        }
        P2(Status.POP_LOADING);
        O2(true);
        this.j = hierarchyNode;
        a aVar = this.o;
        if (aVar == null) {
            i.o("cacheProvider");
            throw null;
        }
        k kVar = aVar.getCacheMap().get(hierarchyNode.getCode());
        if (kVar != null) {
            F2(kVar, hierarchyNode);
        } else {
            J2(hierarchyNode);
        }
    }

    public final void J2(HierarchyNode hierarchyNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481672050")) {
            iSurgeon.surgeon$dispatch("481672050", new Object[]{this, hierarchyNode});
            return;
        }
        gc0.a aVar = new gc0.a();
        aVar.c(this.l);
        if (hierarchyNode.getAreaLevel() != AREA_LEVEL.FIRST_LEVEL) {
            aVar.b(hierarchyNode.getCode());
        }
        String str = this.m;
        if (str != null) {
            aVar.d(str);
        }
        aVar.putRequest("useLocalAddress", this.n ? "true" : "false");
        fb0.a.a().executeTask(new hc.e(this.a, getTaskManager(), aVar, this));
    }

    public final void K2(@NotNull ShippingAddressSelectV2Activity shippingAddressSelectV2Activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528864285")) {
            iSurgeon.surgeon$dispatch("528864285", new Object[]{this, shippingAddressSelectV2Activity});
        } else {
            this.p = shippingAddressSelectV2Activity;
        }
    }

    public final void L2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503659667")) {
            iSurgeon.surgeon$dispatch("503659667", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        RelativeLayout relativeLayout = this.c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(z ? 0 : 8);
        } else {
            i.o("rlContent");
            throw null;
        }
    }

    public final void M2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044041886")) {
            iSurgeon.surgeon$dispatch("-2044041886", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        } else {
            i.o("loadingErrorView");
            throw null;
        }
    }

    public final void N2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660918230")) {
            iSurgeon.surgeon$dispatch("660918230", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        } else {
            i.o("loadingView");
            throw null;
        }
    }

    public final void O2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527646289")) {
            iSurgeon.surgeon$dispatch("-527646289", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        } else {
            i.o("popLoadingView");
            throw null;
        }
    }

    public final void P2(Status status) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-65854300")) {
            iSurgeon.surgeon$dispatch("-65854300", new Object[]{this, status});
            return;
        }
        if (status == this.i) {
            return;
        }
        this.i = status;
        ShippingAddressSelectV2Activity shippingAddressSelectV2Activity = this.p;
        if (shippingAddressSelectV2Activity != null) {
            shippingAddressSelectV2Activity.onStatusChanged(status);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onActivityCreated(@Nullable Bundle bundle) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406019439")) {
            iSurgeon.surgeon$dispatch("-406019439", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "17004623")) {
            iSurgeon2.surgeon$dispatch("17004623", new Object[]{this});
        } else {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                i.m();
                throw null;
            }
            hc0.a aVar = new hc0.a(activity);
            this.h = aVar;
            ListView listView = this.b;
            if (listView == null) {
                i.o("lvContent");
                throw null;
            }
            listView.setAdapter((ListAdapter) aVar);
            hc0.a aVar2 = this.h;
            if (aVar2 == null) {
                i.o("adapter");
                throw null;
            }
            aVar2.f(this.q);
            MaterialDesignQuickScroller materialDesignQuickScroller = this.d;
            if (materialDesignQuickScroller == null) {
                i.o("scroller");
                throw null;
            }
            ListView listView2 = this.b;
            if (listView2 == null) {
                i.o("lvContent");
                throw null;
            }
            hc0.a aVar3 = this.h;
            if (aVar3 == null) {
                i.o("adapter");
                throw null;
            }
            materialDesignQuickScroller.init(listView2, aVar3);
        }
        a activity2 = getActivity();
        a aVar4 = activity2 instanceof a ? activity2 : null;
        if (aVar4 == null) {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.setResult(0);
                activity3.finish();
                return;
            }
            return;
        }
        this.o = aVar4;
        if (this.i == Status.INIT) {
            G2();
        } else {
            finishActivity();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onBusinessResultImpl(@Nullable BusinessResult businessResult) throws TypeCastException {
        HierarchyNode hierarchyNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824768758")) {
            iSurgeon.surgeon$dispatch("-1824768758", new Object[]{this, businessResult});
            return;
        }
        super.onBusinessResultImpl(businessResult);
        if (businessResult == null || businessResult.id != this.a) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "303914321")) {
            iSurgeon2.surgeon$dispatch("303914321", new Object[]{this, businessResult});
            return;
        }
        int i = businessResult.mResultCode;
        if (i != 0) {
            if (i != 1) {
                return;
            }
            Status status = this.i;
            if (status == Status.INIT_LOADING) {
                P2(Status.ERROR);
                M2(true);
                L2(false);
                N2(false);
                return;
            }
            if (status == Status.POP_LOADING) {
                P2(Status.SUC);
                O2(false);
                return;
            }
            return;
        }
        Status status2 = this.i;
        if (status2 == Status.INIT_LOADING) {
            HierarchyNode hierarchyNode2 = this.j;
            if (hierarchyNode2 != null) {
                Object data = businessResult.getData();
                if (!(data instanceof AddressNode)) {
                    data = null;
                }
                AddressNode addressNode = (AddressNode) data;
                k kVar = new k(addressNode, addressNode != null);
                a aVar = this.o;
                if (aVar == null) {
                    i.o("cacheProvider");
                    throw null;
                }
                aVar.getCacheMap().put(hierarchyNode2.getCode(), kVar);
                E2(kVar, hierarchyNode2);
                return;
            }
            return;
        }
        if (status2 != Status.POP_LOADING || (hierarchyNode = this.j) == null) {
            return;
        }
        Object data2 = businessResult.getData();
        if (!(data2 instanceof AddressNode)) {
            data2 = null;
        }
        AddressNode addressNode2 = (AddressNode) data2;
        k kVar2 = new k(addressNode2, addressNode2 != null);
        a aVar2 = this.o;
        if (aVar2 == null) {
            i.o("cacheProvider");
            throw null;
        }
        aVar2.getCacheMap().put(hierarchyNode.getCode(), kVar2);
        F2(kVar2, hierarchyNode);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276688354")) {
            iSurgeon.surgeon$dispatch("1276688354", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("key_address_display_mode") : null;
        if (!(serializable instanceof HierarchyNode)) {
            serializable = null;
        }
        this.k = (HierarchyNode) serializable;
        Bundle arguments2 = getArguments();
        this.m = arguments2 != null ? arguments2.getString("key_address_target_language") : null;
        Bundle arguments3 = getArguments();
        this.l = arguments3 != null ? arguments3.getString("key_address_country_code") : null;
        Bundle arguments4 = getArguments();
        this.n = arguments4 != null ? arguments4.getBoolean("key_address_use_local_address") : false;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363518366")) {
            return (View) iSurgeon.surgeon$dispatch("-363518366", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.g(layoutInflater, "inflater");
        return layoutInflater.inflate(2131558986, viewGroup, false);
    }

    public final void onDestroyView() {
        super.onDestroyView();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834541246")) {
            iSurgeon.surgeon$dispatch("1834541246", new Object[]{this});
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364466939")) {
            iSurgeon.surgeon$dispatch("1364466939", new Object[]{this, view, bundle});
            return;
        }
        i.g(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(2131365925);
        i.b(viewFindViewById, "view.findViewById(R.id.rl_content)");
        this.c = (RelativeLayout) viewFindViewById;
        MaterialDesignQuickScroller materialDesignQuickScrollerFindViewById = view.findViewById(2131366220);
        i.b(materialDesignQuickScrollerFindViewById, "view.findViewById(R.id.scroller)");
        this.d = materialDesignQuickScrollerFindViewById;
        View viewFindViewById2 = view.findViewById(2131364637);
        i.b(viewFindViewById2, "view.findViewById(R.id.ll_content)");
        this.b = (ListView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131364734);
        i.b(viewFindViewById3, "view.findViewById(R.id.ll_loading)");
        this.e = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131364735);
        i.b(viewFindViewById4, "view.findViewById(R.id.ll_loading_error)");
        this.f = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131364787);
        i.b(viewFindViewById5, "view.findViewById(R.id.ll_pop_loading)");
        this.g = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131362506);
        i.b(viewFindViewById6, "view.findViewById(R.id.btn_error_retry)");
        ((TextView) viewFindViewById6).setOnClickListener(new e());
    }
}
