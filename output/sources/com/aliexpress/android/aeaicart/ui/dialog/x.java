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
import com.aliexpress.module.feedback.service.R;
import kotlin.Result;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f16712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 f16713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f16718g;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f16719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f16720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ x f16721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditText f16722d;

        public a(Ref$BooleanRef ref$BooleanRef, TextView textView, x xVar, EditText editText) {
            this.f16719a = ref$BooleanRef;
            this.f16720b = textView;
            this.f16721c = xVar;
            this.f16722d = editText;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            TextView textView = this.f16720b;
            x xVar = this.f16721c;
            Ref$BooleanRef ref$BooleanRef = this.f16719a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1668412567")) {
                iSurgeon.surgeon$dispatch("-1668412567", new Object[]{this, editable});
                return;
            }
            try {
                if (ref$BooleanRef.element) {
                    return;
                }
                String string = kotlin.text.w.X(String.valueOf(editable)).toString();
                if (string.length() > 0) {
                    textView.setVisibility(8);
                    int i12 = xVar.f16715d;
                    int i13 = xVar.f16716e;
                    EditText editText = this.f16722d;
                    if (i12 < i13) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(i13));
                        editText.setSelection(editText.getText().length());
                        ref$BooleanRef.element = false;
                        return;
                    }
                    int iA = wu.j.a(string);
                    int i14 = xVar.f16715d;
                    if (iA <= i14) {
                        int iA2 = wu.j.a(string);
                        int i15 = xVar.f16717f;
                        if (iA2 <= i15) {
                            ref$BooleanRef.element = true;
                            editText.setText(String.valueOf(i15));
                            editText.setSelection(editText.getText().length());
                            ref$BooleanRef.element = false;
                            return;
                        }
                        return;
                    }
                    ref$BooleanRef.element = true;
                    editText.setText(String.valueOf(i14));
                    editText.setSelection(editText.getText().length());
                    ref$BooleanRef.element = false;
                    String str = xVar.f16718g;
                    if (str != null && str.length() != 0) {
                        textView.setVisibility(0);
                        textView.setText(xVar.f16718g);
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1636002426")) {
                iSurgeon.surgeon$dispatch("1636002426", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "854158362")) {
                iSurgeon.surgeon$dispatch("854158362", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }
    }

    public x(@NotNull Context ctx, @Nullable ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1, int i12, int i13, int i14, int i15, @Nullable String str) {
        kotlin.jvm.internal.i.f(ctx, "ctx");
        this.f16712a = ctx;
        this.f16713b = productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
        this.f16714c = i12;
        this.f16715d = i13;
        this.f16716e = i14;
        this.f16717f = i15;
        this.f16718g = str;
    }

    public static void a(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671029974")) {
            iSurgeon.surgeon$dispatch("1671029974", new Object[]{dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    public static void b(EditText editText, x this$0, DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397137863")) {
            iSurgeon.surgeon$dispatch("-397137863", new Object[]{editText, this$0, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        if (dialogInterface != null) {
            String string = kotlin.text.w.X(editText.getText().toString()).toString();
            if (string.length() > 0) {
                int iA = wu.j.a(string);
                Context context = this$0.f16712a;
                ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 = this$0.f16713b;
                int i13 = this$0.f16716e;
                if (iA < i13) {
                    if (productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 != null) {
                        productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1.invoke("showRemoveDialog", (Object) null, context);
                    }
                } else if (wu.j.a(string) >= i13) {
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
        Context context = this.f16712a;
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(activity);
        String string = activity.getResources().getString(R.string.input_quantity);
        MaterialDialog.b bVar2 = bVar.f12645a;
        bVar2.f12610b = string;
        bVar2.B = false;
        View viewInflate = LayoutInflater.from(activity).inflate(2131559459, (ViewGroup) null);
        dh0.f.j(viewInflate);
        View viewFindViewById = viewInflate.findViewById(2131363279);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
        final EditText editText = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367582);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
        String strValueOf = String.valueOf(this.f16714c);
        editText.setText(strValueOf);
        editText.setSelection(strValueOf.length());
        editText.addTextChangedListener(new a(new Ref$BooleanRef(), (TextView) viewFindViewById2, this, editText));
        bVar.d(R.string.cancel, new u());
        try {
            bVar.f(2131888178, new DialogInterface.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.v
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    x.b(editText, this, dialogInterface, i12);
                }
            });
            Result.m197constructorimpl(bVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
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
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
        }
    }
}
