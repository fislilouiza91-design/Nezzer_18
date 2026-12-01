package com.aliexpress.component.photopickerv2.activity.multi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.util.ArrayList;
import od0.j;
import qd0.e;
import td0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MultiImagePickerActivity extends FragmentActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String INTENT_KEY_CURRENT_IMAGE = "currentImage";
    public static final String INTENT_KEY_CURRENT_INDEX = "currentIndex";
    public a a;
    public MultiSelectConfig b;
    public IPickerPresenter c;

    public static void intent(@NonNull Activity activity, @NonNull MultiSelectConfig multiSelectConfig, @NonNull IPickerPresenter iPickerPresenter, @NonNull OnImagePickCompleteListener onImagePickCompleteListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880090026")) {
            iSurgeon.surgeon$dispatch("880090026", new Object[]{activity, multiSelectConfig, iPickerPresenter, onImagePickCompleteListener});
        } else {
            if (l.b()) {
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) MultiImagePickerActivity.class);
            intent.putExtra("MultiSelectConfig", multiSelectConfig);
            intent.putExtra("IPickerPresenter", iPickerPresenter);
            rd0.a.a(activity).b(intent, j.b(onImagePickCompleteListener));
        }
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873314869")) {
            iSurgeon.surgeon$dispatch("-1873314869", new Object[]{this});
            return;
        }
        a aVar = this.a;
        if (aVar == null || !aVar.d()) {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.component.photopickerv2.activity.multi.MultiImagePickerActivity$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onCreate(@Nullable Bundle bundle) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992257772")) {
            iSurgeon.surgeon$dispatch("1992257772", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "533367386")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("533367386", new Object[]{this})).booleanValue();
        } else {
            this.b = (MultiSelectConfig) getIntent().getSerializableExtra("MultiSelectConfig");
            IPickerPresenter iPickerPresenter = (IPickerPresenter) getIntent().getSerializableExtra("IPickerPresenter");
            this.c = iPickerPresenter;
            if (iPickerPresenter == null) {
                e.a(PickerError.PRESENTER_NOT_FOUND.getCode(), this);
            } else if (this.b == null) {
                e.a(PickerError.SELECT_CONFIG_NOT_FOUND.getCode(), this);
            } else {
                zBooleanValue = false;
            }
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            return;
        }
        com.aliexpress.component.photopickerv2.activity.e.a(this);
        setContentView(2131560464);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-542860907")) {
            iSurgeon3.surgeon$dispatch("-542860907", new Object[]{this});
            return;
        }
        this.a = id0.a.i(this.c).r(this.b).d(new OnImagePickCompleteListener2() { // from class: com.aliexpress.component.photopickerv2.activity.multi.MultiImagePickerActivity.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
            public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1820435084")) {
                    iSurgeon4.surgeon$dispatch("1820435084", new Object[]{this, arrayList});
                } else {
                    id0.a.a(arrayList);
                }
            }

            @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2
            public void onPickFailed(PickerError pickerError) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "368555161")) {
                    iSurgeon4.surgeon$dispatch("368555161", new Object[]{this, pickerError});
                } else {
                    e.a(pickerError.getCode(), MultiImagePickerActivity.this);
                    com.aliexpress.component.photopickerv2.activity.e.b();
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
        bVarA.j(2131363641, this.a, (String) null);
        bVarA.o(false);
    }
}
