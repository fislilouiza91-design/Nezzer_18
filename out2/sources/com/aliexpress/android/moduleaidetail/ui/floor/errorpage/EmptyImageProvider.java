package com.aliexpress.android.moduleaidetail.ui.floor.errorpage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class EmptyImageProvider extends a<c0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/errorpage/EmptyImageProvider$EmptyImageHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/c0;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class EmptyImageHolder extends AIDetailBaseHolder<c0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final ViewGroup e;

        @Nullable
        public final TextView f;

        public EmptyImageHolder(@NotNull View view) {
            super(view, null);
            this.e = (ViewGroup) view.findViewById(2131365949);
            this.f = (TextView) view.findViewById(2131367341);
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            TextView textView;
            ViewGroup.LayoutParams layoutParams;
            c0 c0Var = (c0) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-170306110")) {
                iSurgeon.surgeon$dispatch("-170306110", new Object[]{this, c0Var});
                return;
            }
            if (c0Var == null) {
                return;
            }
            int iD = c.d();
            ViewGroup viewGroup = this.e;
            if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                layoutParams.height = iD;
                layoutParams.width = iD;
            }
            JSONObject fields = c0Var.getData().getFields();
            String string = fields != null ? fields.getString("banReason") : null;
            if (string == null || string.length() == 0 || (textView = this.f) == null) {
                return;
            }
            textView.setText(string);
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855613487")) {
            return (EmptyImageHolder) iSurgeon.surgeon$dispatch("-1855613487", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560904, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "itemView");
        return new EmptyImageHolder(viewB);
    }
}
