package th0;

import a9.f;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f69279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f69280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public uh0.a f69281c;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790376348")) {
            iSurgeon.surgeon$dispatch("-1790376348", new Object[]{this, view});
            return;
        }
        Bundle bundle = new Bundle();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "84435560")) {
            iSurgeon2.surgeon$dispatch("84435560", new Object[]{this, bundle});
        } else {
            Context context = this.f69280b;
            String str = this.f69279a;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-792576959")) {
                iSurgeon3.surgeon$dispatch("-792576959", new Object[]{this, bundle});
            } else if (context != null && !TextUtils.isEmpty(str)) {
                f.a(context, bundle, str);
            }
        }
        uh0.a aVar = this.f69281c;
        if (aVar != null) {
            aVar.ARefUrlLinkClicked(this.f69279a);
        }
    }
}
