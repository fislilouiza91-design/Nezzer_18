package com.ahe.android.hybridengine.animation;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PointFEvaluator;
import android.animation.PropertyValuesHolder;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final View f4949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AHEAnimationSpec f4950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final a.b f4951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public Float[] f4952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ObjectAnimator f4953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p0 f4954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f4955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final d f4957i;

    public e(@Nullable View view, @NotNull AHEAnimationSpec aHEAnimationSpec, @Nullable a.b bVar) {
        kotlin.jvm.internal.i.f(aHEAnimationSpec, "spec");
        this.f4949a = view;
        this.f4950b = aHEAnimationSpec;
        this.f4951c = bVar;
        this.f4952d = new Float[0];
        this.f4954f = new p0(view);
        this.f4955g = new LinkedHashSet();
        this.f4956h = true;
        this.f4957i = new d(this);
    }

    @Override // com.ahe.android.hybridengine.animation.r0
    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1458350933") ? (String) iSurgeon.surgeon$dispatch("1458350933", new Object[]{this}) : this.f4950b.getName();
    }

    @Override // com.ahe.android.hybridengine.animation.r0
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307238800")) {
            iSurgeon.surgeon$dispatch("-1307238800", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1876183796")) {
            iSurgeon2.surgeon$dispatch("-1876183796", new Object[]{this});
            return;
        }
        ObjectAnimator objectAnimator = this.f4953e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f4953e = null;
    }

    @Override // com.ahe.android.hybridengine.animation.r0
    public final void c(@NotNull AHEWidgetNode aHEWidgetNode, @Nullable AHEWidgetNode aHEWidgetNode2, boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236334721")) {
            iSurgeon.surgeon$dispatch("-236334721", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, Boolean.valueOf(z10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Set<String> set = InstrumentAPI.support(iSurgeon2, "-888918304") ? (Set) iSurgeon2.surgeon$dispatch("-888918304", new Object[]{this}) : this.f4955g;
        AHEAnimationSpec aHEAnimationSpec = this.f4950b;
        boolean z11 = z10 ? aHEAnimationSpec.getAnimOption().resetOnFinish : aHEAnimationSpec.getAnimOption().resetOnStop;
        boolean z12 = z10 ? aHEAnimationSpec.getAnimOption().updateFlattenOnlyOnFinish : aHEAnimationSpec.getAnimOption().updateFlattenOnlyOnStop;
        AHERuntimeContext aHERuntimeContext = aHEWidgetNode.getAHERuntimeContext();
        View viewK = aHERuntimeContext == null ? null : aHERuntimeContext.K();
        for (String str : set) {
            if ("alpha".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setAlpha(aHEWidgetNode.getAlpha());
                    }
                } else if (viewK != null) {
                    if (!z12) {
                        aHEWidgetNode.setAlpha(viewK.getAlpha());
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setAlpha(viewK.getAlpha());
                    }
                }
            } else if ("rotationX".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setRotationX(aHEWidgetNode.getRotationX());
                    }
                } else if (viewK != null) {
                    if (!z12) {
                        aHEWidgetNode.setRotationX(viewK.getRotationX());
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setRotationX(viewK.getRotationX());
                    }
                }
            } else if ("rotationY".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setRotationY(aHEWidgetNode.getRotationY());
                    }
                } else if (viewK != null) {
                    if (!z12) {
                        aHEWidgetNode.setRotationY(viewK.getRotationY());
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setRotationY(viewK.getRotationY());
                    }
                }
            } else if ("rotation".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setRotation(aHEWidgetNode.getRotationZ());
                    }
                } else if (viewK != null) {
                    float rotation = viewK.getRotation();
                    if (!z12) {
                        aHEWidgetNode.setRotationZ(rotation);
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setRotationZ(rotation);
                    }
                }
            } else if ("scaleX".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setScaleX(aHEWidgetNode.getScaleX());
                    }
                } else if (viewK != null) {
                    float scaleX = viewK.getScaleX();
                    if (!z12) {
                        aHEWidgetNode.setScaleX(scaleX);
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setScaleX(scaleX);
                    }
                }
            } else if ("scaleY".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setScaleY(aHEWidgetNode.getScaleY());
                    }
                } else if (viewK != null) {
                    float scaleY = viewK.getScaleY();
                    if (!z12) {
                        aHEWidgetNode.setScaleY(scaleY);
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setScaleY(scaleY);
                    }
                }
            } else if ("translationX".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setTranslationX(aHEWidgetNode.getTranslateX());
                    }
                } else if (viewK != null) {
                    float translationX = viewK.getTranslationX();
                    if (!z12) {
                        aHEWidgetNode.setTranslateX(translationX);
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setTranslateX(translationX);
                    }
                }
            } else if ("translationY".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setTranslationY(aHEWidgetNode.getTranslateY());
                    }
                } else if (viewK != null) {
                    float translationY = viewK.getTranslationY();
                    if (!z12) {
                        aHEWidgetNode.setTranslateX(translationY);
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setTranslateY(translationY);
                    }
                }
            } else if ("width".equals(str)) {
                if (z11) {
                    if (viewK != null && (layoutParams = viewK.getLayoutParams()) != null) {
                        layoutParams.width = aHEWidgetNode.getMeasuredWidth();
                        viewK.setLayoutParams(layoutParams);
                    }
                } else if (viewK != null) {
                    int width = viewK.getWidth();
                    if (!z12) {
                        aHEWidgetNode.setMeasuredDimension(width, aHEWidgetNode.getMeasuredHeight());
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setMeasuredDimension(width, aHEWidgetNode.getMeasuredHeight());
                    }
                }
            } else if ("height".equals(str)) {
                if (z11) {
                    if (viewK != null && (layoutParams2 = viewK.getLayoutParams()) != null) {
                        layoutParams2.height = aHEWidgetNode.getMeasuredHeight();
                        viewK.setLayoutParams(layoutParams2);
                    }
                } else if (viewK != null) {
                    int height = viewK.getHeight();
                    if (!z12) {
                        aHEWidgetNode.setMeasuredDimension(aHEWidgetNode.getMeasuredWidth(), height);
                    }
                    if (aHEWidgetNode2 != null) {
                        aHEWidgetNode2.setMeasuredDimension(aHEWidgetNode.getMeasuredWidth(), height);
                    }
                }
            } else if ("backgroundColor".equals(str)) {
                if (z11) {
                    if (viewK != null) {
                        viewK.setBackgroundColor(aHEWidgetNode.getBackGroundColor());
                    }
                } else if (viewK != null) {
                    Drawable background = viewK.getBackground();
                    ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
                    Integer numValueOf = colorDrawable == null ? null : Integer.valueOf(colorDrawable.getColor());
                    if (numValueOf != null) {
                        if (!z12) {
                            aHEWidgetNode.setBackGroundColor(numValueOf.intValue());
                        }
                        if (aHEWidgetNode2 != null) {
                            aHEWidgetNode2.setBackGroundColor(numValueOf.intValue());
                        }
                    }
                }
            }
        }
    }

    @Nullable
    public final q0 d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1649561022") ? (q0) iSurgeon.surgeon$dispatch("1649561022", new Object[]{this}) : this.f4951c;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0215  */
    /* JADX WARN: Code duplicated, block: B:109:0x022c  */
    /* JADX WARN: Code duplicated, block: B:111:0x023f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0254  */
    /* JADX WARN: Code duplicated, block: B:116:0x027a  */
    /* JADX WARN: Code duplicated, block: B:119:0x029a  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:147:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x0301  */
    /* JADX WARN: Code duplicated, block: B:151:0x0312  */
    /* JADX WARN: Code duplicated, block: B:153:0x031c  */
    /* JADX WARN: Code duplicated, block: B:155:0x032d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0334  */
    /* JADX WARN: Code duplicated, block: B:165:0x0376  */
    /* JADX WARN: Code duplicated, block: B:168:0x037b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0383  */
    /* JADX WARN: Code duplicated, block: B:173:0x038e  */
    /* JADX WARN: Code duplicated, block: B:175:0x039f  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:179:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d2 A[LOOP:2: B:180:0x03d0->B:181:0x03d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0413  */
    /* JADX WARN: Code duplicated, block: B:188:0x0429  */
    /* JADX WARN: Code duplicated, block: B:189:0x0436  */
    /* JADX WARN: Code duplicated, block: B:191:0x0441  */
    /* JADX WARN: Code duplicated, block: B:192:0x0451  */
    /* JADX WARN: Code duplicated, block: B:194:0x045c A[LOOP:3: B:193:0x045a->B:194:0x045c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x049c  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:205:0x04de  */
    /* JADX WARN: Code duplicated, block: B:207:0x04e9 A[LOOP:4: B:206:0x04e7->B:207:0x04e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0543  */
    /* JADX WARN: Code duplicated, block: B:218:0x054a  */
    /* JADX WARN: Code duplicated, block: B:219:0x0554  */
    /* JADX WARN: Code duplicated, block: B:221:0x055f  */
    /* JADX WARN: Code duplicated, block: B:222:0x056f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0579 A[LOOP:5: B:223:0x0577->B:224:0x0579, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:233:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:235:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:236:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:238:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:239:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:241:0x05fe A[LOOP:6: B:240:0x05fc->B:241:0x05fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:246:0x062c  */
    /* JADX WARN: Code duplicated, block: B:247:0x0634  */
    /* JADX WARN: Code duplicated, block: B:249:0x0642  */
    /* JADX WARN: Code duplicated, block: B:252:0x0654  */
    /* JADX WARN: Code duplicated, block: B:254:0x0684  */
    /* JADX WARN: Code duplicated, block: B:261:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x012b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void e() {
        AnimOption animOption;
        int measuredWidth;
        int measuredHeight;
        ArrayList arrayList;
        Object obj;
        x0.a aVar;
        String str;
        char c10;
        Object obj2;
        LinkedHashSet linkedHashSet;
        p0 p0Var;
        String str2;
        p0 p0Var2;
        Object[] array;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder;
        float[] fArrB;
        ISurgeon iSurgeon;
        Keyframe[] keyframeArr;
        int length;
        int i10;
        int i11;
        PropertyValuesHolder propertyValuesHolderOfKeyframe;
        float[] fArrH;
        ISurgeon iSurgeon2;
        Keyframe[] keyframeArr2;
        int length2;
        int i12;
        int i13;
        PropertyValuesHolder propertyValuesHolderOfKeyframe2;
        String[] strArrC;
        ISurgeon iSurgeon3;
        Keyframe[] keyframeArr3;
        int length3;
        int i14;
        int i15;
        PropertyValuesHolder propertyValuesHolderOfKeyframe3;
        Float[] fArrA;
        ISurgeon iSurgeon4;
        Keyframe[] keyframeArr4;
        int length4;
        int i16;
        int i17;
        PropertyValuesHolder propertyValuesHolderOfKeyframe4;
        Integer[] numArrB;
        ISurgeon iSurgeon5;
        Keyframe[] keyframeArr5;
        int length5;
        int i18;
        int i19;
        PropertyValuesHolder propertyValuesHolderOfKeyframe5;
        HashMap<String, ArrayList<Float>> mapG;
        ISurgeon iSurgeon6;
        PropertyValuesHolder[] propertyValuesHolderArr;
        Iterator<Map.Entry<String, ArrayList<Float>>> it;
        int i20;
        PropertyValuesHolder[] propertyValuesHolderArr2;
        Map.Entry<String, ArrayList<Float>> next;
        int size;
        Keyframe[] keyframeArr6;
        PropertyValuesHolder[] propertyValuesHolderArr3;
        String key;
        int i21;
        Iterator it2;
        int i22;
        String str3;
        Object next2;
        int i23;
        Float[] fArr;
        float fFloatValue;
        float fFloatValue2;
        int i24;
        JSONArray jSONArray;
        PropertyValuesHolder propertyValuesHolderOfObject;
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1571145242")) {
            iSurgeon7.surgeon$dispatch("1571145242", new Object[]{this});
            return;
        }
        AHEAnimationSpec aHEAnimationSpec = this.f4950b;
        JSONObject config = aHEAnimationSpec.getConfig();
        if (config == null || (animOption = aHEAnimationSpec.getAnimOption()) == null) {
            return;
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "35866")) {
            iSurgeon8.surgeon$dispatch("35866", new Object[]{this, config});
        } else if (config.get("offset") != null) {
            try {
                JSONArray jSONArray2 = config.getJSONArray("offset");
                int size2 = jSONArray2.size();
                if (size2 != 0 && !kotlin.jvm.internal.i.a(jSONArray2.get(size2 - 1), 1)) {
                    jSONArray2.add(1);
                }
                JSONArray jSONArray3 = config.getJSONArray("offset");
                kotlin.jvm.internal.i.e(jSONArray3, "keyframes.getJSONArray(OFFSET)");
                this.f4952d = o0.a(jSONArray3);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            Set<String> setKeySet = config.keySet();
            kotlin.jvm.internal.i.e(setKeySet, "keyframes.keys");
            Iterator<T> it3 = setKeySet.iterator();
            int i25 = 0;
            while (it3.hasNext()) {
                JSONArray jSONArray4 = config.getJSONArray((String) it3.next());
                int size3 = jSONArray4 == null ? 0 : jSONArray4.size();
                if (i25 < size3) {
                    i25 = size3;
                }
            }
            if (i25 > 1) {
                Float[] fArr2 = new Float[i25];
                if (i25 > 0) {
                    int i26 = 0;
                    while (true) {
                        int i27 = i26 + 1;
                        fArr2[i26] = Float.valueOf((1 / (i25 - 1)) * i26);
                        if (i27 >= i25) {
                            break;
                        } else {
                            i26 = i27;
                        }
                    }
                }
                this.f4952d = fArr2;
            }
        }
        View view = this.f4949a;
        if (view != null) {
            if (view.getWidth() != 0) {
                measuredWidth = view.getWidth();
            } else if (view.getMeasuredWidth() != 0) {
                measuredWidth = view.getMeasuredWidth();
            } else {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                measuredWidth = layoutParams == null ? 0 : layoutParams.width;
            }
            if (view.getHeight() != 0) {
                measuredHeight = view.getHeight();
            } else if (view.getMeasuredWidth() != 0) {
                measuredHeight = view.getMeasuredHeight();
            } else {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    measuredHeight = layoutParams2.height;
                }
            }
            arrayList = new ArrayList();
            obj = config.get("transformOrigin");
            aVar = x0.f5031a;
            str = "null cannot be cast to non-null type kotlin.Array<T>";
            if (obj != null || view == null || (jSONArray = config.getJSONArray("transformOrigin")) == null || jSONArray.size() <= 0) {
                c10 = 1;
            } else if (jSONArray.size() == 1) {
                String string = jSONArray.getString(0);
                kotlin.jvm.internal.i.e(string, "transformOriginArray.getString(0)");
                Pair pairE = aVar.e(measuredWidth, measuredHeight, string);
                if (pairE != null) {
                    Object obj3 = pairE.first;
                    kotlin.jvm.internal.i.e(obj3, "it.first");
                    view.setPivotX(((Number) obj3).floatValue());
                    Object obj4 = pairE.second;
                    kotlin.jvm.internal.i.e(obj4, "it.second");
                    view.setPivotY(((Number) obj4).floatValue());
                }
                c10 = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                int size4 = jSONArray.size();
                if (size4 > 0) {
                    int i28 = 0;
                    c10 = 1;
                    while (true) {
                        int i29 = i28 + 1;
                        String string2 = jSONArray.getString(i28);
                        kotlin.jvm.internal.i.e(string2, "transformOriginArray.getString(i)");
                        Pair pairE2 = aVar.e(measuredWidth, measuredHeight, string2);
                        if (pairE2 != null) {
                            Object obj5 = pairE2.first;
                            kotlin.jvm.internal.i.e(obj5, "pair.first");
                            float fFloatValue3 = ((Number) obj5).floatValue();
                            Object obj6 = pairE2.second;
                            kotlin.jvm.internal.i.e(obj6, "pair.second");
                            arrayList2.add(new PointF(fFloatValue3, ((Number) obj6).floatValue()));
                        }
                        if (i29 >= size4) {
                            break;
                        }
                        i28 = i29;
                        jSONArray = jSONArray;
                    }
                } else {
                    c10 = 1;
                }
                Object[] array2 = arrayList2.toArray(new PointF[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                PointF[] pointFArr = (PointF[]) array2;
                ISurgeon iSurgeon9 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon9, "-507276070")) {
                    Object[] objArr = new Object[2];
                    objArr[0] = this;
                    objArr[c10] = pointFArr;
                    propertyValuesHolderOfObject = (PropertyValuesHolder) iSurgeon9.surgeon$dispatch("-507276070", objArr);
                } else {
                    propertyValuesHolderOfObject = PropertyValuesHolder.ofObject("pivot", new PointFEvaluator(), Arrays.copyOf(pointFArr, pointFArr.length));
                }
                if (propertyValuesHolderOfObject != null) {
                    arrayList.add(propertyValuesHolderOfObject);
                }
            }
            obj2 = config.get("transform");
            linkedHashSet = this.f4955g;
            p0Var = this.f4954f;
            if (obj2 != null) {
                JSONArray jSONArray5 = config.getJSONArray("transform");
                kotlin.jvm.internal.i.e(jSONArray5, "keyframes.getJSONArray(TRANSFORM)");
                mapG = aVar.g(view, jSONArray5);
                iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1330375197")) {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = this;
                    objArr2[c10] = mapG;
                    propertyValuesHolderArr2 = (PropertyValuesHolder[]) iSurgeon6.surgeon$dispatch("-1330375197", objArr2);
                } else {
                    propertyValuesHolderArr = new PropertyValuesHolder[mapG.size()];
                    it = mapG.entrySet().iterator();
                    i20 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        size = next.getValue().size();
                        Iterator<Map.Entry<String, ArrayList<Float>>> it4 = it;
                        keyframeArr6 = new Keyframe[size];
                        propertyValuesHolderArr3 = propertyValuesHolderArr;
                        key = next.getKey();
                        linkedHashSet.add(key);
                        i21 = i20;
                        if (size == 1) {
                            this.f4956h = false;
                            Float f10 = next.getValue().get(0);
                            kotlin.jvm.internal.i.e(f10, "it.value[0]");
                            fFloatValue2 = f10.floatValue();
                            switch (key.hashCode()) {
                                case -1249320806:
                                    if (key.equals("rotationX")) {
                                        p0Var.f(fFloatValue2);
                                    }
                                    break;
                                case -1249320805:
                                    if (key.equals("rotationY")) {
                                        p0Var.g(fFloatValue2);
                                    }
                                    break;
                                case -1225497657:
                                    if (key.equals("translationX")) {
                                        p0Var.j(fFloatValue2);
                                    }
                                    break;
                                case -1225497656:
                                    if (key.equals("translationY")) {
                                        p0Var.k(fFloatValue2);
                                    }
                                    break;
                                case -908189618:
                                    if (key.equals("scaleX")) {
                                        p0Var.h(fFloatValue2);
                                    }
                                    break;
                                case -908189617:
                                    if (key.equals("scaleY")) {
                                        p0Var.i(fFloatValue2);
                                    }
                                    break;
                                case -40300674:
                                    if (key.equals("rotation")) {
                                        p0Var.e(fFloatValue2);
                                    }
                                    break;
                            }
                            str3 = str;
                        } else {
                            it2 = next.getValue().iterator();
                            i22 = 0;
                            while (it2.hasNext()) {
                                next2 = it2.next();
                                i23 = i22 + 1;
                                if (i22 >= 0) {
                                    kotlin.collections.r.l();
                                    throw null;
                                }
                                Iterator it5 = it2;
                                float fFloatValue4 = ((Number) next2).floatValue();
                                Map.Entry<String, ArrayList<Float>> entry = next;
                                fArr = this.f4952d;
                                String str4 = str;
                                if (fArr.length > i22) {
                                    fFloatValue = fArr[i22].floatValue();
                                } else {
                                    fFloatValue = 1.0f;
                                }
                                keyframeArr6[i22] = Keyframe.ofFloat(fFloatValue, fFloatValue4);
                                next = entry;
                                i22 = i23;
                                it2 = it5;
                                str = str4;
                            }
                            str3 = str;
                            propertyValuesHolderArr3[i21] = PropertyValuesHolder.ofKeyframe(next.getKey(), (Keyframe[]) Arrays.copyOf(keyframeArr6, size));
                        }
                        i20 = i21 + 1;
                        it = it4;
                        propertyValuesHolderArr = propertyValuesHolderArr3;
                        str = str3;
                    }
                    propertyValuesHolderArr2 = propertyValuesHolderArr;
                }
                str2 = str;
                for (PropertyValuesHolder propertyValuesHolder : propertyValuesHolderArr2) {
                    if (propertyValuesHolder == null) {
                        arrayList.add(propertyValuesHolder);
                    }
                }
            } else {
                str2 = "null cannot be cast to non-null type kotlin.Array<T>";
            }
            if (config.get("perspective") != null) {
                JSONArray jSONArray6 = config.getJSONArray("perspective");
                kotlin.jvm.internal.i.e(jSONArray6, "keyframes.getJSONArray(PERSPECTIVE)");
                numArrB = o0.b(jSONArray6);
                if (numArrB.length == 1) {
                    this.f4956h = false;
                    p0Var.d(numArrB[0].intValue());
                } else {
                    iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1250889820")) {
                        propertyValuesHolderOfKeyframe5 = (PropertyValuesHolder) iSurgeon5.surgeon$dispatch("-1250889820", new Object[]{this, numArrB});
                    } else {
                        int length6 = numArrB.length;
                        keyframeArr5 = new Keyframe[length6];
                        length5 = numArrB.length;
                        i18 = 0;
                        i19 = 0;
                        while (i18 < length5) {
                            keyframeArr5[i19] = Keyframe.ofInt(this.f4952d[i19].floatValue(), numArrB[i18].intValue());
                            i18++;
                            length5 = length5;
                            i19++;
                            numArrB = numArrB;
                        }
                        propertyValuesHolderOfKeyframe5 = PropertyValuesHolder.ofKeyframe("perspective", (Keyframe[]) Arrays.copyOf(keyframeArr5, length6));
                        kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe5, "ofKeyframe(PERSPECTIVE, *keyframes)");
                    }
                    arrayList.add(propertyValuesHolderOfKeyframe5);
                }
            }
            if (config.get("opacity") != null) {
                JSONArray jSONArray7 = config.getJSONArray("opacity");
                kotlin.jvm.internal.i.e(jSONArray7, "keyframes.getJSONArray(OPACITY)");
                fArrA = o0.a(jSONArray7);
                linkedHashSet.add("alpha");
                if (fArrA.length == 1) {
                    this.f4956h = false;
                    p0Var.a(fArrA[0].floatValue());
                } else {
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-719422684")) {
                        propertyValuesHolderOfKeyframe4 = (PropertyValuesHolder) iSurgeon4.surgeon$dispatch("-719422684", new Object[]{this, fArrA});
                    } else {
                        int length7 = fArrA.length;
                        keyframeArr4 = new Keyframe[length7];
                        length4 = fArrA.length;
                        i16 = 0;
                        i17 = 0;
                        while (i16 < length4) {
                            keyframeArr4[i17] = Keyframe.ofFloat(this.f4952d[i17].floatValue(), fArrA[i16].floatValue());
                            i16++;
                            length4 = length4;
                            i17++;
                            fArrA = fArrA;
                        }
                        propertyValuesHolderOfKeyframe4 = PropertyValuesHolder.ofKeyframe("alpha", (Keyframe[]) Arrays.copyOf(keyframeArr4, length7));
                        kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe4, "ofKeyframe(ALPHA, *keyframes)");
                    }
                    arrayList.add(propertyValuesHolderOfKeyframe4);
                }
            }
            if (config.get("backgroundColor") != null) {
                JSONArray jSONArray8 = config.getJSONArray("backgroundColor");
                kotlin.jvm.internal.i.e(jSONArray8, "keyframes.getJSONArray(BACKGROUND_COLOR)");
                strArrC = o0.c(jSONArray8);
                linkedHashSet.add("backgroundColor");
                if (strArrC.length == 1) {
                    this.f4956h = false;
                    p0Var.b(((Integer) j0.a(strArrC[0])).intValue());
                } else {
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-2100708752")) {
                        propertyValuesHolderOfKeyframe3 = (PropertyValuesHolder) iSurgeon3.surgeon$dispatch("-2100708752", new Object[]{this, strArrC});
                    } else {
                        int length8 = strArrC.length;
                        keyframeArr3 = new Keyframe[length8];
                        i14 = 0;
                        i15 = 0;
                        for (length3 = strArrC.length; i14 < length3; length3 = length3) {
                            keyframeArr3[i15] = Keyframe.ofInt(this.f4952d[i15].floatValue(), ((Integer) j0.a(strArrC[i14])).intValue());
                            i14++;
                            i15++;
                            strArrC = strArrC;
                        }
                        propertyValuesHolderOfKeyframe3 = PropertyValuesHolder.ofKeyframe("backgroundColor", (Keyframe[]) Arrays.copyOf(keyframeArr3, length8));
                        kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe3, "ofKeyframe(\"backgroundColor\", *keyframes)");
                    }
                    arrayList.add(propertyValuesHolderOfKeyframe3);
                }
            }
            if (config.get("width") != null && view != null) {
                JSONArray jSONArray9 = config.getJSONArray("width");
                kotlin.jvm.internal.i.e(jSONArray9, "keyframes.getJSONArray(WIDTH)");
                fArrH = aVar.h(jSONArray9, measuredWidth);
                if (fArrH != null) {
                    linkedHashSet.add("width");
                    if (fArrH.length == 1) {
                        this.f4956h = false;
                        p0Var.l((int) fArrH[0]);
                    } else {
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1338318277")) {
                            propertyValuesHolderOfKeyframe2 = (PropertyValuesHolder) iSurgeon2.surgeon$dispatch("1338318277", new Object[]{this, fArrH});
                        } else {
                            int length9 = fArrH.length;
                            keyframeArr2 = new Keyframe[length9];
                            i12 = 0;
                            i13 = 0;
                            for (length2 = fArrH.length; i12 < length2; length2 = length2) {
                                float[] fArr3 = fArrH;
                                keyframeArr2[i13] = Keyframe.ofInt(this.f4952d[i13].floatValue(), (int) fArr3[i12]);
                                i12++;
                                fArrH = fArr3;
                                i13++;
                            }
                            propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe("width", (Keyframe[]) Arrays.copyOf(keyframeArr2, length9));
                            kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe2, "ofKeyframe(WIDTH, *keyframes)");
                        }
                        arrayList.add(propertyValuesHolderOfKeyframe2);
                    }
                }
            }
            if (config.get("height") != null && view != null) {
                JSONArray jSONArray10 = config.getJSONArray("height");
                kotlin.jvm.internal.i.e(jSONArray10, "keyframes.getJSONArray(HEIGHT)");
                fArrB = aVar.b(jSONArray10, measuredHeight);
                if (fArrB != null) {
                    linkedHashSet.add("height");
                    if (fArrB.length == 1) {
                        this.f4956h = false;
                        p0Var.c((int) fArrB[0]);
                    } else {
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-488358250")) {
                            propertyValuesHolderOfKeyframe = (PropertyValuesHolder) iSurgeon.surgeon$dispatch("-488358250", new Object[]{this, fArrB});
                        } else {
                            int length10 = fArrB.length;
                            keyframeArr = new Keyframe[length10];
                            length = fArrB.length;
                            i10 = 0;
                            i11 = 0;
                            while (i10 < length) {
                                keyframeArr[i11] = Keyframe.ofInt(this.f4952d[i11].floatValue(), (int) fArrB[i10]);
                                i10++;
                                i11++;
                            }
                            propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("height", (Keyframe[]) Arrays.copyOf(keyframeArr, length10));
                            kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe, "ofKeyframe(HEIGHT, *keyframes)");
                        }
                        arrayList.add(propertyValuesHolderOfKeyframe);
                    }
                }
            }
            if (!this.f4956h) {
                this.f4951c.a(AHEAnimationStatus.END, this);
                return;
            }
            p0Var2 = new p0(view);
            array = arrayList.toArray(new PropertyValuesHolder[0]);
            if (array != null) {
                throw new NullPointerException(str2);
            }
            PropertyValuesHolder[] propertyValuesHolderArr4 = (PropertyValuesHolder[]) array;
            objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(p0Var2, (PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr4, propertyValuesHolderArr4.length));
            this.f4953e = objectAnimatorOfPropertyValuesHolder;
            if (objectAnimatorOfPropertyValuesHolder == null) {
                return;
            }
            objectAnimatorOfPropertyValuesHolder.setDuration(animOption.duration);
            objectAnimatorOfPropertyValuesHolder.setStartDelay(animOption.delay);
            n0.a aVar2 = n0.f5003a;
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(aVar2.c(animOption.iterations));
            objectAnimatorOfPropertyValuesHolder.setRepeatMode(aVar2.d(animOption.direction));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(aVar2.b(animOption.easing));
            objectAnimatorOfPropertyValuesHolder.addListener(this.f4957i);
            objectAnimatorOfPropertyValuesHolder.start();
        }
        measuredWidth = 0;
        measuredHeight = 0;
        arrayList = new ArrayList();
        obj = config.get("transformOrigin");
        aVar = x0.f5031a;
        str = "null cannot be cast to non-null type kotlin.Array<T>";
        if (obj != null) {
            c10 = 1;
        } else {
            c10 = 1;
        }
        obj2 = config.get("transform");
        linkedHashSet = this.f4955g;
        p0Var = this.f4954f;
        if (obj2 != null) {
            JSONArray jSONArray11 = config.getJSONArray("transform");
            kotlin.jvm.internal.i.e(jSONArray11, "keyframes.getJSONArray(TRANSFORM)");
            mapG = aVar.g(view, jSONArray11);
            iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1330375197")) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this;
                objArr3[c10] = mapG;
                propertyValuesHolderArr2 = (PropertyValuesHolder[]) iSurgeon6.surgeon$dispatch("-1330375197", objArr3);
            } else {
                propertyValuesHolderArr = new PropertyValuesHolder[mapG.size()];
                it = mapG.entrySet().iterator();
                i20 = 0;
                while (it.hasNext()) {
                    next = it.next();
                    size = next.getValue().size();
                    Iterator<Map.Entry<String, ArrayList<Float>>> it6 = it;
                    keyframeArr6 = new Keyframe[size];
                    propertyValuesHolderArr3 = propertyValuesHolderArr;
                    key = next.getKey();
                    linkedHashSet.add(key);
                    i21 = i20;
                    if (size == 1) {
                        this.f4956h = false;
                        Float f11 = next.getValue().get(0);
                        kotlin.jvm.internal.i.e(f11, "it.value[0]");
                        fFloatValue2 = f11.floatValue();
                        switch (key.hashCode()) {
                            case -1249320806:
                                if (key.equals("rotationX")) {
                                    p0Var.f(fFloatValue2);
                                }
                                break;
                            case -1249320805:
                                if (key.equals("rotationY")) {
                                    p0Var.g(fFloatValue2);
                                }
                                break;
                            case -1225497657:
                                if (key.equals("translationX")) {
                                    p0Var.j(fFloatValue2);
                                }
                                break;
                            case -1225497656:
                                if (key.equals("translationY")) {
                                    p0Var.k(fFloatValue2);
                                }
                                break;
                            case -908189618:
                                if (key.equals("scaleX")) {
                                    p0Var.h(fFloatValue2);
                                }
                                break;
                            case -908189617:
                                if (key.equals("scaleY")) {
                                    p0Var.i(fFloatValue2);
                                }
                                break;
                            case -40300674:
                                if (key.equals("rotation")) {
                                    p0Var.e(fFloatValue2);
                                }
                                break;
                        }
                        str3 = str;
                    } else {
                        it2 = next.getValue().iterator();
                        i22 = 0;
                        while (it2.hasNext()) {
                            next2 = it2.next();
                            i23 = i22 + 1;
                            if (i22 >= 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            Iterator it7 = it2;
                            float fFloatValue5 = ((Number) next2).floatValue();
                            Map.Entry<String, ArrayList<Float>> entry2 = next;
                            fArr = this.f4952d;
                            String str5 = str;
                            if (fArr.length > i22) {
                                fFloatValue = fArr[i22].floatValue();
                            } else {
                                fFloatValue = 1.0f;
                            }
                            keyframeArr6[i22] = Keyframe.ofFloat(fFloatValue, fFloatValue5);
                            next = entry2;
                            i22 = i23;
                            it2 = it7;
                            str = str5;
                        }
                        str3 = str;
                        propertyValuesHolderArr3[i21] = PropertyValuesHolder.ofKeyframe(next.getKey(), (Keyframe[]) Arrays.copyOf(keyframeArr6, size));
                    }
                    i20 = i21 + 1;
                    it = it6;
                    propertyValuesHolderArr = propertyValuesHolderArr3;
                    str = str3;
                }
                propertyValuesHolderArr2 = propertyValuesHolderArr;
            }
            str2 = str;
            while (i24 < r3) {
                if (propertyValuesHolder == null) {
                    arrayList.add(propertyValuesHolder);
                }
            }
        } else {
            str2 = "null cannot be cast to non-null type kotlin.Array<T>";
        }
        if (config.get("perspective") != null) {
            JSONArray jSONArray12 = config.getJSONArray("perspective");
            kotlin.jvm.internal.i.e(jSONArray12, "keyframes.getJSONArray(PERSPECTIVE)");
            numArrB = o0.b(jSONArray12);
            if (numArrB.length == 1) {
                this.f4956h = false;
                p0Var.d(numArrB[0].intValue());
            } else {
                iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1250889820")) {
                    propertyValuesHolderOfKeyframe5 = (PropertyValuesHolder) iSurgeon5.surgeon$dispatch("-1250889820", new Object[]{this, numArrB});
                } else {
                    int length11 = numArrB.length;
                    keyframeArr5 = new Keyframe[length11];
                    length5 = numArrB.length;
                    i18 = 0;
                    i19 = 0;
                    while (i18 < length5) {
                        keyframeArr5[i19] = Keyframe.ofInt(this.f4952d[i19].floatValue(), numArrB[i18].intValue());
                        i18++;
                        length5 = length5;
                        i19++;
                        numArrB = numArrB;
                    }
                    propertyValuesHolderOfKeyframe5 = PropertyValuesHolder.ofKeyframe("perspective", (Keyframe[]) Arrays.copyOf(keyframeArr5, length11));
                    kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe5, "ofKeyframe(PERSPECTIVE, *keyframes)");
                }
                arrayList.add(propertyValuesHolderOfKeyframe5);
            }
        }
        if (config.get("opacity") != null) {
            JSONArray jSONArray13 = config.getJSONArray("opacity");
            kotlin.jvm.internal.i.e(jSONArray13, "keyframes.getJSONArray(OPACITY)");
            fArrA = o0.a(jSONArray13);
            linkedHashSet.add("alpha");
            if (fArrA.length == 1) {
                this.f4956h = false;
                p0Var.a(fArrA[0].floatValue());
            } else {
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-719422684")) {
                    propertyValuesHolderOfKeyframe4 = (PropertyValuesHolder) iSurgeon4.surgeon$dispatch("-719422684", new Object[]{this, fArrA});
                } else {
                    int length12 = fArrA.length;
                    keyframeArr4 = new Keyframe[length12];
                    length4 = fArrA.length;
                    i16 = 0;
                    i17 = 0;
                    while (i16 < length4) {
                        keyframeArr4[i17] = Keyframe.ofFloat(this.f4952d[i17].floatValue(), fArrA[i16].floatValue());
                        i16++;
                        length4 = length4;
                        i17++;
                        fArrA = fArrA;
                    }
                    propertyValuesHolderOfKeyframe4 = PropertyValuesHolder.ofKeyframe("alpha", (Keyframe[]) Arrays.copyOf(keyframeArr4, length12));
                    kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe4, "ofKeyframe(ALPHA, *keyframes)");
                }
                arrayList.add(propertyValuesHolderOfKeyframe4);
            }
        }
        if (config.get("backgroundColor") != null) {
            JSONArray jSONArray14 = config.getJSONArray("backgroundColor");
            kotlin.jvm.internal.i.e(jSONArray14, "keyframes.getJSONArray(BACKGROUND_COLOR)");
            strArrC = o0.c(jSONArray14);
            linkedHashSet.add("backgroundColor");
            if (strArrC.length == 1) {
                this.f4956h = false;
                p0Var.b(((Integer) j0.a(strArrC[0])).intValue());
            } else {
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2100708752")) {
                    propertyValuesHolderOfKeyframe3 = (PropertyValuesHolder) iSurgeon3.surgeon$dispatch("-2100708752", new Object[]{this, strArrC});
                } else {
                    int length13 = strArrC.length;
                    keyframeArr3 = new Keyframe[length13];
                    i14 = 0;
                    i15 = 0;
                    while (i14 < length3) {
                        keyframeArr3[i15] = Keyframe.ofInt(this.f4952d[i15].floatValue(), ((Integer) j0.a(strArrC[i14])).intValue());
                        i14++;
                        i15++;
                        strArrC = strArrC;
                    }
                    propertyValuesHolderOfKeyframe3 = PropertyValuesHolder.ofKeyframe("backgroundColor", (Keyframe[]) Arrays.copyOf(keyframeArr3, length13));
                    kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe3, "ofKeyframe(\"backgroundColor\", *keyframes)");
                }
                arrayList.add(propertyValuesHolderOfKeyframe3);
            }
        }
        if (config.get("width") != null) {
            JSONArray jSONArray15 = config.getJSONArray("width");
            kotlin.jvm.internal.i.e(jSONArray15, "keyframes.getJSONArray(WIDTH)");
            fArrH = aVar.h(jSONArray15, measuredWidth);
            if (fArrH != null) {
                linkedHashSet.add("width");
                if (fArrH.length == 1) {
                    this.f4956h = false;
                    p0Var.l((int) fArrH[0]);
                } else {
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1338318277")) {
                        propertyValuesHolderOfKeyframe2 = (PropertyValuesHolder) iSurgeon2.surgeon$dispatch("1338318277", new Object[]{this, fArrH});
                    } else {
                        int length14 = fArrH.length;
                        keyframeArr2 = new Keyframe[length14];
                        i12 = 0;
                        i13 = 0;
                        while (i12 < length2) {
                            float[] fArr4 = fArrH;
                            keyframeArr2[i13] = Keyframe.ofInt(this.f4952d[i13].floatValue(), (int) fArr4[i12]);
                            i12++;
                            fArrH = fArr4;
                            i13++;
                        }
                        propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe("width", (Keyframe[]) Arrays.copyOf(keyframeArr2, length14));
                        kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe2, "ofKeyframe(WIDTH, *keyframes)");
                    }
                    arrayList.add(propertyValuesHolderOfKeyframe2);
                }
            }
        }
        if (config.get("height") != null) {
            JSONArray jSONArray16 = config.getJSONArray("height");
            kotlin.jvm.internal.i.e(jSONArray16, "keyframes.getJSONArray(HEIGHT)");
            fArrB = aVar.b(jSONArray16, measuredHeight);
            if (fArrB != null) {
                linkedHashSet.add("height");
                if (fArrB.length == 1) {
                    this.f4956h = false;
                    p0Var.c((int) fArrB[0]);
                } else {
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-488358250")) {
                        propertyValuesHolderOfKeyframe = (PropertyValuesHolder) iSurgeon.surgeon$dispatch("-488358250", new Object[]{this, fArrB});
                    } else {
                        int length15 = fArrB.length;
                        keyframeArr = new Keyframe[length15];
                        length = fArrB.length;
                        i10 = 0;
                        i11 = 0;
                        while (i10 < length) {
                            keyframeArr[i11] = Keyframe.ofInt(this.f4952d[i11].floatValue(), (int) fArrB[i10]);
                            i10++;
                            i11++;
                        }
                        propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("height", (Keyframe[]) Arrays.copyOf(keyframeArr, length15));
                        kotlin.jvm.internal.i.e(propertyValuesHolderOfKeyframe, "ofKeyframe(HEIGHT, *keyframes)");
                    }
                    arrayList.add(propertyValuesHolderOfKeyframe);
                }
            }
        }
        if (!this.f4956h) {
            this.f4951c.a(AHEAnimationStatus.END, this);
            return;
        }
        p0Var2 = new p0(view);
        array = arrayList.toArray(new PropertyValuesHolder[0]);
        if (array != null) {
            throw new NullPointerException(str2);
        }
        PropertyValuesHolder[] propertyValuesHolderArr5 = (PropertyValuesHolder[]) array;
        objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(p0Var2, (PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr5, propertyValuesHolderArr5.length));
        this.f4953e = objectAnimatorOfPropertyValuesHolder;
        if (objectAnimatorOfPropertyValuesHolder == null) {
            return;
        }
        objectAnimatorOfPropertyValuesHolder.setDuration(animOption.duration);
        objectAnimatorOfPropertyValuesHolder.setStartDelay(animOption.delay);
        n0.a aVar3 = n0.f5003a;
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(aVar3.c(animOption.iterations));
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(aVar3.d(animOption.direction));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(aVar3.b(animOption.easing));
        objectAnimatorOfPropertyValuesHolder.addListener(this.f4957i);
        objectAnimatorOfPropertyValuesHolder.start();
    }
}
