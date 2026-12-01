package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Constructor<? extends c>> f966b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<Integer, ArrayList<c>> f967a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends c>> map = new HashMap<>();
        f966b = map;
        try {
            map.put("KeyAttribute", d.class.getConstructor(new Class[0]));
            map.put("KeyPosition", j.class.getConstructor(new Class[0]));
            map.put("KeyCycle", f.class.getConstructor(new Class[0]));
            map.put("KeyTimeCycle", l.class.getConstructor(new Class[0]));
            map.put("KeyTrigger", m.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException unused) {
        }
    }

    public i(Context context, XmlResourceParser xmlResourceParser) {
        HashMap<String, ConstraintAttribute> map;
        try {
            int eventType = xmlResourceParser.getEventType();
            c cVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    HashMap<String, Constructor<? extends c>> map2 = f966b;
                    if (map2.containsKey(name)) {
                        try {
                            c cVarNewInstance = map2.get(name).newInstance(new Object[0]);
                            try {
                                cVarNewInstance.b(context, Xml.asAttributeSet(xmlResourceParser));
                                Integer numValueOf = Integer.valueOf(cVarNewInstance.f908b);
                                HashMap<Integer, ArrayList<c>> map3 = this.f967a;
                                if (!map3.containsKey(numValueOf)) {
                                    map3.put(Integer.valueOf(cVarNewInstance.f908b), new ArrayList<>());
                                }
                                map3.get(Integer.valueOf(cVarNewInstance.f908b)).add(cVarNewInstance);
                            } catch (Exception unused) {
                            }
                            cVar = cVarNewInstance;
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute") && cVar != null && (map = cVar.f910d) != null) {
                        ConstraintAttribute.e(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final void a(o oVar) {
        HashMap<Integer, ArrayList<c>> map = this.f967a;
        ArrayList<c> arrayList = map.get(Integer.valueOf(oVar.f1033b));
        ArrayList<c> arrayList2 = oVar.f1052u;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList<c> arrayList3 = map.get(-1);
        if (arrayList3 != null) {
            for (c cVar : arrayList3) {
                String str = ((ConstraintLayout.LayoutParams) oVar.f1032a.getLayoutParams()).U;
                String str2 = cVar.f909c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    arrayList2.add(cVar);
                }
            }
        }
    }
}
