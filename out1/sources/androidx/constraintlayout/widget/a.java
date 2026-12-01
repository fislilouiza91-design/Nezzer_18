package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1518b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1519c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray<C0011a> f1520d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<androidx.constraintlayout.widget.b> f1521e = new SparseArray<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    public static class C0011a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f1523b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.constraintlayout.widget.b f1525d;

        public C0011a(Context context, XmlResourceParser xmlResourceParser) {
            this.f1524c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.u3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f1522a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1522a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1524c);
                    this.f1524c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f1525d = bVar;
                        bVar.d((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f1526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f1527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f1528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f1529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final androidx.constraintlayout.widget.b f1531f;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f1526a = Float.NaN;
            this.f1527b = Float.NaN;
            this.f1528c = Float.NaN;
            this.f1529d = Float.NaN;
            this.f1530e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.T3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1530e);
                    this.f1530e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f1531f = bVar;
                        bVar.d((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f1529d = typedArrayObtainStyledAttributes.getDimension(index, this.f1529d);
                } else if (index == 2) {
                    this.f1527b = typedArrayObtainStyledAttributes.getDimension(index, this.f1527b);
                } else if (index == 3) {
                    this.f1528c = typedArrayObtainStyledAttributes.getDimension(index, this.f1528c);
                } else if (index == 4) {
                    this.f1526a = typedArrayObtainStyledAttributes.getDimension(index, this.f1526a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean a(float f10, float f11) {
            float f12 = this.f1526a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f1527b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f1528c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.f1529d;
            return Float.isNaN(f15) || f11 <= f15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public a(Context context, ConstraintLayout constraintLayout, int i10) {
        byte b10;
        this.f1517a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            C0011a c0011a = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b10 = 4;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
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
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b10 = 0;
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
                            c0011a = new C0011a(context, xml);
                            this.f1520d.put(c0011a.f1522a, c0011a);
                        } else if (b10 == 3) {
                            b bVar = new b(context, xml);
                            if (c0011a != null) {
                                c0011a.f1523b.add(bVar);
                            }
                        } else if (b10 == 4) {
                            a(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if ("id".equals(xmlResourceParser.getAttributeName(i10))) {
                String attributeValue = xmlResourceParser.getAttributeValue(i10);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                bVar.k(context, xmlResourceParser);
                this.f1521e.put(identifier, bVar);
                return;
            }
        }
    }

    public final void b(float f10, float f11, int i10) {
        int i11 = this.f1518b;
        SparseArray<C0011a> sparseArray = this.f1520d;
        int i12 = 0;
        ConstraintLayout constraintLayout = this.f1517a;
        if (i11 != i10) {
            this.f1518b = i10;
            C0011a c0011a = sparseArray.get(i10);
            while (true) {
                ArrayList<b> arrayList = c0011a.f1523b;
                if (i12 >= arrayList.size()) {
                    i12 = -1;
                    break;
                } else if (arrayList.get(i12).a(f10, f11)) {
                    break;
                } else {
                    i12++;
                }
            }
            ArrayList<b> arrayList2 = c0011a.f1523b;
            androidx.constraintlayout.widget.b bVar = i12 == -1 ? c0011a.f1525d : arrayList2.get(i12).f1531f;
            if (i12 != -1) {
                int i13 = arrayList2.get(i12).f1530e;
            }
            if (bVar == null) {
                return;
            }
            this.f1519c = i12;
            bVar.b(constraintLayout);
            return;
        }
        C0011a c0011aValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(i11);
        int i14 = this.f1519c;
        if (i14 == -1 || !c0011aValueAt.f1523b.get(i14).a(f10, f11)) {
            while (true) {
                ArrayList<b> arrayList3 = c0011aValueAt.f1523b;
                if (i12 >= arrayList3.size()) {
                    i12 = -1;
                    break;
                } else if (arrayList3.get(i12).a(f10, f11)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (this.f1519c == i12) {
                return;
            }
            ArrayList<b> arrayList4 = c0011aValueAt.f1523b;
            androidx.constraintlayout.widget.b bVar2 = i12 == -1 ? null : arrayList4.get(i12).f1531f;
            if (i12 != -1) {
                int i15 = arrayList4.get(i12).f1530e;
            }
            if (bVar2 == null) {
                return;
            }
            this.f1519c = i12;
            bVar2.b(constraintLayout);
        }
    }
}
