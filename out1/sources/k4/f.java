package k4;

import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import rh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements sh.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f14364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f14365b;

        public a(View view, Object obj) {
            this.f14364a = view;
            this.f14365b = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f14364a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1326450493")) {
                iSurgeon.surgeon$dispatch("1326450493", new Object[]{this});
                return;
            }
            try {
                AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
                if (aHEWidgetNode == null) {
                    return;
                }
                int iIntValue = Double.valueOf(CodeInputView.EMPTY_TEXT + this.f14365b).intValue();
                aHEWidgetNode.setMeasuredDimension(iIntValue, aHEWidgetNode.getMeasuredHeight());
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    return;
                }
                layoutParams.width = iIntValue;
                view.setLayoutParams(layoutParams);
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f14366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f14367b;

        public b(View view, Object obj) {
            this.f14366a = view;
            this.f14367b = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f14366a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-481003970")) {
                iSurgeon.surgeon$dispatch("-481003970", new Object[]{this});
                return;
            }
            try {
                AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
                if (aHEWidgetNode == null) {
                    return;
                }
                int iIntValue = Double.valueOf(CodeInputView.EMPTY_TEXT + this.f14367b).intValue();
                aHEWidgetNode.setMeasuredDimension(aHEWidgetNode.getMeasuredWidth(), iIntValue);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    return;
                }
                layoutParams.height = iIntValue;
                view.setLayoutParams(layoutParams);
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    @Override // sh.b
    public final void a(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull h.a aVar, @NonNull Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854980508")) {
            iSurgeon.surgeon$dispatch("1854980508", new Object[]{this, view, str, obj, aVar, map});
            return;
        }
        u5.f fVar = u5.f.f16403a;
        if (fVar.c()) {
            b5.a.l("开始更新" + str + " 属性，需要更新到的值为 " + obj + " 更新前的值为 " + b(view, str) + " 其对应的view为 " + view);
        }
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            if (str.equals("height")) {
                b bVar = new b(view, obj);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    bVar.run();
                    return;
                } else {
                    s5.c.m(bVar);
                    return;
                }
            }
            if (str.equals("width")) {
                a aVar2 = new a(view, obj);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    aVar2.run();
                    return;
                } else {
                    s5.c.m(aVar2);
                    return;
                }
            }
        }
        sh.b bVar2 = (sh.b) sh.f.f15827a.get(str);
        sh.b bVar3 = bVar2;
        if (bVar2 == null) {
            if (sh.f.f15830d.contains(str)) {
                sh.f.e eVar = sh.f.f15828b;
                eVar.f15842a = str;
                bVar3 = eVar;
            } else {
                bVar3 = sh.f.f15829c;
            }
        }
        bVar3.a(view, str, obj, aVar, map);
        if (fVar.c()) {
            b5.a.l("更新完成" + str + " 属性，需要更新到的值为 " + obj + " 更新后的值为 " + b(view, str) + " 其对应的view为 " + view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f7  */
    public final Object b(View view, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95843501")) {
            return iSurgeon.surgeon$dispatch("-95843501", new Object[]{this, str, view});
        }
        try {
            switch (str) {
                case "width":
                    return "width:" + view.getLayoutParams().width;
                case "height":
                    return "height: " + view.getLayoutParams().height;
                case "opacity":
                    return "opacity: " + view.getAlpha();
                case "transform.translateX":
                    return "translateX :" + view.getTranslationX();
                case "transform.translateY":
                    return "translateY: " + view.getTranslationY();
                case "transform.translate":
                    return "translateX :" + view.getTranslationX() + " translateY: " + view.getTranslationY();
                case "transform.scaleX":
                    return "scaleX: " + view.getScaleX();
                case "transform.scaleY":
                    return "scaleY: " + view.getScaleY();
                case "transform.scale":
                    return "scaleX: " + view.getScaleX() + "scaleY: " + view.getScaleY();
                case "transform.rotate":
                    return "rotate :" + view.getRotation();
                case "transform.rotateZ":
                    return "rotateZ :" + view.getRotation();
                case "transform.rotateX":
                    return "rotateX :" + view.getRotationX();
                case "transform.rotateY":
                    return "rotateY :" + view.getRotationY();
                case "background-color":
                    if (!(view.getBackground() instanceof ColorDrawable)) {
                        return "targetView.getBackground() 不是ColorDrawable";
                    }
                    return "background-color:  " + ((ColorDrawable) view.getBackground()).getColor();
                case "color":
                    if (!(view instanceof TextView)) {
                        return "targetView 不是TextView";
                    }
                    return "textColor:  " + ((TextView) view).getCurrentTextColor();
                default:
                    return android.taobao.windvane.jsbridge.api.d.b(str, " 当前属性不支持");
            }
        } catch (Exception e10) {
            n4.a.b(e10);
        }
    }
}
