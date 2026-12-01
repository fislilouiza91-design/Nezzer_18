package com.aliexpress.android.aeaicart.ui.dialog;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i0 extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONArray a;

    @Nullable
    public final String b;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final TextView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final View d;

        public a(@NotNull View view) {
            super(view);
            this.a = Color.parseColor("#1A8E90A1");
            View viewFindViewById = view.findViewById(2131366812);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.title)");
            this.b = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131362924);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.content)");
            this.c = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(2131366905);
            kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.top_divider)");
            this.d = viewFindViewById3;
        }

        public final void S(@Nullable JSONObject jSONObject, @Nullable String str) {
            String string;
            String string2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "848080399")) {
                iSurgeon.surgeon$dispatch("848080399", new Object[]{this, jSONObject, str});
                return;
            }
            CharSequence charSequenceA = null;
            TextView textView = this.b;
            textView.setText((jSONObject == null || (string2 = jSONObject.getString("title")) == null) ? null : com.aliexpress.htmlspannable.a.a(textView, string2));
            TextView textView2 = this.c;
            if (jSONObject != null && (string = jSONObject.getString("content")) != null) {
                charSequenceA = com.aliexpress.htmlspannable.a.a(textView2, string);
            }
            textView2.setText(charSequenceA);
            int i = (jSONObject == null || !jSONObject.getBooleanValue("displayTopDivider")) ? 8 : 0;
            View view = this.d;
            view.setVisibility(i);
            view.setBackgroundColor(wu.f.a.f(this.a, str));
        }
    }

    public i0(@Nullable JSONArray jSONArray, @Nullable String str) {
        this.a = jSONArray;
        this.b = str;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211223873")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-211223873", new Object[]{this})).intValue();
        }
        JSONArray jSONArray = this.a;
        if (jSONArray != null) {
            return jSONArray.size();
        }
        return 0;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650035701")) {
            iSurgeon.surgeon$dispatch("-650035701", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "holder");
        JSONArray jSONArray = this.a;
        aVar.S(jSONArray != null ? jSONArray.getJSONObject(i) : null, this.b);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4162763")) {
            return (a) iSurgeon.surgeon$dispatch("4162763", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131559461, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new a(viewB);
    }
}
