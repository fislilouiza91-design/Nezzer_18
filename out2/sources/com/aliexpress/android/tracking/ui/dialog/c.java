package com.aliexpress.android.tracking.ui.dialog;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import com.lazada.msg.ui.view.guide.GuideLayout;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();

    @NotNull
    public final Activity a;
    public JSONObject b;
    public View c;
    public TextView d;
    public ViewGroup e;
    public TextView f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@NotNull Activity activity, @Nullable JSONObject jSONObject, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2096458059")) {
                iSurgeon.surgeon$dispatch("2096458059", new Object[]{this, activity, jSONObject, obj});
                return;
            }
            i.f(activity, "activity");
            if (jSONObject != null) {
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    str = "v1";
                }
                c eVar = str.equals("v2") ? new e(activity) : new CarrierInfoDialog(activity);
                eVar.p(jSONObject);
                eVar.show();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Activity activity) {
        super(activity);
        i.f(activity, "activity");
        this.a = activity;
    }

    public static void a(View view, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615307099")) {
            iSurgeon.surgeon$dispatch("1615307099", new Object[]{cVar, view});
        } else {
            cVar.dismiss();
        }
    }

    public static void b(View view, c cVar, DialogInterface dialogInterface) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505625055")) {
            iSurgeon.surgeon$dispatch("505625055", new Object[]{view, cVar, dialogInterface});
            return;
        }
        try {
            cVar.q(cVar.j());
            cVar.e();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        view.setVisibility(0);
        View view2 = cVar.c;
        if (view2 == null) {
            i.o("rootView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", wa0.c.a() * 1.0f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public static void c(View view, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402552283")) {
            iSurgeon.surgeon$dispatch("402552283", new Object[]{cVar, view});
        } else {
            cVar.dismiss();
        }
    }

    public static void d(View view, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008929691")) {
            iSurgeon.surgeon$dispatch("1008929691", new Object[]{cVar, view});
        } else {
            cVar.dismiss();
        }
    }

    public abstract void e();

    public final void f(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974556880")) {
            iSurgeon.surgeon$dispatch("1974556880", new Object[]{this, str, str2});
            return;
        }
        if (str != null) {
            try {
                Object systemService = getContext().getSystemService("clipboard");
                i.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(InitSecurityBridge.BLANK_STRING, str));
                if (str2 != null) {
                    Toast.makeText(getContext(), str2, 0).show();
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        } else {
            str = null;
        }
        Result.constructor-impl(str);
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529181600")) {
            iSurgeon.surgeon$dispatch("-1529181600", new Object[]{this, str});
        } else if (str != null) {
            Nav.d(this.a).z(str);
        }
    }

    @NotNull
    public final Activity h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "558491135") ? (Activity) iSurgeon.surgeon$dispatch("558491135", new Object[]{this}) : this.a;
    }

    @NotNull
    public final ViewGroup i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "987193732")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("987193732", new Object[]{this});
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            return viewGroup;
        }
        i.o("container");
        throw null;
    }

    @NotNull
    public final JSONObject j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221857819")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1221857819", new Object[]{this});
        }
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            return jSONObject;
        }
        i.o("mData");
        throw null;
    }

    @NotNull
    public final TextView k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171139674")) {
            return (TextView) iSurgeon.surgeon$dispatch("-1171139674", new Object[]{this});
        }
        TextView textView = this.f;
        if (textView != null) {
            return textView;
        }
        i.o("okBtn");
        throw null;
    }

    public final void l(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577028920")) {
            iSurgeon.surgeon$dispatch("-1577028920", new Object[]{this, str, str2});
            return;
        }
        if (str != null) {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
            Activity activity = this.a;
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                activity.startActivity(intent);
            } else if (str2 != null) {
                Toast.makeText(getContext(), str2, 0).show();
            }
        }
    }

    public final void m(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764295109")) {
            iSurgeon.surgeon$dispatch("-764295109", new Object[]{this, str});
            return;
        }
        if (str != null) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse("tel:".concat(str)));
                this.a.startActivity(intent);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    @Nullable
    public final JSONArray n(@NotNull JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737518104")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1737518104", new Object[]{this, jSONObject, str});
        }
        i.f(jSONObject, "<this>");
        if (str.length() != 0 && jSONObject.containsKey(str)) {
            return jSONObject.getJSONArray(str);
        }
        return null;
    }

    @NotNull
    public final String o(@NotNull JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704515046")) {
            return (String) iSurgeon.surgeon$dispatch("-704515046", new Object[]{this, jSONObject, str});
        }
        i.f(jSONObject, "<this>");
        return (str.length() != 0 && jSONObject.containsKey(str)) ? String.valueOf(jSONObject.get(str)) : InitSecurityBridge.BLANK_STRING;
    }

    @Override // android.app.Dialog
    public final void onCreate(@Nullable Bundle bundle) {
        String string;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430337997")) {
            iSurgeon.surgeon$dispatch("-1430337997", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(this.a).inflate(2131559753, (ViewGroup) null);
        setContentView(viewInflate);
        try {
            Window window = getWindow();
            if (window != null) {
                window.setBackgroundDrawable(window.getContext().getDrawable(2131232982));
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.copyFrom(window.getAttributes());
                layoutParams.width = -1;
                layoutParams.height = -1;
                window.setAttributes(layoutParams);
            } else {
                window = null;
            }
            Result.constructor-impl(window);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        View viewFindViewById = viewInflate.findViewById(2131362901);
        i.e(viewFindViewById, "view.findViewById(R.id.container)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "612559292")) {
            iSurgeon2.surgeon$dispatch("612559292", new Object[]{this, viewGroup});
        } else {
            this.e = viewGroup;
        }
        View viewFindViewById2 = viewInflate.findViewById(2131366116);
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.tracking.ui.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        c.c(view, (c) this);
                        break;
                    case 1:
                        SkyCpfVerifyFragment.S2((SkyCpfVerifyFragment) this, view);
                        break;
                    case 2:
                        GuideLayout.b(view, (GuideLayout) this);
                        break;
                    case 3:
                        ActivateSearchBarLayoutV2.e((ActivateSearchBarLayoutV2) this, view);
                        break;
                    default:
                        ((ShareDialogFragment5ShareCode) this).dismissAllowingStateLoss();
                        break;
                }
            }
        });
        this.c = viewFindViewById2;
        final View viewFindViewById3 = viewInflate.findViewById(2131363087);
        viewFindViewById3.setVisibility(8);
        viewFindViewById3.setOnClickListener(null);
        View viewFindViewById4 = viewInflate.findViewById(2131362807);
        viewFindViewById4.setOnClickListener(new h(this, 3));
        Context context = viewFindViewById4.getContext();
        if (context == null || (string = context.getString(2131887261)) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        viewFindViewById4.setContentDescription(string);
        View viewFindViewById5 = viewInflate.findViewById(2131366812);
        i.e(viewFindViewById5, "view.findViewById(R.id.title)");
        this.d = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131365235);
        ((TextView) viewFindViewById6).setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, 3));
        i.e(viewFindViewById6, "view.findViewById<TextVi…)\n            }\n        }");
        TextView textView = (TextView) viewFindViewById6;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1531886138")) {
            iSurgeon3.surgeon$dispatch("-1531886138", new Object[]{this, textView});
        } else {
            this.f = textView;
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.aliexpress.android.tracking.ui.dialog.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                c.b(viewFindViewById3, this, dialogInterface);
            }
        });
    }

    public final void p(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202256786")) {
            iSurgeon.surgeon$dispatch("-202256786", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "json");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1406837705")) {
            iSurgeon2.surgeon$dispatch("1406837705", new Object[]{this, jSONObject});
        } else {
            this.b = jSONObject;
        }
    }

    public final void q(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223583254")) {
            iSurgeon.surgeon$dispatch("-223583254", new Object[]{this, jSONObject});
            return;
        }
        try {
            TextView textView = this.d;
            if (textView == null) {
                i.o("title");
                throw null;
            }
            textView.setText(o(jSONObject, "contactCarrier"));
            String strO = o(jSONObject, "confirmDesc");
            if (TextUtils.isEmpty(strO)) {
                k().setVisibility(8);
            } else {
                k().setVisibility(0);
                k().setText(strO);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
