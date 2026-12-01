package com.ahe.android.hybridengine.animation;

import android.util.Property;
import android.view.View;
import com.ahe.jscore.sdk.util.TypeUtil;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v0 implements FunctionParser.b<Property<View, Float>, Float> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5023b;

    public v0(int i10, int i11) {
        this.f5022a = i10;
        this.f5023b = i11;
    }

    @Override // com.ahe.android.hybridengine.animation.FunctionParser.b
    public final Map a(String str, LinkedList linkedList) {
        List list;
        List list2;
        List list3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927234740")) {
            return (Map) iSurgeon.surgeon$dispatch("1927234740", new Object[]{this, str, linkedList});
        }
        if (!linkedList.isEmpty()) {
            boolean zEquals = "rotate3d".equals(str);
            int i10 = this.f5023b;
            int i11 = this.f5022a;
            if (zEquals) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-633965113")) {
                    return (Map) iSurgeon2.surgeon$dispatch("-633965113", new Object[]{this, Integer.valueOf(i11), Integer.valueOf(i10), linkedList});
                }
                HashMap map = new HashMap(3);
                if (linkedList.size() == 1 && SplashScreen.track.spmD.equals(linkedList.get(0))) {
                    map.put(View.ROTATION_X, Float.valueOf(0.0f));
                    map.put(View.ROTATION_Y, Float.valueOf(0.0f));
                    map.put(View.ROTATION, Float.valueOf(0.0f));
                    return map;
                }
                if (linkedList.size() == 4) {
                    String str2 = (String) linkedList.get(3);
                    int iLastIndexOf = str2.lastIndexOf("deg");
                    float fFastGetFloat = iLastIndexOf != -1 ? TypeUtil.fastGetFloat(str2.substring(0, iLastIndexOf)) : -1.0f;
                    if (fFastGetFloat != -1.0f) {
                        float fFastGetFloat2 = TypeUtil.fastGetFloat((String) linkedList.get(0));
                        float fFastGetFloat3 = TypeUtil.fastGetFloat((String) linkedList.get(1));
                        float fFastGetFloat4 = TypeUtil.fastGetFloat((String) linkedList.get(2));
                        if (fFastGetFloat2 != 0.0f || fFastGetFloat3 != 0.0f || fFastGetFloat4 != 0.0f) {
                            double dSqrt = Math.sqrt((fFastGetFloat4 * fFastGetFloat4) + (fFastGetFloat3 * fFastGetFloat3) + (fFastGetFloat2 * fFastGetFloat2));
                            double d10 = fFastGetFloat;
                            map.put(View.ROTATION_X, Float.valueOf((float) ((((double) fFastGetFloat2) / dSqrt) * d10)));
                            map.put(View.ROTATION_Y, Float.valueOf((float) ((((double) fFastGetFloat3) / dSqrt) * d10)));
                            map.put(View.ROTATION, Float.valueOf((float) ((((double) fFastGetFloat4) / dSqrt) * d10)));
                            return map;
                        }
                    }
                }
                return map;
            }
            Map<String, List<Property<View, Float>>> map2 = w0.f5027a;
            if (map2.containsKey(str)) {
                List<Property<View, Float>> list4 = map2.get(str);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1588134250")) {
                    return (Map) iSurgeon3.surgeon$dispatch("1588134250", new Object[]{this, Integer.valueOf(i11), Integer.valueOf(i10), 375, list4, linkedList});
                }
                HashMap map3 = new HashMap(list4.size());
                ArrayList arrayList = new ArrayList(list4.size());
                if (list4.contains(View.ROTATION) || list4.contains(View.ROTATION_X) || list4.contains(View.ROTATION_Y)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "94960821")) {
                        list = (List) iSurgeon4.surgeon$dispatch("94960821", new Object[]{this, linkedList});
                    } else {
                        ArrayList arrayList2 = new ArrayList(1);
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            String str3 = (String) it.next();
                            int iLastIndexOf2 = str3.lastIndexOf("deg");
                            if (iLastIndexOf2 != -1) {
                                arrayList2.add(Float.valueOf(TypeUtil.fastGetFloat(str3.substring(0, iLastIndexOf2))));
                            } else {
                                arrayList2.add(Float.valueOf((float) Math.toDegrees(TypeUtil.fastGetFloat(str3))));
                            }
                        }
                        list = arrayList2;
                    }
                    arrayList.addAll(list);
                } else {
                    Property property = View.TRANSLATION_X;
                    if (list4.contains(property) || list4.contains(View.TRANSLATION_Y)) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "1668359698")) {
                            list2 = (List) iSurgeon5.surgeon$dispatch("1668359698", new Object[]{this, list4, Integer.valueOf(i11), Integer.valueOf(i10), linkedList, 375});
                        } else {
                            ArrayList arrayList3 = new ArrayList(2);
                            String str4 = (String) linkedList.get(0);
                            if (list4.size() == 1) {
                                ISurgeon iSurgeon6 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon6, "-1631952093")) {
                                    iSurgeon6.surgeon$dispatch("-1631952093", new Object[]{this, list4, Integer.valueOf(i11), Integer.valueOf(i10), arrayList3, str4, 375});
                                } else if (list4.contains(property)) {
                                    arrayList3.add(Float.valueOf(w0.a(i11, str4)));
                                } else if (list4.contains(View.TRANSLATION_Y)) {
                                    arrayList3.add(Float.valueOf(w0.a(i10, str4)));
                                }
                            } else {
                                ISurgeon iSurgeon7 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon7, "424180410")) {
                                    iSurgeon7.surgeon$dispatch("424180410", new Object[]{this, Integer.valueOf(i11), Integer.valueOf(i10), linkedList, arrayList3, str4, 375});
                                } else {
                                    String str5 = linkedList.size() == 1 ? str4 : (String) linkedList.get(1);
                                    arrayList3.add(Float.valueOf(w0.a(i11, str4)));
                                    arrayList3.add(Float.valueOf(w0.a(i10, str5)));
                                }
                            }
                            list2 = arrayList3;
                        }
                        arrayList.addAll(list2);
                    } else if (list4.contains(View.SCALE_X) || list4.contains(View.SCALE_Y)) {
                        int size = list4.size();
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "1829050054")) {
                            list3 = (List) iSurgeon8.surgeon$dispatch("1829050054", new Object[]{this, Integer.valueOf(size), linkedList});
                        } else {
                            ArrayList arrayList4 = new ArrayList(linkedList.size() * 2);
                            ArrayList arrayList5 = new ArrayList(linkedList.size());
                            Iterator it2 = linkedList.iterator();
                            while (it2.hasNext()) {
                                arrayList5.add(Float.valueOf(TypeUtil.fastGetFloat((String) it2.next())));
                            }
                            arrayList4.addAll(arrayList5);
                            if (size != 1 && linkedList.size() == 1) {
                                arrayList4.addAll(arrayList5);
                            }
                            list3 = arrayList4;
                        }
                        arrayList.addAll(list3);
                    }
                }
                if (list4.size() == arrayList.size()) {
                    for (int i12 = 0; i12 < list4.size(); i12++) {
                        map3.put(list4.get(i12), (Float) arrayList.get(i12));
                    }
                }
                return map3;
            }
        }
        return new HashMap();
    }
}
