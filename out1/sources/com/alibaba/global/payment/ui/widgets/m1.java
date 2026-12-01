package com.alibaba.global.payment.ui.widgets;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.ui.pojo.AddCardData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public Activity f12386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AddCardData.SaveCardInfo f12387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AddCardView.n f12388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.bottomsheet.h f12389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f12390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f12391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView f12392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f12393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f12394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f12395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f12396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f12397l;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1534306173")) {
                iSurgeon.surgeon$dispatch("1534306173", new Object[]{this, view});
            } else {
                m1.this.f12389d.cancel();
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-475797668")) {
                iSurgeon.surgeon$dispatch("-475797668", new Object[]{this, view});
                return;
            }
            m1 m1Var = m1.this;
            m1Var.f12389d.dismiss();
            AddCardView.n nVar = m1Var.f12388c;
            if (nVar != null) {
                nVar.b();
            }
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1809065787")) {
                iSurgeon.surgeon$dispatch("1809065787", new Object[]{this, view});
            } else {
                m1.this.f12389d.cancel();
            }
        }
    }

    public static class d extends RecyclerView.Adapter<e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f12401a;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "53842792") ? ((Integer) iSurgeon.surgeon$dispatch("53842792", new Object[]{this})).intValue() : this.f12401a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
            e eVar = (e) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-25097185")) {
                iSurgeon.surgeon$dispatch("-25097185", new Object[]{this, eVar, Integer.valueOf(i10)});
            } else {
                eVar.S((AddCardData.SaveCardInfoItem) this.f12401a.get(i10));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "336244663")) {
                return (e) iSurgeon.surgeon$dispatch("336244663", new Object[]{this, viewGroup, Integer.valueOf(i10)});
            }
            e eVar = new e(ag0.i.a(viewGroup, 2131560425, viewGroup, false));
            eVar.f12403b = (ImageView) eVar.itemView.findViewById(2131365849);
            eVar.f12404c = (TextView) eVar.itemView.findViewById(2131367509);
            eVar.f12405d = (TextView) eVar.itemView.findViewById(2131367211);
            return eVar;
        }

        public final void p(List<AddCardData.SaveCardInfoItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1403267402")) {
                iSurgeon.surgeon$dispatch("-1403267402", new Object[]{this, list});
                return;
            }
            ArrayList arrayList = this.f12401a;
            arrayList.clear();
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
            notifyDataSetChanged();
        }
    }

    public static class e extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AddCardData.SaveCardInfoItem f12402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ImageView f12403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f12404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public TextView f12405d;

        public final void S(AddCardData.SaveCardInfoItem saveCardInfoItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1543957088")) {
                iSurgeon.surgeon$dispatch("1543957088", new Object[]{this, saveCardInfoItem});
                return;
            }
            this.f12402a = saveCardInfoItem;
            TextView textView = this.f12405d;
            TextView textView2 = this.f12404c;
            ImageView imageView = this.f12403b;
            if (saveCardInfoItem == null) {
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    fVar.b(imageView, (String) null);
                }
                textView2.setText((CharSequence) null);
                textView.setText((CharSequence) null);
                return;
            }
            dp0.f fVar2 = yj.a.f17348b;
            if (fVar2 != null) {
                fVar2.b(imageView, saveCardInfoItem.icon);
            }
            textView2.setText(this.f12402a.title);
            textView.setText(this.f12402a.content);
        }
    }

    public final void a(AddCardView.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381965023")) {
            iSurgeon.surgeon$dispatch("-1381965023", new Object[]{this, nVar});
        } else {
            this.f12388c = nVar;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337679101")) {
            iSurgeon.surgeon$dispatch("337679101", new Object[]{this});
            return;
        }
        if (this.f12389d == null) {
            Activity activity = this.f12386a;
            com.google.android.material.bottomsheet.h hVar = new com.google.android.material.bottomsheet.h(activity);
            this.f12389d = hVar;
            hVar.setContentView(2131560426);
            this.f12390e = (TextView) this.f12389d.findViewById(2131368062);
            this.f12391f = (ImageView) this.f12389d.findViewById(2131364161);
            this.f12392g = (RecyclerView) this.f12389d.findViewById(2131366147);
            this.f12393h = (TextView) this.f12389d.findViewById(2131367537);
            this.f12394i = (TextView) this.f12389d.findViewById(2131367846);
            View viewFindViewById = this.f12389d.findViewById(2131364814);
            if (viewFindViewById != null && (viewFindViewById.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewFindViewById.getParent()).setBackgroundDrawable(activity.getResources().getDrawable(2131232033));
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "220523955")) {
                iSurgeon2.surgeon$dispatch("220523955", new Object[]{this});
            } else {
                this.f12392g.setLayoutManager(new LinearLayoutManager(activity, 1, false));
                d dVar = new d();
                dVar.f12401a = new ArrayList();
                AddCardData.SaveCardInfo saveCardInfo = this.f12387b;
                if (saveCardInfo == null) {
                    dVar.p(null);
                } else {
                    dVar.p(saveCardInfo.items);
                    this.f12392g.setAdapter(dVar);
                    this.f12390e.setText(saveCardInfo.title);
                    this.f12391f.setOnClickListener(this.f12395j);
                    this.f12393h.setText(saveCardInfo.noButton);
                    this.f12393h.setOnClickListener(this.f12396k);
                    this.f12394i.setText(saveCardInfo.saveButton);
                    this.f12394i.setOnClickListener(this.f12397l);
                    this.f12389d.setCanceledOnTouchOutside(true);
                    this.f12389d.setCancelable(true);
                    this.f12389d.setOnCancelListener(new l1(this));
                }
            }
        }
        this.f12389d.show();
    }
}
