package t2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import androidx.annotation.RestrictTo;
import com.alibaba.felin.optional.gestrueimageview.GestureImageView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.facebook.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import n1.i;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class e {

    public static class a implements TypeEvaluator<o1.d.a[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o1.d.a[] f16001a;

        @Override // android.animation.TypeEvaluator
        public final o1.d.a[] evaluate(float f10, o1.d.a[] aVarArr, o1.d.a[] aVarArr2) {
            o1.d.a[] aVarArr3 = aVarArr;
            o1.d.a[] aVarArr4 = aVarArr2;
            if (!o1.d.a(aVarArr3, aVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!o1.d.a(this.f16001a, aVarArr3)) {
                this.f16001a = o1.d.e(aVarArr3);
            }
            for (int i10 = 0; i10 < aVarArr3.length; i10++) {
                o1.d.a aVar = this.f16001a[i10];
                o1.d.a aVar2 = aVarArr3[i10];
                o1.d.a aVar3 = aVarArr4[i10];
                aVar.getClass();
                aVar.f14920a = aVar2.f14920a;
                int i11 = 0;
                while (true) {
                    float[] fArr = aVar2.f14921b;
                    if (i11 < fArr.length) {
                        aVar.f14921b[i11] = (aVar3.f14921b[i11] * f10) + ((1.0f - f10) * fArr[i11]);
                        i11++;
                    }
                }
            }
            return this.f16001a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0398  */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i10) throws XmlPullParserException, IOException {
        int i11;
        ArrayList arrayList;
        PropertyValuesHolder[] propertyValuesHolderArr;
        int i12;
        ArrayList arrayList2;
        PropertyValuesHolder propertyValuesHolderB;
        int size;
        int i13;
        Keyframe keyframeOfFloat;
        Animator animator;
        Animator animatorD;
        int depth = xmlResourceParser.getDepth();
        Animator animator2 = null;
        ArrayList arrayList3 = null;
        while (true) {
            int next = xmlResourceParser.next();
            boolean z10 = false;
            int i14 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i15 = 1;
            if (next == 1) {
                break;
            }
            int i16 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    d(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    animatorD = objectAnimator;
                } else {
                    if (name.equals("animator")) {
                        animatorD = d(context, resources, theme, attributeSet, null, xmlResourceParser);
                    } else {
                        Resources resources2 = resources;
                        Resources.Theme theme2 = theme;
                        if (name.equals("set")) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            TypedArray typedArrayD = i.d(resources2, theme2, attributeSet, t2.a.f15982h);
                            a(context, resources2, theme2, r12, attributeSet, animatorSet2, xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "ordering") != null ? typedArrayD.getInt(0, 0) : 0);
                            animator = animatorSet2;
                            typedArrayD.recycle();
                            i11 = depth;
                            arrayList = arrayList3;
                            animator2 = animator;
                        } else {
                            if (!name.equals("propertyValuesHolder")) {
                                throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                            }
                            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                            ArrayList arrayList4 = null;
                            while (true) {
                                int eventType = xmlResourceParser.getEventType();
                                if (eventType == i14 || eventType == i15) {
                                    break;
                                }
                                if (eventType != i16) {
                                    xmlResourceParser.next();
                                } else {
                                    if (xmlResourceParser.getName().equals("propertyValuesHolder")) {
                                        TypedArray typedArrayD2 = i.d(resources2, theme2, attributeSetAsAttributeSet, t2.a.f15983i);
                                        String strB = i.b(typedArrayD2, xmlResourceParser, "propertyName", i14);
                                        int i17 = !(xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "valueType") != null) ? 4 : typedArrayD2.getInt(i16, 4);
                                        int i18 = i17;
                                        ArrayList arrayList5 = null;
                                        while (true) {
                                            int next2 = xmlResourceParser.next();
                                            i12 = depth;
                                            if (next2 == 3 || next2 == 1) {
                                                break;
                                            }
                                            if (xmlResourceParser.getName().equals("keyframe")) {
                                                int[] iArr = t2.a.f15984j;
                                                if (i18 == 4) {
                                                    TypedArray typedArrayD3 = i.d(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                    TypedValue typedValuePeekValue = !i.c(xmlResourceParser, "value") ? null : typedArrayD3.peekValue(0);
                                                    int i19 = (typedValuePeekValue == null || !c(typedValuePeekValue.type)) ? 0 : 3;
                                                    typedArrayD3.recycle();
                                                    i18 = i19;
                                                }
                                                TypedArray typedArrayD4 = i.d(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                                float f10 = i.c(xmlResourceParser, "fraction") ? typedArrayD4.getFloat(3, -1.0f) : -1.0f;
                                                TypedValue typedValuePeekValue2 = !i.c(xmlResourceParser, "value") ? null : typedArrayD4.peekValue(0);
                                                boolean z11 = typedValuePeekValue2 != null;
                                                int i20 = i18 == 4 ? (z11 && c(typedValuePeekValue2.type)) ? 3 : 0 : i18;
                                                if (!z11) {
                                                    keyframeOfFloat = i20 == 0 ? Keyframe.ofFloat(f10) : Keyframe.ofInt(f10);
                                                } else if (i20 == 0) {
                                                    keyframeOfFloat = Keyframe.ofFloat(f10, xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "value") != null ? typedArrayD4.getFloat(0, 0.0f) : 0.0f);
                                                } else if (i20 == 1 || i20 == 3) {
                                                    keyframeOfFloat = Keyframe.ofInt(f10, xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "value") != null ? typedArrayD4.getInt(0, 0) : 0);
                                                } else {
                                                    keyframeOfFloat = null;
                                                }
                                                int resourceId = xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "interpolator") != null ? typedArrayD4.getResourceId(1, 0) : 0;
                                                if (resourceId > 0) {
                                                    keyframeOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                                }
                                                typedArrayD4.recycle();
                                                if (keyframeOfFloat != null) {
                                                    if (arrayList5 == null) {
                                                        arrayList5 = new ArrayList();
                                                    }
                                                    arrayList5.add(keyframeOfFloat);
                                                }
                                                xmlResourceParser.next();
                                            }
                                            resources2 = resources;
                                            theme2 = theme;
                                            depth = i12;
                                            arrayList3 = arrayList3;
                                        }
                                        arrayList2 = arrayList3;
                                        if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                                            propertyValuesHolderB = null;
                                        } else {
                                            Keyframe keyframe = (Keyframe) arrayList5.get(0);
                                            Keyframe keyframe2 = (Keyframe) arrayList5.get(size - 1);
                                            float fraction = keyframe2.getFraction();
                                            int i21 = size;
                                            Class cls = Integer.TYPE;
                                            Class cls2 = Float.TYPE;
                                            if (fraction < 1.0f) {
                                                if (fraction < 0.0f) {
                                                    keyframe2.setFraction(1.0f);
                                                } else {
                                                    arrayList5.add(arrayList5.size(), keyframe2.getType() == cls2 ? Keyframe.ofFloat(1.0f) : keyframe2.getType() == cls ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f));
                                                    i21++;
                                                }
                                            }
                                            float fraction2 = keyframe.getFraction();
                                            if (fraction2 != 0.0f) {
                                                if (fraction2 < 0.0f) {
                                                    keyframe.setFraction(0.0f);
                                                } else {
                                                    arrayList5.add(0, keyframe.getType() == cls2 ? Keyframe.ofFloat(0.0f) : keyframe.getType() == cls ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f));
                                                    i21++;
                                                }
                                            }
                                            int i22 = i21;
                                            Keyframe[] keyframeArr = new Keyframe[i22];
                                            arrayList5.toArray(keyframeArr);
                                            int i23 = 0;
                                            while (i23 < i22) {
                                                Keyframe keyframe3 = keyframeArr[i23];
                                                if (keyframe3.getFraction() >= 0.0f) {
                                                    i13 = i22;
                                                } else {
                                                    if (i23 == 0) {
                                                        keyframe3.setFraction(0.0f);
                                                    } else {
                                                        int i24 = i22 - 1;
                                                        if (i23 == i24) {
                                                            keyframe3.setFraction(1.0f);
                                                        } else {
                                                            int i25 = i23;
                                                            for (int i26 = i23 + 1; i26 < i24 && keyframeArr[i26].getFraction() < 0.0f; i26++) {
                                                                i25 = i26;
                                                            }
                                                            float fraction3 = (keyframeArr[i25 + 1].getFraction() - keyframeArr[i23 - 1].getFraction()) / ((i25 - i23) + 2);
                                                            int i27 = i23;
                                                            while (i27 <= i25) {
                                                                float f11 = fraction3;
                                                                keyframeArr[i27].setFraction(keyframeArr[i27 - 1].getFraction() + f11);
                                                                i27++;
                                                                i22 = i22;
                                                                fraction3 = f11;
                                                            }
                                                            i13 = i22;
                                                        }
                                                    }
                                                    i13 = i22;
                                                }
                                                i23++;
                                                i22 = i13;
                                            }
                                            propertyValuesHolderB = PropertyValuesHolder.ofKeyframe(strB, keyframeArr);
                                            if (i18 == 3) {
                                                propertyValuesHolderB.setEvaluator(f.f16002a);
                                            }
                                        }
                                        if (propertyValuesHolderB == null) {
                                            propertyValuesHolderB = b(typedArrayD2, i17, 0, 1, strB);
                                        }
                                        if (propertyValuesHolderB != null) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(propertyValuesHolderB);
                                        }
                                        typedArrayD2.recycle();
                                    } else {
                                        i12 = depth;
                                        arrayList2 = arrayList3;
                                    }
                                    xmlResourceParser.next();
                                    resources2 = resources;
                                    theme2 = theme;
                                    attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                    depth = i12;
                                    arrayList3 = arrayList2;
                                    i14 = 3;
                                    i15 = 1;
                                    i16 = 2;
                                }
                            }
                            i11 = depth;
                            arrayList = arrayList3;
                            if (arrayList4 != null) {
                                int size2 = arrayList4.size();
                                propertyValuesHolderArr = new PropertyValuesHolder[size2];
                                for (int i28 = 0; i28 < size2; i28++) {
                                    propertyValuesHolderArr[i28] = (PropertyValuesHolder) arrayList4.get(i28);
                                }
                            } else {
                                propertyValuesHolderArr = null;
                            }
                            if (propertyValuesHolderArr != null && (animator2 instanceof ValueAnimator)) {
                                ((ValueAnimator) animator2).setValues(propertyValuesHolderArr);
                            }
                            z10 = true;
                            animator2 = animator2;
                        }
                    }
                    if (animatorSet != null || z10) {
                        arrayList3 = arrayList;
                    } else {
                        arrayList3 = arrayList == null ? new ArrayList() : arrayList;
                        arrayList3.add(animator2);
                    }
                    depth = i11;
                }
                animator = animatorD;
                i11 = depth;
                arrayList = arrayList3;
                animator2 = animator;
                if (animatorSet != null) {
                    arrayList3 = arrayList;
                } else {
                    arrayList3 = arrayList;
                }
                depth = i11;
            }
        }
        ArrayList arrayList6 = arrayList3;
        if (animatorSet != null && arrayList6 != null) {
            Animator[] animatorArr = new Animator[arrayList6.size()];
            Iterator it = arrayList6.iterator();
            int i29 = 0;
            while (it.hasNext()) {
                animatorArr[i29] = (Animator) it.next();
                i29++;
            }
            if (i10 == 0) {
                animatorSet.playTogether(animatorArr);
                return animator2;
            }
            animatorSet.playSequentially(animatorArr);
        }
        return animator2;
    }

    public static PropertyValuesHolder b(TypedArray typedArray, int i10, int i11, int i12, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        boolean z10 = typedValuePeekValue != null;
        int i13 = z10 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i12);
        boolean z11 = typedValuePeekValue2 != null;
        int i14 = z11 ? typedValuePeekValue2.type : 0;
        if (i10 == 4) {
            i10 = ((z10 && c(i13)) || (z11 && c(i14))) ? 3 : 0;
        }
        boolean z12 = i10 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i10 == 2) {
            String string = typedArray.getString(i11);
            String string2 = typedArray.getString(i12);
            o1.d.a[] aVarArrC = o1.d.c(string);
            o1.d.a[] aVarArrC2 = o1.d.c(string2);
            if (aVarArrC != null || aVarArrC2 != null) {
                if (aVarArrC != null) {
                    a aVar = new a();
                    if (aVarArrC2 == null) {
                        return PropertyValuesHolder.ofObject(str, aVar, aVarArrC);
                    }
                    if (o1.d.a(aVarArrC, aVarArrC2)) {
                        return PropertyValuesHolder.ofObject(str, aVar, aVarArrC, aVarArrC2);
                    }
                    throw new InflateException(m.c(" Can't morph from ", string, " to ", string2));
                }
                if (aVarArrC2 != null) {
                    return PropertyValuesHolder.ofObject(str, new a(), aVarArrC2);
                }
            }
            return null;
        }
        f fVar = i10 == 3 ? f.f16002a : null;
        if (z12) {
            if (z10) {
                float dimension = i13 == 5 ? typedArray.getDimension(i11, 0.0f) : typedArray.getFloat(i11, 0.0f);
                if (z11) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i14 == 5 ? typedArray.getDimension(i12, 0.0f) : typedArray.getFloat(i12, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i14 == 5 ? typedArray.getDimension(i12, 0.0f) : typedArray.getFloat(i12, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z10) {
            if (i13 == 5) {
                color2 = (int) typedArray.getDimension(i11, 0.0f);
            } else {
                color2 = c(i13) ? typedArray.getColor(i11, 0) : typedArray.getInt(i11, 0);
            }
            if (z11) {
                if (i14 == 5) {
                    color3 = (int) typedArray.getDimension(i12, 0.0f);
                } else {
                    color3 = c(i14) ? typedArray.getColor(i12, 0) : typedArray.getInt(i12, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z11) {
            if (i14 == 5) {
                color = (int) typedArray.getDimension(i12, 0.0f);
            } else {
                color = c(i14) ? typedArray.getColor(i12, 0) : typedArray.getInt(i12, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt != null && fVar != null) {
            propertyValuesHolderOfInt.setEvaluator(fVar);
        }
        return propertyValuesHolderOfInt;
    }

    public static boolean c(int i10) {
        return i10 >= 28 && i10 <= 31;
    }

    public static ValueAnimator d(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) throws Resources.NotFoundException {
        ValueAnimator valueAnimator;
        int resourceId = 0;
        TypedArray typedArrayD = i.d(resources, theme, attributeSet, t2.a.f15981g);
        TypedArray typedArrayD2 = i.d(resources, theme, attributeSet, t2.a.f15985k);
        ValueAnimator valueAnimator2 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long j10 = i.c(xmlResourceParser, "duration") ? typedArrayD.getInt(1, 300) : 300;
        long j11 = !(xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "startOffset") != null) ? 0 : typedArrayD.getInt(2, 0);
        int i10 = !(xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "valueType") != null) ? 4 : typedArrayD.getInt(7, 4);
        if (xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "valueFrom") != null && xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "valueTo") != null) {
            if (i10 == 4) {
                TypedValue typedValuePeekValue = typedArrayD.peekValue(5);
                boolean z10 = typedValuePeekValue != null;
                int i11 = z10 ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayD.peekValue(6);
                boolean z11 = typedValuePeekValue2 != null;
                i10 = ((z10 && c(i11)) || (z11 && c(z11 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderB = b(typedArrayD, i10, 5, 6, CodeInputView.EMPTY_TEXT);
            if (propertyValuesHolderB != null) {
                valueAnimator2.setValues(propertyValuesHolderB);
            }
        }
        valueAnimator2.setDuration(j10);
        valueAnimator2.setStartDelay(j11);
        valueAnimator2.setRepeatCount(xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "repeatCount") != null ? typedArrayD.getInt(3, 0) : 0);
        valueAnimator2.setRepeatMode(xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "repeatMode") != null ? typedArrayD.getInt(4, 1) : 1);
        if (typedArrayD2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator2;
            String strB = i.b(typedArrayD2, xmlResourceParser, "pathData", 1);
            if (strB != null) {
                String strB2 = i.b(typedArrayD2, xmlResourceParser, "propertyXName", 2);
                String strB3 = i.b(typedArrayD2, xmlResourceParser, "propertyYName", 3);
                if (i10 != 2) {
                }
                if (strB2 == null && strB3 == null) {
                    throw new InflateException(typedArrayD2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathD = o1.d.d(strB);
                PathMeasure pathMeasure = new PathMeasure(pathD, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathD, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f10 = length / (iMin - 1);
                float f11 = 0.0f;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    if (i12 >= iMin) {
                        break;
                    }
                    int i14 = i12;
                    pathMeasure2.getPosTan(f11 - ((Float) arrayList.get(i13)).floatValue(), fArr3, null);
                    fArr[i14] = fArr3[0];
                    fArr2[i14] = fArr3[1];
                    int i15 = i13 + 1;
                    f11 += f10;
                    if (i15 < arrayList.size() && f11 > ((Float) arrayList.get(i15)).floatValue()) {
                        pathMeasure2.nextContour();
                        i13 = i15;
                    }
                    i12 = i14 + 1;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strB2 != null ? PropertyValuesHolder.ofFloat(strB2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strB3 != null ? PropertyValuesHolder.ofFloat(strB3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    objectAnimator2.setValues(propertyValuesHolderOfFloat2);
                } else if (propertyValuesHolderOfFloat2 == null) {
                    objectAnimator2.setValues(propertyValuesHolderOfFloat);
                } else {
                    objectAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                }
                resourceId = 0;
            } else {
                resourceId = 0;
                objectAnimator2.setPropertyName(i.b(typedArrayD2, xmlResourceParser, "propertyName", 0));
            }
        }
        if (xmlResourceParser.getAttributeValue(GestureImageView.GLOBAL_NS, "interpolator") != null) {
            resourceId = typedArrayD.getResourceId(resourceId, resourceId);
        }
        if (resourceId > 0) {
            valueAnimator = valueAnimator2;
            valueAnimator.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator = valueAnimator2;
        }
        typedArrayD.recycle();
        if (typedArrayD2 != null) {
            typedArrayD2.recycle();
        }
        return valueAnimator;
    }
}
