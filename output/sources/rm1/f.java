package rm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f67551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public QuickReplyListActivity f67552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f67553c;

    public class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f67554a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-528706163") ? ((Integer) iSurgeon.surgeon$dispatch("-528706163", new Object[]{this})).intValue() : this.f67551a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146677722")) {
            iSurgeon.surgeon$dispatch("-1146677722", new Object[]{this, aVar, Integer.valueOf(i12)});
        } else {
            aVar.f67554a.setText((CharSequence) this.f67551a.get(i12));
            aVar.f67554a.setOnClickListener(new e(this, i12));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346070832")) {
            return (a) iSurgeon.surgeon$dispatch("-346070832", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View viewInflate = LayoutInflater.from(this.f67552b).inflate(2131558880, viewGroup, false);
        a aVar = new a(viewInflate);
        aVar.f67554a = (TextView) viewInflate.findViewById(2131367211);
        return aVar;
    }

    public final void p(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984309854")) {
            iSurgeon.surgeon$dispatch("984309854", new Object[]{this, cVar});
        } else {
            this.f67553c = cVar;
        }
    }
}
