package wd1;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.WalletHomeActivity;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends l0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WalletHomeActivity.AnonymousClass2 f;

    @NotNull
    public final ArrayList g;

    @Nullable
    public Fragment h;

    public a(@NotNull FragmentManager fragmentManager, @NotNull WalletHomeActivity.AnonymousClass2 anonymousClass2) {
        super(fragmentManager, 0);
        this.f = anonymousClass2;
        this.g = new ArrayList();
    }

    @NotNull
    public final Fragment e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1829230489") ? (Fragment) iSurgeon.surgeon$dispatch("1829230489", new Object[]{this, Integer.valueOf(i)}) : (Fragment) this.f.invoke(this.g.get(i));
    }

    @Nullable
    public final Fragment g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1953534194") ? (Fragment) iSurgeon.surgeon$dispatch("-1953534194", new Object[]{this}) : this.h;
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386607603") ? ((Integer) iSurgeon.surgeon$dispatch("-1386607603", new Object[]{this})).intValue() : this.g.size();
    }

    public final void setData(@NotNull List<? extends SelectType> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1873040732")) {
            iSurgeon.surgeon$dispatch("1873040732", new Object[]{this, list});
            return;
        }
        i.f(list, "data");
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.g;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    public final void setPrimaryItem(@NotNull ViewGroup viewGroup, int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793856832")) {
            iSurgeon.surgeon$dispatch("1793856832", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            return;
        }
        i.f(viewGroup, ProtocolConst.KEY_CONTAINER);
        i.f(obj, MonitorCacheEvent.RESOURCE_OBJECT);
        super.setPrimaryItem(viewGroup, i, obj);
        this.h = obj instanceof Fragment ? (Fragment) obj : null;
    }
}
