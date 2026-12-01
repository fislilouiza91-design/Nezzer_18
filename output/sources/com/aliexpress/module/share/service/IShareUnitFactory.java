package com.aliexpress.module.share.service;

import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IShareUnitFactory {
    IShareUnit buildCopyClickBoardShareUnit();

    IShareUnit buildFacebookShareUnit();

    IShareUnit buildMoreShareUnit();

    IShareUnit buildPinterestUnifyShareUnit();

    IShareUnit buildQrCodeShareUnit();

    IShareUnit buildSystemDefaultShareUnit(UnitInfo unitInfo);

    IShareUnit buildTwitterUnifyShareUnit();
}
