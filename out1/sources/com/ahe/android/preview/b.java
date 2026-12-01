package com.ahe.android.preview;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.Reference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f6198a = {"AHENodeFrameProperty", "AHENodeFlexProperty", "AHENodeCSSProperty", "AHENodePaddingProperty", "AHENodeMarginProperty", "AHENodeBorderProperty", "AHENodeCornerProperty", "AHENodeCommonProperty", "AHENodeAccessibilityProperty", "AHENodeAnimationProperty", "AHENodeBackgroundImageProperty", "EffectiveNodeStyle", "GradientInfo", "AHEOriginInfo"};

    public static void a(Object obj, JSONObject jSONObject, IdentityHashMap<Object, Boolean> identityHashMap, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259270009")) {
            iSurgeon.surgeon$dispatch("1259270009", new Object[]{obj, jSONObject, identityHashMap, Integer.valueOf(i10)});
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                    try {
                        if (!Reference.class.isAssignableFrom(field.getType())) {
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if (obj2 != null) {
                                String name = field.getName();
                                Object objE = e(obj2, identityHashMap, i10);
                                if (objE != null) {
                                    jSONObject.put(name, objE);
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Map] */
    public static JSONObject b(AHEWidgetNode aHEWidgetNode) {
        ?? map;
        AHELongSparseArray<u> aHELongSparseArrayD0;
        Class<?> clsD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653327544")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1653327544", new Object[]{aHEWidgetNode});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1895557396")) {
            map = (Map) iSurgeon2.surgeon$dispatch("1895557396", new Object[]{aHEWidgetNode});
        } else {
            map = new HashMap();
            try {
                AHERuntimeContext aHERuntimeContext = aHEWidgetNode.getAHERuntimeContext();
                if (aHERuntimeContext != null && (aHELongSparseArrayD0 = aHERuntimeContext.d0()) != null) {
                    for (int i10 = 0; i10 < aHELongSparseArrayD0.size(); i10++) {
                        u uVarValueAt = aHELongSparseArrayD0.valueAt(i10);
                        if (uVarValueAt != null && (clsD = d(uVarValueAt)) != null && !map.containsKey(clsD)) {
                            map.put(clsD, Long.valueOf(aHELongSparseArrayD0.keyAt(i10)));
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject = new JSONObject(true);
        jSONObject.put("platform", (Object) "Android");
        jSONObject.put(Log.FIELD_NAME_TIME, (Object) Long.valueOf(System.currentTimeMillis()));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-793040039")) {
            iSurgeon3.surgeon$dispatch("-793040039", new Object[]{jSONObject, aHEWidgetNode});
        } else {
            try {
                AHERuntimeContext aHERuntimeContext2 = aHEWidgetNode.getAHERuntimeContext();
                Context contextQ = aHERuntimeContext2 != null ? aHERuntimeContext2.q() : null;
                if (contextQ == null) {
                    contextQ = AHEngine.p();
                }
                if (contextQ != null) {
                    jSONObject.put("screenWidth", (Object) Integer.valueOf(o6.d.k(contextQ)));
                    jSONObject.put("screenHeight", (Object) Integer.valueOf(o6.d.j(contextQ)));
                }
            } catch (Throwable unused2) {
            }
        }
        jSONObject.put("root", (Object) c(new AtomicInteger(0), aHEWidgetNode, map));
        return jSONObject;
    }

    public static JSONObject c(AtomicInteger atomicInteger, AHEWidgetNode aHEWidgetNode, Map<Class<?>, Long> map) {
        long jLongValue;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801304610")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1801304610", new Object[]{atomicInteger, aHEWidgetNode, map});
        }
        JSONObject jSONObject3 = new JSONObject(true);
        jSONObject3.put("nodeId", (Object) Integer.valueOf(atomicInteger.get()));
        jSONObject3.put("autoId", (Object) Integer.valueOf(aHEWidgetNode.getAutoId()));
        jSONObject3.put("uniqueId", (Object) Integer.valueOf(f(aHEWidgetNode)));
        Class<?> superclass = aHEWidgetNode.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-321126878")) {
            jLongValue = ((Long) iSurgeon2.surgeon$dispatch("-321126878", new Object[]{map, superclass})).longValue();
        } else {
            while (true) {
                if (superclass == null || superclass == Object.class) {
                    jLongValue = 0;
                    break;
                }
                Long l10 = map.get(superclass);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                    break;
                }
                superclass = superclass.getSuperclass();
            }
        }
        jSONObject3.put("nodeHashId", (Object) Long.valueOf(jLongValue));
        if (jLongValue == 0) {
            jSONObject3.put("nodeName", (Object) aHEWidgetNode.getClass().getSimpleName());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1712389089")) {
            jSONObject = (JSONObject) iSurgeon3.surgeon$dispatch("-1712389089", new Object[]{aHEWidgetNode});
        } else {
            jSONObject = new JSONObject(true);
            jSONObject.put(Constants.Event.PARAM_DIRECTION_LEFT, (Object) Integer.valueOf(aHEWidgetNode.getLeft()));
            jSONObject.put("top", (Object) Integer.valueOf(aHEWidgetNode.getTop()));
            jSONObject.put(Constants.Event.PARAM_DIRECTION_RIGHT, (Object) Integer.valueOf(aHEWidgetNode.getRight()));
            jSONObject.put("bottom", (Object) Integer.valueOf(aHEWidgetNode.getBottom()));
            jSONObject.put("width", (Object) Integer.valueOf(aHEWidgetNode.getMeasuredWidth()));
            jSONObject.put("height", (Object) Integer.valueOf(aHEWidgetNode.getMeasuredHeight()));
        }
        jSONObject3.put("frame", (Object) jSONObject);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-999168890")) {
            jSONObject2 = (JSONObject) iSurgeon4.surgeon$dispatch("-999168890", new Object[]{aHEWidgetNode});
        } else {
            jSONObject2 = new JSONObject(true);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            identityHashMap.put(aHEWidgetNode, Boolean.TRUE);
            a(aHEWidgetNode, jSONObject2, identityHashMap, 0);
        }
        jSONObject3.put("attrs", (Object) jSONObject2);
        ISurgeon iSurgeon5 = $surgeonFlag;
        List<AHEWidgetNode> itemWidgets = InstrumentAPI.support(iSurgeon5, "-22946222") ? (List) iSurgeon5.surgeon$dispatch("-22946222", new Object[]{aHEWidgetNode}) : aHEWidgetNode instanceof AHEScrollLayoutBase ? ((AHEScrollLayoutBase) aHEWidgetNode).getItemWidgets() : aHEWidgetNode.getChildren();
        if (itemWidgets != null && !itemWidgets.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (AHEWidgetNode aHEWidgetNode2 : itemWidgets) {
                if (aHEWidgetNode2 != null) {
                    if (aHEWidgetNode2.getVisibility() == 2) {
                        jSONArray2.add(Integer.valueOf(f(aHEWidgetNode2)));
                    } else {
                        atomicInteger.incrementAndGet();
                        jSONArray.add(c(atomicInteger, aHEWidgetNode2, map));
                    }
                }
            }
            if (!jSONArray.isEmpty()) {
                jSONObject3.put("children", (Object) jSONArray);
            }
            if (!jSONArray2.isEmpty()) {
                jSONObject3.put("goneChildren", (Object) jSONArray2);
            }
        }
        return jSONObject3;
    }

    public static Class<?> d(u uVar) {
        u uVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545926293")) {
            return (Class) iSurgeon.surgeon$dispatch("-1545926293", new Object[]{uVar});
        }
        int i10 = 0;
        while (i10 < 4) {
            Class<?> enclosingClass = uVar.getClass().getEnclosingClass();
            if (enclosingClass != null) {
                return enclosingClass;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "156574718")) {
                uVar2 = (u) iSurgeon2.surgeon$dispatch("156574718", new Object[]{uVar});
            } else {
                Class<?> superclass = uVar.getClass();
                while (true) {
                    if (superclass == null || superclass == Object.class) {
                        uVar2 = null;
                        break;
                    }
                    for (Field field : superclass.getDeclaredFields()) {
                        if (u.class.isAssignableFrom(field.getType())) {
                            try {
                                field.setAccessible(true);
                                Object obj = field.get(uVar);
                                if (obj instanceof u) {
                                    uVar2 = (u) obj;
                                    break;
                                }
                                continue;
                            } catch (Throwable unused) {
                                continue;
                            }
                        }
                    }
                    superclass = superclass.getSuperclass();
                }
            }
            if (uVar2 == null || uVar2 == uVar) {
                break;
            }
            i10++;
            uVar = uVar2;
        }
        return null;
    }

    public static Object e(Object obj, IdentityHashMap<Object, Boolean> identityHashMap, int i10) {
        boolean zBooleanValue;
        boolean zBooleanValue2 = false;
        int i11 = 0;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151800677")) {
            return iSurgeon.surgeon$dispatch("-151800677", new Object[]{obj, identityHashMap, Integer.valueOf(i10)});
        }
        if (obj == null) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if ((obj instanceof Number) || (obj instanceof Boolean)) {
            return obj;
        }
        if (obj instanceof CharSequence) {
            return obj.toString();
        }
        if (obj instanceof Enum) {
            return ((Enum) obj).name();
        }
        if (obj instanceof AHEWidgetNode) {
            AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) obj;
            return aHEWidgetNode.getClass().getSimpleName() + Constants.Prefix.COLOR_PREFIX + aHEWidgetNode.getAutoId();
        }
        if (!(obj instanceof View)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1015600102")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1015600102", new Object[]{cls})).booleanValue();
            } else {
                String name = cls.getName();
                zBooleanValue = name.startsWith("android.") || name.startsWith("androidx.") || name.startsWith("java.lang.ref.") || name.startsWith("android.content.");
            }
            if (!zBooleanValue) {
                if (obj instanceof Reference) {
                    return null;
                }
                if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                    return obj;
                }
                if (obj instanceof byte[]) {
                    return com.alibaba.fastjson.serializer.b.c(((byte[]) obj).length, "]", new StringBuilder("byte["));
                }
                if (cls.isArray()) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1038699733")) {
                        return iSurgeon3.surgeon$dispatch("1038699733", new Object[]{obj});
                    }
                    int length = Array.getLength(obj);
                    if (length == 0) {
                        return new JSONArray();
                    }
                    int iMin = Math.min(length, 64);
                    JSONArray jSONArray = new JSONArray();
                    for (int i13 = 0; i13 < iMin; i13++) {
                        Object string = Array.get(obj, i13);
                        if (string == null) {
                            jSONArray.add(null);
                        } else if ((string instanceof Number) || (string instanceof Boolean) || (string instanceof CharSequence)) {
                            if (string instanceof CharSequence) {
                                string = string.toString();
                            }
                            jSONArray.add(string);
                        } else {
                            jSONArray.add(string.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(string)));
                        }
                    }
                    if (length > 64) {
                        jSONArray.add("...+" + (length - 64) + " more");
                    }
                    return jSONArray;
                }
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-398988871")) {
                        return iSurgeon4.surgeon$dispatch("-398988871", new Object[]{map, identityHashMap, Integer.valueOf(i10)});
                    }
                    if (map.isEmpty()) {
                        return new JSONObject();
                    }
                    JSONObject jSONObject = new JSONObject(true);
                    for (Map.Entry entry : map.entrySet()) {
                        if (i11 >= 64) {
                            jSONObject.put("__truncated__", (Object) ((map.size() - i11) + " more entries"));
                            return jSONObject;
                        }
                        jSONObject.put(entry.getKey() == null ? "null" : entry.getKey().toString(), e(entry.getValue(), identityHashMap, i10 + 1));
                        i11++;
                    }
                    return jSONObject;
                }
                if (obj instanceof Collection) {
                    Collection collection = (Collection) obj;
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1146297923")) {
                        return iSurgeon5.surgeon$dispatch("-1146297923", new Object[]{collection, identityHashMap, Integer.valueOf(i10)});
                    }
                    if (collection.isEmpty()) {
                        return new JSONArray();
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    for (Object obj2 : collection) {
                        if (i12 >= 64) {
                            jSONArray2.add("...+" + (collection.size() - i12) + " more");
                            return jSONArray2;
                        }
                        if (obj2 instanceof AHEWidgetNode) {
                            AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) obj2;
                            jSONArray2.add(aHEWidgetNode2.getClass().getSimpleName() + Constants.Prefix.COLOR_PREFIX + aHEWidgetNode2.getAutoId());
                        } else {
                            jSONArray2.add(e(obj2, identityHashMap, i10 + 1));
                        }
                        i12++;
                    }
                    return jSONArray2;
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1232376023")) {
                    zBooleanValue2 = ((Boolean) iSurgeon6.surgeon$dispatch("1232376023", new Object[]{cls})).booleanValue();
                } else {
                    String simpleName = cls.getSimpleName();
                    String[] strArr = f6198a;
                    for (int i14 = 0; i14 < 14; i14++) {
                        String str = strArr[i14];
                        if (simpleName.equals(str) || simpleName.startsWith(str)) {
                            zBooleanValue2 = true;
                            break;
                        }
                    }
                }
                if (!zBooleanValue2 || i10 >= 2) {
                    return cls.getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(obj));
                }
                if (identityHashMap.containsKey(obj)) {
                    return cls.getSimpleName().concat("@circular");
                }
                identityHashMap.put(obj, Boolean.TRUE);
                JSONObject jSONObject2 = new JSONObject(true);
                a(obj, jSONObject2, identityHashMap, i10 + 1);
                return jSONObject2;
            }
        }
        return cls.getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(obj));
    }

    public static int f(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162600526")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-162600526", new Object[]{aHEWidgetNode})).intValue();
        }
        int autoId = aHEWidgetNode.getAutoId();
        return autoId <= 65535 ? autoId : autoId + 1;
    }
}
