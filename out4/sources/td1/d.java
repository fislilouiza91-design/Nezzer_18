package td1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends RecyclerView.Adapter<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final he1.a<String> a;

    @NotNull
    public final ArrayList b;

    @Nullable
    public String c;

    public d(@NotNull he1.a<String> aVar) {
        i.f(aVar, "itemClick");
        this.a = aVar;
        this.b = new ArrayList();
    }

    public static void p(d dVar, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1569707688")) {
            iSurgeon.surgeon$dispatch("-1569707688", new Object[]{dVar, str, view});
        } else {
            dVar.a.onItemClick(str);
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "141767556") ? ((Integer) iSurgeon.surgeon$dispatch("141767556", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534113170")) {
            iSurgeon.surgeon$dispatch("1534113170", new Object[]{this, eVar, Integer.valueOf(i)});
            return;
        }
        i.f(eVar, "holder");
        CountryConfig countryConfig = (CountryConfig) this.b.get(i);
        final String countryCode = countryConfig.getCountryCode();
        if (countryCode != null) {
            String str = this.c;
            if (str == null || !str.equals(countryConfig.getCountryCode())) {
                eVar.S().b.setVisibility(4);
            } else {
                eVar.S().b.setVisibility(0);
            }
            tg0.e eVarQ = tg0.e.q();
            String upperCase = countryCode.toUpperCase();
            i.e(upperCase, "this as java.lang.String).toUpperCase()");
            String strN = eVarQ.n(((RecyclerView.ViewHolder) eVar).itemView.getContext(), upperCase);
            String lowerCase = countryCode.toLowerCase();
            i.e(lowerCase, "this as java.lang.String).toLowerCase()");
            String strConcat = "national_".concat(lowerCase);
            eVar.S().c.setText(strN);
            Context context = ((RecyclerView.ViewHolder) eVar).itemView.getContext();
            Drawable drawableA = context != null ? id1.a.a(context, strConcat) : null;
            if (drawableA != null) {
                eVar.S().a.setImageDrawable(drawableA);
            }
            ((RecyclerView.ViewHolder) eVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: td1.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.p(this.a, countryCode, view);
                }
            });
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174243620")) {
            return (e) iSurgeon.surgeon$dispatch("1174243620", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131560073, viewGroup, viewGroup, "parent", false);
        i.e(viewB, AKPopConfig.ATTACH_MODE_VIEW);
        return new e(viewB);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(@NotNull List<CountryConfig> list, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521346718")) {
            iSurgeon.surgeon$dispatch("-521346718", new Object[]{this, list, str});
            return;
        }
        i.f(list, "data");
        i.f(str, "selectKey");
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list);
        this.c = str;
        notifyDataSetChanged();
    }
}
