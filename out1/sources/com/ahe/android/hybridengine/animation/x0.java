package com.ahe.android.hybridengine.animation;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.jscore.sdk.render.common.Constants;
import com.ahe.jscore.sdk.util.TypeUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f5031a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AnimOption a(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-659139137")) {
                return (AnimOption) iSurgeon.surgeon$dispatch("-659139137", new Object[]{this, obj});
            }
            if (obj instanceof Number) {
                AnimOption animOption = new AnimOption();
                animOption.duration = TypeUtil.INSTANCE.getLong(obj, 0L);
                return animOption;
            }
            Object object = JSON.parseObject(String.valueOf(obj), (Class<Object>) AnimOption.class);
            kotlin.jvm.internal.i.e(object, "{\n                JSONObject.parseObject(options.toString(), AnimOption::class.java)\n            }");
            return (AnimOption) object;
        }

        @Nullable
        public final float[] b(@NotNull JSONArray jSONArray, int i10) {
            int i11 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1579711318")) {
                return (float[]) iSurgeon.surgeon$dispatch("-1579711318", new Object[]{this, jSONArray, Integer.valueOf(i10)});
            }
            try {
                float[] fArr = new float[jSONArray.size()];
                int size = jSONArray.size();
                if (size > 0) {
                    while (true) {
                        int i12 = i11 + 1;
                        fArr[i11] = x0.f5031a.d(i10, jSONArray.get(i11).toString());
                        if (i12 >= size) {
                            break;
                        }
                        i11 = i12;
                    }
                }
                return fArr;
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return null;
            }
        }

        public final float c(int i10, int i11, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1274702612") ? ((Float) iSurgeon.surgeon$dispatch("1274702612", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11)})).floatValue() : (TypeUtil.INSTANCE.fastGetFloat(str, i11) / 100) * i10;
        }

        public final float d(int i10, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1679612105")) {
                return ((Float) iSurgeon.surgeon$dispatch("1679612105", new Object[]{this, str, Integer.valueOf(i10), 375})).floatValue();
            }
            int iF = kotlin.text.w.F(str, "%", 0, 6);
            if (iF != -1) {
                String strSubstring = str.substring(0, iF);
                kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return c(i10, 1, strSubstring);
            }
            int iF2 = kotlin.text.w.F(str, "np", 0, 6);
            if (iF2 != -1) {
                Context contextP = AHEngine.p();
                TypeUtil.Companion companion = TypeUtil.INSTANCE;
                String strSubstring2 = str.substring(0, iF2);
                kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return o6.d.c(contextP, companion.fastGetFloat(strSubstring2, 1)) * 1.0f;
            }
            int iF3 = kotlin.text.w.F(str, "ap", 0, 6);
            if (iF3 == -1) {
                return o6.d.b(TypeUtil.INSTANCE.fastGetFloat(str, 1), AHEngine.p()) * 1.0f;
            }
            Context contextP2 = AHEngine.p();
            TypeUtil.Companion companion2 = TypeUtil.INSTANCE;
            String strSubstring3 = str.substring(0, iF3);
            kotlin.jvm.internal.i.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return o6.d.b(companion2.fastGetFloat(strSubstring3, 1), contextP2) * 1.0f;
        }

        @Nullable
        public final Pair e(int i10, int i11, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-888387695")) {
                return (Pair) iSurgeon.surgeon$dispatch("-888387695", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11)});
            }
            kotlin.jvm.internal.i.f(str, "transformOrigin");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            int iB = kotlin.text.w.B(str, ' ', 0, 6);
            if (iB == -1) {
                if (!"center".equals(str)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(2);
                arrayList.add("center");
                arrayList.add("center");
                return f(i10, arrayList, i11);
            }
            int i12 = iB;
            while (i12 < str.length() && str.charAt(i12) == ' ') {
                i12++;
            }
            if (i12 >= str.length() || str.charAt(i12) == ' ') {
                return null;
            }
            ArrayList arrayList2 = new ArrayList(2);
            String strSubstring = str.substring(0, iB);
            kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int length = strSubstring.length() - 1;
            int i13 = 0;
            boolean z10 = false;
            while (i13 <= length) {
                boolean z11 = kotlin.jvm.internal.i.h(strSubstring.charAt(!z10 ? i13 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i13++;
                } else {
                    z10 = true;
                }
            }
            arrayList2.add(strSubstring.subSequence(i13, length + 1).toString());
            String strSubstring2 = str.substring(i12, str.length());
            kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int length2 = strSubstring2.length() - 1;
            int i14 = 0;
            boolean z12 = false;
            while (i14 <= length2) {
                boolean z13 = kotlin.jvm.internal.i.h(strSubstring2.charAt(!z12 ? i14 : length2), 32) <= 0;
                if (z12) {
                    if (!z13) {
                        break;
                    }
                    length2--;
                } else if (z13) {
                    i14++;
                } else {
                    z12 = true;
                }
            }
            arrayList2.add(strSubstring2.subSequence(i14, length2 + 1).toString());
            return f(i10, arrayList2, i11);
        }

        public final Pair f(int i10, ArrayList arrayList, int i11) {
            float fC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1497042463")) {
                return (Pair) iSurgeon.surgeon$dispatch("1497042463", new Object[]{this, arrayList, Integer.valueOf(i10), Integer.valueOf(i11), 375});
            }
            String str = (String) arrayList.get(0);
            ISurgeon iSurgeon2 = $surgeonFlag;
            float fC2 = 0.0f;
            if (InstrumentAPI.support(iSurgeon2, "416390607")) {
                fC = ((Float) iSurgeon2.surgeon$dispatch("416390607", new Object[]{this, str, Integer.valueOf(i10), 375})).floatValue();
            } else {
                if (Constants.Event.PARAM_DIRECTION_LEFT.equals(str)) {
                    str = "0%";
                } else if (Constants.Event.PARAM_DIRECTION_RIGHT.equals(str)) {
                    str = "100%";
                } else if ("center".equals(str)) {
                    str = "50%";
                }
                int iF = kotlin.text.w.F(str, "%", 0, 6);
                if (iF != -1) {
                    String strSubstring = str.substring(0, iF);
                    kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    fC = c(i10, 375, strSubstring);
                } else {
                    fC = 0.0f;
                }
            }
            Float fValueOf = Float.valueOf(fC);
            String str2 = (String) arrayList.get(1);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "349383854")) {
                fC2 = ((Float) iSurgeon3.surgeon$dispatch("349383854", new Object[]{this, str2, Integer.valueOf(i11), 375})).floatValue();
            } else {
                if ("top".equals(str2)) {
                    str2 = "0%";
                } else if ("bottom".equals(str2)) {
                    str2 = "100%";
                } else if ("center".equals(str2)) {
                    str2 = "50%";
                }
                int iF2 = kotlin.text.w.F(str2, "%", 0, 6);
                if (iF2 != -1) {
                    String strSubstring2 = str2.substring(0, iF2);
                    kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    fC2 = c(i11, 375, strSubstring2);
                }
            }
            return new Pair(fValueOf, Float.valueOf(fC2));
        }

        @NotNull
        public final HashMap<String, ArrayList<Float>> g(@Nullable View view, @NotNull JSONArray jSONArray) {
            int size;
            int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1233555638")) {
                return (HashMap) iSurgeon.surgeon$dispatch("-1233555638", new Object[]{this, view, jSONArray});
            }
            HashMap<String, ArrayList<Float>> map = new HashMap<>();
            if (view != null && (size = jSONArray.size()) > 0) {
                while (true) {
                    int i11 = i10 + 1;
                    Map mapB = w0.b(view.getWidth(), view.getHeight(), jSONArray.get(i10).toString());
                    kotlin.jvm.internal.i.e(mapB, "result");
                    for (Map.Entry entry : mapB.entrySet()) {
                        String name = ((Property) entry.getKey()).getName();
                        Float f10 = (Float) entry.getValue();
                        ArrayList<Float> arrayList = !map.containsKey(name) ? new ArrayList<>() : map.get(name);
                        if (arrayList != null) {
                            arrayList.add(f10);
                        }
                        kotlin.jvm.internal.i.e(name, WVPluginManager.KEY_NAME);
                        kotlin.jvm.internal.i.c(arrayList);
                        map.put(name, arrayList);
                    }
                    if (i11 >= size) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return map;
        }

        @Nullable
        public final float[] h(@NotNull JSONArray jSONArray, int i10) {
            int i11 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1406099201")) {
                return (float[]) iSurgeon.surgeon$dispatch("-1406099201", new Object[]{this, jSONArray, Integer.valueOf(i10)});
            }
            try {
                float[] fArr = new float[jSONArray.size()];
                int size = jSONArray.size();
                if (size > 0) {
                    while (true) {
                        int i12 = i11 + 1;
                        fArr[i11] = x0.f5031a.d(i10, jSONArray.get(i11).toString());
                        if (i12 >= size) {
                            break;
                        }
                        i11 = i12;
                    }
                }
                return fArr;
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return null;
            }
        }
    }
}
