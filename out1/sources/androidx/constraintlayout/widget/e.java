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
    public final int f1607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f1608b = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f1610b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1611c;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f1611c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.u3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f1609a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1609a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1611c);
                    this.f1611c = resourceId;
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
        public final float f1612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f1613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f1614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f1615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1616e;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f1612a = Float.NaN;
            this.f1613b = Float.NaN;
            this.f1614c = Float.NaN;
            this.f1615d = Float.NaN;
            this.f1616e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.T3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1616e);
                    this.f1616e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    "layout".equals(resourceTypeName);
                } else if (index == 1) {
                    this.f1615d = typedArrayObtainStyledAttributes.getDimension(index, this.f1615d);
                } else if (index == 2) {
                    this.f1613b = typedArrayObtainStyledAttributes.getDimension(index, this.f1613b);
                } else if (index == 3) {
                    this.f1614c = typedArrayObtainStyledAttributes.getDimension(index, this.f1614c);
                } else if (index == 4) {
                    this.f1612a = typedArrayObtainStyledAttributes.getDimension(index, this.f1612a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean a(float f10, float f11) {
            float f12 = this.f1612a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f1613b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f1614c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.f1615d;
            return Float.isNaN(f15) || f11 <= f15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public e(Context context, XmlResourceParser xmlResourceParser) {
        byte b10;
        this.f1607a = -1;
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.x3);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f1607a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1607a);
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
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 != 0 && b10 != 1) {
                        if (b10 == 2) {
                            aVar = new a(context, xmlResourceParser);
                            this.f1608b.put(aVar.f1609a, aVar);
                        } else if (b10 == 3) {
                            b bVar = new b(context, xmlResourceParser);
                            if (aVar != null) {
                                aVar.f1610b.add(bVar);
                            }
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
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

    public final int a(int i10) {
        float f10 = -1;
        SparseArray<a> sparseArray = this.f1608b;
        int i11 = 0;
        if (-1 == i10) {
            a aVarValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(-1);
            if (aVarValueAt != null) {
                while (true) {
                    ArrayList<b> arrayList = aVarValueAt.f1610b;
                    if (i11 >= arrayList.size()) {
                        i11 = -1;
                        break;
                    }
                    if (arrayList.get(i11).a(f10, f10)) {
                        break;
                    }
                    i11++;
                }
                if (-1 != i11) {
                    return i11 == -1 ? aVarValueAt.f1611c : aVarValueAt.f1610b.get(i11).f1616e;
                }
            }
        } else {
            a aVar = sparseArray.get(i10);
            if (aVar != null) {
                while (true) {
                    ArrayList<b> arrayList2 = aVar.f1610b;
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                        break;
                    }
                    if (arrayList2.get(i11).a(f10, f10)) {
                        break;
                    }
                    i11++;
                }
                return i11 == -1 ? aVar.f1611c : aVar.f1610b.get(i11).f1616e;
            }
        }
        return -1;
    }
}
