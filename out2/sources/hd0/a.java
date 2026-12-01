package hd0;

import aa0.b0;
import aa0.c0;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final View a;
    public final C0135a b;
    public b c;

    /* JADX INFO: renamed from: hd0.a$a, reason: collision with other inner class name */
    public class C0135a extends RecyclerView.Adapter<C0136a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final FragmentActivity a;
        public final ArrayList b = new ArrayList();
        public int c = -1;

        /* JADX INFO: renamed from: hd0.a$a$a, reason: collision with other inner class name */
        public class C0136a extends RecyclerView.ViewHolder {
            public final RemoteImageView a;
            public final TextView b;
            public final TextView c;
            public final ImageView d;

            public C0136a(View view) {
                super(view);
                this.a = view.findViewById(2131364085);
                this.b = (TextView) view.findViewById(2131367042);
                this.c = (TextView) view.findViewById(2131367041);
                this.d = (ImageView) view.findViewById(2131364086);
            }
        }

        public C0135a(FragmentActivity fragmentActivity) {
            this.a = fragmentActivity;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1218234069") ? ((Integer) iSurgeon.surgeon$dispatch("1218234069", new Object[]{this})).intValue() : this.b.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            C0136a c0136a = (C0136a) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1996479458")) {
                iSurgeon.surgeon$dispatch("-1996479458", new Object[]{this, c0136a, Integer.valueOf(i)});
                return;
            }
            f fVar = (f) this.b.get(i);
            c0136a.b.setText(fVar.b);
            c0136a.c.setText(String.valueOf(fVar.c));
            c0136a.a.load(fVar.d);
            c0136a.d.setVisibility(fVar.a != this.c ? 8 : 0);
            ((RecyclerView.ViewHolder) c0136a).itemView.setOnClickListener(new c0(this, fVar, 5));
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-671573352") ? (C0136a) iSurgeon.surgeon$dispatch("-671573352", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new C0136a(LayoutInflater.from(this.a).inflate(2131559012, viewGroup, false));
        }

        public final void p(int i, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1229366724")) {
                iSurgeon.surgeon$dispatch("-1229366724", new Object[]{this, list, Integer.valueOf(i)});
                return;
            }
            ArrayList arrayList = this.b;
            arrayList.clear();
            arrayList.addAll(list);
            this.c = i;
            notifyDataSetChanged();
        }
    }

    public interface b {
        void c(f fVar);
    }

    public a(FragmentActivity fragmentActivity) {
        super((Context) fragmentActivity);
        View viewInflate = LayoutInflater.from(fragmentActivity).inflate(2131559013, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131368453);
        this.a = viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131366143);
        C0135a c0135a = new C0135a(fragmentActivity);
        this.b = c0135a;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(fragmentActivity));
        recyclerViewFindViewById.setAdapter(c0135a);
        viewFindViewById.setOnClickListener(new b0(this, 3));
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(0);
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public final void a(int i, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "621707105")) {
            iSurgeon.surgeon$dispatch("621707105", new Object[]{this, arrayList, Integer.valueOf(i)});
        } else {
            this.b.p(i, arrayList);
        }
    }

    public final void b(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405246564")) {
            iSurgeon.surgeon$dispatch("-1405246564", new Object[]{this, bVar});
        } else {
            this.c = bVar;
        }
    }

    public final void c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924733238")) {
            iSurgeon.surgeon$dispatch("1924733238", new Object[]{this, view});
        } else {
            showAsDropDown(view, 0, 0, 8388659);
        }
    }
}
