package en0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.CurrencyDataDTO;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements Comparator<CurrencyDataDTO> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(CurrencyDataDTO currencyDataDTO, CurrencyDataDTO currencyDataDTO2) {
        CurrencyDataDTO currencyDataDTO3 = currencyDataDTO;
        CurrencyDataDTO currencyDataDTO4 = currencyDataDTO2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1817624728") ? ((Integer) iSurgeon.surgeon$dispatch("1817624728", new Object[]{this, currencyDataDTO3, currencyDataDTO4})).intValue() : currencyDataDTO3.currencyCode.compareTo(currencyDataDTO4.currencyCode);
    }
}
