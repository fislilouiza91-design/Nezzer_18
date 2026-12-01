package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ConstraintAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AttributeType f1958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1963g;

    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1964a;

        static {
            int[] iArr = new int[AttributeType.values().length];
            f1964a = iArr;
            try {
                iArr[AttributeType.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1964a[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1964a[AttributeType.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1964a[AttributeType.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1964a[AttributeType.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1964a[AttributeType.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1964a[AttributeType.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ConstraintAttribute(String str, AttributeType attributeType, Object obj) {
        this.f1957a = str;
        this.f1958b = attributeType;
        h(obj);
    }

    public static int a(int i12) {
        int i13 = (i12 & (~(i12 >> 31))) - 255;
        return (i13 & (i13 >> 31)) + CommonSearchBar.STROKE_ALPHA_OPAQUE;
    }

    public static void e(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        AttributeType attributeType;
        Object string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.f25078r0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        AttributeType attributeType2 = null;
        for (int i12 = 0; i12 < indexCount; i12++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i12);
            if (index == 0) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                attributeType2 = AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == 3) {
                    attributeType = AttributeType.COLOR_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 2) {
                    attributeType = AttributeType.COLOR_DRAWABLE_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == 7) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    attributeType = AttributeType.FLOAT_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == 6) {
                    attributeType = AttributeType.INT_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == 8) {
                    attributeType = AttributeType.STRING_TYPE;
                    string = typedArrayObtainStyledAttributes.getString(index);
                }
                Object obj = string;
                attributeType2 = attributeType;
                objValueOf = obj;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new ConstraintAttribute(string2, attributeType2, objValueOf));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void f(View view, HashMap<String, ConstraintAttribute> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = map.get(str);
            String strC = android.taobao.windvane.embed.a.c("set", str);
            try {
                int i12 = a.f1964a[constraintAttribute.f1958b.ordinal()];
                Class<?> cls2 = Integer.TYPE;
                Class<?> cls3 = Float.TYPE;
                switch (i12) {
                    case 1:
                        cls.getMethod(strC, cls2).invoke(view, Integer.valueOf(constraintAttribute.f1963g));
                        break;
                    case 2:
                        Method method = cls.getMethod(strC, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(constraintAttribute.f1963g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(strC, cls2).invoke(view, Integer.valueOf(constraintAttribute.f1959c));
                        break;
                    case 4:
                        cls.getMethod(strC, cls3).invoke(view, Float.valueOf(constraintAttribute.f1960d));
                        break;
                    case 5:
                        cls.getMethod(strC, CharSequence.class).invoke(view, constraintAttribute.f1961e);
                        break;
                    case 6:
                        cls.getMethod(strC, Boolean.TYPE).invoke(view, Boolean.valueOf(constraintAttribute.f1962f));
                        break;
                    case 7:
                        cls.getMethod(strC, cls3).invoke(view, Float.valueOf(constraintAttribute.f1960d));
                        break;
                }
            } catch (IllegalAccessException e12) {
                e12.printStackTrace();
            } catch (NoSuchMethodException e13) {
                e13.getMessage();
            } catch (InvocationTargetException e14) {
                e14.printStackTrace();
            }
        }
    }

    public final float b() {
        switch (a.f1964a[this.f1958b.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return this.f1959c;
            case 4:
                return this.f1960d;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.f1962f ? 1.0f : 0.0f;
            case 7:
                return this.f1960d;
            default:
                return Float.NaN;
        }
    }

    public final void c(float[] fArr) {
        switch (a.f1964a[this.f1958b.ordinal()]) {
            case 1:
            case 2:
                int i12 = this.f1963g;
                int i13 = (i12 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                int i14 = (i12 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                int i15 = (i12 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                int i16 = i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                float fPow = (float) Math.pow(i14 / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(i15 / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow(i16 / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i13 / 255.0f;
                return;
            case 3:
                fArr[0] = this.f1959c;
                return;
            case 4:
                fArr[0] = this.f1960d;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.f1962f ? 1.0f : 0.0f;
                return;
            case 7:
                fArr[0] = this.f1960d;
                return;
            default:
                return;
        }
    }

    public final int d() {
        int i12 = a.f1964a[this.f1958b.ordinal()];
        return (i12 == 1 || i12 == 2) ? 4 : 1;
    }

    public final void g(View view, float[] fArr) {
        Class<?> cls = view.getClass();
        StringBuilder sb2 = new StringBuilder("set");
        String str = this.f1957a;
        sb2.append(str);
        String string = sb2.toString();
        try {
            int i12 = a.f1964a[this.f1958b.ordinal()];
            Class<?> cls2 = Integer.TYPE;
            Class<?> cls3 = Float.TYPE;
            switch (i12) {
                case 1:
                    cls.getMethod(string, cls2).invoke(view, Integer.valueOf((a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 2:
                    Method method = cls.getMethod(string, Drawable.class);
                    int iA = (a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iA);
                    method.invoke(view, colorDrawable);
                    return;
                case 3:
                    cls.getMethod(string, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 4:
                    cls.getMethod(string, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + str);
                case 6:
                    cls.getMethod(string, Boolean.TYPE).invoke(view, Boolean.valueOf(fArr[0] > 0.5f));
                    return;
                case 7:
                    cls.getMethod(string, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e12) {
            androidx.constraintlayout.motion.widget.a.c(view);
            e12.printStackTrace();
        } catch (NoSuchMethodException e13) {
            androidx.constraintlayout.motion.widget.a.c(view);
            e13.printStackTrace();
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
        }
    }

    public final void h(Object obj) {
        switch (a.f1964a[this.f1958b.ordinal()]) {
            case 1:
            case 2:
                this.f1963g = ((Integer) obj).intValue();
                break;
            case 3:
                this.f1959c = ((Integer) obj).intValue();
                break;
            case 4:
                this.f1960d = ((Float) obj).floatValue();
                break;
            case 5:
                this.f1961e = (String) obj;
                break;
            case 6:
                this.f1962f = ((Boolean) obj).booleanValue();
                break;
            case 7:
                this.f1960d = ((Float) obj).floatValue();
                break;
        }
    }

    public ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.f1957a = constraintAttribute.f1957a;
        this.f1958b = constraintAttribute.f1958b;
        h(obj);
    }
}
