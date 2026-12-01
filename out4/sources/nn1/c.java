package nn1;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.inputwindow.model.InputModel;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.MessageVO;
import i4.e;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final Context a(@NotNull AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "851595641")) {
            return (Context) iSurgeon.surgeon$dispatch("851595641", new Object[]{aHERuntimeContext});
        }
        e eVarQ = aHERuntimeContext.q();
        if (eVarQ instanceof e) {
            return eVarQ.a();
        }
        if (eVarQ != null) {
            return eVarQ;
        }
        Object parent = aHERuntimeContext.T().getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            return view.getContext();
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final MessageVO<?> b(@Nullable AHERuntimeContext aHERuntimeContext) {
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487990396")) {
            return (MessageVO) iSurgeon.surgeon$dispatch("1487990396", new Object[]{aHERuntimeContext});
        }
        Object parent = (aHERuntimeContext == null || (aHERootViewT = aHERuntimeContext.T()) == null) ? null : aHERootViewT.getParent();
        View view = parent instanceof View ? (View) parent : null;
        Object tag = view != null ? view.getTag() : null;
        if (tag instanceof MessageVO) {
            return (MessageVO) tag;
        }
        return null;
    }

    @JvmStatic
    public static final boolean c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157872931")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1157872931", new Object[]{obj})).booleanValue();
        }
        return obj == null || ((obj instanceof String) && ((CharSequence) obj).length() == 0);
    }

    @JvmStatic
    @Nullable
    public static final JSONObject d(@Nullable Object obj) {
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504611576")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1504611576", new Object[]{obj});
        }
        if (obj != null && !c(obj)) {
            if (obj instanceof JSONObject) {
                return (JSONObject) obj;
            }
            if (obj instanceof String) {
                try {
                    obj2 = Result.constructor-impl(JSON.parseObject((String) obj));
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    MessageLog.e("AHEUtils", obj + " toJSONObject error: " + th2);
                }
                return (JSONObject) (Result.isFailure-impl(obj2) ? null : obj2);
            }
            MessageLog.e("AHEUtils", obj + " toJSONObject error: type error");
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Object e(@Nullable Object obj) {
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074147429")) {
            return iSurgeon.surgeon$dispatch("2074147429", new Object[]{obj, InputModel.class});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1888170541")) {
            return iSurgeon2.surgeon$dispatch("-1888170541", new Object[]{obj, InputModel.class});
        }
        if (obj != null && !c(obj)) {
            if (obj instanceof JSONObject) {
                return JSON.parseObject(((JSONObject) obj).toString(), InputModel.class, new Feature[0]);
            }
            if (obj instanceof String) {
                try {
                    obj2 = Result.constructor-impl(JSON.parseObject((String) obj, InputModel.class, new Feature[0]));
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    MessageLog.e("AHEUtils", obj + " toJSONObject error: " + th2);
                }
                if (Result.isFailure-impl(obj2)) {
                    return null;
                }
                return obj2;
            }
            MessageLog.e("AHEUtils", obj + " toJSONObject error: type error");
        }
        return null;
    }

    @JvmStatic
    public static final void f(@Nullable MessageVO<?> messageVO, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924051083")) {
            iSurgeon.surgeon$dispatch("-924051083", new Object[]{messageVO, str, str2, str3});
            return;
        }
        i.f(str2, "errorType");
        i.f(str3, "errorMsg");
        kp1.a.k(messageVO, str, str2, str3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0179  */
    @JvmStatic
    public static final void g(@Nullable MessageVO<?> messageVO, @NotNull String str, @Nullable Object[] objArr) {
        String string;
        String string2;
        String string3;
        Object objP;
        Object objP2;
        Object objP3;
        Object objP4;
        Object objP5;
        Object objP6;
        Object objP7;
        Object objP8;
        Object objP9;
        Object objP10;
        Object objP11;
        Object objP12;
        Object objP13;
        Object objP14;
        Object objP15;
        Object objP16;
        Object objP17;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803002180")) {
            iSurgeon.surgeon$dispatch("803002180", new Object[]{messageVO, str, objArr});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String string4 = null;
        switch (str) {
            case "imOrderConfirmTap":
                String string5 = (objArr == null || (objP2 = o.p(0, objArr)) == null) ? null : objP2.toString();
                String string6 = (objArr == null || (objP = o.p(1, objArr)) == null) ? null : objP.toString();
                JSONObject jSONObject2 = new JSONObject();
                if (string5 != null && string5.length() != 0) {
                    jSONObject2.put("actionCode", string5);
                }
                string2 = string6;
                string = jSONObject2.toString();
                string3 = null;
                break;
            case "mtopAndJumpXM":
                String string7 = (objArr == null || (objP8 = o.p(0, objArr)) == null) ? null : objP8.toString();
                String string8 = (objArr == null || (objP7 = o.p(1, objArr)) == null) ? null : objP7.toString();
                String string9 = (objArr == null || (objP6 = o.p(2, objArr)) == null) ? null : objP6.toString();
                String string10 = (objArr == null || (objP5 = o.p(3, objArr)) == null) ? null : objP5.toString();
                string3 = (objArr == null || (objP4 = o.p(4, objArr)) == null) ? null : objP4.toString();
                if (objArr != null && (objP3 = o.p(5, objArr)) != null) {
                    string4 = objP3.toString();
                }
                JSONObject jSONObject3 = new JSONObject();
                if (string9 != null && string9.length() != 0) {
                    jSONObject3.put("actionCode", string9);
                }
                if (string10 != null && string10.length() != 0) {
                    jSONObject3.put("actionParams", string10);
                }
                if (string4 != null) {
                    jSONObject3.put("actionUrlParams", string4);
                }
                string = jSONObject3.toString();
                string4 = string7;
                string2 = string8;
                break;
            case "imTap":
                String string11 = (objArr == null || (objP11 = o.p(0, objArr)) == null) ? null : objP11.toString();
                String string12 = (objArr == null || (objP10 = o.p(2, objArr)) == null) ? null : objP10.toString();
                string = (objArr == null || (objP9 = o.p(3, objArr)) == null) ? null : objP9.toString();
                string3 = string11;
                string2 = null;
                string4 = string12;
                break;
            case "imDxTapMtopJump":
                string2 = (objArr == null || (objP15 = o.p(0, objArr)) == null) ? null : objP15.toString();
                String string13 = (objArr == null || (objP14 = o.p(1, objArr)) == null) ? null : objP14.toString();
                String string14 = (objArr == null || (objP13 = o.p(2, objArr)) == null) ? null : objP13.toString();
                if (objArr != null && (objP12 = o.p(3, objArr)) != null) {
                    string4 = objP12.toString();
                }
                string = string13;
                string3 = string4;
                string4 = string14;
                break;
            case "imFoucsTap":
                string2 = (objArr == null || (objP17 = o.p(0, objArr)) == null) ? null : objP17.toString();
                String string15 = (objArr == null || (objP16 = o.p(1, objArr)) == null) ? null : objP16.toString();
                JSONObject jSONObject4 = new JSONObject();
                if (string15 != null && string15.length() != 0) {
                    jSONObject4.put("actionCode", string15);
                }
                string = jSONObject4.toString();
                string3 = null;
                break;
            default:
                string = null;
                string2 = null;
                string3 = null;
                break;
        }
        if (string4 != null) {
            jSONObject.put("actionType", string4);
        }
        if (string2 != null) {
            jSONObject.put("actionApi", string2);
        }
        if (string3 != null) {
            jSONObject.put("actionUrl", string3);
        }
        if (string != null) {
            jSONObject.put("params", string);
        }
        String string16 = jSONObject.toString();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-141357225")) {
            iSurgeon2.surgeon$dispatch("-141357225", new Object[]{messageVO, str, string16});
        } else {
            kp1.a.j(messageVO, "ahe", str, string16);
        }
    }
}
