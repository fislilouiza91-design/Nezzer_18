package wg1;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final List<Class<? extends View>> b = r.g(new Class[]{Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class});

    @JvmStatic
    @NotNull
    public static final ArrayList a(@NotNull View view) {
        if (dh1.a.b(c.class)) {
            return null;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            ArrayList arrayList = new ArrayList();
            Iterator<Class<? extends View>> it = b.iterator();
            while (it.hasNext()) {
                if (it.next().isInstance(view)) {
                    return arrayList;
                }
            }
            if (view.isClickable()) {
                arrayList.add(view);
            }
            Iterator it2 = qg1.d.a(view).iterator();
            while (it2.hasNext()) {
                arrayList.addAll(a((View) it2.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(c.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final JSONObject b(@NotNull View view, @NotNull View view2) {
        if (dh1.a.b(c.class)) {
            return null;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            JSONObject jSONObject = new JSONObject();
            if (view == view2) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it = qg1.d.a(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(b((View) it.next(), view2));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            dh1.a.a(c.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull View view) {
        if (dh1.a.b(c.class)) {
            return null;
        }
        try {
            i.f(view, "hostView");
            String strI = qg1.d.i(view);
            if (strI.length() > 0) {
                return strI;
            }
            String strJoin = TextUtils.join(" ", a.c(view));
            i.e(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th) {
            dh1.a.a(c.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final void e(@NotNull View view, @NotNull JSONObject jSONObject) {
        if (dh1.a.b(c.class)) {
            return;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            try {
                String strI = qg1.d.i(view);
                String strG = qg1.d.g(view);
                jSONObject.put("classname", view.getClass().getSimpleName());
                jSONObject.put("classtypebitmask", qg1.d.b(view));
                if (strI.length() > 0) {
                    jSONObject.put("text", strI);
                }
                if (strG.length() > 0) {
                    jSONObject.put("hint", strG);
                }
                if (view instanceof EditText) {
                    jSONObject.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            dh1.a.a(c.class, th);
        }
    }

    public final ArrayList c(View view) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : qg1.d.a(view)) {
                String strI = qg1.d.i(view2);
                if (strI.length() > 0) {
                    arrayList.add(strI);
                }
                arrayList.addAll(c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }
}
