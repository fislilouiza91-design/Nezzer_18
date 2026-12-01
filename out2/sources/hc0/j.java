package hc0;

import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.pojo.SearchItemDisplay;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ArrayList a = new ArrayList();
    public c b;

    public final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final TextView a;
        public final TextView b;

        /* JADX INFO: renamed from: hc0.j$a$a, reason: collision with other inner class name */
        public static final class ViewOnClickListenerC0134a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ h b;
            public final /* synthetic */ int c;

            public ViewOnClickListenerC0134a(h hVar, int i) {
                this.b = hVar;
                this.c = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-626356601")) {
                    iSurgeon.surgeon$dispatch("-626356601", new Object[]{this, view});
                    return;
                }
                c cVar = j.this.b;
                if (cVar != null) {
                    cVar.a(this.b, this.c);
                }
            }
        }

        public a(View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131368062);
            kotlin.jvm.internal.i.b(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131368026);
            kotlin.jvm.internal.i.b(viewFindViewById2, "itemView.findViewById(R.id.tv_subtitle)");
            this.b = (TextView) viewFindViewById2;
        }

        public final void S(@NotNull h hVar, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1193762012")) {
                iSurgeon.surgeon$dispatch("1193762012", new Object[]{this, hVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.g(hVar, "item");
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new ViewOnClickListenerC0134a(hVar, i));
            List<SearchItemDisplay> display = hVar.a().getDisplay();
            T(display != null ? (SearchItemDisplay) y.J(0, display) : null, this.a);
            T(display != null ? (SearchItemDisplay) y.J(1, display) : null, this.b);
        }

        public final void T(SearchItemDisplay searchItemDisplay, TextView textView) {
            CharSequence content;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1102641649")) {
                iSurgeon.surgeon$dispatch("-1102641649", new Object[]{this, searchItemDisplay, textView});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1353904106")) {
                content = (CharSequence) iSurgeon2.surgeon$dispatch("-1353904106", new Object[]{this, searchItemDisplay});
            } else {
                content = null;
                if (searchItemDisplay != null && !TextUtils.isEmpty(searchItemDisplay.getContent())) {
                    try {
                        String content2 = searchItemDisplay.getContent();
                        if (content2 == null) {
                            kotlin.jvm.internal.i.m();
                            throw null;
                        }
                        content = Html.fromHtml(content2);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        content = searchItemDisplay.getContent();
                    }
                }
            }
            if (!TextUtils.isEmpty(content)) {
                textView.setVisibility(0);
                textView.setText(content);
            }
            if (searchItemDisplay != null) {
                if (SearchItemDisplay.TypeEnum.INSTANCE.fromTypeString(searchItemDisplay.getType()) == SearchItemDisplay.TypeEnum.BOLD) {
                    textView.setTypeface(textView.getTypeface(), 1);
                    textView.setTextColor(textView.getResources().getColor(2131099903));
                    textView.setTextSize(1, 14.0f);
                } else {
                    textView.setTypeface(textView.getTypeface(), 0);
                    textView.setTextColor(textView.getResources().getColor(2131099685));
                    textView.setTextSize(1, 12.0f);
                }
            }
        }
    }

    public final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public int f;
        public h g;
        public final /* synthetic */ j h;

        public static final class a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h hVar;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2139901758")) {
                    iSurgeon.surgeon$dispatch("-2139901758", new Object[]{this, view});
                    return;
                }
                b bVar = b.this;
                c cVar = bVar.h.b;
                if (cVar == null || (hVar = bVar.g) == null) {
                    return;
                }
                cVar.a(hVar, bVar.f);
            }
        }

        public b(@NotNull j jVar, ViewGroup viewGroup) {
            super(ag0.i.a(viewGroup, 2131558999, viewGroup, false));
            this.h = jVar;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367547);
            kotlin.jvm.internal.i.b(viewFindViewById, "itemView.findViewById(R.id.tv_line_1)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367548);
            kotlin.jvm.internal.i.b(viewFindViewById2, "itemView.findViewById(R.id.tv_line_2)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367549);
            kotlin.jvm.internal.i.b(viewFindViewById3, "itemView.findViewById(R.id.tv_line_3)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367550);
            kotlin.jvm.internal.i.b(viewFindViewById4, "itemView.findViewById(R.id.tv_line_4)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367551);
            kotlin.jvm.internal.i.b(viewFindViewById5, "itemView.findViewById(R.id.tv_line_5)");
            this.e = (TextView) viewFindViewById5;
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new a());
        }

        public final void S(@NotNull h hVar, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1463146200")) {
                iSurgeon.surgeon$dispatch("1463146200", new Object[]{this, hVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.g(hVar, "item");
            this.f = i;
            this.g = hVar;
            List<SearchItemDisplay> display = hVar.a().getDisplay();
            TextView textView = this.a;
            textView.setVisibility(8);
            TextView textView2 = this.b;
            textView2.setVisibility(8);
            TextView textView3 = this.c;
            textView3.setVisibility(8);
            TextView textView4 = this.d;
            textView4.setVisibility(8);
            TextView textView5 = this.e;
            textView5.setVisibility(8);
            if (display == null || display.isEmpty()) {
                return;
            }
            int size = display.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 == 0) {
                    T(display.get(i2), textView);
                } else if (i2 == 1) {
                    T(display.get(i2), textView2);
                } else if (i2 == 2) {
                    T(display.get(i2), textView3);
                } else if (i2 == 3) {
                    T(display.get(i2), textView4);
                } else if (i2 == 4) {
                    T(display.get(i2), textView5);
                }
            }
        }

        public final void T(@Nullable SearchItemDisplay searchItemDisplay, @NotNull TextView textView) {
            CharSequence content;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2023010641")) {
                iSurgeon.surgeon$dispatch("2023010641", new Object[]{this, searchItemDisplay, textView});
                return;
            }
            kotlin.jvm.internal.i.g(textView, "view");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1508244516")) {
                content = (CharSequence) iSurgeon2.surgeon$dispatch("1508244516", new Object[]{this, searchItemDisplay});
            } else {
                content = null;
                if (searchItemDisplay != null && !TextUtils.isEmpty(searchItemDisplay.getContent())) {
                    try {
                        String content2 = searchItemDisplay.getContent();
                        if (content2 == null) {
                            kotlin.jvm.internal.i.m();
                            throw null;
                        }
                        content = Html.fromHtml(content2);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        content = searchItemDisplay.getContent();
                    }
                }
            }
            if (!TextUtils.isEmpty(content)) {
                textView.setVisibility(0);
                textView.setText(content);
            }
            if (searchItemDisplay != null) {
                if (SearchItemDisplay.TypeEnum.INSTANCE.fromTypeString(searchItemDisplay.getType()) == SearchItemDisplay.TypeEnum.BOLD) {
                    textView.setTypeface(textView.getTypeface(), 1);
                    textView.setTextColor(textView.getResources().getColor(2131099903));
                    textView.setTextSize(1, 14.0f);
                } else {
                    textView.setTypeface(textView.getTypeface(), 0);
                    textView.setTextColor(textView.getResources().getColor(2131099685));
                    textView.setTextSize(1, 12.0f);
                }
            }
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424155326") ? ((Integer) iSurgeon.surgeon$dispatch("-424155326", new Object[]{this})).intValue() : this.a.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1339330327") ? ((Integer) iSurgeon.surgeon$dispatch("-1339330327", new Object[]{this, Integer.valueOf(i)})).intValue() : ((h) this.a.get(i)).b() ? 1 : 0;
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672295305")) {
            iSurgeon.surgeon$dispatch("-1672295305", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.g(viewHolder, "holder");
        boolean z = viewHolder instanceof b;
        ArrayList arrayList = this.a;
        if (z) {
            ((b) viewHolder).S((h) arrayList.get(i), i);
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).S((h) arrayList.get(i), i);
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527848287")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("527848287", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.g(viewGroup, "parent");
        if (i != 1) {
            return new b(this, viewGroup);
        }
        View viewA = ag0.i.a(viewGroup, 2131559000, viewGroup, false);
        kotlin.jvm.internal.i.b(viewA, "itemView");
        return new a(viewA);
    }

    public final void p(@Nullable List<h> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975522204")) {
            iSurgeon.surgeon$dispatch("1975522204", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void q(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100638941")) {
            iSurgeon.surgeon$dispatch("-2100638941", new Object[]{this, cVar});
        } else {
            this.b = cVar;
        }
    }
}
