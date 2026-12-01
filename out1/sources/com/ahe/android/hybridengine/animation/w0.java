package com.ahe.android.hybridengine.animation;

import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.jscore.sdk.util.TypeUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, List<Property<View, Float>>> f5027a;

    static {
        HashMap map = new HashMap();
        f5027a = map;
        Property property = View.TRANSLATION_X;
        Property property2 = View.TRANSLATION_Y;
        map.put("translate", Arrays.asList(property, property2));
        map.put("translateX", Collections.singletonList(property));
        map.put("translateY", Collections.singletonList(property2));
        Property property3 = View.ROTATION;
        map.put("rotate", Collections.singletonList(property3));
        map.put("rotateZ", Collections.singletonList(property3));
        map.put("rotateX", Collections.singletonList(View.ROTATION_X));
        map.put("rotateY", Collections.singletonList(View.ROTATION_Y));
        Property property4 = View.SCALE_X;
        Property property5 = View.SCALE_Y;
        map.put("scale", Arrays.asList(property4, property5));
        map.put("scaleX", Collections.singletonList(property4));
        map.put("scaleY", Collections.singletonList(property5));
        f5027a = Collections.unmodifiableMap(map);
    }

    public static float a(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57494764")) {
            return ((Float) iSurgeon.surgeon$dispatch("-57494764", new Object[]{str, Integer.valueOf(i10), 375})).floatValue();
        }
        int iLastIndexOf = str.lastIndexOf("%");
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1685529311") ? ((Float) iSurgeon2.surgeon$dispatch("1685529311", new Object[]{strSubstring, Integer.valueOf(i10), 1})).floatValue() : (TypeUtil.fastGetFloat(strSubstring, 1) / 100.0f) * i10;
        }
        int iLastIndexOf2 = str.lastIndexOf("np");
        if (iLastIndexOf2 != -1) {
            return o6.d.c(AHEngine.p(), TypeUtil.fastGetFloat(str.substring(0, iLastIndexOf2))) * 1.0f;
        }
        int iLastIndexOf3 = str.lastIndexOf("ap");
        return iLastIndexOf3 != -1 ? o6.d.b(TypeUtil.fastGetFloat(str.substring(0, iLastIndexOf3)), AHEngine.p()) * 1.0f : o6.d.b(TypeUtil.fastGetFloat(str), AHEngine.p()) * 1.0f;
    }

    public static Map b(int i10, int i11, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518540880")) {
            return (Map) iSurgeon.surgeon$dispatch("1518540880", new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i11), 375});
        }
        try {
            return TextUtils.isEmpty(str) ? new LinkedHashMap() : new FunctionParser(str, new v0(i10, i11)).b();
        } catch (Exception e10) {
            e10.printStackTrace();
            return new LinkedHashMap();
        }
    }
}
