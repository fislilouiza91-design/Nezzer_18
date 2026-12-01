package com.alibaba.aliexpress.masonry.touchtrace;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import ke.f;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f7852i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f7853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f7854b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f7855c = new int[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7860h;

    public a(HashSet hashSet) {
        this.f7853a = hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x019c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0279  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(Context context, View view, FragmentManager fragmentManager, f fVar, String str, MotionEvent motionEvent) {
        String str2;
        String strB;
        int i10;
        String strB2;
        String strEncode;
        if (f7852i && this.f7853a.contains(str)) {
            int iIdentityHashCode = System.identityHashCode(view);
            int actionMasked = motionEvent.getActionMasked();
            int i11 = 0;
            int i12 = 0;
            String page = null;
            int i13 = 1;
            String str3 = "TouchTrace";
            if (actionMasked == 0) {
                this.f7856d = 0;
                this.f7857e = null;
                this.f7858f = null;
                this.f7859g = 0;
                this.f7860h = 0;
                int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                b bVar = this.f7854b;
                bVar.f7861a = scaledTouchSlop;
                bVar.f7865e = 0;
                bVar.f7872l = false;
                bVar.f7870j = 0.0f;
                bVar.f7871k = 0;
                bVar.f7873m = 0;
                bVar.f7866f = motionEvent.getEventTime();
                bVar.f7867g = System.currentTimeMillis() - (SystemClock.uptimeMillis() - motionEvent.getEventTime());
                bVar.f7868h = motionEvent.getX();
                float y10 = motionEvent.getY();
                bVar.f7869i = y10;
                bVar.a(bVar.f7868h, y10, motionEvent.getEventTime());
                this.f7856d = iIdentityHashCode;
                float x10 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (fragmentManager != null) {
                    String strB3 = b(fragmentManager, view, x10, y11);
                    if (!TextUtils.isEmpty(strB3)) {
                        page = strB3;
                    } else if (fVar != null && fVar.needTrack()) {
                        page = fVar.getPage();
                    }
                } else if (fVar != null) {
                    page = fVar.getPage();
                }
                this.f7857e = page;
                this.f7858f = str;
                this.f7859g = view.getWidth();
                this.f7860h = view.getHeight();
                StringBuilder sbD = com.aliexpress.framework.pojo.b.d(iIdentityHashCode, "onDown activity=", str, " win=", " decor=");
                sbD.append(this.f7859g);
                sbD.append("x");
                sbD.append(this.f7860h);
                sbD.append(" resolvedPage=");
                String str4 = this.f7857e;
                if (str4 == null) {
                    str4 = "<null，上报时走兜底 Page_RtaTouchAction>";
                }
                sbD.append(str4);
                sbD.append(" fragmentCount=");
                sbD.append(fragmentManager == null ? "<无FragmentManager>" : String.valueOf(fragmentManager.f2474c.f().size()));
                sbD.append(" activityIsSpmPageTrack=");
                sbD.append(fVar != null);
                k.a.b("TouchTrace", sbD.toString());
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i14 = this.f7856d;
                    if (i14 == 0 || i14 != iIdentityHashCode) {
                        return;
                    }
                    b bVar2 = this.f7854b;
                    if (bVar2.f7872l) {
                        return;
                    }
                    if (motionEvent.getPointerCount() > 1) {
                        bVar2.f7872l = true;
                        return;
                    }
                    int historySize = motionEvent.getHistorySize();
                    for (int i15 = 0; i15 < historySize; i15++) {
                        bVar2.a(motionEvent.getHistoricalX(i15), motionEvent.getHistoricalY(i15), motionEvent.getHistoricalEventTime(i15));
                    }
                    bVar2.a(motionEvent.getX(), motionEvent.getY(), motionEvent.getEventTime());
                    return;
                }
                if (actionMasked == 3) {
                    this.f7854b.f7872l = true;
                    this.f7856d = 0;
                    this.f7857e = null;
                    this.f7858f = null;
                    this.f7859g = 0;
                    this.f7860h = 0;
                    return;
                }
                if (actionMasked != 5) {
                    return;
                }
                this.f7854b.f7872l = true;
                this.f7856d = 0;
                this.f7857e = null;
                this.f7858f = null;
                this.f7859g = 0;
                this.f7860h = 0;
                return;
            }
            int i16 = this.f7856d;
            if (i16 == 0 || i16 != iIdentityHashCode) {
                return;
            }
            b bVar3 = this.f7854b;
            if (bVar3.f7872l) {
                str2 = null;
            } else {
                bVar3.f7872l = true;
                bVar3.a(motionEvent.getX(), motionEvent.getY(), motionEvent.getEventTime());
                bVar3.f7871k = (int) (motionEvent.getEventTime() - bVar3.f7866f);
                float f10 = bVar3.f7870j;
                float f11 = bVar3.f7861a;
                str2 = f10 <= f11 * f11 ? "clk" : "swp";
            }
            String str5 = this.f7857e;
            String str6 = this.f7858f;
            int i17 = this.f7859g;
            int i18 = this.f7860h;
            this.f7856d = 0;
            this.f7857e = null;
            this.f7858f = null;
            this.f7859g = 0;
            this.f7860h = 0;
            if (str2 == null) {
                k.a.b("TouchTrace", "onUp DROP act=null (多指/取消/未开始采集)");
                return;
            }
            String str7 = TextUtils.isEmpty(str5) ? "Page_RtaTouchAction" : str5;
            int i19 = bVar3.f7865e;
            String str8 = CodeInputView.EMPTY_TEXT;
            try {
                if (i19 <= 0) {
                    strB = CodeInputView.EMPTY_TEXT;
                } else {
                    if (!"clk".equals(str2)) {
                        int i20 = bVar3.f7865e;
                        if (i20 <= 10) {
                            int[] iArr = new int[i20];
                            while (true) {
                                i10 = bVar3.f7865e;
                                if (i11 >= i10) {
                                    break;
                                }
                                iArr[i11] = i11;
                                i11++;
                            }
                            strB2 = bVar3.b(iArr, i10);
                        } else {
                            int[] iArr2 = new int[10];
                            while (i12 < 10) {
                                iArr2[i12] = (int) ((((long) i12) * ((long) (bVar3.f7865e - i13))) / 9);
                                i12++;
                                str3 = str3;
                                i13 = 1;
                            }
                            str3 = str3;
                            strB = bVar3.b(iArr2, 10);
                        }
                        int i21 = bVar3.f7871k;
                        long j10 = bVar3.f7867g;
                        int i22 = bVar3.f7873m;
                        HashMap map = new HashMap(16);
                        map.put("act", str2);
                        map.put(AHESnapshotModel.KEY_W, String.valueOf(i17));
                        map.put(AHESnapshotModel.KEY_H, String.valueOf(i18));
                        map.put("dur", String.valueOf(i21));
                        map.put("ts", String.valueOf(j10));
                        strEncode = URLEncoder.encode(strB, "UTF-8");
                        map.put("pts", strEncode);
                        if (str6 != null) {
                            str8 = str6;
                        }
                        map.put("_platformPageName", str8);
                        map.put("_dropPtsNum", String.valueOf(i22));
                        i.F(str7, "RtaTouchAction", map);
                        StringBuilder sb2 = new StringBuilder("2101 arg1=RtaTouchAction, page=");
                        sb2.append(str7);
                        sb2.append(", resolved=");
                        sb2.append(!TextUtils.isEmpty(str5));
                        sb2.append(", _platformPageName=");
                        sb2.append(str6);
                        sb2.append(", act=");
                        sb2.append(str2);
                        sb2.append(", w=");
                        sb2.append(i17);
                        sb2.append(", h=");
                        sb2.append(i18);
                        sb2.append(", dur=");
                        sb2.append(i21);
                        sb2.append(", ts=");
                        sb2.append(j10);
                        sb2.append(", _dropPtsNum=");
                        sb2.append(i22);
                        sb2.append(", pts=");
                        sb2.append(strB);
                        k.a.b(str3, sb2.toString());
                    }
                    strB2 = bVar3.b(new int[]{0, bVar3.f7865e - 1}, 2);
                    strB = strB2;
                }
                strEncode = URLEncoder.encode(strB, "UTF-8");
            } catch (Throwable th2) {
                k.a.c(str3, "encode failed", th2);
                strEncode = "encode_failed";
            }
            int i23 = bVar3.f7871k;
            long j11 = bVar3.f7867g;
            int i24 = bVar3.f7873m;
            HashMap map2 = new HashMap(16);
            map2.put("act", str2);
            map2.put(AHESnapshotModel.KEY_W, String.valueOf(i17));
            map2.put(AHESnapshotModel.KEY_H, String.valueOf(i18));
            map2.put("dur", String.valueOf(i23));
            map2.put("ts", String.valueOf(j11));
            map2.put("pts", strEncode);
            if (str6 != null) {
                str8 = str6;
            }
            map2.put("_platformPageName", str8);
            map2.put("_dropPtsNum", String.valueOf(i24));
            i.F(str7, "RtaTouchAction", map2);
            StringBuilder sb3 = new StringBuilder("2101 arg1=RtaTouchAction, page=");
            sb3.append(str7);
            sb3.append(", resolved=");
            sb3.append(!TextUtils.isEmpty(str5));
            sb3.append(", _platformPageName=");
            sb3.append(str6);
            sb3.append(", act=");
            sb3.append(str2);
            sb3.append(", w=");
            sb3.append(i17);
            sb3.append(", h=");
            sb3.append(i18);
            sb3.append(", dur=");
            sb3.append(i23);
            sb3.append(", ts=");
            sb3.append(j11);
            sb3.append(", _dropPtsNum=");
            sb3.append(i24);
            sb3.append(", pts=");
            sb3.append(strB);
            k.a.b(str3, sb3.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String b(FragmentManager fragmentManager, View view, float f10, float f11) {
        View view2;
        List<Fragment> listF = fragmentManager.f2474c.f();
        for (int size = listF.size() - 1; size >= 0; size--) {
            Fragment fragment = listF.get(size);
            if (fragment != 0 && fragment.isAdded() && (view2 = fragment.getView()) != null && view2.getVisibility() == 0 && view2.getRootView() == view) {
                int[] iArr = this.f7855c;
                view2.getLocationInWindow(iArr);
                int i10 = iArr[0];
                if (f10 >= i10 && f10 < view2.getWidth() + i10) {
                    int i11 = iArr[1];
                    if (f11 >= i11 && f11 < view2.getHeight() + i11) {
                        String strB = b(fragment.getChildFragmentManager(), view, f10, f11);
                        if (!TextUtils.isEmpty(strB)) {
                            return strB;
                        }
                        if (fragment instanceof f) {
                            f fVar = (f) fragment;
                            if (fVar.needTrack()) {
                                return fVar.getPage();
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return null;
    }
}
