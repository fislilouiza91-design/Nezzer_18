package com.aliexpress.android.moduleaidetail.ui.description;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DescTextProvider extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/DescTextProvider$TextHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ljt/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TextHolder extends AIDetailBaseHolder<jt.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final x0 e;

        @NotNull
        public final TextView f;

        @NotNull
        public final FrameLayout g;

        @Nullable
        public e60.b h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextHolder(@NotNull View view, @NotNull x0 x0Var) {
            super(view, null);
            kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
            this.e = x0Var;
            View viewFindViewById = view.findViewById(2131362160);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ai_desc_text)");
            this.f = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131362161);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.…_desc_text_ahe_container)");
            this.g = (FrameLayout) viewFindViewById2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:156:0x0263  */
        /* JADX WARN: Code duplicated, block: B:157:0x026a  */
        /* JADX WARN: Code duplicated, block: B:185:0x02c1  */
        /* JADX WARN: Code duplicated, block: B:69:0x0134  */
        /* JADX WARN: Code duplicated, block: B:88:0x0170  */
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            JSONObject fields;
            JSONObject jSONObject;
            float fFloatValue;
            float fFloatValue2;
            Typeface typefaceCreate;
            int i;
            String string;
            Float f;
            Float f2;
            Float f3;
            Long lI;
            jt.b bVar = (jt.b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1279274026")) {
                iSurgeon.surgeon$dispatch("1279274026", new Object[]{this, bVar});
                return;
            }
            String string2 = null;
            c0 c0Var = bVar instanceof c0 ? (c0) bVar : null;
            if (c0Var == null || (fields = c0Var.getData().getFields()) == null || (jSONObject = fields.getJSONObject("textInfo")) == null) {
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
            JSONObject jSONObject2 = fields.getJSONObject("extendInfo");
            String string3 = jSONObject2 != null ? jSONObject2.getString("textAheName") : null;
            String str = InitSecurityBridge.BLANK_STRING;
            FrameLayout frameLayout = this.g;
            TextView textView = this.f;
            if (string3 != null && string3.length() != 0) {
                kotlin.jvm.internal.i.e(jSONObject2, "extendInfo");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1258109332")) {
                    iSurgeon2.surgeon$dispatch("1258109332", new Object[]{this, fields, jSONObject2, string3, c0Var});
                    return;
                }
                textView.setVisibility(8);
                frameLayout.setVisibility(0);
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.name = string3;
                String string4 = jSONObject2.getString("textAheVersion");
                aHETemplateItem.version = (string4 == null || (lI = kotlin.text.s.i(string4)) == null) ? 1L : lI.longValue();
                String string5 = jSONObject2.getString("textAheUrl");
                if (string5 != null) {
                    str = string5;
                }
                aHETemplateItem.templateUrl = str;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(AHEWrapperView.DATA, fields);
                if (this.h == null) {
                    this.h = new e60.b(this.e);
                }
                e60.b bVar2 = this.h;
                if (bVar2 != null) {
                    bVar2.a(aHETemplateItem, jSONObject3, frameLayout, c0Var.getData());
                    return;
                }
                return;
            }
            frameLayout.setVisibility(8);
            textView.setVisibility(0);
            String string6 = jSONObject.getString("content");
            if (string6 != null) {
                str = string6;
            }
            textView.setText(str);
            textView.setVisibility(str.length() > 0 ? 0 : 8);
            JSONObject jSONObject4 = jSONObject.getJSONObject("style");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2066654964")) {
                iSurgeon3.surgeon$dispatch("-2066654964", new Object[]{this, jSONObject4});
                return;
            }
            float fFloatValue3 = 16.0f;
            if (jSONObject4 == null || (f3 = jSONObject4.getFloat("paddingLeft")) == null) {
                fFloatValue = 16.0f;
            } else {
                if (f3.floatValue() <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    f3 = null;
                }
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                } else {
                    fFloatValue = 16.0f;
                }
            }
            int iX = X(fFloatValue);
            Float f4 = jSONObject4 != null ? jSONObject4.getFloat("paddingTop") : null;
            int iX2 = X(f4 == null ? 12.0f : f4.floatValue());
            if (jSONObject4 == null || (f2 = jSONObject4.getFloat("paddingRight")) == null) {
                fFloatValue2 = 16.0f;
            } else {
                if (f2.floatValue() <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    f2 = null;
                }
                if (f2 != null) {
                    fFloatValue2 = f2.floatValue();
                } else {
                    fFloatValue2 = 16.0f;
                }
            }
            int iX3 = X(fFloatValue2);
            Float f5 = jSONObject4 != null ? jSONObject4.getFloat("paddingBottom") : null;
            textView.setPadding(iX, iX2, iX3, X(f5 != null ? f5.floatValue() : 12.0f));
            if (jSONObject4 != null && (f = jSONObject4.getFloat("fontSize")) != null) {
                if (f.floatValue() <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    f = null;
                }
                if (f != null) {
                    fFloatValue3 = f.floatValue();
                }
            }
            textView.setTextSize(2, fFloatValue3);
            String string7 = jSONObject4 != null ? jSONObject4.getString("color") : null;
            if (string7 != null && string7.length() != 0) {
                try {
                    textView.setTextColor(Color.parseColor(string7));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            String string8 = jSONObject4 != null ? jSONObject4.getString("backgroundColor") : null;
            if (string8 == null) {
                string8 = CommonSearchBar.FOREGROUND_LIGHT;
            }
            try {
                textView.setBackgroundColor(Color.parseColor(string8));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            String string9 = jSONObject4 != null ? jSONObject4.getString("fontWeight") : null;
            if (string9 != null) {
                switch (string9) {
                    case "italic":
                        typefaceCreate = Typeface.create(Typeface.DEFAULT, 2);
                        break;
                    case "medium":
                        typefaceCreate = Typeface.create("sans-serif-medium", 0);
                        break;
                    case "italicExtraBold":
                        typefaceCreate = Typeface.create("sans-serif-black", 2);
                        break;
                    case "extrabold":
                        typefaceCreate = Typeface.create("sans-serif-black", 0);
                        break;
                    case "bold":
                        typefaceCreate = Typeface.DEFAULT_BOLD;
                        break;
                    case "italicRegular":
                        typefaceCreate = Typeface.create(Typeface.DEFAULT, 2);
                        break;
                    default:
                        typefaceCreate = Typeface.DEFAULT;
                        break;
                }
            } else {
                typefaceCreate = Typeface.DEFAULT;
            }
            textView.setTypeface(typefaceCreate);
            if (jSONObject4 != null && (string = jSONObject4.getString("textAlign")) != null) {
                string2 = string;
            } else if (jSONObject4 != null) {
                string2 = jSONObject4.getString("align");
            }
            if (string2 == null) {
                i = 8388611;
            } else {
                int iHashCode = string2.hashCode();
                if (iHashCode != -1364013995) {
                    i = iHashCode != 100571 ? 8388613 : 8388613;
                } else if (string2.equals("center")) {
                    i = 17;
                } else {
                    i = 8388611;
                }
            }
            textView.setGravity(i);
        }

        public final int X(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1153063035") ? ((Integer) iSurgeon.surgeon$dispatch("1153063035", new Object[]{this, Float.valueOf(f)})).intValue() : (int) ((f * com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density) + 0.5f);
        }
    }

    public DescTextProvider(@NotNull x0 x0Var) {
        kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
        this.a = x0Var;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950485725")) {
            return (TextHolder) iSurgeon.surgeon$dispatch("-1950485725", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558679, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new TextHolder(viewB, this.a);
    }
}
