package com.aliexpress.android.moduleaidetail.ui.foldabletitle;

import android.graphics.Color;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String g;
    public int h;

    @Nullable
    public String i;
    public int j;

    @NotNull
    public List<String> k;
    public boolean l;

    public final int T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-802998480") ? ((Integer) iSurgeon.surgeon$dispatch("-802998480", new Object[]{this})).intValue() : this.h;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642530622") ? (String) iSurgeon.surgeon$dispatch("642530622", new Object[]{this}) : this.i;
    }

    public final int V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-532483784") ? ((Integer) iSurgeon.surgeon$dispatch("-532483784", new Object[]{this})).intValue() : this.j;
    }

    @NotNull
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2084309832") ? (String) iSurgeon.surgeon$dispatch("-2084309832", new Object[]{this}) : this.g;
    }

    @NotNull
    public final List<String> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "232519250") ? (List) iSurgeon.surgeon$dispatch("232519250", new Object[]{this}) : this.k;
    }

    public final boolean Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596464352") ? ((Boolean) iSurgeon.surgeon$dispatch("596464352", new Object[]{this})).booleanValue() : this.l;
    }

    public final void Z0(@Nullable JSONObject jSONObject) {
        int iIntValue;
        Object obj;
        EmptyList emptyList;
        String string;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "374211579")) {
            iSurgeon.surgeon$dispatch("374211579", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        String string2 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        this.g = string2;
        String string3 = jSONObject.getString("maxLine");
        int iIntValue2 = (string3 == null || (numH = s.h(string3)) == null) ? 0 : numH.intValue();
        if (iIntValue2 <= 0) {
            iIntValue2 = 2;
        }
        this.h = iIntValue2;
        this.i = jSONObject.getString("prefixTitleText");
        String string4 = jSONObject.getString("prefixTitleTextColor");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1388417602")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1388417602", new Object[]{this, string4})).intValue();
        } else if (string4 == null || string4.length() == 0) {
            iIntValue = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        } else {
            try {
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(string4)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Integer numValueOf = Integer.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            if (Result.isFailure-impl(obj)) {
                obj = numValueOf;
            }
            iIntValue = ((Number) obj).intValue();
        }
        this.j = iIntValue;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-211846609")) {
            emptyList = (List) iSurgeon3.surgeon$dispatch("-211846609", new Object[]{this, jSONObject});
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("titleTagList");
            if (jSONArray == null) {
                emptyList = EmptyList.INSTANCE;
            } else {
                EmptyList arrayList = new ArrayList();
                int size = jSONArray.size();
                for (int i = 0; i < size; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2 != null && (string = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON)) != null && string.length() != 0) {
                        arrayList.add(string);
                    }
                }
                emptyList = arrayList;
            }
        }
        this.k = emptyList;
    }

    public final void a1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780173188")) {
            iSurgeon.surgeon$dispatch("780173188", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.l = z;
        }
    }
}
