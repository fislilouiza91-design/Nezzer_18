package ym1;

import an1.d;
import an1.f;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.w0;
import com.aliexpress.service.nav.Nav;
import com.google.android.material.bottomsheet.h;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.lazada.msg.ui.component.inputwindow.model.InputModel;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import com.lazada.msg.ui.mtop.pojo.Action;
import com.lazada.msg.ui.util.ActionType;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import l70.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nMessageInputDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageInputDialog.kt\ncom/lazada/msg/ui/component/inputwindow/MessageInputDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Action.kt\ncom/lazada/msg/ui/component/messageflow/action/ActionKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ParamsHelper.kt\ncom/lazada/msg/ui/component/messageflow/action/ParamsHelper\n*L\n1#1,221:1\n288#2,2:222\n288#2,2:224\n18#3,30:226\n51#3,10:284\n1#4:256\n64#5,27:257\n*S KotlinDebug\n*F\n+ 1 MessageInputDialog.kt\ncom/lazada/msg/ui/component/inputwindow/MessageInputDialog\n*L\n106#1:222,2\n123#1:224,2\n169#1:226,30\n169#1:284,10\n178#1:257,27\n*E\n"})
public final class a extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final HashMap l;

    @NotNull
    public final InputModel m;

    @NotNull
    public final androidx.collection.a n;

    @NotNull
    public final JSONObject o;

    @NotNull
    public final String p;

    @NotNull
    public final f q;

    @Nullable
    public AppCompatEditText r;

    /* JADX INFO: renamed from: ym1.a$a, reason: collision with other inner class name */
    public static final class C0146a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MaterialTextView b;

        public C0146a(MaterialTextView materialTextView) {
            this.b = materialTextView;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-107849208")) {
                iSurgeon.surgeon$dispatch("-107849208", new Object[]{this, editable});
            } else {
                a.this.j(this.b, editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1336776901")) {
                iSurgeon.surgeon$dispatch("-1336776901", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1986982235")) {
                iSurgeon.surgeon$dispatch("1986982235", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public a(@NotNull Activity activity, @Nullable HashMap map, @NotNull InputModel inputModel, @NotNull androidx.collection.a aVar, @NotNull JSONObject jSONObject) {
        super(activity);
        this.l = map;
        this.m = inputModel;
        this.n = aVar;
        this.o = jSONObject;
        this.p = "reviewText";
        this.q = new f();
    }

    public static void e(a aVar, Action action, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456461845")) {
            iSurgeon.surgeon$dispatch("1456461845", new Object[]{aVar, action, view});
        } else {
            aVar.i(action, null);
            aVar.dismiss();
        }
    }

    public static void f(a aVar, Action action, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017541269")) {
            iSurgeon.surgeon$dispatch("2017541269", new Object[]{aVar, action, view});
            return;
        }
        AppCompatEditText appCompatEditText = aVar.r;
        String strValueOf = String.valueOf(appCompatEditText != null ? appCompatEditText.getText() : null);
        kp1.a.h(strValueOf, aVar.l);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(aVar.p, strValueOf);
        l lVar = l.a;
        aVar.i(action, jSONObject);
    }

    public static void g(a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891903131")) {
            iSurgeon.surgeon$dispatch("891903131", new Object[]{aVar, view});
        } else {
            aVar.cancel();
        }
    }

    @Override // com.google.android.material.bottomsheet.h
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075976021")) {
            iSurgeon.surgeon$dispatch("2075976021", new Object[]{this});
            return;
        }
        AppCompatEditText appCompatEditText = this.r;
        if (appCompatEditText != null) {
            h(appCompatEditText);
        }
        super.cancel();
    }

    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308067503")) {
            iSurgeon.surgeon$dispatch("-1308067503", new Object[]{this});
            return;
        }
        AppCompatEditText appCompatEditText = this.r;
        if (appCompatEditText != null) {
            h(appCompatEditText);
        }
        super.dismiss();
    }

    public final void h(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075697291")) {
            iSurgeon.surgeon$dispatch("-1075697291", new Object[]{this, view});
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.d(getContext(), InputMethodManager.class);
        if (inputMethodManager == null || !inputMethodManager.isActive(view)) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    public final void i(Action action, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSON jSONObject4;
        Object obj;
        Object obj2;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453668602")) {
            iSurgeon.surgeon$dispatch("-1453668602", new Object[]{this, action, jSONObject});
            return;
        }
        Context context = getContext();
        i.e(context, "context");
        f fVar = this.q;
        String str = action.actionType;
        String str2 = action.actionUrl;
        if (str == null || str.length() == 0) {
            dismiss();
            return;
        }
        boolean zEquals = ActionType.MTOP_JUMP.equals(str);
        boolean zEquals2 = "CLOSE_PAGE".equals(str2);
        if ("mtop".equals(str) || zEquals) {
            ReqInfo reqInfo = action.reqInfo;
            if (reqInfo == null) {
                dismiss();
            } else {
                d dVar = !zEquals2 ? new d(this) : null;
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = this.o;
                if (jSONObject == null || jSONObject.isEmpty()) {
                    jSONObject2 = jSONObject6;
                } else {
                    jSONObject2 = new JSONObject();
                    jSONObject2.putAll(jSONObject6);
                    jSONObject2.putAll(jSONObject);
                }
                boolean zIsEmpty = jSONObject2.isEmpty();
                androidx.collection.a aVar = this.n;
                if (zIsEmpty) {
                    jSONObject4 = null;
                } else {
                    if (aVar == null || (obj = aVar.get("actionParams")) == null) {
                        jSONObject3 = null;
                    } else if (obj instanceof JSONObject) {
                        jSONObject3 = (JSONObject) obj;
                    } else if (obj instanceof String) {
                        try {
                            obj2 = Result.constructor-impl(JSON.parseObject((String) obj));
                        } catch (Throwable th) {
                            obj2 = Result.constructor-impl(g.a(th));
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = null;
                        }
                        jSONObject3 = (JSONObject) obj2;
                    } else {
                        jSONObject3 = null;
                    }
                    jSONObject4 = new JSONObject(jSONObject2.size() + (jSONObject3 != null ? jSONObject3.size() : 0));
                    if (jSONObject3 != null && !jSONObject3.isEmpty()) {
                        jSONObject4.putAll(jSONObject3);
                    }
                    jSONObject4.putAll(jSONObject2);
                }
                jSONObject5.putAll(aVar);
                if (jSONObject4 != null) {
                    jSONObject5.put("actionParams", jSONObject4.toString());
                }
                fVar.a(reqInfo, jSONObject5, null, dVar);
                z = false;
            }
        } else {
            z = false;
        }
        if (zEquals || ActionType.JUMP.equals(str)) {
            if (!zEquals2) {
                Nav.d(context).z(str2);
            } else {
                if (z) {
                    return;
                }
                dismiss();
            }
        }
    }

    public final void j(MaterialTextView materialTextView, Editable editable) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657148635")) {
            iSurgeon.surgeon$dispatch("-657148635", new Object[]{this, materialTextView, editable});
            return;
        }
        u1.a aVarC = u1.a.c();
        String string2 = getContext().getString(2131889675, Integer.valueOf(editable != null ? editable.length() : 0), Integer.valueOf(this.m.characterNumsMax));
        aVarC.getClass();
        if (string2 == null) {
            string = null;
        } else {
            j.e eVar = j.a;
            string = aVarC.d(string2).toString();
        }
        materialTextView.setText(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.view.View, com.google.android.material.textview.MaterialTextView] */
    @Override // com.google.android.material.bottomsheet.h
    public final void onCreate(@Nullable Bundle bundle) {
        boolean z;
        String str;
        String str2;
        Action action;
        String str3;
        String str4;
        Object next;
        String str5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2113360480")) {
            iSurgeon.surgeon$dispatch("2113360480", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131560129);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        c().F(false);
        c().H(3);
        AppCompatTextView appCompatTextView = (MaterialTextView) findViewById(2131366847);
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) findViewById(2131362811);
        this.r = (AppCompatEditText) findViewById(2131362936);
        ?? r4 = (MaterialTextView) findViewById(2131362979);
        AppCompatButton appCompatButton = (MaterialButton) findViewById(2131365194);
        Space space = (Space) findViewById(2131361930);
        AppCompatButton appCompatButton2 = (MaterialButton) findViewById(2131365480);
        InputModel inputModel = this.m;
        if (appCompatTextView != null) {
            appCompatTextView.setText(inputModel.title);
        }
        if (appCompatImageButton != null) {
            appCompatImageButton.setOnClickListener(new com.aliexpress.android.aesearch.recommend.module.home.a(this, 2));
        }
        AppCompatEditText appCompatEditText = this.r;
        if (appCompatEditText != null) {
            appCompatEditText.setHint(inputModel.placeholder);
            int i = inputModel.characterNumsMax;
            if (i > 0) {
                InputFilter[] filters = appCompatEditText.getFilters();
                if (filters == null || filters.length == 0) {
                    appCompatEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i)});
                } else {
                    InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
                    inputFilterArr[filters.length] = new InputFilter.LengthFilter(i);
                    appCompatEditText.setFilters(inputFilterArr);
                }
                if (r4 != 0) {
                    r4.setVisibility(0);
                    j(r4, appCompatEditText.getText());
                    appCompatEditText.addTextChangedListener(new C0146a(r4));
                }
            } else if (r4 != 0) {
                r4.setVisibility(8);
            }
            appCompatEditText.setText(inputModel.content);
            Editable text = appCompatEditText.getText();
            appCompatEditText.setSelection(text != null ? text.length() : 0);
        }
        Action action2 = null;
        Object obj = null;
        if (appCompatButton == null) {
            z = true;
        } else {
            List<? extends Action> list = inputModel.actionList;
            if (list != null) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    str5 = ((Action) next).actionName;
                    if (str5 == null) {
                        break;
                    }
                } while (str5.equalsIgnoreCase(ProtocolConst.KEY_SUBMIT));
                action = (Action) next;
            } else {
                action = null;
            }
            if (action == null || (((str3 = action.actionName) == null || str3.length() == 0) && ((str4 = action.actionDisplay) == null || str4.length() == 0))) {
                appCompatButton.setVisibility(8);
                z = false;
            } else {
                appCompatButton.setVisibility(0);
                CharSequence charSequence = action.actionDisplay;
                if (charSequence == null) {
                    charSequence = action.actionName;
                }
                appCompatButton.setText(charSequence);
                appCompatButton.setOnClickListener(new w0(this, action, 2));
                z = true;
            }
        }
        if (appCompatButton2 != null) {
            List<? extends Action> list2 = inputModel.actionList;
            if (list2 != null) {
                for (Object obj2 : list2) {
                    String str6 = ((Action) obj2).actionName;
                    if (str6 != null && str6.equalsIgnoreCase(ProtocolConst.KEY_SUBMIT)) {
                        obj = obj2;
                        break;
                    }
                }
                action2 = (Action) obj;
            }
            if (action2 == null || (((str = action2.actionName) == null || str.length() == 0) && ((str2 = action2.actionDisplay) == null || str2.length() == 0))) {
                appCompatButton2.setVisibility(8);
                z = false;
            } else {
                appCompatButton2.setVisibility(0);
                CharSequence charSequence2 = action2.actionDisplay;
                if (charSequence2 == null) {
                    charSequence2 = action2.actionName;
                }
                appCompatButton2.setText(charSequence2);
                appCompatButton2.setOnClickListener(new c(this, action2, 1));
            }
        }
        if (z) {
            if (space == null) {
                return;
            }
            space.setVisibility(0);
        } else {
            if (space == null) {
                return;
            }
            space.setVisibility(8);
        }
    }

    @Override // com.google.android.material.bottomsheet.h
    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130189176")) {
            iSurgeon.surgeon$dispatch("2130189176", new Object[]{this});
            return;
        }
        super.onStart();
        kp1.a.t(this.l);
        this.q.start();
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1051343854")) {
            iSurgeon.surgeon$dispatch("1051343854", new Object[]{this});
        } else {
            super.onStop();
            this.q.stop();
        }
    }

    @Override // com.google.android.material.bottomsheet.h
    public final void setCancelable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807621521")) {
            iSurgeon.surgeon$dispatch("-807621521", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super.setCancelable(z);
            c().F(false);
        }
    }
}
