package com.ahe.android.hybridengine.expression.parser;

import android.os.Build;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEArraySortDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long ARRAY_SORT = 2311458983047649488L;
    public static final String DESC = "desc";

    public class a implements Comparator<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5117a;

        public a(String str) {
            this.f5117a = str;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1063287208")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1063287208", new Object[]{this, obj, obj2})).intValue();
            }
            int iCompareValues = AHEArraySortDataParser.this.compareValues(obj, obj2);
            return AHEArraySortDataParser.DESC.equalsIgnoreCase(this.f5117a) ? -iCompareValues : iCompareValues;
        }
    }

    public class b implements Comparator<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f5120b;

        public b(String str, String str2) {
            this.f5119a = str;
            this.f5120b = str2;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1055527849")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1055527849", new Object[]{this, obj, obj2})).intValue();
            }
            String str = this.f5119a;
            int iCompareValues = AHEArraySortDataParser.this.compareValues(AHEArraySortDataParser.getObjectByPath(obj, str), AHEArraySortDataParser.getObjectByPath(obj2, str));
            return AHEArraySortDataParser.DESC.equalsIgnoreCase(this.f5120b) ? -iCompareValues : iCompareValues;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int compareValues(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994470169")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1994470169", new Object[]{this, obj, obj2})).intValue();
        }
        if (obj == null && obj2 == null) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return ((obj instanceof Comparable) && (obj2 instanceof Comparable) && obj.getClass().equals(obj2.getClass())) ? ((Comparable) obj).compareTo(obj2) : obj.toString().compareTo(obj2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object getObjectByPath(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468160488")) {
            return iSurgeon.surgeon$dispatch("468160488", new Object[]{obj, str});
        }
        if (obj == null || str == null) {
            return null;
        }
        for (String str2 : str.split("\\.")) {
            if (!(obj instanceof JSONObject) || (obj = ((JSONObject) obj).get(str2)) == null) {
                return null;
            }
        }
        return obj;
    }

    private static int partition(JSONArray jSONArray, int i10, int i11, Comparator<Object> comparator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830952191")) {
            return ((Integer) iSurgeon.surgeon$dispatch("830952191", new Object[]{jSONArray, Integer.valueOf(i10), Integer.valueOf(i11), comparator})).intValue();
        }
        Object obj = jSONArray.get(i11);
        int i12 = i10 - 1;
        while (i10 < i11) {
            if (comparator.compare(jSONArray.get(i10), obj) < 0) {
                i12++;
                swap(jSONArray, i12, i10);
            }
            i10++;
        }
        int i13 = i12 + 1;
        swap(jSONArray, i13, i11);
        return i13;
    }

    private static void quickSort(JSONArray jSONArray, int i10, int i11, Comparator<Object> comparator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011199531")) {
            iSurgeon.surgeon$dispatch("2011199531", new Object[]{jSONArray, Integer.valueOf(i10), Integer.valueOf(i11), comparator});
        } else if (i10 < i11) {
            int iPartition = partition(jSONArray, i10, i11, comparator);
            quickSort(jSONArray, i10, iPartition - 1, comparator);
            quickSort(jSONArray, iPartition + 1, i11, comparator);
        }
    }

    private static void swap(JSONArray jSONArray, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698576970")) {
            iSurgeon.surgeon$dispatch("1698576970", new Object[]{jSONArray, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        Object obj = jSONArray.get(i10);
        jSONArray.set(i10, jSONArray.get(i11));
        jSONArray.set(i11, obj);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861550187")) {
            return iSurgeon.surgeon$dispatch("861550187", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof JSONArray) {
                String str = objArr.length >= 2 ? (String) objArr[1] : null;
                String str2 = objArr.length >= 3 ? (String) objArr[2] : null;
                JSONArray jSONArray = new JSONArray();
                jSONArray.addAll((JSONArray) obj);
                Comparator aVar = str2 == null ? new a(str) : new b(str2, str);
                if (Build.VERSION.SDK_INT >= 24) {
                    jSONArray.sort(aVar);
                    return jSONArray;
                }
                quickSort(jSONArray, 0, jSONArray.size() - 1, aVar);
                return jSONArray;
            }
        }
        return null;
    }
}
