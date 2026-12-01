package md0;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    public static int a(ImageItem imageItem, BaseSelectConfig baseSelectConfig, ArrayList<ImageItem> arrayList, boolean z) {
        boolean zBooleanValue;
        ?? r0 = 3;
        boolean z2 = false;
        boolean zBooleanValue2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482989349")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1482989349", new Object[]{imageItem, baseSelectConfig, arrayList, Boolean.valueOf(z)})).intValue();
        }
        boolean zIsShieldItem = baseSelectConfig.isShieldItem(imageItem);
        boolean z3 = !zIsShieldItem;
        if (imageItem.isVideo()) {
            if (!zIsShieldItem && baseSelectConfig.isSinglePickImageOrVideoType()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1369447483")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1369447483", new Object[]{arrayList})).booleanValue();
                } else {
                    zBooleanValue = (!c(arrayList) || arrayList.get(0) == null || arrayList.get(0).isVideo()) ? false : true;
                }
                if (!zBooleanValue) {
                    if (!zIsShieldItem) {
                        if (!zIsShieldItem) {
                            if (zIsShieldItem) {
                                r0 = zIsShieldItem;
                                z2 = z3;
                            } else {
                                r0 = zIsShieldItem;
                                z2 = z3;
                            }
                        } else if (zIsShieldItem) {
                            r0 = zIsShieldItem;
                            z2 = z3;
                        } else {
                            r0 = zIsShieldItem;
                            z2 = z3;
                        }
                    } else if (!zIsShieldItem) {
                        if (zIsShieldItem) {
                            r0 = zIsShieldItem;
                            z2 = z3;
                        } else {
                            r0 = zIsShieldItem;
                            z2 = z3;
                        }
                    } else if (zIsShieldItem) {
                        r0 = zIsShieldItem;
                        z2 = z3;
                    } else {
                        r0 = zIsShieldItem;
                        z2 = z3;
                    }
                }
            } else if (!zIsShieldItem && imageItem.duration > baseSelectConfig.getMaxVideoDuration()) {
                r0 = 5;
            } else if (!zIsShieldItem && imageItem.duration < baseSelectConfig.getMinVideoDuration()) {
                r0 = 6;
            } else if (zIsShieldItem || !baseSelectConfig.isVideoSinglePick()) {
                r0 = zIsShieldItem;
                z2 = z3;
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon3, "-1607249991")) {
                    Iterator<ImageItem> it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            zBooleanValue2 = false;
                            break;
                        }
                    } while (!it.next().isVideo());
                } else {
                    zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1607249991", new Object[]{arrayList})).booleanValue();
                }
                if (!zBooleanValue2 || z) {
                    r0 = zIsShieldItem;
                    z2 = z3;
                } else {
                    r0 = 7;
                }
            }
        } else if (baseSelectConfig.isSinglePickImageOrVideoType()) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "2039359323")) {
                zBooleanValue2 = ((Boolean) iSurgeon4.surgeon$dispatch("2039359323", new Object[]{arrayList})).booleanValue();
            } else if (!c(arrayList) || arrayList.get(0) == null || !arrayList.get(0).isVideo()) {
                zBooleanValue2 = false;
            }
            if (zBooleanValue2) {
                r0 = 4;
            } else {
                r0 = zIsShieldItem;
                z2 = z3;
            }
        } else {
            r0 = zIsShieldItem;
            z2 = z3;
        }
        if (!z2 || !c(arrayList) || arrayList.size() < baseSelectConfig.getMaxCount() || z) {
            return r0;
        }
        return 2;
    }

    public static String b(FragmentActivity fragmentActivity, int i, IPickerPresenter iPickerPresenter, BaseSelectConfig baseSelectConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "784750804")) {
            return (String) iSurgeon.surgeon$dispatch("784750804", new Object[]{fragmentActivity, Integer.valueOf(i), iPickerPresenter, baseSelectConfig});
        }
        switch (i) {
            case 1:
                return fragmentActivity.getString(2131890205);
            case 2:
                iPickerPresenter.overMaxCountTip(fragmentActivity, baseSelectConfig.getMaxCount());
                return InitSecurityBridge.BLANK_STRING;
            case 3:
                return fragmentActivity.getString(2131890202);
            case 4:
                return fragmentActivity.getString(2131890204);
            case 5:
                return fragmentActivity.getString(2131890195) + baseSelectConfig.getMaxVideoDurationFormat(fragmentActivity);
            case 6:
                return fragmentActivity.getString(2131890206) + baseSelectConfig.getMinVideoDurationFormat(fragmentActivity);
            case 7:
                return fragmentActivity.getString(2131890203);
            default:
                return InitSecurityBridge.BLANK_STRING;
        }
    }

    public static boolean c(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069700499")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2069700499", new Object[]{arrayList})).booleanValue();
        }
        return arrayList != null && arrayList.size() > 0;
    }
}
