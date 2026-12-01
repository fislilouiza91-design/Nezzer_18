package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    @Nullable
    public final String g;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ x c;
        public final /* synthetic */ EditText d;

        public a(Ref.BooleanRef booleanRef, TextView textView, x xVar, EditText editText) {
            this.a = booleanRef;
            this.b = textView;
            this.c = xVar;
            this.d = editText;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            TextView textView = this.b;
            x xVar = this.c;
            Ref.BooleanRef booleanRef = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1668412567")) {
                iSurgeon.surgeon$dispatch("-1668412567", new Object[]{this, editable});
                return;
            }
            try {
                if (booleanRef.element) {
                    return;
                }
                String string = kotlin.text.w.X(String.valueOf(editable)).toString();
                if (string.length() > 0) {
                    textView.setVisibility(8);
                    int i = xVar.d;
                    int i2 = xVar.e;
                    EditText editText = this.d;
                    if (i < i2) {
                        booleanRef.element = true;
                        editText.setText(String.valueOf(i2));
                        editText.setSelection(editText.getText().length());
                        booleanRef.element = false;
                        return;
                    }
                    int iA = wu.j.a(string);
                    int i3 = xVar.d;
                    if (iA <= i3) {
                        int iA2 = wu.j.a(string);
                        int i4 = xVar.f;
                        if (iA2 <= i4) {
                            booleanRef.element = true;
                            editText.setText(String.valueOf(i4));
                            editText.setSelection(editText.getText().length());
                            booleanRef.element = false;
                            return;
                        }
                        return;
                    }
                    booleanRef.element = true;
                    editText.setText(String.valueOf(i3));
                    editText.setSelection(editText.getText().length());
                    booleanRef.element = false;
                    String str = xVar.g;
                    if (str != null && str.length() != 0) {
                        textView.setVisibility(0);
                        textView.setText(xVar.g);
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1636002426")) {
                iSurgeon.surgeon$dispatch("1636002426", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "854158362")) {
                iSurgeon.surgeon$dispatch("854158362", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public x(@NotNull Context context, @Nullable ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1, int i, int i2, int i3, int i4, @Nullable String str) {
        kotlin.jvm.internal.i.f(context, "ctx");
        this.a = context;
        this.b = productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = str;
    }

    public static void a(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671029974")) {
            iSurgeon.surgeon$dispatch("1671029974", new Object[]{dialogInterface, Integer.valueOf(i)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static void b(EditText editText, x xVar, DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397137863")) {
            iSurgeon.surgeon$dispatch("-397137863", new Object[]{editText, xVar, dialogInterface, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(xVar, "this$0");
        if (dialogInterface != null) {
            String string = kotlin.text.w.X(editText.getText().toString()).toString();
            if (string.length() > 0) {
                int iA = wu.j.a(string);
                Context context = xVar.a;
                ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 = xVar.b;
                int i2 = xVar.e;
                if (iA < i2) {
                    if (productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 != null) {
                        productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1.invoke("showRemoveDialog", (Object) null, context);
                    }
                } else if (wu.j.a(string) >= i2) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("newQuantity", Integer.valueOf(wu.j.a(editText.getText().toString())));
                    if (productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 != null) {
                        productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1.invoke("quantityView", jSONObject, context);
                    }
                }
            }
            dialogInterface.dismiss();
        }
    }

    public static void c(Activity activity, EditText editText, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417123814")) {
            iSurgeon.surgeon$dispatch("-1417123814", new Object[]{activity, editText, dialogInterface});
        } else {
            com.aliexpress.service.utils.a.m(activity, editText);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235364320")) {
            iSurgeon.surgeon$dispatch("-235364320", new Object[]{this});
            return;
        }
        Context context = this.a;
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(activity);
        String string = activity.getResources().getString(2131888819);
        MaterialDialog.b bVar2 = bVar.a;
        bVar2.b = string;
        bVar2.B = false;
        View viewInflate = LayoutInflater.from(activity).inflate(2131559459, (ViewGroup) null);
        dh0.f.j(viewInflate);
        View viewFindViewById = viewInflate.findViewById(2131363279);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
        final EditText editText = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367582);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
        String strValueOf = String.valueOf(this.c);
        editText.setText(strValueOf);
        editText.setSelection(strValueOf.length());
        editText.addTextChangedListener(new a(new Ref.BooleanRef(), (TextView) viewFindViewById2, this, editText));
        bVar.d(2131887146, new u());
        try {
            bVar.f(2131888178, new DialogInterface.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.v
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    x.b(editText, this, dialogInterface, i);
                }
            });
            Result.constructor-impl(bVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        bVar.h(viewInflate);
        MaterialDialog materialDialogA = bVar.a();
        try {
            com.aliexpress.service.utils.a.w(materialDialogA);
            materialDialogA.show();
            materialDialogA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.w
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    x.c(activity, editText, dialogInterface);
                }
            });
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
