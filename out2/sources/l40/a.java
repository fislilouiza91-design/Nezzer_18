package l40;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends com.aliexpress.framework.module.adapter.a<b, AbstractC0158a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l40.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0158a extends RecyclerView.ViewHolder {
        public abstract void S(@NotNull b bVar);
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final Object b;

        public b(int i, @NotNull Object obj) {
            i.f(obj, AHEWrapperView.DATA);
            this.a = i;
            this.b = obj;
        }

        @NotNull
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-241111232") ? iSurgeon.surgeon$dispatch("-241111232", new Object[]{this}) : this.b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2024540309") ? ((Integer) iSurgeon.surgeon$dispatch("2024540309", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1702447225")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1702447225", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (this.a == bVar.a && i.a(this.b, bVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1079030224") ? ((Integer) iSurgeon.surgeon$dispatch("-1079030224", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1947034668")) {
                return (String) iSurgeon.surgeon$dispatch("-1947034668", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("DataWrapper(type=");
            sb.append(this.a);
            sb.append(", data=");
            return h.c(sb, this.b, ')');
        }
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1963515185") ? ((Integer) iSurgeon.surgeon$dispatch("1963515185", new Object[]{this, Integer.valueOf(i)})).intValue() : ((b) ((com.aliexpress.framework.module.adapter.a) this).b.get(i)).b();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC0158a abstractC0158a = (AbstractC0158a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554752829")) {
            iSurgeon.surgeon$dispatch("-1554752829", new Object[]{this, abstractC0158a, Integer.valueOf(i)});
            return;
        }
        i.f(abstractC0158a, "holder");
        b bVar = (b) ((com.aliexpress.framework.module.adapter.a) this).b.get(i);
        i.e(bVar, "wrapper");
        abstractC0158a.S(bVar);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746969453")) {
            return (AbstractC0158a) iSurgeon.surgeon$dispatch("-1746969453", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        LayoutInflater layoutInflater = ((com.aliexpress.framework.module.adapter.a) this).a;
        if (i == 0) {
            View viewInflate = layoutInflater.inflate(2131559633, viewGroup, false);
            i.e(viewInflate, "mInflater.inflate(R.layo…ion_title, parent, false)");
            return new n40.e(viewInflate);
        }
        if (i == 1) {
            View viewInflate2 = layoutInflater.inflate(2131559631, viewGroup, false);
            i.e(viewInflate2, "mInflater.inflate(R.layo…sion_perm, parent, false)");
            return new n40.c(viewInflate2);
        }
        if (i == 2) {
            View viewInflate3 = layoutInflater.inflate(2131559629, viewGroup, false);
            i.e(viewInflate3, "mInflater.inflate(R.layo…n_explain, parent, false)");
            return new n40.a(viewInflate3);
        }
        if (i == 3) {
            View viewInflate4 = layoutInflater.inflate(2131559630, viewGroup, false);
            i.e(viewInflate4, "mInflater.inflate(R.layo…_instruct, parent, false)");
            return new n40.b(viewInflate4);
        }
        if (i != 4) {
            View viewInflate5 = layoutInflater.inflate(2131559629, viewGroup, false);
            i.e(viewInflate5, "mInflater.inflate(R.layo…n_explain, parent, false)");
            return new n40.a(viewInflate5);
        }
        View viewInflate6 = layoutInflater.inflate(2131559632, viewGroup, false);
        i.e(viewInflate6, "mInflater.inflate(R.layo…separator, parent, false)");
        return new n40.d(viewInflate6);
    }
}
