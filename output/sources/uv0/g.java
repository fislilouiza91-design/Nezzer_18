package uv0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.module.placeorder.biz.components_half.product_check_out.galaxy.HalfScreenProductItemVH$create$1;
import com.aliexpress.module.placeorder.engine.component.galaxy.POBaseComponent;
import kotlin.Result;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g extends POBaseComponent<kv0.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f71040c;

    public static void t(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689870803")) {
            iSurgeon.surgeon$dispatch("689870803", new Object[]{dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    public static void u(EditText editText, kv0.a vm2, g gVar, DialogInterface dialogInterface, int i12) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811282953")) {
            iSurgeon.surgeon$dispatch("811282953", new Object[]{editText, vm2, gVar, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        i.f(vm2, "$vm");
        if (dialogInterface != null) {
            if (w.X(editText.getText().toString()).toString().length() > 0) {
                try {
                    objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(Integer.parseInt(editText.getText().toString())));
                } catch (Throwable th2) {
                    objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                }
                if (Result.m203isFailureimpl(objM197constructorimpl)) {
                    objM197constructorimpl = 1;
                }
                vm2.g1(((Number) objM197constructorimpl).intValue(), "editAction");
            }
            Context context = gVar.f71040c;
            if (context == null) {
                i.o("mContext");
                throw null;
            }
            com.aliexpress.service.utils.a.m((Activity) context, editText);
            dialogInterface.dismiss();
        }
    }

    public static final void v(final g gVar, final kv0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436219988")) {
            iSurgeon.surgeon$dispatch("-436219988", new Object[]{gVar, aVar});
            return;
        }
        Context context = gVar.f71040c;
        if (context == null) {
            i.o("mContext");
            throw null;
        }
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(context);
        Context context2 = gVar.f71040c;
        if (context2 == null) {
            i.o("mContext");
            throw null;
        }
        String string = context2.getResources().getString(R.string.input_quantity);
        MaterialDialog.b bVar2 = bVar.f12645a;
        bVar2.f12610b = string;
        bVar2.B = false;
        Context context3 = gVar.f71040c;
        if (context3 == null) {
            i.o("mContext");
            throw null;
        }
        View viewInflate = LayoutInflater.from(context3).inflate(2131560507, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131363279);
        i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
        final EditText editText = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367582);
        i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
        editText.setText(String.valueOf(aVar.o1()));
        editText.setSelection(editText.getText().length());
        editText.addTextChangedListener(new f(new Ref$BooleanRef(), (TextView) viewFindViewById2, aVar, editText, gVar));
        bVar.d(R.string.cancel, new a());
        try {
            bVar.f(R.string.f30454ok, new DialogInterface.OnClickListener() { // from class: uv0.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    g.u(editText, aVar, gVar, dialogInterface, i12);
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
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup parent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562017555")) {
            return (POBaseComponent.POBaseViewHolder) iSurgeon.surgeon$dispatch("-562017555", new Object[]{this, parent});
        }
        i.f(parent, "parent");
        Context context = parent.getContext();
        i.e(context, "parent.context");
        this.f71040c = context;
        View viewInflate = LayoutInflater.from(context).inflate(2131559651, parent, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new HalfScreenProductItemVH$create$1(viewInflate, this);
    }
}
