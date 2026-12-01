package com.aliexpress.android.moduleaidetail.ui.description;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.y0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DescMediaProvider extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/DescMediaProvider$MediaHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ljt/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class MediaHolder extends AIDetailBaseHolder<jt.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView e;

        public MediaHolder(@NotNull View view) {
            super(view, null);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131362144);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.ai_desc_media_poster)");
            this.e = remoteImageViewFindViewById;
        }

        public static void X(String str, MediaHolder mediaHolder, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-337822727")) {
                iSurgeon.surgeon$dispatch("-337822727", new Object[]{str, mediaHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(str, "$videoUrl");
            kotlin.jvm.internal.i.f(mediaHolder, "this$0");
            if (str.length() > 0) {
                androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) mediaHolder).itemView, str);
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            JSONObject fields;
            JSONObject jSONObject;
            String string;
            Integer numH;
            String string2;
            Integer numH2;
            jt.b bVar = (jt.b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1378788728")) {
                iSurgeon.surgeon$dispatch("-1378788728", new Object[]{this, bVar});
                return;
            }
            c0 c0Var = bVar instanceof c0 ? (c0) bVar : null;
            if (c0Var == null || (fields = c0Var.getData().getFields()) == null || (jSONObject = fields.getJSONObject("mediaInfo")) == null) {
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
            int i = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).widthPixels;
            JSONObject jSONObject2 = jSONObject.getJSONObject("style");
            int iIntValue = (jSONObject2 == null || (string2 = jSONObject2.getString("width")) == null || (numH2 = kotlin.text.s.h(string2)) == null) ? 0 : numH2.intValue();
            int iIntValue2 = (jSONObject2 == null || (string = jSONObject2.getString("height")) == null || (numH = kotlin.text.s.h(string)) == null) ? 0 : numH.intValue();
            int i2 = (iIntValue <= 0 || iIntValue2 <= 0) ? i : (int) ((iIntValue2 / iIntValue) * i);
            RemoteImageView remoteImageView = this.e;
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i2;
            }
            remoteImageView.requestLayout();
            if (kotlin.jvm.internal.i.a(fields.getString("rgb565"), "true")) {
                remoteImageView.setBitmapConfig(Bitmap.Config.RGB_565);
            }
            String string3 = jSONObject.getString("previewImage");
            if (string3 == null && (string3 = jSONObject.getString("posterUrl")) == null) {
                string3 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
            }
            String strA = InitSecurityBridge.BLANK_STRING;
            if (string3 == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            if (string3.length() > 0) {
                remoteImageView.load(string3);
            }
            String string4 = fields.getString("descVideoUrl");
            if (string4 == null) {
                string4 = jSONObject.getString("mediaUrl");
            }
            if (string4 != null) {
                strA = string4;
            }
            if (z.a.r()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1114108187")) {
                    strA = (String) iSurgeon2.surgeon$dispatch("1114108187", new Object[]{this, strA});
                } else if (strA.length() != 0) {
                    strA = com.aliexpress.framework.base.a.a(strA, w.u(strA, "?", false) ? "&" : "?", "definition=h265&from=android");
                }
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new y0(strA, this, 1));
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806343988")) {
            return (MediaHolder) iSurgeon.surgeon$dispatch("806343988", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558675, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new MediaHolder(viewB);
    }
}
