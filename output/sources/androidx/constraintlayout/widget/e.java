package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f2136b = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f2138b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2139c;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f2139c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.f25095u3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 0) {
                    this.f2137a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2137a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2139c);
                    this.f2139c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    "layout".equals(resourceTypeName);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f2140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f2141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f2142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f2143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2144e;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f2140a = Float.NaN;
            this.f2141b = Float.NaN;
            this.f2142c = Float.NaN;
            this.f2143d = Float.NaN;
            this.f2144e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.T3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2144e);
                    this.f2144e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    "layout".equals(resourceTypeName);
                } else if (index == 1) {
                    this.f2143d = typedArrayObtainStyledAttributes.getDimension(index, this.f2143d);
                } else if (index == 2) {
                    this.f2141b = typedArrayObtainStyledAttributes.getDimension(index, this.f2141b);
                } else if (index == 3) {
                    this.f2142c = typedArrayObtainStyledAttributes.getDimension(index, this.f2142c);
                } else if (index == 4) {
                    this.f2140a = typedArrayObtainStyledAttributes.getDimension(index, this.f2140a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean a(float f12, float f13) {
            float f14 = this.f2140a;
            if (!Float.isNaN(f14) && f12 < f14) {
                return false;
            }
            float f15 = this.f2141b;
            if (!Float.isNaN(f15) && f13 < f15) {
                return false;
            }
            float f16 = this.f2142c;
            if (!Float.isNaN(f16) && f12 > f16) {
                return false;
            }
            float f17 = this.f2143d;
            return Float.isNaN(f17) || f13 <= f17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public e(Context context, XmlResourceParser xmlResourceParser) {
        byte b12;
        this.f2135a = -1;
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.f25110x3);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i12 = 0; i12 < indexCount; i12++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i12);
            if (index == 0) {
                this.f2135a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2135a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b12 = 2;
                            } else {
                                b12 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b12 = 0;
                            } else {
                                b12 = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b12 = 1;
                            } else {
                                b12 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b12 = 3;
                            } else {
                                b12 = -1;
                            }
                            break;
                        default:
                            b12 = -1;
                            break;
                    }
                    if (b12 != 0 && b12 != 1) {
                        if (b12 == 2) {
                            aVar = new a(context, xmlResourceParser);
                            this.f2136b.put(aVar.f2137a, aVar);
                        } else if (b12 == 3) {
                            b bVar = new b(context, xmlResourceParser);
                            if (aVar != null) {
                                aVar.f2138b.add(bVar);
                            }
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        }
    }

    public final int a(int i12) {
        float f12 = -1;
        SparseArray<a> sparseArray = this.f2136b;
        int i13 = 0;
        if (-1 == i12) {
            a aVarValueAt = i12 == -1 ? sparseArray.valueAt(0) : sparseArray.get(-1);
            if (aVarValueAt != null) {
                while (true) {
                    ArrayList<b> arrayList = aVarValueAt.f2138b;
                    if (i13 >= arrayList.size()) {
                        i13 = -1;
                        break;
                    }
                    if (arrayList.get(i13).a(f12, f12)) {
                        break;
                    }
                    i13++;
                }
                if (-1 != i13) {
                    return i13 == -1 ? aVarValueAt.f2139c : aVarValueAt.f2138b.get(i13).f2144e;
                }
            }
        } else {
            a aVar = sparseArray.get(i12);
            if (aVar != null) {
                while (true) {
                    ArrayList<b> arrayList2 = aVar.f2138b;
                    if (i13 >= arrayList2.size()) {
                        i13 = -1;
                        break;
                    }
                    if (arrayList2.get(i13).a(f12, f12)) {
                        break;
                    }
                    i13++;
                }
                return i13 == -1 ? aVar.f2139c : aVar.f2138b.get(i13).f2144e;
            }
        }
        return -1;
    }
}
