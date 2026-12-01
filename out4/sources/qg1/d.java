package qg1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.annotation.RestrictTo;
import androidx.core.view.a0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.data.Message;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {

    @NotNull
    public static final d a = new d();

    @NotNull
    public static WeakReference<View> b = new WeakReference<>(null);

    @Nullable
    public static Method c;

    @JvmStatic
    @NotNull
    public static final ArrayList a(@Nullable View view) {
        int childCount;
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if ((view instanceof ViewGroup) && (childCount = ((ViewGroup) view).getChildCount()) > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    arrayList.add(((ViewGroup) view).getChildAt(i));
                    if (i2 >= childCount) {
                        break;
                    }
                    i = i2;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0056 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #3 {all -> 0x0054, blocks: (B:16:0x0028, B:19:0x0031, B:30:0x004d, B:35:0x0056, B:44:0x0068, B:41:0x0061, B:26:0x0044, B:23:0x003e), top: B:85:0x0028, outer: #0, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0068 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #3 {all -> 0x0054, blocks: (B:16:0x0028, B:19:0x0031, B:30:0x004d, B:35:0x0056, B:44:0x0068, B:41:0x0061, B:26:0x0044, B:23:0x003e), top: B:85:0x0028, outer: #0, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0090 A[PHI: r3
      0x0090: PHI (r3v15 int) = (r3v14 int), (r3v16 int) binds: [B:51:0x007c, B:56:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @JvmStatic
    public static final int b(@NotNull View view) {
        Class<?> cls;
        Class cls2;
        int i;
        if (dh1.a.b(d.class)) {
            return 0;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            int i2 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i2 |= 32;
            }
            boolean zB = dh1.a.b(d.class);
            d dVar = a;
            if (!zB) {
                try {
                    ViewParent parent = view.getParent();
                    if (!(parent instanceof AdapterView)) {
                        dVar.getClass();
                        if (dh1.a.b(dVar)) {
                            cls = null;
                            if (cls != null || !cls.isInstance(parent)) {
                                cls2 = dh1.a.b(dVar) ? null : a0.class;
                                if (cls2 != null && cls2.isInstance(parent)) {
                                }
                            }
                        } else {
                            try {
                                cls = Class.forName("android.support.v4.view.NestedScrollingChild");
                            } catch (ClassNotFoundException unused) {
                                cls = null;
                            } catch (Throwable th) {
                                dh1.a.a(dVar, th);
                                cls = null;
                            }
                            if (cls != null) {
                                if (dh1.a.b(dVar)) {
                                }
                                if (cls2 != null) {
                                }
                            } else {
                                if (dh1.a.b(dVar)) {
                                }
                                if (cls2 != null) {
                                }
                            }
                        }
                    }
                    i2 |= 512;
                } catch (Throwable th2) {
                    dh1.a.a(d.class, th2);
                }
            }
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                    if (view instanceof RatingBar) {
                        return i2 | 65536;
                    }
                    if (view instanceof RadioGroup) {
                        return i2 | Message.FLAG_REQ_BIT1;
                    }
                    return ((view instanceof ViewGroup) && dVar.l(view, b.get())) ? i2 | 64 : i2;
                }
                return i2 | Message.FLAG_ERR;
            }
            int i3 = i2 | 1025;
            if (view instanceof Button) {
                i3 = i2 | 1029;
                if (view instanceof Switch) {
                    i = i2 | 9221;
                } else if (view instanceof CheckBox) {
                    i = i2 | 33797;
                } else {
                    i = i3;
                }
            } else {
                i = i3;
            }
            return view instanceof EditText ? i | Message.FLAG_RET : i;
        } catch (Throwable th3) {
            dh1.a.a(d.class, th3);
            return 0;
        }
    }

    @JvmStatic
    @NotNull
    public static final JSONObject c(@NotNull View view) {
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            if (view.getClass().getName().equals("com.facebook.react.ReactRootView")) {
                b = new WeakReference<>(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                m(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayListA = a(view);
                int size = arrayListA.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        jSONArray.put(c((View) arrayListA.get(i)));
                        if (i2 > size) {
                            break;
                        }
                        i = i2;
                    }
                }
                jSONObject.put("childviews", jSONArray);
            } catch (JSONException unused) {
            }
            return jSONObject;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final View.OnClickListener e(@Nullable View view) {
        Field declaredField;
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnClickListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final View.OnTouchListener f(@Nullable View view) {
        Field declaredField;
        try {
            if (!dh1.a.b(d.class)) {
                try {
                    try {
                        Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                        if (declaredField2 != null) {
                            declaredField2.setAccessible(true);
                        }
                        Object obj = declaredField2.get(view);
                        if (obj != null && (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) != null) {
                            declaredField.setAccessible(true);
                            Object obj2 = declaredField.get(obj);
                            if (obj2 != null) {
                                return (View.OnTouchListener) obj2;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");
                        }
                    } catch (ClassNotFoundException unused) {
                        p0 p0Var = p0.a;
                        p pVar = p.a;
                    }
                } catch (IllegalAccessException unused2) {
                    p0 p0Var2 = p0.a;
                    p pVar2 = p.a;
                } catch (NoSuchFieldException unused3) {
                    p0 p0Var3 = p0.a;
                    p pVar3 = p.a;
                }
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final String g(@Nullable View view) {
        CharSequence hint;
        String string;
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                hint = ((EditText) view).getHint();
            } else {
                hint = view instanceof TextView ? ((TextView) view).getHint() : null;
            }
            return (hint == null || (string = hint.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final ViewGroup h(@Nullable View view) {
        if (!dh1.a.b(d.class)) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    return (ViewGroup) parent;
                }
            } catch (Throwable th) {
                dh1.a.a(d.class, th);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0103 A[EDGE_INSN: B:45:0x0103->B:46:0x0104 BREAK  A[LOOP:0: B:33:0x00d5->B:40:0x00f2]] */
    @JvmStatic
    @NotNull
    public static final String i(@Nullable View view) {
        CharSequence charSequenceValueOf;
        Object selectedItem;
        String string;
        int i = 0;
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner)) {
                    if (!(view instanceof DatePicker)) {
                        if (!(view instanceof TimePicker)) {
                            if (!(view instanceof RadioGroup)) {
                                if (!(view instanceof RatingBar)) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
                            } else {
                                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                                int childCount = ((RadioGroup) view).getChildCount();
                                if (childCount <= 0) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                while (true) {
                                    int i2 = i + 1;
                                    View childAt = ((RadioGroup) view).getChildAt(i);
                                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                                        charSequenceValueOf = ((RadioButton) childAt).getText();
                                        break;
                                    }
                                    if (i2 >= childCount) {
                                        charSequenceValueOf = null;
                                        break;
                                    }
                                    i = i2;
                                }
                            }
                        } else {
                            Integer currentHour = ((TimePicker) view).getCurrentHour();
                            i.e(currentHour, "view.currentHour");
                            int iIntValue = currentHour.intValue();
                            Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                            i.e(currentMinute, "view.currentMinute");
                            charSequenceValueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(currentMinute.intValue())}, 2));
                        }
                    } else {
                        charSequenceValueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((DatePicker) view).getYear()), Integer.valueOf(((DatePicker) view).getMonth()), Integer.valueOf(((DatePicker) view).getDayOfMonth())}, 3));
                    }
                } else {
                    if (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) {
                        charSequenceValueOf = null;
                        break;
                    }
                    charSequenceValueOf = selectedItem.toString();
                }
            } else {
                charSequenceValueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    charSequenceValueOf = ((Switch) view).isChecked() ? "1" : ConnectionServiceManager.TYPE_NONE;
                }
            }
            return (charSequenceValueOf == null || (string = charSequenceValueOf.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final void m(@NotNull View view, @NotNull JSONObject jSONObject) {
        if (dh1.a.b(d.class)) {
            return;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            try {
                String strI = i(view);
                String strG = g(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                jSONObject.put("classname", view.getClass().getCanonicalName());
                jSONObject.put("classtypebitmask", b(view));
                jSONObject.put(ProtocolConst.KEY_ID, view.getId());
                if (b.b(view)) {
                    jSONObject.put("text", "");
                    jSONObject.put("is_user_input", true);
                } else {
                    jSONObject.put("text", p0.e(p0.N(strI)));
                }
                jSONObject.put("hint", p0.e(p0.N(strG)));
                if (tag != null) {
                    jSONObject.put("tag", p0.e(p0.N(tag.toString())));
                }
                if (contentDescription != null) {
                    jSONObject.put("description", p0.e(p0.N(contentDescription.toString())));
                }
                jSONObject.put("dimension", a.d(view));
            } catch (JSONException unused) {
                p0 p0Var = p0.a;
                p pVar = p.a;
            }
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
        }
    }

    public final JSONObject d(View view) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ProtocolConst.VAL_CORNER_TYPE_TOP, view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put(RemoteMessageConst.Notification.VISIBILITY, view.getVisibility());
                return jSONObject;
            } catch (JSONException unused) {
                return jSONObject;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final View j(View view, float[] fArr) {
        if (!dh1.a.b(this)) {
            try {
                k();
                Method method = c;
                if (method != null && view != null) {
                    try {
                        try {
                            Object objInvoke = method.invoke(null, fArr, view);
                            if (objInvoke == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                            }
                            View view2 = (View) objInvoke;
                            if (view2.getId() > 0) {
                                Object parent = view2.getParent();
                                if (parent != null) {
                                    return (View) parent;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                            }
                        } catch (InvocationTargetException unused) {
                            p0 p0Var = p0.a;
                            p pVar = p.a;
                        }
                    } catch (IllegalAccessException unused2) {
                        p0 p0Var2 = p0.a;
                        p pVar2 = p.a;
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final void k() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (c != null) {
                return;
            }
            try {
                try {
                    Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                    c = declaredMethod;
                    if (declaredMethod == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    declaredMethod.setAccessible(true);
                } catch (ClassNotFoundException unused) {
                    p0 p0Var = p0.a;
                    p pVar = p.a;
                }
            } catch (NoSuchMethodException unused2) {
                p0 p0Var2 = p0.a;
                p pVar2 = p.a;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final boolean l(@NotNull View view, @Nullable View view2) {
        if (!dh1.a.b(this)) {
            try {
                i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
                if (view.getClass().getName().equals("com.facebook.react.views.view.ReactViewGroup")) {
                    float[] fArr = null;
                    if (!dh1.a.b(this)) {
                        try {
                            int[] iArr = new int[2];
                            view.getLocationOnScreen(iArr);
                            fArr = new float[]{iArr[0], iArr[1]};
                        } catch (Throwable th) {
                            dh1.a.a(this, th);
                        }
                    }
                    View viewJ = j(view2, fArr);
                    return viewJ != null && viewJ.getId() == view.getId();
                }
            } catch (Throwable th2) {
                dh1.a.a(this, th2);
                return false;
            }
        }
        return false;
    }
}
