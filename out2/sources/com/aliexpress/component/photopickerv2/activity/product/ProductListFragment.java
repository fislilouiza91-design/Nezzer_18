package com.aliexpress.component.photopickerv2.activity.product;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.felin.core.recycler.ExtendedRecyclerView;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.photopickerv2.bean.product.Product;
import com.aliexpress.component.photopickerv2.bean.product.ProductListResponse;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.views.base.b;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import hc.e;
import hc.f;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import ld0.i;
import ld0.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/component/photopickerv2/activity/product/ProductListFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lb61/b;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "a", "photo_picker_release"}, k = 1, mv = {1, 4, 0})
public final class ProductListFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a n = new a();
    public i a;
    public e b;
    public MultiSelectConfig c;
    public IPickerPresenter d;
    public ProductImagePickerFragment e;
    public ExtendedRecyclerView f;
    public SwipeRefreshLayout g;
    public LinearLayout h;
    public b j;
    public boolean l;
    public final ArrayList<Product> i = new ArrayList<>();

    @NotNull
    public String k = "1";
    public int m = 1;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final ProductListFragment a(int i, @NotNull MultiSelectConfig multiSelectConfig, @NotNull IPickerPresenter iPickerPresenter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2116831902")) {
                return (ProductListFragment) iSurgeon.surgeon$dispatch("2116831902", new Object[]{this, Integer.valueOf(i), multiSelectConfig, iPickerPresenter});
            }
            kotlin.jvm.internal.i.g(multiSelectConfig, ManifestProperty.FetchType.CONFIG);
            kotlin.jvm.internal.i.g(iPickerPresenter, "presenter");
            ProductListFragment productListFragment = new ProductListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tabType", i);
            bundle.putSerializable("MultiSelectConfig", multiSelectConfig);
            bundle.putSerializable("IPickerPresenter", iPickerPresenter);
            productListFragment.setArguments(bundle);
            return productListFragment;
        }
    }

    public static final void E2(ProductListFragment productListFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082347452")) {
            iSurgeon.surgeon$dispatch("1082347452", new Object[]{productListFragment});
            return;
        }
        productListFragment.i.clear();
        e eVar = productListFragment.b;
        if (eVar == null) {
            kotlin.jvm.internal.i.o("mNetTask");
            throw null;
        }
        eVar.c();
        productListFragment.H2("1");
    }

    @JvmStatic
    @NotNull
    public static final ProductListFragment F2(int i, @NotNull MultiSelectConfig multiSelectConfig, @NotNull IPickerPresenter iPickerPresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672195222") ? (ProductListFragment) iSurgeon.surgeon$dispatch("1672195222", new Object[]{Integer.valueOf(i), multiSelectConfig, iPickerPresenter}) : n.a(i, multiSelectConfig, iPickerPresenter);
    }

    public final void G2(@Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716183490")) {
            iSurgeon.surgeon$dispatch("-1716183490", new Object[]{this, recyclerView});
        } else if (this.l) {
            H2(this.k);
        }
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043095329")) {
            iSurgeon.surgeon$dispatch("-2043095329", new Object[]{this, str});
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.g;
        if (swipeRefreshLayout == null) {
            kotlin.jvm.internal.i.o("picker_srl_product_list");
            throw null;
        }
        swipeRefreshLayout.setRefreshing(true);
        int i = this.m + 1;
        kotlin.jvm.internal.i.g(str, "pageIndex");
        pd0.a aVar = new pd0.a("product.list", "mtop.aliexpress.ugc.feed.product.list", "1.0", NetType.GET);
        aVar.putRequest("tabType", String.valueOf(i));
        aVar.putRequest("useType", String.valueOf(1));
        aVar.putRequest("pageIndex", str);
        aVar.putRequest("pageSize", String.valueOf(20));
        aVar.putRequest("appSource", "AE_APP");
        aVar.putRequest("client_type", "Android");
        j61.a aVarB = j61.a.b();
        kotlin.jvm.internal.i.b(aVarB, "Sky.getInstance()");
        if (aVarB.k()) {
            j61.a aVarB2 = j61.a.b();
            kotlin.jvm.internal.i.b(aVarB2, "Sky.getInstance()");
            LoginInfo loginInfoC = aVarB2.c();
            aVar.putRequest("memberSeq", loginInfoC != null ? String.valueOf(loginInfoC.memberSeq) : null);
        }
        e eVarF = f.e(37799701).k(aVar).g(this).f();
        kotlin.jvm.internal.i.b(eVarF, "GdmOceanRequestTaskBuild…            .createTask()");
        this.b = eVarF;
        eVarF.u();
    }

    public final void I2(@NotNull ProductImagePickerFragment productImagePickerFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-125470976")) {
            iSurgeon.surgeon$dispatch("-125470976", new Object[]{this, productImagePickerFragment});
        } else {
            this.e = productImagePickerFragment;
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501252168")) {
            iSurgeon.surgeon$dispatch("-501252168", new Object[]{this});
            return;
        }
        i iVar = this.a;
        if (iVar == null) {
            kotlin.jvm.internal.i.o("mAdapter");
            throw null;
        }
        ArrayList<Product> arrayListP = iVar.p();
        ArrayList<Product> arrayList = this.i;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new j(arrayListP, arrayList), true);
        kotlin.jvm.internal.i.b(diffResultCalculateDiff, "DiffUtil.calculateDiff(\n…atas(), mDataList), true)");
        i iVar2 = this.a;
        if (iVar2 == null) {
            kotlin.jvm.internal.i.o("mAdapter");
            throw null;
        }
        diffResultCalculateDiff.dispatchUpdatesTo(iVar2);
        i iVar3 = this.a;
        if (iVar3 != null) {
            iVar3.s(arrayList);
        } else {
            kotlin.jvm.internal.i.o("mAdapter");
            throw null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onBusinessResultImpl(@NotNull BusinessResult businessResult) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941376868")) {
            iSurgeon.surgeon$dispatch("941376868", new Object[]{this, businessResult});
            return;
        }
        kotlin.jvm.internal.i.g(businessResult, "result");
        super.onBusinessResultImpl(businessResult);
        if (businessResult.id != 37799701) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.g;
        if (swipeRefreshLayout == null) {
            kotlin.jvm.internal.i.o("picker_srl_product_list");
            throw null;
        }
        swipeRefreshLayout.setRefreshing(false);
        b bVar = this.j;
        if (bVar != null) {
            bVar.b();
        }
        boolean zIsSuccessful = businessResult.isSuccessful();
        ArrayList<Product> arrayList = this.i;
        if (!zIsSuccessful || !(businessResult.getData() instanceof ProductListResponse)) {
            if (arrayList.size() == 0) {
                LinearLayout linearLayout = this.h;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("picker_ll_product_list_empty_data");
                    throw null;
                }
            }
            return;
        }
        Object data = businessResult.getData();
        if (data == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.component.photopickerv2.bean.product.ProductListResponse");
        }
        ProductListResponse productListResponse = (ProductListResponse) data;
        if (productListResponse.getList() != null && productListResponse.getList().size() > 0) {
            LinearLayout linearLayout2 = this.h;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.i.o("picker_ll_product_list_empty_data");
                throw null;
            }
            linearLayout2.setVisibility(8);
            arrayList.addAll(productListResponse.getList());
            i iVar = this.a;
            if (iVar == null) {
                kotlin.jvm.internal.i.o("mAdapter");
                throw null;
            }
            iVar.s(arrayList);
            i iVar2 = this.a;
            if (iVar2 == null) {
                kotlin.jvm.internal.i.o("mAdapter");
                throw null;
            }
            iVar2.notifyDataSetChanged();
        } else if (arrayList.size() == 0) {
            LinearLayout linearLayout3 = this.h;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.i.o("picker_ll_product_list_empty_data");
                throw null;
            }
            linearLayout3.setVisibility(0);
        }
        Boolean hasNext = productListResponse.getHasNext();
        this.l = hasNext != null ? hasNext.booleanValue() : false;
        String nextStartRowKey = productListResponse.getNextStartRowKey();
        if (nextStartRowKey == null) {
            nextStartRowKey = InitSecurityBridge.BLANK_STRING;
        }
        this.k = nextStartRowKey;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onCreate(@Nullable Bundle bundle) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075416900")) {
            iSurgeon.surgeon$dispatch("-1075416900", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.m = arguments.getInt("tabType", this.m);
            Serializable serializable = arguments.getSerializable("MultiSelectConfig");
            if (serializable == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig");
            }
            this.c = (MultiSelectConfig) serializable;
            Serializable serializable2 = arguments.getSerializable("IPickerPresenter");
            if (serializable2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.component.photopickerv2.presenter.IPickerPresenter");
            }
            this.d = (IPickerPresenter) serializable2;
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591326904")) {
            return (View) iSurgeon.surgeon$dispatch("-591326904", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.g(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560470, viewGroup, false);
    }

    public final void onDestroyView() {
        super.onDestroyView();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729300504")) {
            iSurgeon.surgeon$dispatch("1729300504", new Object[]{this});
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Resources resources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231329323")) {
            iSurgeon.surgeon$dispatch("-1231329323", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.g(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        ExtendedRecyclerView extendedRecyclerViewFindViewById = view.findViewById(2131365424);
        kotlin.jvm.internal.i.b(extendedRecyclerViewFindViewById, "view.findViewById(R.id.picker_rv_product_list)");
        this.f = extendedRecyclerViewFindViewById;
        SwipeRefreshLayout swipeRefreshLayoutFindViewById = view.findViewById(2131365425);
        kotlin.jvm.internal.i.b(swipeRefreshLayoutFindViewById, "view.findViewById(R.id.picker_srl_product_list)");
        this.g = swipeRefreshLayoutFindViewById;
        View viewFindViewById = view.findViewById(2131365417);
        kotlin.jvm.internal.i.b(viewFindViewById, "view.findViewById(R.id.p…_product_list_empty_data)");
        this.h = (LinearLayout) viewFindViewById;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2024886643")) {
            iSurgeon2.surgeon$dispatch("-2024886643", new Object[]{this, view});
        } else {
            Resources resources2 = getResources();
            kotlin.jvm.internal.i.b(resources2, "resources");
            MultiSelectConfig multiSelectConfig = this.c;
            if (multiSelectConfig == null) {
                kotlin.jvm.internal.i.o("mSelectConfig");
                throw null;
            }
            IPickerPresenter iPickerPresenter = this.d;
            if (iPickerPresenter == null) {
                kotlin.jvm.internal.i.o("mPresenter");
                throw null;
            }
            ProductImagePickerFragment productImagePickerFragment = this.e;
            if (productImagePickerFragment == null) {
                kotlin.jvm.internal.i.o("mOnActionResult");
                throw null;
            }
            i iVar = new i(resources2, multiSelectConfig, iPickerPresenter, productImagePickerFragment);
            this.a = iVar;
            ExtendedRecyclerView extendedRecyclerView = this.f;
            if (extendedRecyclerView == null) {
                kotlin.jvm.internal.i.o("picker_rv_product_list");
                throw null;
            }
            extendedRecyclerView.setAdapter(iVar);
            ExtendedRecyclerView extendedRecyclerView2 = this.f;
            if (extendedRecyclerView2 == null) {
                kotlin.jvm.internal.i.o("picker_rv_product_list");
                throw null;
            }
            extendedRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
            ExtendedRecyclerView extendedRecyclerView3 = this.f;
            if (extendedRecyclerView3 == null) {
                kotlin.jvm.internal.i.o("picker_rv_product_list");
                throw null;
            }
            Context context = getContext();
            Context context2 = getContext();
            extendedRecyclerView3.addItemDecoration(new bj.a(context, 1, (context2 == null || (resources = context2.getResources()) == null) ? null : resources.getDrawable(2131233646, null)));
            SwipeRefreshLayout swipeRefreshLayout = this.g;
            if (swipeRefreshLayout == null) {
                kotlin.jvm.internal.i.o("picker_srl_product_list");
                throw null;
            }
            swipeRefreshLayout.setOnRefreshListener(new kd0.b(this));
            ExtendedRecyclerView extendedRecyclerView4 = this.f;
            if (extendedRecyclerView4 == null) {
                kotlin.jvm.internal.i.o("picker_rv_product_list");
                throw null;
            }
            b bVar = new b(extendedRecyclerView4);
            this.j = bVar;
            bVar.c(this);
        }
        H2("1");
    }
}
