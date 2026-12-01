package ie1;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletAds;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import hd1.m0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import u1.b;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: ie1.a$a, reason: collision with other inner class name */
    public final class C0087a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final View a;

        @NotNull
        public final m0 b;

        public C0087a(@NotNull View view) {
            super(view);
            this.a = view;
            m0 m0VarA = m0.a(view);
            i.e(m0VarA, "bind(item)");
            this.b = m0VarA;
        }

        public final void S(@NotNull OpenWalletAds openWalletAds) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1777699902")) {
                iSurgeon.surgeon$dispatch("1777699902", new Object[]{this, openWalletAds});
                return;
            }
            i.f(openWalletAds, "openWalletAds");
            String mainImage = openWalletAds.getMainImage();
            m0 m0Var = this.b;
            if (mainImage != null) {
                c.d();
                com.aliexpress.service.utils.a.a(this.a.getContext(), 12.0f);
                m0Var.a.getLayoutParams().height = 0;
                m0Var.a.load(mainImage);
            }
            m0Var.c.setText(openWalletAds.getMainText());
            String desc = openWalletAds.getDesc();
            if (desc == null || desc.length() == 0) {
                return;
            }
            TextView textView = m0Var.b;
            String desc2 = openWalletAds.getDesc();
            i.c(desc2);
            textView.setText(b.a(desc2));
            id1.b.a(textView, null, 60);
        }
    }

    public final void destroyItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738265242")) {
            iSurgeon.surgeon$dispatch("738265242", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        i.f(viewGroup, ProtocolConst.KEY_CONTAINER);
        i.f(obj, MonitorCacheEvent.RESOURCE_OBJECT);
        viewGroup.removeView(((RecyclerView.ViewHolder) ((C0087a) this.b.get(i))).itemView);
    }

    public final C0087a e(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "688467735")) {
            return (C0087a) iSurgeon.surgeon$dispatch("688467735", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560075, viewGroup, false);
        i.e(viewA, AKPopConfig.ATTACH_MODE_VIEW);
        return new C0087a(viewA);
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634732337") ? ((Integer) iSurgeon.surgeon$dispatch("634732337", new Object[]{this})).intValue() : this.a.size();
    }

    @NotNull
    public final Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916055356")) {
            return iSurgeon.surgeon$dispatch("-916055356", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, ProtocolConst.KEY_CONTAINER);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        ArrayList arrayList2 = this.a;
        if (size < arrayList2.size()) {
            arrayList.add(e(viewGroup));
        }
        C0087a c0087aE = e(viewGroup);
        c0087aE.S((OpenWalletAds) arrayList2.get(i));
        viewGroup.addView(((RecyclerView.ViewHolder) c0087aE).itemView);
        View view = ((RecyclerView.ViewHolder) c0087aE).itemView;
        i.e(view, "bindHolder.itemView");
        return view;
    }

    public final boolean isViewFromObject(@NotNull View view, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116025139")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2116025139", new Object[]{this, view, obj})).booleanValue();
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        i.f(obj, MonitorCacheEvent.RESOURCE_OBJECT);
        return view.equals(obj);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setData(@NotNull List<OpenWalletAds> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501558200")) {
            iSurgeon.surgeon$dispatch("1501558200", new Object[]{this, list});
            return;
        }
        List<OpenWalletAds> list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list2);
        notifyDataSetChanged();
    }
}
