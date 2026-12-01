package fg;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f13347a = new b();

    @NotNull
    public final r.b a(@NotNull Rect rect, @NotNull r rVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107715102")) {
            return (r.b) iSurgeon.surgeon$dispatch("2107715102", new Object[]{this, rect, rVar});
        }
        i.f(rect, "targetPos");
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1031212686")) {
            iSurgeon2.surgeon$dispatch("-1031212686", new Object[]{this, bVar, 2131364379});
        } else {
            bVar.e(7, 7);
            bVar.e(6, 6);
            bVar.e(3, 3);
            bVar.e(4, 4);
        }
        ConstraintAttribute.AttributeType attributeType = ConstraintAttribute.AttributeType.FLOAT_TYPE;
        ConstraintAttribute constraintAttribute = new ConstraintAttribute("RoundPercent", attributeType, Float.valueOf(1.0E-6f));
        HashMap<String, ConstraintAttribute> map = bVar.i(2131364379).f1542f;
        i.e(map, "startSet.getConstraint(R…en_v3).mCustomConstraints");
        map.put("RoundPercent", constraintAttribute);
        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
        bVar2.e(7, 7);
        bVar2.e(6, 6);
        bVar2.e(3, 3);
        bVar2.m(rect.top);
        int iHeight = rect.height();
        bVar2.h(2131364379).f1540d.f1548c = iHeight;
        bVar2.h(2131364379).f1540d.f1550d = iHeight;
        ConstraintAttribute constraintAttribute2 = new ConstraintAttribute("RoundPercent", attributeType, Float.valueOf(1.0f));
        HashMap<String, ConstraintAttribute> map2 = bVar2.i(2131364379).f1542f;
        i.e(map2, "endSet.getConstraint(R.i…en_v3).mCustomConstraints");
        map2.put("RoundPercent", constraintAttribute2);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        r.b bVar3 = new r.b(ViewCompat.e.a(), rVar, ViewCompat.e.a(), ViewCompat.e.a());
        int i10 = bVar3.f1096d;
        int i11 = bVar3.f1095c;
        rVar.f1080h.put(i10, bVar);
        rVar.f1080h.put(i11, bVar2);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "631558288")) {
            iSurgeon3.surgeon$dispatch("631558288", new Object[]{f13347a, bVar3});
            return bVar3;
        }
        try {
            Field declaredField = r.b.class.getDeclaredField("mKeyFramesList");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(bVar3);
            Boolean boolValueOf = null;
            ArrayList arrayList = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            androidx.constraintlayout.motion.widget.i iVar = new androidx.constraintlayout.motion.widget.i(aEApp, aEApp.getResources().getXml(2132082703));
            if (arrayList != null) {
                boolValueOf = Boolean.valueOf(arrayList.add(iVar));
            }
            obj = Result.constructor-impl(boolValueOf);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            l.b("AESplash.HomeFloorCircleAnimCreator", "createAlphaKeyFrame mKeyFramesList error ", th3, new Object[0]);
        }
        return bVar3;
    }
}
