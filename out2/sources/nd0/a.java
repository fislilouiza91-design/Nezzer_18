package nd0;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.MultiImagePickerActivity;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public MultiSelectConfig a;
    public IPickerPresenter b;

    public final IPickerPresenter a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-688608770") ? (IPickerPresenter) iSurgeon.surgeon$dispatch("-688608770", new Object[]{this}) : this.b;
    }

    public final MultiSelectConfig b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899652663") ? (MultiSelectConfig) iSurgeon.surgeon$dispatch("-899652663", new Object[]{this}) : this.a;
    }

    public final a c(Set<MimeType> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711590650")) {
            return (a) iSurgeon.surgeon$dispatch("711590650", new Object[]{this, set});
        }
        if (set != null && set.size() != 0) {
            this.a.setMimeTypes(set);
        }
        return this;
    }

    public final com.aliexpress.component.photopickerv2.activity.multi.a d(MultiImagePickerActivity.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818978735")) {
            return (com.aliexpress.component.photopickerv2.activity.multi.a) iSurgeon.surgeon$dispatch("1818978735", new Object[]{this, anonymousClass1});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1058280204")) {
            iSurgeon2.surgeon$dispatch("-1058280204", new Object[]{this});
        } else {
            MultiSelectConfig multiSelectConfig = this.a;
            if (multiSelectConfig != null) {
                multiSelectConfig.setShowVideo(false);
                this.a.setShowImage(false);
                for (MimeType mimeType : this.a.getMimeTypes()) {
                    if (MimeType.ofVideo().contains(mimeType)) {
                        this.a.setShowVideo(true);
                    }
                    if (MimeType.ofImage().contains(mimeType)) {
                        this.a.setShowImage(true);
                    }
                }
            }
        }
        com.aliexpress.component.photopickerv2.activity.multi.a aVar = new com.aliexpress.component.photopickerv2.activity.multi.a();
        Bundle bundle = new Bundle();
        bundle.putSerializable("MultiSelectConfig", this.a);
        bundle.putSerializable("IPickerPresenter", this.b);
        aVar.setArguments(bundle);
        aVar.h3(anonymousClass1);
        return aVar;
    }

    public final a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557770044")) {
            return (a) iSurgeon.surgeon$dispatch("-1557770044", new Object[]{this, 3});
        }
        this.a.setColumnCount(3);
        return this;
    }

    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629263214")) {
            return (a) iSurgeon.surgeon$dispatch("1629263214", new Object[]{this, Boolean.FALSE});
        }
        this.a.setDefaultOriginal(false);
        return this;
    }

    public final a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23148838")) {
            return (a) iSurgeon.surgeon$dispatch("23148838", new Object[]{this, 5});
        }
        this.a.setMaxCount(5);
        return this;
    }

    public final a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597108423")) {
            return (a) iSurgeon.surgeon$dispatch("597108423", new Object[]{this, 60000L});
        }
        this.a.setMaxVideoDuration(60000L);
        return this;
    }

    public final a i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "318825241")) {
            return (a) iSurgeon.surgeon$dispatch("318825241", new Object[]{this, 5000L});
        }
        this.a.setMinVideoDuration(5000L);
        return this;
    }

    public final a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444255235")) {
            return (a) iSurgeon.surgeon$dispatch("-444255235", new Object[]{this, Boolean.FALSE});
        }
        this.a.setShowOriginalCheckBox(false);
        return this;
    }

    public final a k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1491400068")) {
            return (a) iSurgeon.surgeon$dispatch("1491400068", new Object[]{this, Boolean.TRUE});
        }
        this.a.setPreview(true);
        return this;
    }

    public final a l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471215553")) {
            return (a) iSurgeon.surgeon$dispatch("-471215553", new Object[]{this, Boolean.TRUE});
        }
        this.a.setCanPreviewVideo(true);
        return this;
    }

    public final a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816948954")) {
            return (a) iSurgeon.surgeon$dispatch("816948954", new Object[]{this, 1});
        }
        this.a.setSelectMode(1);
        return this;
    }

    public final a n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1675259628")) {
            return (a) iSurgeon.surgeon$dispatch("1675259628", new Object[]{this, Boolean.TRUE});
        }
        this.a.setSinglePickImageOrVideoType(true);
        return this;
    }

    public final a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273153603")) {
            return (a) iSurgeon.surgeon$dispatch("273153603", new Object[]{this, Boolean.FALSE});
        }
        this.a.setSinglePickAutoComplete(false);
        return this;
    }

    public final a p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551791072")) {
            return (a) iSurgeon.surgeon$dispatch("-1551791072", new Object[]{this, Boolean.TRUE});
        }
        this.a.setVideoSinglePick(true);
        return this;
    }

    public final a q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766882816")) {
            return (a) iSurgeon.surgeon$dispatch("766882816", new Object[]{this, Boolean.FALSE});
        }
        this.a.setShowCamera(false);
        return this;
    }

    public final a r(MultiSelectConfig multiSelectConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656915681")) {
            return (a) iSurgeon.surgeon$dispatch("1656915681", new Object[]{this, multiSelectConfig});
        }
        this.a = multiSelectConfig;
        return this;
    }
}
