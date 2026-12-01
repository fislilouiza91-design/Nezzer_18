package com.aliexpress.android.aeaicart.ui.dialog;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitGroup;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    public final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final View a;

        @NotNull
        public final CheckBox b;

        @NotNull
        public final TextView c;

        @NotNull
        public final RecyclerView d;
        public final C0030a e;

        @Nullable
        public ReachLimitGroup f;

        /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.dialog.o$a$a, reason: collision with other inner class name */
        public final class C0030a extends RecyclerView.Adapter<C0031a> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CartManageItemAdapter$ReachLimitGroupViewHolder$setupProductGrid$1 a;

            @NotNull
            public final ArrayList b = new ArrayList();

            @NotNull
            public String c = InitSecurityBridge.BLANK_STRING;

            /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.dialog.o$a$a$a, reason: collision with other inner class name */
            public final class C0031a extends RecyclerView.ViewHolder {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final CheckBox a;

                @NotNull
                public final RemoteImageView b;

                @NotNull
                public final View c;
                public final int d;

                public C0031a(View view) {
                    super(view);
                    View viewFindViewById = view.findViewById(2131362686);
                    kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.cb_product_select)");
                    this.a = (CheckBox) viewFindViewById;
                    RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364342);
                    kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_product_image)");
                    this.b = remoteImageViewFindViewById;
                    View viewFindViewById2 = view.findViewById(2131368438);
                    kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.view_product_mask)");
                    this.c = viewFindViewById2;
                    this.d = 150994944;
                }

                public static void S(C0030a c0030a, ReachLimitProduct reachLimitProduct, View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1309487754")) {
                        iSurgeon.surgeon$dispatch("1309487754", new Object[]{c0030a, reachLimitProduct, view});
                    } else {
                        kotlin.jvm.internal.i.f(reachLimitProduct, "$product");
                        c0030a.a.invoke(reachLimitProduct);
                    }
                }

                public static void T(C0030a c0030a, ReachLimitProduct reachLimitProduct, C0031a c0031a, View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-316335653")) {
                        iSurgeon.surgeon$dispatch("-316335653", new Object[]{c0030a, reachLimitProduct, c0031a, view});
                        return;
                    }
                    kotlin.jvm.internal.i.f(reachLimitProduct, "$product");
                    kotlin.jvm.internal.i.f(c0031a, "this$1");
                    c0030a.a.invoke(reachLimitProduct);
                    CheckBox checkBox = c0031a.a;
                    checkBox.setChecked(!checkBox.isChecked());
                }

                public final void U(@NotNull ReachLimitProduct reachLimitProduct, @NotNull String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-502394438")) {
                        iSurgeon.surgeon$dispatch("-502394438", new Object[]{this, reachLimitProduct, str});
                        return;
                    }
                    kotlin.jvm.internal.i.f(reachLimitProduct, "product");
                    kotlin.jvm.internal.i.f(str, "groupType");
                    this.b.load(reachLimitProduct.skuImgUrl);
                    boolean z = reachLimitProduct.isSelected;
                    CheckBox checkBox = this.a;
                    checkBox.setChecked(z);
                    C0030a c0030a = C0030a.this;
                    checkBox.setOnClickListener(new com.alibaba.global.payment.ui.widgets.c(c0030a, reachLimitProduct, 1));
                    ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.alibaba.aliexpresshd.home.splash.l(1, c0030a, reachLimitProduct, this));
                    this.c.setBackgroundColor(this.d);
                }
            }

            public C0030a(@NotNull CartManageItemAdapter$ReachLimitGroupViewHolder$setupProductGrid$1 cartManageItemAdapter$ReachLimitGroupViewHolder$setupProductGrid$1) {
                this.a = cartManageItemAdapter$ReachLimitGroupViewHolder$setupProductGrid$1;
            }

            public final int getItemCount() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1631509458") ? ((Integer) iSurgeon.surgeon$dispatch("-1631509458", new Object[]{this})).intValue() : this.b.size();
            }

            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0031a c0031a = (C0031a) viewHolder;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "580175359")) {
                    iSurgeon.surgeon$dispatch("580175359", new Object[]{this, c0031a, Integer.valueOf(i)});
                } else {
                    kotlin.jvm.internal.i.f(c0031a, "holder");
                    c0031a.U((ReachLimitProduct) this.b.get(i), this.c);
                }
            }

            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "236164311")) {
                    return (C0031a) iSurgeon.surgeon$dispatch("236164311", new Object[]{this, viewGroup, Integer.valueOf(i)});
                }
                View viewB = c8.a.b(2131559464, viewGroup, viewGroup, "parent", false);
                kotlin.jvm.internal.i.e(viewB, "view");
                return new C0031a(viewB);
            }

            @SuppressLint({"NotifyDataSetChanged"})
            public final void p(@Nullable List<? extends ReachLimitProduct> list, @Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-45160200")) {
                    iSurgeon.surgeon$dispatch("-45160200", new Object[]{this, list, str});
                    return;
                }
                if (str == null) {
                    return;
                }
                ArrayList arrayList = this.b;
                arrayList.clear();
                if (list != null) {
                    arrayList.addAll(list);
                }
                this.c = str;
                notifyDataSetChanged();
            }
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [com.aliexpress.android.aeaicart.ui.dialog.CartManageItemAdapter$ReachLimitGroupViewHolder$setupProductGrid$1] */
        public a(View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131363716);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.group_header_container)");
            this.a = viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131362681);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.cb_group_select)");
            this.b = (CheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131367448);
            kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_group_name)");
            this.c = (TextView) viewFindViewById3;
            RecyclerView recyclerViewFindViewById = view.findViewById(2131366162);
            kotlin.jvm.internal.i.e(recyclerViewFindViewById, "itemView.findViewById(R.id.rv_products_grid)");
            RecyclerView recyclerView = recyclerViewFindViewById;
            this.d = recyclerView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1459781329")) {
                iSurgeon.surgeon$dispatch("1459781329", new Object[]{this});
                return;
            }
            this.e = new C0030a(new kv1.l<ReachLimitProduct, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.dialog.CartManageItemAdapter$ReachLimitGroupViewHolder$setupProductGrid$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ReachLimitProduct) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull ReachLimitProduct reachLimitProduct) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1463422170")) {
                        iSurgeon2.surgeon$dispatch("-1463422170", new Object[]{this, reachLimitProduct});
                    } else {
                        kotlin.jvm.internal.i.f(reachLimitProduct, "product");
                        o.a.T(this.this$0, reachLimitProduct);
                    }
                }
            });
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            recyclerView.addItemDecoration(new p(com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 6.0f)));
            recyclerView.setLayoutManager(new GridLayoutManager(((RecyclerView.ViewHolder) this).itemView.getContext(), 4));
            C0030a c0030a = this.e;
            if (c0030a != null) {
                recyclerView.setAdapter(c0030a);
            } else {
                kotlin.jvm.internal.i.o("productGridAdapter");
                throw null;
            }
        }

        public static void S(a aVar, View view) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1586859333")) {
                iSurgeon.surgeon$dispatch("-1586859333", new Object[]{aVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "this$0");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1573868552")) {
                iSurgeon2.surgeon$dispatch("1573868552", new Object[]{aVar});
                return;
            }
            ReachLimitGroup reachLimitGroup = aVar.f;
            if (reachLimitGroup == null || (str = reachLimitGroup.groupName) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = o.this.b;
            Boolean bool = (Boolean) linkedHashMap.get(str);
            boolean zBooleanValue = true ^ (bool != null ? bool.booleanValue() : false);
            linkedHashMap.put(str, Boolean.valueOf(zBooleanValue));
            List<ReachLimitProduct> list = reachLimitGroup.reachLimitProducts;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((ReachLimitProduct) it.next()).isSelected = zBooleanValue;
                }
            }
            C0030a c0030a = aVar.e;
            if (c0030a != null) {
                c0030a.notifyDataSetChanged();
            } else {
                kotlin.jvm.internal.i.o("productGridAdapter");
                throw null;
            }
        }

        public static final void T(a aVar, ReachLimitProduct reachLimitProduct) {
            String str;
            List<ReachLimitProduct> list;
            boolean z = true;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1372849088")) {
                iSurgeon.surgeon$dispatch("1372849088", new Object[]{aVar, reachLimitProduct});
                return;
            }
            reachLimitProduct.isSelected = !reachLimitProduct.isSelected;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1198069862")) {
                iSurgeon2.surgeon$dispatch("1198069862", new Object[]{aVar});
                return;
            }
            ReachLimitGroup reachLimitGroup = aVar.f;
            if (reachLimitGroup == null || (str = reachLimitGroup.groupName) == null || (list = reachLimitGroup.reachLimitProducts) == null || list.isEmpty()) {
                return;
            }
            List<ReachLimitProduct> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (!((ReachLimitProduct) it.next()).isSelected) {
                        z = false;
                        break;
                    }
                }
            }
            LinkedHashMap linkedHashMap = o.this.b;
            Boolean bool = (Boolean) linkedHashMap.get(str);
            if (z != (bool != null ? bool.booleanValue() : false)) {
                linkedHashMap.put(str, Boolean.valueOf(z));
                aVar.V();
            }
        }

        public final void U(@NotNull ReachLimitGroup reachLimitGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-85988092")) {
                iSurgeon.surgeon$dispatch("-85988092", new Object[]{this, reachLimitGroup});
                return;
            }
            kotlin.jvm.internal.i.f(reachLimitGroup, "group");
            this.f = reachLimitGroup;
            this.a.setVisibility(0);
            this.c.setText(reachLimitGroup.groupName);
            V();
            this.b.setOnClickListener(new n(this, 0));
            List<ReachLimitProduct> list = reachLimitGroup.reachLimitProducts;
            RecyclerView recyclerView = this.d;
            if (list == null || !(!list.isEmpty())) {
                recyclerView.setVisibility(8);
                return;
            }
            recyclerView.setVisibility(0);
            C0030a c0030a = this.e;
            if (c0030a != null) {
                c0030a.p(reachLimitGroup.reachLimitProducts, reachLimitGroup.groupType);
            } else {
                kotlin.jvm.internal.i.o("productGridAdapter");
                throw null;
            }
        }

        public final void V() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1468561905")) {
                iSurgeon.surgeon$dispatch("1468561905", new Object[]{this});
                return;
            }
            ReachLimitGroup reachLimitGroup = this.f;
            if (reachLimitGroup == null) {
                return;
            }
            Boolean bool = (Boolean) o.this.b.get(reachLimitGroup.groupName);
            this.b.setChecked(bool != null ? bool.booleanValue() : false);
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1830586234") ? ((Integer) iSurgeon.surgeon$dispatch("1830586234", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174885827")) {
            iSurgeon.surgeon$dispatch("-174885827", new Object[]{this, aVar, Integer.valueOf(i)});
        } else {
            kotlin.jvm.internal.i.f(aVar, "holder");
            aVar.U((ReachLimitGroup) this.a.get(i));
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334616679")) {
            return (a) iSurgeon.surgeon$dispatch("-334616679", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131559465, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new a(viewB);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void p(@NotNull List<? extends ReachLimitGroup> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928813598")) {
            iSurgeon.surgeon$dispatch("-1928813598", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "newGroups");
        ArrayList<ReachLimitGroup> arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.clear();
        for (ReachLimitGroup reachLimitGroup : arrayList) {
            String str = reachLimitGroup.groupName;
            if (str != null) {
                linkedHashMap.put(str, Boolean.TRUE);
                List<ReachLimitProduct> list2 = reachLimitGroup.reachLimitProducts;
                if (list2 != null) {
                    for (ReachLimitProduct reachLimitProduct : list2) {
                        reachLimitProduct.groupType = reachLimitGroup.groupType;
                        reachLimitProduct.isSelected = true;
                    }
                }
            }
        }
        notifyDataSetChanged();
    }
}
